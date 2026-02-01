package testCases;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Date;
import java.util.List;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import routes.Routes;
import utils.ConfigReader;

public class BaseClass {
	
	ConfigReader configreader;
	
	RequestLoggingFilter requestLoggingFilter;
	ResponseLoggingFilter responseLoggingFilter;
	
	@BeforeClass
	public void setUp() throws FileNotFoundException {
		RestAssured.baseURI = Routes.base_url;
		
		configreader = new ConfigReader();
		
		// Setup filters for logging
	    FileOutputStream fos = new FileOutputStream(".\\logs\\test_logging.log");
	    PrintStream log = new PrintStream(fos, true);
	    
	    requestLoggingFilter = new RequestLoggingFilter(log);
	    responseLoggingFilter = new ResponseLoggingFilter(log);
	    
	    RestAssured.filters(requestLoggingFilter, responseLoggingFilter);
	}
	
	public static boolean isCartDateWithinRange(
            List<String> cartDates,
            String startDate,
            String endDate) {

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end   = LocalDate.parse(endDate);

        for (String cartDateTime : cartDates) {

            // Extract ONLY date from "2020-03-02T00:00:00.000Z"
            LocalDate cartDate =
                    OffsetDateTime.parse(cartDateTime).toLocalDate();

            boolean isWithinRange =
                    !cartDate.isBefore(start) &&
                    !cartDate.isAfter(end);

            if (!isWithinRange) {
                return false; // one cart date failed
            }
        }
        return true; // all cart dates are valid
    }


}

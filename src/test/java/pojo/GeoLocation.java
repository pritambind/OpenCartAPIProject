package pojo;

public class GeoLocation {
	

	    private String lat;
	    private String longitude;

	    public GeoLocation() {
	    }

	    public GeoLocation(String lat, String longitude) {
	        this.lat = lat;
	        this.longitude = longitude;
	    }

	    public String getLat() {
	        return lat;
	    }

	    public void setLat(String lat) {
	        this.lat = lat;
	    }

	    public String getLongitude() {
	        return longitude;
	    }

	    public void setLongitude(String longitude) {
	        this.longitude = longitude;
	    }
	


}

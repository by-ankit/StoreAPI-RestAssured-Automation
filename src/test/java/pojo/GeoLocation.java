package pojo;

public class GeoLocation {
    private String lat;
    private String lang;

    public GeoLocation(String lat, String lang) {
        this.lat = lat;
        this.lang = lang;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }
}
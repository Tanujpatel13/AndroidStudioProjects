package com.example.digcarb;

public class CarbonCalculator {

    // LCA-based average values (g CO₂)
    public static final double EMAIL_CO2 = 4.0;
    public static final double VIDEO_HD_CO2 = 60.0;
    public static final double VIDEO_SD_CO2 = 30.0;
    public static final double CLOUD_CO2 = 2.0;

    public static double emailCarbon(int emails) {
        return emails * EMAIL_CO2;
    }

    public static double videoCarbon(double hours, boolean isHD) {
        return isHD ? hours * VIDEO_HD_CO2 : hours * VIDEO_SD_CO2;
    }

    public static double cloudCarbon(double gb) {
        return gb * CLOUD_CO2;
    }

    // Automatic mode (screen-time based)
    public static double appUsageCarbon(double hours, String category) {
        switch (category) {
            case "VIDEO":
                return hours * VIDEO_HD_CO2;
            case "COMMUNICATION":
                return hours * 10;   // average LCA estimate
            case "BROWSING":
                return hours * 15;
            case "SOCIAL":
                return hours * 20;
            default:
                return hours * 10;
        }
    }
}

package com.bytedance.bdp.service.plug.map.model;

/* loaded from: classes14.dex */
public class BdpCoordinateTransformUtil {
    public static double a = 6378245.0d;
    public static double ee = 0.006693421622965943d;
    public static double pi = 3.141592653589793d;
    public static double x_pi = 52.35987755982988d;

    public static boolean isValidLatLng(double d, double d2) {
        return d >= -90.0d && d <= 90.0d && d2 >= -180.0d && d2 <= 180.0d;
    }

    public static boolean outOfChina(double d, double d2) {
        return d < 72.004d || d > 137.8347d || d2 < 0.8293d || d2 > 55.8271d;
    }

    public static double[] bd09towgs84(double d, double d2) {
        double[] dArrBd09togcj02 = bd09togcj02(d, d2);
        return gcj02towgs84(dArrBd09togcj02[0], dArrBd09togcj02[1]);
    }

    public static double[] wgs84tobd09(double d, double d2) {
        double[] dArrWgs84togcj02 = wgs84togcj02(d, d2);
        return gcj02tobd09(dArrWgs84togcj02[0], dArrWgs84togcj02[1]);
    }

    public static double[] bd09togcj02(double d, double d2) {
        double d3 = d - 0.0065d;
        double d4 = d2 - 0.006d;
        double dSqrt = Math.sqrt((d3 * d3) + (d4 * d4)) - (Math.sin(x_pi * d4) * 2.0E-5d);
        double dAtan2 = Math.atan2(d4, d3) - (Math.cos(d3 * x_pi) * 3.0E-6d);
        return new double[]{Math.cos(dAtan2) * dSqrt, dSqrt * Math.sin(dAtan2)};
    }

    public static double[] gcj02tobd09(double d, double d2) {
        double dSqrt = Math.sqrt((d * d) + (d2 * d2)) + (Math.sin(x_pi * d2) * 2.0E-5d);
        double dAtan2 = Math.atan2(d2, d) + (Math.cos(d * x_pi) * 3.0E-6d);
        return new double[]{(Math.cos(dAtan2) * dSqrt) + 0.0065d, (dSqrt * Math.sin(dAtan2)) + 0.006d};
    }

    public static double[] gcj02towgs84(double d, double d2) {
        if (outOfChina(d, d2)) {
            return new double[]{d, d2};
        }
        double d3 = d - 105.0d;
        double d4 = d2 - 35.0d;
        double dTransformlat = transformlat(d3, d4);
        double dTransformlng = transformlng(d3, d4);
        double d5 = (d2 / 180.0d) * pi;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((ee * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        double d7 = a;
        return new double[]{(d * 2.0d) - (d + ((dTransformlng * 180.0d) / (((d7 / dSqrt) * Math.cos(d5)) * pi))), (d2 * 2.0d) - (d2 + ((dTransformlat * 180.0d) / ((((1.0d - ee) * d7) / (d6 * dSqrt)) * pi)))};
    }

    public static double transformlat(double d, double d2) {
        double d3 = d * 2.0d;
        return (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((d * 6.0d) * pi) * 20.0d) + (Math.sin(d3 * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * pi) * 160.0d) + (Math.sin((d2 * pi) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double transformlng(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * pi) * 20.0d) + (Math.sin((d * 2.0d) * pi) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(pi * d) * 20.0d) + (Math.sin((d / 3.0d) * pi) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * pi) * 150.0d) + (Math.sin((d / 30.0d) * pi) * 300.0d)) * 2.0d) / 3.0d);
    }

    public static double[] wgs84togcj02(double d, double d2) {
        if (outOfChina(d, d2)) {
            return new double[]{d, d2};
        }
        double d3 = d - 105.0d;
        double d4 = d2 - 35.0d;
        double dTransformlat = transformlat(d3, d4);
        double dTransformlng = transformlng(d3, d4);
        double d5 = (d2 / 180.0d) * pi;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((ee * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        double d7 = a;
        return new double[]{d + ((dTransformlng * 180.0d) / (((d7 / dSqrt) * Math.cos(d5)) * pi)), d2 + ((dTransformlat * 180.0d) / ((((1.0d - ee) * d7) / (d6 * dSqrt)) * pi))};
    }
}

package com.bytedance.ies.ugc.aha.util;

/* loaded from: classes38.dex */
public final class Coordinate {
    public static final Coordinate INSTANCE = new Coordinate();

    private final boolean outOfChina(double d, double d2) {
        return d < 72.004d || d > 137.8347d || d2 < 0.8293d || d2 > 55.8271d;
    }

    public final double[] bd09ToWGS84(double d, double d2) {
        double[] dArrBd09ToGcj02 = bd09ToGcj02(d, d2);
        return gcj02ToWGS84(dArrBd09ToGcj02[0], dArrBd09ToGcj02[1]);
    }

    public final double[] wgs84ToBd09(double d, double d2) {
        double[] dArrWgs84ToGcj02 = wgs84ToGcj02(d, d2);
        return gcj02ToBd09(dArrWgs84ToGcj02[0], dArrWgs84ToGcj02[1]);
    }

    private final double transformLat(double d, double d2) {
        double d3 = d * 2.0d;
        double dSqrt = (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((6.0d * d) * 3.141592653589793d) * 20.0d) + (Math.sin(d3 * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d);
        double d4 = d2 * 3.141592653589793d;
        return dSqrt + ((((Math.sin(d4) * 20.0d) + (Math.sin((d2 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * 3.141592653589793d) * 160.0d) + (320 * Math.sin(d4 / 30.0d))) * 2.0d) / 3.0d);
    }

    private final double transformLng(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * 3.141592653589793d) * 20.0d) + (Math.sin((d * 2.0d) * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d * 3.141592653589793d) * 20.0d) + (Math.sin((d / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((d / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
    }

    public final double[] bd09ToGcj02(double d, double d2) {
        double d3 = d - 0.0065d;
        double d4 = d2 - 0.006d;
        double dSqrt = Math.sqrt((d3 * d3) + (d4 * d4)) - (Math.sin(d4 * 52.35987755982988d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d4, d3) - (Math.cos(d3 * 52.35987755982988d) * 3.0E-6d);
        return new double[]{Math.cos(dAtan2) * dSqrt, dSqrt * Math.sin(dAtan2)};
    }

    public final double[] gcj02ToBd09(double d, double d2) {
        double dSqrt = Math.sqrt((d * d) + (d2 * d2)) + (Math.sin(d2 * 52.35987755982988d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d2, d) + (Math.cos(d * 52.35987755982988d) * 3.0E-6d);
        return new double[]{(Math.cos(dAtan2) * dSqrt) + 0.0065d, (dSqrt * Math.sin(dAtan2)) + 0.006d};
    }

    public final double[] gcj02ToWGS84(double d, double d2) {
        if (outOfChina(d, d2)) {
            return new double[]{d, d2};
        }
        double d3 = d - 105.0d;
        double d4 = d2 - 35.0d;
        double dTransformLat = transformLat(d3, d4);
        double dTransformLng = transformLng(d3, d4);
        double d5 = (d2 / 180.0d) * 3.141592653589793d;
        double dSin = Math.sin(d5);
        double d6 = 1 - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        double d7 = 2;
        return new double[]{(d * d7) - (d + ((dTransformLng * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d5)) * 3.141592653589793d))), (d2 * d7) - (d2 + ((dTransformLat * 180.0d) / ((6335552.717000426d / (d6 * dSqrt)) * 3.141592653589793d)))};
    }

    public final double[] wgs84ToGcj02(double d, double d2) {
        if (outOfChina(d, d2)) {
            return new double[]{d, d2};
        }
        double d3 = d - 105.0d;
        double d4 = d2 - 35.0d;
        double dTransformLat = transformLat(d3, d4);
        double dTransformLng = transformLng(d3, d4);
        double d5 = (d2 / 180.0d) * 3.141592653589793d;
        double dSin = Math.sin(d5);
        double d6 = 1 - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        return new double[]{d + ((dTransformLng * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d5)) * 3.141592653589793d)), d2 + ((dTransformLat * 180.0d) / ((6335552.717000426d / (d6 * dSqrt)) * 3.141592653589793d))};
    }
}

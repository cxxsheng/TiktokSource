package com.bytedance.bdlocation.client;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class BDPoint {
    public String coordinateSystem;
    public double latitude;
    public double longitude;
    public String provider;

    public String getCoordinateSystem() {
        return this.coordinateSystem;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getProvider() {
        return this.provider;
    }

    public BDPoint() {
        this("Android");
    }

    public int hashCode() {
        return Double.valueOf((this.latitude + this.longitude) * 1000000.0d).intValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDPoint{provider='");
        sb.append(this.provider);
        sb.append('\'');
        sb.append(", longitude=");
        sb.append(this.longitude);
        sb.append(", latitude=");
        sb.append(this.latitude);
        sb.append(", coordinateSystem=");
        sb.append(this.coordinateSystem);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCoordinateSystem(String str) {
        this.coordinateSystem = str;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public BDPoint(String str) {
        this.provider = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BDPoint)) {
            return false;
        }
        BDPoint bDPoint = (BDPoint) obj;
        if (this.latitude != bDPoint.latitude || this.longitude != bDPoint.longitude) {
            return false;
        }
        return true;
    }

    public void setLatitude(double d) {
        if (d > 90.0d) {
            d = 90.0d;
        } else if (d < -90.0d) {
            d = -90.0d;
        }
        this.latitude = d;
    }

    public void setLongitude(double d) {
        if (d > 180.0d) {
            d = 180.0d;
        } else if (d < -180.0d) {
            d = -180.0d;
        }
        this.longitude = d;
    }

    public BDPoint(double d, double d2) {
        this(d, d2, "none");
    }

    public BDPoint(double d, double d2, String str) {
        if (d2 > 180.0d) {
            d2 = 180.0d;
        } else if (d2 < -180.0d) {
            d2 = -180.0d;
        }
        if (d > 90.0d) {
            d = 90.0d;
        } else if (d < -90.0d) {
            d = -90.0d;
        }
        this.longitude = d2;
        this.latitude = d;
        this.provider = str;
    }

    public BDPoint(double d, double d2, String str, String str2) {
        this(d, d2, str);
        this.coordinateSystem = str2;
    }
}

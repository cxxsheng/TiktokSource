package com.bytedane.aweme.map.api.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes38.dex */
public final class MapBound {
    public double maxLat;
    public double maxLng;
    public double minLat;
    public double minLng;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.maxLat), Double.valueOf(this.maxLng), Double.valueOf(this.minLat), Double.valueOf(this.minLng)};
    }

    public final MapBound copy(double d, double d2, double d3, double d4) {
        return new MapBound(d, d2, d3, d4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MapBound) {
            return CheckNpe.checkEqual(((MapBound) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MapBound:%s,%s,%s,%s", getObjects());
    }

    public final double getMaxLat() {
        return this.maxLat;
    }

    public final double getMaxLng() {
        return this.maxLng;
    }

    public final double getMinLat() {
        return this.minLat;
    }

    public final double getMinLng() {
        return this.minLng;
    }

    public final void setMaxLat(double d) {
        this.maxLat = d;
    }

    public final void setMaxLng(double d) {
        this.maxLng = d;
    }

    public final void setMinLat(double d) {
        this.minLat = d;
    }

    public final void setMinLng(double d) {
        this.minLng = d;
    }

    public MapBound(double d, double d2, double d3, double d4) {
        this.maxLat = d;
        this.maxLng = d2;
        this.minLat = d3;
        this.minLng = d4;
    }
}

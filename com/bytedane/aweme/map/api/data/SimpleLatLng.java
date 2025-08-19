package com.bytedane.aweme.map.api.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes37.dex */
public final class SimpleLatLng {
    public final double lat;
    public final double lng;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.lat), Double.valueOf(this.lng)};
    }

    public final double component1() {
        return this.lat;
    }

    public final double component2() {
        return this.lng;
    }

    public final SimpleLatLng copy(double d, double d2) {
        return new SimpleLatLng(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleLatLng) {
            return CheckNpe.checkEqual(((SimpleLatLng) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SimpleLatLng:%s,%s", getObjects());
    }

    public SimpleLatLng(double d, double d2) {
        this.lat = d;
        this.lng = d2;
    }
}

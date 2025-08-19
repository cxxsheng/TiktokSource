package com.bytedance.bpea.entry.api.location.sdk;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DecryptLocation {
    public final double latitude;
    public final double longitude;

    private Object[] getObjects() {
        return new Object[]{Double.valueOf(this.latitude), Double.valueOf(this.longitude)};
    }

    public final DecryptLocation copy(double d, double d2) {
        return new DecryptLocation(d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DecryptLocation) {
            return CheckNpe.checkEqual(((DecryptLocation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DecryptLocation:%s,%s", getObjects());
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public DecryptLocation(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }
}

package com.bytedance.bpea.entry.api.location.sdk;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class EncryptLocation {
    public final String latitude;
    public final String longitude;

    private Object[] getObjects() {
        return new Object[]{this.latitude, this.longitude};
    }

    public final EncryptLocation copy(String str, String str2) {
        return new EncryptLocation(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EncryptLocation) {
            return CheckNpe.checkEqual(((EncryptLocation) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EncryptLocation:%s,%s", getObjects());
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public EncryptLocation(String str, String str2) {
        this.latitude = str;
        this.longitude = str2;
    }
}

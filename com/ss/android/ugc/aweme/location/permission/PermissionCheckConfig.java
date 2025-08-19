package com.ss.android.ugc.aweme.location.permission;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class PermissionCheckConfig implements Serializable {

    @SerializedName("cacheValidDurationInSeconds")
    public final int cacheValidDurationInSeconds;

    @SerializedName("enable")
    public final int enable;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.enable), Integer.valueOf(this.cacheValidDurationInSeconds)};
    }

    public final PermissionCheckConfig copy(int i, int i2) {
        return new PermissionCheckConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PermissionCheckConfig) {
            return CheckNpe.checkEqual(((PermissionCheckConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PermissionCheckConfig:%s,%s", LIZ());
    }

    public final int getCacheValidDurationInSeconds() {
        return this.cacheValidDurationInSeconds;
    }

    public final int getEnable() {
        return this.enable;
    }

    public PermissionCheckConfig(int i, int i2) {
        this.enable = i;
        this.cacheValidDurationInSeconds = i2;
    }
}

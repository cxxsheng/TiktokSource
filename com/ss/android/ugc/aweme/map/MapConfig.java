package com.ss.android.ugc.aweme.map;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class MapConfig {

    @SerializedName("is_map_use_http")
    public final boolean isMapUseHttp;

    @SerializedName("is_service_use_http")
    public final boolean isServiceUseHttp;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isMapUseHttp), Boolean.valueOf(this.isServiceUseHttp)};
    }

    public final MapConfig copy(boolean z, boolean z2) {
        return new MapConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MapConfig) {
            return CheckNpe.checkEqual(((MapConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MapConfig:%s,%s", getObjects());
    }

    public final boolean isMapUseHttp() {
        return this.isMapUseHttp;
    }

    public final boolean isServiceUseHttp() {
        return this.isServiceUseHttp;
    }

    public MapConfig() {
        this(false, false);
    }

    public MapConfig(boolean z, boolean z2) {
        this.isMapUseHttp = z;
        this.isServiceUseHttp = z2;
    }
}

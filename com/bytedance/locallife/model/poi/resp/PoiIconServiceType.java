package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class PoiIconServiceType implements Serializable {

    @SerializedName("service_icon_type")
    public final int serviceIconType;

    @SerializedName("service_type")
    public final int serviceType;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.serviceType), Integer.valueOf(this.serviceIconType)};
    }

    public final PoiIconServiceType copy(int i, int i2) {
        return new PoiIconServiceType(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiIconServiceType) {
            return CheckNpe.checkEqual(((PoiIconServiceType) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiIconServiceType:%s,%s", LIZ());
    }

    public final int getServiceIconType() {
        return this.serviceIconType;
    }

    public final int getServiceType() {
        return this.serviceType;
    }

    public PoiIconServiceType() {
        this(0, 0);
    }

    public PoiIconServiceType(int i, int i2) {
        this.serviceType = i;
        this.serviceIconType = i2;
    }
}

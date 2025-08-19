package com.example.ug.explore.api.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CantAutoExpandScreenSpaceDevice {

    @SerializedName("brand_name")
    public final String brandName;

    @SerializedName("high_version")
    public final int highVersion;

    @SerializedName("low_version")
    public final int lowVersion;

    private Object[] getObjects() {
        return new Object[]{this.brandName, Integer.valueOf(this.lowVersion), Integer.valueOf(this.highVersion)};
    }

    public final CantAutoExpandScreenSpaceDevice copy(String brandName, int i, int i2) {
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        return new CantAutoExpandScreenSpaceDevice(brandName, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CantAutoExpandScreenSpaceDevice) {
            return CheckNpe.checkEqual(((CantAutoExpandScreenSpaceDevice) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CantAutoExpandScreenSpaceDevice:%s,%s,%s", getObjects());
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final int getHighVersion() {
        return this.highVersion;
    }

    public final int getLowVersion() {
        return this.lowVersion;
    }

    public CantAutoExpandScreenSpaceDevice(String brandName, int i, int i2) {
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        this.brandName = brandName;
        this.lowVersion = i;
        this.highVersion = i2;
    }
}

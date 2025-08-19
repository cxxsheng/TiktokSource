package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class IMWaterMarkConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_all")
    public final boolean enableAll;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.enableAll)};
    }

    public final IMWaterMarkConfig copy(boolean z, boolean z2) {
        return new IMWaterMarkConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IMWaterMarkConfig) {
            return CheckNpe.checkEqual(((IMWaterMarkConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IMWaterMarkConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAll() {
        return this.enableAll;
    }

    public IMWaterMarkConfig() {
        this(false, false);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public IMWaterMarkConfig(boolean z, boolean z2) {
        this.enable = z;
        this.enableAll = z2;
    }
}

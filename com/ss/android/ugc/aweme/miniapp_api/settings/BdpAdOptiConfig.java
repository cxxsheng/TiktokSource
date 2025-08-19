package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BdpAdOptiConfig {

    @SerializedName("insertScreenAdReuse")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable)};
    }

    public final BdpAdOptiConfig copy(boolean z) {
        return new BdpAdOptiConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpAdOptiConfig) {
            return CheckNpe.checkEqual(((BdpAdOptiConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpAdOptiConfig:%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public BdpAdOptiConfig() {
        this(false);
    }

    public BdpAdOptiConfig(boolean z) {
        this.enable = z;
    }
}

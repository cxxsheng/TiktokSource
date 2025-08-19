package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class BdpPadOptiConfig {

    @SerializedName("enable")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable)};
    }

    public final BdpPadOptiConfig copy(boolean z) {
        return new BdpPadOptiConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpPadOptiConfig) {
            return CheckNpe.checkEqual(((BdpPadOptiConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpPadOptiConfig:%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public BdpPadOptiConfig() {
        this(false);
    }

    public BdpPadOptiConfig(boolean z) {
        this.enable = z;
    }
}

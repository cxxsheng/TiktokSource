package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BdpToolbarTopLevelABConfig {

    @SerializedName("enable")
    public final int enable;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.enable)};
    }

    public final BdpToolbarTopLevelABConfig copy(int i) {
        return new BdpToolbarTopLevelABConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpToolbarTopLevelABConfig) {
            return CheckNpe.checkEqual(((BdpToolbarTopLevelABConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpToolbarTopLevelABConfig:%s", getObjects());
    }

    public final int getEnable() {
        return this.enable;
    }

    public BdpToolbarTopLevelABConfig() {
        this(1);
    }

    public BdpToolbarTopLevelABConfig(int i) {
        this.enable = i;
    }
}

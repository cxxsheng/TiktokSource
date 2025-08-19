package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BdpXScreenDragConfig {

    @SerializedName("enable")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable)};
    }

    public final BdpXScreenDragConfig copy(boolean z) {
        return new BdpXScreenDragConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpXScreenDragConfig) {
            return CheckNpe.checkEqual(((BdpXScreenDragConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpXScreenDragConfig:%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public BdpXScreenDragConfig() {
        this(false);
    }

    public BdpXScreenDragConfig(boolean z) {
        this.enable = z;
    }
}

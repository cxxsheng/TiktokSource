package com.bytedance.android.shopping.base.event;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class PdpFullNodeTraceSetting implements Serializable {

    @SerializedName("alog_enable")
    public final boolean aLogEnable;

    @SerializedName("monitor_enable")
    public final boolean monitorEnable;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.aLogEnable), Boolean.valueOf(this.monitorEnable)};
    }

    public final PdpFullNodeTraceSetting copy(boolean z, boolean z2) {
        return new PdpFullNodeTraceSetting(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PdpFullNodeTraceSetting) {
            return CheckNpe.checkEqual(((PdpFullNodeTraceSetting) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PdpFullNodeTraceSetting:%s,%s", LIZ());
    }

    public final boolean getALogEnable() {
        return this.aLogEnable;
    }

    public final boolean getMonitorEnable() {
        return this.monitorEnable;
    }

    public PdpFullNodeTraceSetting() {
        this(true, true);
    }

    public PdpFullNodeTraceSetting(boolean z, boolean z2) {
        this.aLogEnable = z;
        this.monitorEnable = z2;
    }
}

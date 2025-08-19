package com.ss.android.ugc.aweme.ml.video.channel.experiment.jingxuan;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class JingXuanAppLogForceFlushConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("interval")
    public long interval;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Long.valueOf(this.interval)};
    }

    public final JingXuanAppLogForceFlushConfig copy(boolean z, long j) {
        return new JingXuanAppLogForceFlushConfig(z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JingXuanAppLogForceFlushConfig) {
            return CheckNpe.checkEqual(((JingXuanAppLogForceFlushConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("JingXuanAppLogForceFlushConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getInterval() {
        return this.interval;
    }

    public JingXuanAppLogForceFlushConfig() {
        this(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInterval(long j) {
        this.interval = j;
    }

    public JingXuanAppLogForceFlushConfig(boolean z, long j) {
        this.enable = z;
        this.interval = j;
    }
}

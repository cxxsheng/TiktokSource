package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class ResourceExtraThreadConfig {

    @SerializedName(alternate = {"c"}, value = "cpu_info")
    public long cpuInfo;

    @SerializedName(alternate = {"ca"}, value = "cpu_info_after")
    public long cpuInfoAfter;
    public String name;

    @SerializedName(alternate = {"st"}, value = "session_start")
    public boolean sessionStart;

    @SerializedName(alternate = {"ss"}, value = "session_strategy")
    public SessionStrategy sessionStrategy;

    public final long getCpuInfo() {
        return this.cpuInfo;
    }

    public final long getCpuInfoAfter() {
        return this.cpuInfoAfter;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getSessionStart() {
        return this.sessionStart;
    }

    public final SessionStrategy getSessionStrategy() {
        return this.sessionStrategy;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceExtraThreadConfig{name=");
        sb.append(this.name);
        sb.append(", cpuInfo=");
        sb.append(this.cpuInfo);
        sb.append(", cpuInfoAfter=");
        sb.append(this.cpuInfoAfter);
        sb.append(", sessionStart=");
        sb.append(this.sessionStart);
        sb.append(", sessionStrategy=");
        sb.append(this.sessionStrategy);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCpuInfo(long j) {
        this.cpuInfo = j;
    }

    public final void setCpuInfoAfter(long j) {
        this.cpuInfoAfter = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSessionStart(boolean z) {
        this.sessionStart = z;
    }

    public final void setSessionStrategy(SessionStrategy sessionStrategy) {
        this.sessionStrategy = sessionStrategy;
    }
}

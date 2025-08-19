package com.ss.android.portrait.api.config;

import X.C19908812oF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class PortraitCenterConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("report_enable")
    public boolean reportEnable;

    @SerializedName("report_rate")
    public float reportUserRate;

    @SerializedName("rule_config_enable")
    public boolean ruleConfigEnable;

    @SerializedName("init_delay")
    public long initDelayMS = -1;

    @SerializedName("request_delay")
    public long requestDelayMS = 4000;

    @SerializedName("report_delay")
    public long reportDelayMS = 5000;

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getInitDelayMS() {
        return this.initDelayMS;
    }

    public final long getReportDelayMS() {
        return this.reportDelayMS;
    }

    public final boolean getReportEnable() {
        return this.reportEnable;
    }

    public final float getReportUserRate() {
        return this.reportUserRate;
    }

    public final long getRequestDelayMS() {
        return this.requestDelayMS;
    }

    public final boolean getRuleConfigEnable() {
        return this.ruleConfigEnable;
    }

    public PortraitCenterConfig() {
        float f;
        if (C19908812oF.LIZ) {
            f = 1.0f;
        } else {
            f = 0.05f;
        }
        this.reportUserRate = f;
    }

    public String toString() {
        if (C19908812oF.LIZ) {
            StringBuffer stringBuffer = new StringBuffer("PortraitCenterConfig{");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable=");
            sb.append(this.enable);
            sb.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initDelayMS=");
            sb2.append(this.initDelayMS);
            sb2.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("requestDelayMS=");
            sb3.append(this.requestDelayMS);
            sb3.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("reportDelayMS=");
            sb4.append(this.reportDelayMS);
            sb4.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("ruleConfigEnable=");
            sb5.append(this.ruleConfigEnable);
            sb5.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("reportEnable=");
            sb6.append(this.reportEnable);
            sb6.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("reportUserRate=");
            sb7.append(this.reportUserRate);
            sb7.append(", ");
            stringBuffer.append(StringBuilderCache.release(sb7));
            stringBuffer.append("}");
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }
        return super.toString();
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInitDelayMS(long j) {
        this.initDelayMS = j;
    }

    public final void setReportDelayMS(long j) {
        this.reportDelayMS = j;
    }

    public final void setReportEnable(boolean z) {
        this.reportEnable = z;
    }

    public final void setReportUserRate(float f) {
        this.reportUserRate = f;
    }

    public final void setRequestDelayMS(long j) {
        this.requestDelayMS = j;
    }

    public final void setRuleConfigEnable(boolean z) {
        this.ruleConfigEnable = z;
    }
}

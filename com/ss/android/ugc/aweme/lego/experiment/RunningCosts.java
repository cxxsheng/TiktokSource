package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class RunningCosts {

    @SerializedName(alternate = {"i"}, value = "immediately")
    public long immediately = -1;

    @SerializedName(alternate = {"h"}, value = "normal_high")
    public long normalHigh = -1;

    @SerializedName(alternate = {"t1"}, value = "normal_high_type1")
    public long normalHighType1 = -1;

    @SerializedName(alternate = {"t0"}, value = "normal_high_type0")
    public long normalHighType0 = -1;

    @SerializedName(alternate = {"d"}, value = "normal_default")
    public long normalDefault = -1;

    @SerializedName(alternate = {"l"}, value = "normal_low")
    public long normalLow = -1;

    public final long getImmediately() {
        return this.immediately;
    }

    public final long getNormalDefault() {
        return this.normalDefault;
    }

    public final long getNormalHigh() {
        return this.normalHigh;
    }

    public final long getNormalHighType0() {
        return this.normalHighType0;
    }

    public final long getNormalHighType1() {
        return this.normalHighType1;
    }

    public final long getNormalLow() {
        return this.normalLow;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RunningCosts{immediately=");
        sb.append(this.immediately);
        sb.append(", normalHigh=");
        sb.append(this.normalHigh);
        sb.append(", normalHighType1=");
        sb.append(this.normalHighType1);
        sb.append(", normalHighType0=");
        sb.append(this.normalHighType0);
        sb.append(", normalDefault=");
        sb.append(this.normalDefault);
        sb.append(", normalLow=");
        sb.append(this.normalLow);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setImmediately(long j) {
        this.immediately = j;
    }

    public final void setNormalDefault(long j) {
        this.normalDefault = j;
    }

    public final void setNormalHigh(long j) {
        this.normalHigh = j;
    }

    public final void setNormalHighType0(long j) {
        this.normalHighType0 = j;
    }

    public final void setNormalHighType1(long j) {
        this.normalHighType1 = j;
    }

    public final void setNormalLow(long j) {
        this.normalLow = j;
    }
}

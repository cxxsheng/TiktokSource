package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MultiAccountNoticeConfigModel {

    @SerializedName("exit_strategy_m")
    public final Integer exitStrategyM;

    @SerializedName("exit_strategy_n")
    public final Integer exitStrategyN;

    @SerializedName("exit_strategy_x")
    public final Integer exitStrategyX;

    @SerializedName("request_frequency_time_interval_minute")
    public final Integer frequencyTime;

    public final MultiAccountNoticeConfigModel copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new MultiAccountNoticeConfigModel(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiAccountNoticeConfigModel)) {
            return false;
        }
        MultiAccountNoticeConfigModel multiAccountNoticeConfigModel = (MultiAccountNoticeConfigModel) obj;
        return Intrinsics.areEqual(this.exitStrategyX, multiAccountNoticeConfigModel.exitStrategyX) && Intrinsics.areEqual(this.exitStrategyM, multiAccountNoticeConfigModel.exitStrategyM) && Intrinsics.areEqual(this.exitStrategyN, multiAccountNoticeConfigModel.exitStrategyN) && Intrinsics.areEqual(this.frequencyTime, multiAccountNoticeConfigModel.frequencyTime);
    }

    public int hashCode() {
        Integer num = this.exitStrategyX;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.exitStrategyM;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.exitStrategyN;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.frequencyTime;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiAccountNoticeConfigModel(exitStrategyX=");
        sb.append(this.exitStrategyX);
        sb.append(", exitStrategyM=");
        sb.append(this.exitStrategyM);
        sb.append(", exitStrategyN=");
        sb.append(this.exitStrategyN);
        sb.append(", frequencyTime=");
        sb.append(this.frequencyTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getExitStrategyM() {
        return this.exitStrategyM;
    }

    public final Integer getExitStrategyN() {
        return this.exitStrategyN;
    }

    public final Integer getExitStrategyX() {
        return this.exitStrategyX;
    }

    public final Integer getFrequencyTime() {
        return this.frequencyTime;
    }

    public MultiAccountNoticeConfigModel() {
        this(3, 2, 7, 10);
    }

    public MultiAccountNoticeConfigModel(Integer num, Integer num2, Integer num3, Integer num4) {
        this.exitStrategyX = num;
        this.exitStrategyM = num2;
        this.exitStrategyN = num3;
        this.frequencyTime = num4;
    }
}

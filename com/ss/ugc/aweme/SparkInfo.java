package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SparkInfo extends ImSocialBaseData {

    @SerializedName("continue_days")
    public Integer continueDays;

    @SerializedName("different_times")
    public Integer differentTimes;

    @SerializedName("spark_value")
    public Integer sparkValue;

    @SerializedName("spark_status")
    public Integer status;

    @SerializedName("spark_type")
    public Integer type;

    public final SparkInfo copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new SparkInfo(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SparkInfo)) {
            return false;
        }
        SparkInfo sparkInfo = (SparkInfo) obj;
        return Intrinsics.areEqual(this.status, sparkInfo.status) && Intrinsics.areEqual(this.type, sparkInfo.type) && Intrinsics.areEqual(this.sparkValue, sparkInfo.sparkValue) && Intrinsics.areEqual(this.continueDays, sparkInfo.continueDays) && Intrinsics.areEqual(this.differentTimes, sparkInfo.differentTimes);
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.type;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.sparkValue;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.continueDays;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.differentTimes;
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SparkInfo(status=");
        sb.append(this.status);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", sparkValue=");
        sb.append(this.sparkValue);
        sb.append(", continueDays=");
        sb.append(this.continueDays);
        sb.append(", differentTimes=");
        sb.append(this.differentTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getContinueDays() {
        return this.continueDays;
    }

    public final Integer getDifferentTimes() {
        return this.differentTimes;
    }

    public final Integer getSparkValue() {
        return this.sparkValue;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getType() {
        return this.type;
    }

    public SparkInfo() {
        this(0, 0, 0, 0, 0);
    }

    public final void setContinueDays(Integer num) {
        this.continueDays = num;
    }

    public final void setDifferentTimes(Integer num) {
        this.differentTimes = num;
    }

    public final void setSparkValue(Integer num) {
        this.sparkValue = num;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public SparkInfo(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.status = num;
        this.type = num2;
        this.sparkValue = num3;
        this.continueDays = num4;
        this.differentTimes = num5;
    }
}

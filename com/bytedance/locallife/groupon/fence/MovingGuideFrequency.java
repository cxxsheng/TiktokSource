package com.bytedance.locallife.groupon.fence;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MovingGuideFrequency {

    @SerializedName("day_range")
    public final int dayRange;

    @SerializedName("guide_times")
    public final int guideTimes;

    @SerializedName("impression_type")
    public final String impressionType;

    @SerializedName("interval_day")
    public final Integer intervalDay;

    @SerializedName("max_guide_times")
    public final int maxTimes;

    @SerializedName("object_index")
    public final String objectIndex;

    @SerializedName("object_type")
    public final String objectType;

    public final MovingGuideFrequency copy(int i, int i2, int i3, Integer num, String str, String str2, String str3) {
        return new MovingGuideFrequency(i, i2, i3, num, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovingGuideFrequency)) {
            return false;
        }
        MovingGuideFrequency movingGuideFrequency = (MovingGuideFrequency) obj;
        return this.dayRange == movingGuideFrequency.dayRange && this.guideTimes == movingGuideFrequency.guideTimes && this.maxTimes == movingGuideFrequency.maxTimes && Intrinsics.areEqual(this.intervalDay, movingGuideFrequency.intervalDay) && Intrinsics.areEqual(this.impressionType, movingGuideFrequency.impressionType) && Intrinsics.areEqual(this.objectType, movingGuideFrequency.objectType) && Intrinsics.areEqual(this.objectIndex, movingGuideFrequency.objectIndex);
    }

    public int hashCode() {
        int i = ((((this.dayRange * 31) + this.guideTimes) * 31) + this.maxTimes) * 31;
        Integer num = this.intervalDay;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.impressionType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.objectType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.objectIndex;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MovingGuideFrequency(dayRange=");
        sb.append(this.dayRange);
        sb.append(", guideTimes=");
        sb.append(this.guideTimes);
        sb.append(", maxTimes=");
        sb.append(this.maxTimes);
        sb.append(", intervalDay=");
        sb.append(this.intervalDay);
        sb.append(", impressionType=");
        sb.append(this.impressionType);
        sb.append(", objectType=");
        sb.append(this.objectType);
        sb.append(", objectIndex=");
        sb.append(this.objectIndex);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDayRange() {
        return this.dayRange;
    }

    public final int getGuideTimes() {
        return this.guideTimes;
    }

    public final String getImpressionType() {
        return this.impressionType;
    }

    public final Integer getIntervalDay() {
        return this.intervalDay;
    }

    public final int getMaxTimes() {
        return this.maxTimes;
    }

    public final String getObjectIndex() {
        return this.objectIndex;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public MovingGuideFrequency() {
        this(0, 0, 0, 0, null, null, null);
    }

    public MovingGuideFrequency(int i, int i2, int i3, Integer num, String str, String str2, String str3) {
        this.dayRange = i;
        this.guideTimes = i2;
        this.maxTimes = i3;
        this.intervalDay = num;
        this.impressionType = str;
        this.objectType = str2;
        this.objectIndex = str3;
    }
}

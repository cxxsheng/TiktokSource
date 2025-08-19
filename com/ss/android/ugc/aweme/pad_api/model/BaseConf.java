package com.ss.android.ugc.aweme.pad_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BaseConf {

    @SerializedName("begin_time")
    public Long beginTime;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("interval_time")
    public Long intervalTime;

    @SerializedName("repeat_count")
    public Integer repeatCount;

    public final BaseConf copy(Long l, Integer num, Long l2, Long l3) {
        return new BaseConf(l, num, l2, l3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseConf)) {
            return false;
        }
        BaseConf baseConf = (BaseConf) obj;
        return Intrinsics.areEqual(this.intervalTime, baseConf.intervalTime) && Intrinsics.areEqual(this.repeatCount, baseConf.repeatCount) && Intrinsics.areEqual(this.beginTime, baseConf.beginTime) && Intrinsics.areEqual(this.endTime, baseConf.endTime);
    }

    public int hashCode() {
        Long l = this.intervalTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.repeatCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.beginTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.endTime;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseConf(intervalTime=");
        sb.append(this.intervalTime);
        sb.append(", repeatCount=");
        sb.append(this.repeatCount);
        sb.append(", beginTime=");
        sb.append(this.beginTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getBeginTime() {
        return this.beginTime;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getIntervalTime() {
        return this.intervalTime;
    }

    public final Integer getRepeatCount() {
        return this.repeatCount;
    }

    public BaseConf() {
        this(null, null, null, null);
    }

    public final void setBeginTime(Long l) {
        this.beginTime = l;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setIntervalTime(Long l) {
        this.intervalTime = l;
    }

    public final void setRepeatCount(Integer num) {
        this.repeatCount = num;
    }

    public BaseConf(Long l, Integer num, Long l2, Long l3) {
        this.intervalTime = l;
        this.repeatCount = num;
        this.beginTime = l2;
        this.endTime = l3;
    }
}

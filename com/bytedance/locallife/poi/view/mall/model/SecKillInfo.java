package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SecKillInfo implements Serializable {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("end_time_count_down")
    public final Long endTimeCountDown;

    @SerializedName("need_warm_up")
    public final Boolean needWarmUp;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("warm_up_count_down")
    public final Long warmUpCountDown;

    public final SecKillInfo copy(String str, Long l, Long l2, Long l3, Integer num, Boolean bool, Long l4) {
        return new SecKillInfo(str, l, l2, l3, num, bool, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecKillInfo)) {
            return false;
        }
        SecKillInfo secKillInfo = (SecKillInfo) obj;
        return Intrinsics.areEqual(this.activityId, secKillInfo.activityId) && Intrinsics.areEqual(this.endTime, secKillInfo.endTime) && Intrinsics.areEqual(this.startTime, secKillInfo.startTime) && Intrinsics.areEqual(this.endTimeCountDown, secKillInfo.endTimeCountDown) && Intrinsics.areEqual(this.status, secKillInfo.status) && Intrinsics.areEqual(this.needWarmUp, secKillInfo.needWarmUp) && Intrinsics.areEqual(this.warmUpCountDown, secKillInfo.warmUpCountDown);
    }

    public int hashCode() {
        String str = this.activityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.endTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.startTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.endTimeCountDown;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.needWarmUp;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l4 = this.warmUpCountDown;
        return iHashCode6 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecKillInfo(activityId=");
        sb.append(this.activityId);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTimeCountDown=");
        sb.append(this.endTimeCountDown);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", needWarmUp=");
        sb.append(this.needWarmUp);
        sb.append(", warmUpCountDown=");
        sb.append(this.warmUpCountDown);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityId() {
        return this.activityId;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getEndTimeCountDown() {
        return this.endTimeCountDown;
    }

    public final Boolean getNeedWarmUp() {
        return this.needWarmUp;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Long getWarmUpCountDown() {
        return this.warmUpCountDown;
    }

    public SecKillInfo() {
        this("", null, null, null, null, null, null);
    }

    public SecKillInfo(String str, Long l, Long l2, Long l3, Integer num, Boolean bool, Long l4) {
        this.activityId = str;
        this.endTime = l;
        this.startTime = l2;
        this.endTimeCountDown = l3;
        this.status = num;
        this.needWarmUp = bool;
        this.warmUpCountDown = l4;
    }
}

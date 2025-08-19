package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SkuInfo implements Serializable {

    @SerializedName("live_end_time")
    public final int liveEndTime;

    @SerializedName("live_start_time")
    public final int liveStartTime;

    @SerializedName("preset_lesson_count")
    public final int presetLessonCount;

    @SerializedName("sku_id")
    public final long skuId;

    @SerializedName("sku_id_str")
    public final long skuIdStr;

    @SerializedName("sku_version")
    public final int skuVersion;

    @SerializedName("teacher_list")
    public final List<UserInfo> teacherList;

    @SerializedName("total_lesson_number")
    public final int totalLessonNumber;

    public final SkuInfo copy(long j, long j2, int i, List<UserInfo> list, int i2, int i3, int i4, int i5) {
        return new SkuInfo(j, j2, i, list, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuInfo)) {
            return false;
        }
        SkuInfo skuInfo = (SkuInfo) obj;
        return this.skuId == skuInfo.skuId && this.skuIdStr == skuInfo.skuIdStr && this.skuVersion == skuInfo.skuVersion && Intrinsics.areEqual(this.teacherList, skuInfo.teacherList) && this.totalLessonNumber == skuInfo.totalLessonNumber && this.liveStartTime == skuInfo.liveStartTime && this.liveEndTime == skuInfo.liveEndTime && this.presetLessonCount == skuInfo.presetLessonCount;
    }

    public int hashCode() {
        long j = this.skuId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.skuIdStr;
        int i2 = (((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.skuVersion) * 31;
        List<UserInfo> list = this.teacherList;
        return ((((((((i2 + (list == null ? 0 : list.hashCode())) * 31) + this.totalLessonNumber) * 31) + this.liveStartTime) * 31) + this.liveEndTime) * 31) + this.presetLessonCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuInfo(skuId=");
        sb.append(this.skuId);
        sb.append(", skuIdStr=");
        sb.append(this.skuIdStr);
        sb.append(", skuVersion=");
        sb.append(this.skuVersion);
        sb.append(", teacherList=");
        sb.append(this.teacherList);
        sb.append(", totalLessonNumber=");
        sb.append(this.totalLessonNumber);
        sb.append(", liveStartTime=");
        sb.append(this.liveStartTime);
        sb.append(", liveEndTime=");
        sb.append(this.liveEndTime);
        sb.append(", presetLessonCount=");
        sb.append(this.presetLessonCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getLiveEndTime() {
        return this.liveEndTime;
    }

    public final int getLiveStartTime() {
        return this.liveStartTime;
    }

    public final int getPresetLessonCount() {
        return this.presetLessonCount;
    }

    public final long getSkuId() {
        return this.skuId;
    }

    public final long getSkuIdStr() {
        return this.skuIdStr;
    }

    public final int getSkuVersion() {
        return this.skuVersion;
    }

    public final List<UserInfo> getTeacherList() {
        return this.teacherList;
    }

    public final int getTotalLessonNumber() {
        return this.totalLessonNumber;
    }

    public SkuInfo() {
        this(0L, 0L, 0, null, 0, 0, 0, 0);
    }

    public SkuInfo(long j, long j2, int i, List<UserInfo> list, int i2, int i3, int i4, int i5) {
        this.skuId = j;
        this.skuIdStr = j2;
        this.skuVersion = i;
        this.teacherList = list;
        this.totalLessonNumber = i2;
        this.liveStartTime = i3;
        this.liveEndTime = i4;
        this.presetLessonCount = i5;
    }
}

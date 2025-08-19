package com.ss.android.ugc.aweme.lvideo.videotask.flower;

import X.C1104030ej8;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IFlowerCountDownManager$TaskParams {

    @SerializedName("duration_s")
    public final long durationS;

    @SerializedName("expire_time")
    public final long expireTime;

    @SerializedName("float_view_info")
    public final C1104030ej8 floatViewInfo;

    @SerializedName("origin_schema")
    public final String originSchema;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_name")
    public final String taskName;

    public final IFlowerCountDownManager$TaskParams copy(String str, String str2, long j, long j2, C1104030ej8 c1104030ej8, String str3) {
        return new IFlowerCountDownManager$TaskParams(str, str2, j, j2, c1104030ej8, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IFlowerCountDownManager$TaskParams)) {
            return false;
        }
        IFlowerCountDownManager$TaskParams iFlowerCountDownManager$TaskParams = (IFlowerCountDownManager$TaskParams) obj;
        return Intrinsics.areEqual(this.taskId, iFlowerCountDownManager$TaskParams.taskId) && Intrinsics.areEqual(this.taskName, iFlowerCountDownManager$TaskParams.taskName) && this.durationS == iFlowerCountDownManager$TaskParams.durationS && this.expireTime == iFlowerCountDownManager$TaskParams.expireTime && Intrinsics.areEqual(this.floatViewInfo, iFlowerCountDownManager$TaskParams.floatViewInfo) && Intrinsics.areEqual(this.originSchema, iFlowerCountDownManager$TaskParams.originSchema);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskName;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.durationS;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.expireTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C1104030ej8 c1104030ej8 = this.floatViewInfo;
        int iHashCode3 = (i2 + (c1104030ej8 == null ? 0 : c1104030ej8.hashCode())) * 31;
        String str3 = this.originSchema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskParams(taskId=");
        sb.append(this.taskId);
        sb.append(", taskName=");
        sb.append(this.taskName);
        sb.append(", durationS=");
        sb.append(this.durationS);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append(", floatViewInfo=");
        sb.append(this.floatViewInfo);
        sb.append(", originSchema=");
        sb.append(this.originSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDurationS() {
        return this.durationS;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final C1104030ej8 getFloatViewInfo() {
        return this.floatViewInfo;
    }

    public final String getOriginSchema() {
        return this.originSchema;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public IFlowerCountDownManager$TaskParams() {
        this("", "", 60L, 0L, null, "");
    }

    public IFlowerCountDownManager$TaskParams(String str, String str2, long j, long j2, C1104030ej8 c1104030ej8, String str3) {
        this.taskId = str;
        this.taskName = str2;
        this.durationS = j;
        this.expireTime = j2;
        this.floatViewInfo = c1104030ej8;
        this.originSchema = str3;
    }
}

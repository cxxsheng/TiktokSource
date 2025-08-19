package com.ss.android.ugc.aweme.shortvideo.dylite.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LvLiteRedpackExtraData {

    @SerializedName("activity_extra_json")
    public final String activityExtraJson;

    @SerializedName("activity_mob_json")
    public final String activityMobJson;

    @SerializedName("is_show_red_pack_sticker")
    public final String isShowRedPackSticker;

    @SerializedName("shoot_way")
    public final String shootWay;

    @SerializedName("task_id")
    public final String taskId;

    @SerializedName("task_key")
    public final String taskKey;

    @SerializedName("task_name")
    public final String taskName;

    public final LvLiteRedpackExtraData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new LvLiteRedpackExtraData(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LvLiteRedpackExtraData)) {
            return false;
        }
        LvLiteRedpackExtraData lvLiteRedpackExtraData = (LvLiteRedpackExtraData) obj;
        return Intrinsics.areEqual(this.shootWay, lvLiteRedpackExtraData.shootWay) && Intrinsics.areEqual(this.taskId, lvLiteRedpackExtraData.taskId) && Intrinsics.areEqual(this.taskName, lvLiteRedpackExtraData.taskName) && Intrinsics.areEqual(this.taskKey, lvLiteRedpackExtraData.taskKey) && Intrinsics.areEqual(this.activityMobJson, lvLiteRedpackExtraData.activityMobJson) && Intrinsics.areEqual(this.activityExtraJson, lvLiteRedpackExtraData.activityExtraJson) && Intrinsics.areEqual(this.isShowRedPackSticker, lvLiteRedpackExtraData.isShowRedPackSticker);
    }

    public int hashCode() {
        String str = this.shootWay;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.taskKey;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.activityMobJson;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.activityExtraJson;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.isShowRedPackSticker;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvLiteRedpackExtraData(shootWay=");
        sb.append(this.shootWay);
        sb.append(", taskId=");
        sb.append(this.taskId);
        sb.append(", taskName=");
        sb.append(this.taskName);
        sb.append(", taskKey=");
        sb.append(this.taskKey);
        sb.append(", activityMobJson=");
        sb.append(this.activityMobJson);
        sb.append(", activityExtraJson=");
        sb.append(this.activityExtraJson);
        sb.append(", isShowRedPackSticker=");
        sb.append(this.isShowRedPackSticker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public final String isShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    public LvLiteRedpackExtraData() {
        this(null, null, null, null, null, null, "0");
    }

    public LvLiteRedpackExtraData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.shootWay = str;
        this.taskId = str2;
        this.taskName = str3;
        this.taskKey = str4;
        this.activityMobJson = str5;
        this.activityExtraJson = str6;
        this.isShowRedPackSticker = str7;
    }
}

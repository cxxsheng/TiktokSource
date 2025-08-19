package com.ss.android.ugc.aweme.interaction.api.clonex;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CloneXVirtualAvatarSettingsModel {

    @SerializedName("clonex_summer_activity_page_schema")
    public String cloneXSummerActivityPageSchema;

    @SerializedName("clonex_unabled_toast")
    public String cloneXUnableToast;

    @SerializedName("feed_video_player_use_dynamic_avatar")
    public boolean feedUseDynamicAvatar;

    @SerializedName("light_interact_period")
    public int lightInteractPeriod;

    @SerializedName("local_avatar_expiration_time")
    public int localCloneXModelDeadTime;

    @SerializedName("request_avatar_state_loop_time_interval")
    public int searchStateLoopPeriod;

    @SerializedName("request_avatar_state_loop_max_time")
    public int searchStateLoopTimes;

    public final CloneXVirtualAvatarSettingsModel copy(boolean z, int i, int i2, int i3, int i4, String str, String cloneXUnableToast) {
        Intrinsics.checkNotNullParameter(cloneXUnableToast, "cloneXUnableToast");
        return new CloneXVirtualAvatarSettingsModel(z, i, i2, i3, i4, str, cloneXUnableToast);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloneXVirtualAvatarSettingsModel)) {
            return false;
        }
        CloneXVirtualAvatarSettingsModel cloneXVirtualAvatarSettingsModel = (CloneXVirtualAvatarSettingsModel) obj;
        return this.feedUseDynamicAvatar == cloneXVirtualAvatarSettingsModel.feedUseDynamicAvatar && this.searchStateLoopPeriod == cloneXVirtualAvatarSettingsModel.searchStateLoopPeriod && this.searchStateLoopTimes == cloneXVirtualAvatarSettingsModel.searchStateLoopTimes && this.localCloneXModelDeadTime == cloneXVirtualAvatarSettingsModel.localCloneXModelDeadTime && this.lightInteractPeriod == cloneXVirtualAvatarSettingsModel.lightInteractPeriod && Intrinsics.areEqual(this.cloneXSummerActivityPageSchema, cloneXVirtualAvatarSettingsModel.cloneXSummerActivityPageSchema) && Intrinsics.areEqual(this.cloneXUnableToast, cloneXVirtualAvatarSettingsModel.cloneXUnableToast);
    }

    public int hashCode() {
        int i = (((((((((this.feedUseDynamicAvatar ? 1231 : 1237) * 31) + this.searchStateLoopPeriod) * 31) + this.searchStateLoopTimes) * 31) + this.localCloneXModelDeadTime) * 31) + this.lightInteractPeriod) * 31;
        String str = this.cloneXSummerActivityPageSchema;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.cloneXUnableToast.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXVirtualAvatarSettingsModel(feedUseDynamicAvatar=");
        sb.append(this.feedUseDynamicAvatar);
        sb.append(", searchStateLoopPeriod=");
        sb.append(this.searchStateLoopPeriod);
        sb.append(", searchStateLoopTimes=");
        sb.append(this.searchStateLoopTimes);
        sb.append(", localCloneXModelDeadTime=");
        sb.append(this.localCloneXModelDeadTime);
        sb.append(", lightInteractPeriod=");
        sb.append(this.lightInteractPeriod);
        sb.append(", cloneXSummerActivityPageSchema=");
        sb.append(this.cloneXSummerActivityPageSchema);
        sb.append(", cloneXUnableToast=");
        sb.append(this.cloneXUnableToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCloneXSummerActivityPageSchema() {
        return this.cloneXSummerActivityPageSchema;
    }

    public final String getCloneXUnableToast() {
        return this.cloneXUnableToast;
    }

    public final boolean getFeedUseDynamicAvatar() {
        return this.feedUseDynamicAvatar;
    }

    public final int getLightInteractPeriod() {
        return this.lightInteractPeriod;
    }

    public final int getLocalCloneXModelDeadTime() {
        return this.localCloneXModelDeadTime;
    }

    public final int getSearchStateLoopPeriod() {
        return this.searchStateLoopPeriod;
    }

    public final int getSearchStateLoopTimes() {
        return this.searchStateLoopTimes;
    }

    public CloneXVirtualAvatarSettingsModel() {
        this(true, 1, 20, 6, 10, null, "功能内测中，正在逐步开放");
    }

    public final void setCloneXSummerActivityPageSchema(String str) {
        this.cloneXSummerActivityPageSchema = str;
    }

    public final void setFeedUseDynamicAvatar(boolean z) {
        this.feedUseDynamicAvatar = z;
    }

    public final void setLightInteractPeriod(int i) {
        this.lightInteractPeriod = i;
    }

    public final void setLocalCloneXModelDeadTime(int i) {
        this.localCloneXModelDeadTime = i;
    }

    public final void setSearchStateLoopPeriod(int i) {
        this.searchStateLoopPeriod = i;
    }

    public final void setSearchStateLoopTimes(int i) {
        this.searchStateLoopTimes = i;
    }

    public final void setCloneXUnableToast(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cloneXUnableToast = str;
    }

    public CloneXVirtualAvatarSettingsModel(boolean z, int i, int i2, int i3, int i4, String str, String cloneXUnableToast) {
        Intrinsics.checkNotNullParameter(cloneXUnableToast, "cloneXUnableToast");
        this.feedUseDynamicAvatar = z;
        this.searchStateLoopPeriod = i;
        this.searchStateLoopTimes = i2;
        this.localCloneXModelDeadTime = i3;
        this.lightInteractPeriod = i4;
        this.cloneXSummerActivityPageSchema = str;
        this.cloneXUnableToast = cloneXUnableToast;
    }
}

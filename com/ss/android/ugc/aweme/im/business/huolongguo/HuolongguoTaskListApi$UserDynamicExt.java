package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$UserDynamicExt {

    @SerializedName("reward_scheme")
    public String rewardSchema;

    @SerializedName("task_user_status")
    public Integer taskUserStatus = 0;

    @SerializedName("status_version")
    public Long taskUserStatusVersion = 0L;

    @SerializedName("reward_scheme_time")
    public Long rewardSchemaTime = 0L;

    public final String getRewardSchema() {
        return this.rewardSchema;
    }

    public final Long getRewardSchemaTime() {
        return this.rewardSchemaTime;
    }

    public final Integer getTaskUserStatus() {
        return this.taskUserStatus;
    }

    public final Long getTaskUserStatusVersion() {
        return this.taskUserStatusVersion;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public final void setRewardSchema(String str) {
        this.rewardSchema = str;
    }

    public final void setRewardSchemaTime(Long l) {
        this.rewardSchemaTime = l;
    }

    public final void setTaskUserStatus(Integer num) {
        this.taskUserStatus = num;
    }

    public final void setTaskUserStatusVersion(Long l) {
        this.taskUserStatusVersion = l;
    }
}

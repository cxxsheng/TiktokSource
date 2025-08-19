package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketExchangeContent extends BaseRedPacketContent {

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("task_id")
    public final String taskId;

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1147e1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }
}

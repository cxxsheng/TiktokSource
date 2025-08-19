package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class NoticeRequest implements Serializable {

    @SerializedName("notice_update_time")
    public long noticeUpdateTime;

    public final long getNoticeUpdateTime() {
        return this.noticeUpdateTime;
    }

    public final void setNoticeUpdateTime(long j) {
        this.noticeUpdateTime = j;
    }
}

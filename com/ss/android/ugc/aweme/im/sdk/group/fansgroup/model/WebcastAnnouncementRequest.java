package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class WebcastAnnouncementRequest implements Serializable {

    @SerializedName("announcement_id")
    public long announcementId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    public final long getAnnouncementId() {
        return this.announcementId;
    }

    public final String getContent() {
        return this.content;
    }

    public final void setAnnouncementId(long j) {
        this.announcementId = j;
    }

    public final void setContent(String str) {
        this.content = str;
    }
}

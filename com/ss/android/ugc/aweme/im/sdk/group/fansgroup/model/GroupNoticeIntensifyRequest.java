package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GroupNoticeIntensifyRequest implements Serializable {

    @SerializedName("webcast_announcement_req")
    public WebcastAnnouncementRequest webcastAnnouncementReq;

    public final WebcastAnnouncementRequest getWebcastAnnouncementReq() {
        return this.webcastAnnouncementReq;
    }

    public String toString() {
        return GsonUtil.LJIIJJI(this);
    }

    public final void setWebcastAnnouncementReq(WebcastAnnouncementRequest webcastAnnouncementRequest) {
        this.webcastAnnouncementReq = webcastAnnouncementRequest;
    }
}

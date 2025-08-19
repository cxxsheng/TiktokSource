package com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class AnnouncementInfo implements Serializable {

    @SerializedName("announcementId")
    public long announcementId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("link_content")
    public CommonLinkCardContent linkContent;

    @SerializedName("live_time")
    public long liveTime;

    @SerializedName("type")
    public int type;

    @SerializedName("update_time")
    public long updateTime;

    @SerializedName("update_user_id")
    public String updateUserId;

    public final long getAnnouncementId() {
        return this.announcementId;
    }

    public final String getContent() {
        return this.content;
    }

    public final CommonLinkCardContent getLinkContent() {
        return this.linkContent;
    }

    public final long getLiveTime() {
        return this.liveTime;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final String getUpdateUserId() {
        return this.updateUserId;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.content;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        long j = this.liveTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.updateTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.announcementId;
        return ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.type;
    }

    public final void setAnnouncementId(long j) {
        this.announcementId = j;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setLinkContent(CommonLinkCardContent commonLinkCardContent) {
        this.linkContent = commonLinkCardContent;
    }

    public final void setLiveTime(long j) {
        this.liveTime = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setUpdateUserId(String str) {
        this.updateUserId = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnouncementInfo) {
            AnnouncementInfo announcementInfo = (AnnouncementInfo) obj;
            if (TextUtils.equals(announcementInfo.content, this.content) && announcementInfo.updateTime == this.updateTime && announcementInfo.announcementId == this.announcementId && announcementInfo.type == this.type && announcementInfo.liveTime == this.liveTime) {
                return true;
            }
            return false;
        }
        return false;
    }
}

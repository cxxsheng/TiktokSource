package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes42.dex */
public final class GuideUseLunaDialogComment extends BaseGuideUseLunaDialogComment {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("created_time")
    public Long createdTime;

    @SerializedName("count_digged")
    public Integer diggNum;

    @SerializedName("user")
    public GuideUseLunaDialogUser userInfo;

    public final String getContent() {
        return this.content;
    }

    public final Long getCreatedTime() {
        return this.createdTime;
    }

    public final Integer getDiggNum() {
        return this.diggNum;
    }

    public final GuideUseLunaDialogUser getUserInfo() {
        return this.userInfo;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setCreatedTime(Long l) {
        this.createdTime = l;
    }

    public final void setDiggNum(Integer num) {
        this.diggNum = num;
    }

    public final void setUserInfo(GuideUseLunaDialogUser guideUseLunaDialogUser) {
        this.userInfo = guideUseLunaDialogUser;
    }
}

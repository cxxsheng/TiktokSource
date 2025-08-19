package com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes54.dex */
public final class FormatVoiceChatContent extends BaseContent {

    @SerializedName("icon")
    public String icon;

    @SerializedName("scheme")
    public String scheme;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getIcon() {
        return this.icon;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}

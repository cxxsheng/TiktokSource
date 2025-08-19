package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes36.dex */
public final class MiniAppDiamondInfo {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("link_url")
    public String linkUrl;

    @SerializedName("show_text")
    public String showText;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("unread_count")
    public int unreadCount;

    public final String getExtra() {
        return this.extra;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getShowText() {
        return this.showText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public final void setShowText(String str) {
        this.showText = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUnreadCount(int i) {
        this.unreadCount = i;
    }
}

package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public final class CollectCardContent extends BaseContent {

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("schema")
    public String schema;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("track_info")
    public final String trackInfo;

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackInfo() {
        return this.trackInfo;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2 = this.pushDetail;
        if (str2 == null) {
            str2 = "";
        }
        this.msgHint = str2;
        return str2;
    }
}

package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public abstract class AbsShareWebContent extends BaseContent {

    @SerializedName("desc")
    public String desc;

    @SerializedName("cover_url")
    public String image;

    @SerializedName("micro_app_info")
    public MicroAppInfo microAppInfo;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("link_url")
    public String url;

    @SerializedName("link_url_v2")
    public String urlV2;

    @SerializedName("link_url_v2_version")
    public String urlV2Version;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public abstract String getMsgHint();

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public abstract String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message);

    public String getDesc() {
        return this.desc;
    }

    public String getImage() {
        return this.image;
    }

    public MicroAppInfo getMicroAppInfo() {
        return this.microAppInfo;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlV2() {
        return this.urlV2;
    }

    public String getUrlV2Version() {
        return this.urlV2Version;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setMicroAppInfo(MicroAppInfo microAppInfo) {
        this.microAppInfo = microAppInfo;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUrlV2(String str) {
        this.urlV2 = str;
    }

    public void setUrlV2Version(String str) {
        this.urlV2Version = str;
    }
}

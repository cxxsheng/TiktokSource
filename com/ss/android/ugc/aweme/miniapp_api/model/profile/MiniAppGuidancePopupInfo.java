package com.ss.android.ugc.aweme.miniapp_api.model.profile;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes36.dex */
public final class MiniAppGuidancePopupInfo {

    @SerializedName("button_msg")
    public String buttonMsg;

    @SerializedName("button_schema")
    public String buttonSchema;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("subtitle")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getButtonMsg() {
        return this.buttonMsg;
    }

    public final String getButtonSchema() {
        return this.buttonSchema;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setButtonMsg(String str) {
        this.buttonMsg = str;
    }

    public final void setButtonSchema(String str) {
        this.buttonSchema = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}

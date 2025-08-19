package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class CjH5ModalSchemaModel extends BaseSchemaModel {

    @SerializedName("tag")
    public final String tag;

    @SerializedName("url")
    public final String url;

    @SerializedName("web_bg_color")
    public final String webBgColor;

    @SerializedName("web_enable_animation")
    public final Boolean webEnableAnimation;

    @SerializedName("web_screen_type")
    public final String webScreenType;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_cj_modal_webview";
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWebBgColor() {
        return this.webBgColor;
    }

    public final Boolean getWebEnableAnimation() {
        return this.webEnableAnimation;
    }

    public final String getWebScreenType() {
        return this.webScreenType;
    }

    public CjH5ModalSchemaModel(String str, String str2, String str3, String str4, Boolean bool) {
        this.url = str;
        this.tag = str2;
        this.webBgColor = str3;
        this.webScreenType = str4;
        this.webEnableAnimation = bool;
    }
}

package com.ss.android.ugc.aweme.lvideo.theater.newui.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes13.dex */
public final class TheaterGuidBarConfig {

    @SerializedName("background")
    public final UrlModel background;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("name")
    public final String dialogName;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final UrlModel getBackground() {
        return this.background;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDialogName() {
        return this.dialogName;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}

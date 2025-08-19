package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class TextTag implements Serializable {

    @SerializedName("text_color")
    public final String textColor;

    @SerializedName("text_content")
    public final String textContent;

    @SerializedName("text_left_icon")
    public UrlStruct textLeftIcon;

    @SerializedName("text_style")
    public final Integer textStyle;

    @SerializedName("text_tag_type")
    public final String textTagType;

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final UrlStruct getTextLeftIcon() {
        return this.textLeftIcon;
    }

    public final Integer getTextStyle() {
        return this.textStyle;
    }

    public final String getTextTagType() {
        return this.textTagType;
    }

    public final void setTextLeftIcon(UrlStruct urlStruct) {
        this.textLeftIcon = urlStruct;
    }
}

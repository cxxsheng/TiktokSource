package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CommodityAdLabel implements Serializable {

    @SerializedName("border_color")
    public LabelColor borderColor;

    @SerializedName("text")
    public String text = "";

    @SerializedName("text_color")
    public LabelColor textColor;

    @SerializedName("text_size")
    public Integer textSize;

    public final LabelColor getBorderColor() {
        return this.borderColor;
    }

    public final String getText() {
        return this.text;
    }

    public final LabelColor getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final void setBorderColor(LabelColor labelColor) {
        this.borderColor = labelColor;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(LabelColor labelColor) {
        this.textColor = labelColor;
    }

    public final void setTextSize(Integer num) {
        this.textSize = num;
    }
}

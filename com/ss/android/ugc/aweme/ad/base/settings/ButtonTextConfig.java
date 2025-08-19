package com.ss.android.ugc.aweme.ad.base.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ButtonTextConfig implements Serializable {

    @SerializedName("button_type")
    public Integer type = 0;

    @SerializedName("is_bold")
    public Boolean isBold = Boolean.FALSE;

    @SerializedName("text_size")
    public int textSize = 13;

    @SerializedName("button_parent_height")
    public int height = 28;

    @SerializedName("image_size")
    public int imageSize = 32;

    @SerializedName("corner_radius")
    public int cornerRadius = 2;

    public final int getCornerRadius() {
        return this.cornerRadius;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getImageSize() {
        return this.imageSize;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Boolean isBold() {
        return this.isBold;
    }

    public final void setBold(Boolean bool) {
        this.isBold = bool;
    }

    public final void setCornerRadius(int i) {
        this.cornerRadius = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setImageSize(int i) {
        this.imageSize = i;
    }

    public final void setTextSize(int i) {
        this.textSize = i;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}

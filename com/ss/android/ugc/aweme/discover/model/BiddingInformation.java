package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BiddingInformation implements Serializable {

    @SerializedName("bg_color")
    public ColorConfig backgroundColor;

    @SerializedName("bg_image")
    public PicConfig backgroundImage;

    @SerializedName("icon_url")
    public PicConfig icon;

    @SerializedName("radius")
    public Integer radius = 10;

    @SerializedName("text")
    public TextConfig text;

    public final ColorConfig getBackgroundColor() {
        return this.backgroundColor;
    }

    public final PicConfig getBackgroundImage() {
        return this.backgroundImage;
    }

    public final PicConfig getIcon() {
        return this.icon;
    }

    public final Integer getRadius() {
        return this.radius;
    }

    public final TextConfig getText() {
        return this.text;
    }

    public final void setBackgroundColor(ColorConfig colorConfig) {
        this.backgroundColor = colorConfig;
    }

    public final void setBackgroundImage(PicConfig picConfig) {
        this.backgroundImage = picConfig;
    }

    public final void setIcon(PicConfig picConfig) {
        this.icon = picConfig;
    }

    public final void setRadius(Integer num) {
        this.radius = num;
    }

    public final void setText(TextConfig textConfig) {
        this.text = textConfig;
    }
}

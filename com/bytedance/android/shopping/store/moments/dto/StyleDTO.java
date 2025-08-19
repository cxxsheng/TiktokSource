package com.bytedance.android.shopping.store.moments.dto;

import X.C589950MyE;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class StyleDTO implements Serializable {
    public static final C589950MyE Companion = new C589950MyE();

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("background_img")
    public String backgroundImg;

    @SerializedName("item_gap_h")
    public double itemGapH;

    @SerializedName("item_gap_v")
    public double itemGapV;

    @SerializedName("margin_Bottom")
    public double marginBottom;

    @SerializedName("margin_left")
    public double marginLeft;

    @SerializedName("margin_right")
    public double marginRight;

    @SerializedName("margin_top")
    public double marginTop;

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBackgroundImg() {
        return this.backgroundImg;
    }

    public final double getItemGapH() {
        return this.itemGapH;
    }

    public final double getItemGapV() {
        return this.itemGapV;
    }

    public final double getMarginBottom() {
        return this.marginBottom;
    }

    public final double getMarginLeft() {
        return this.marginLeft;
    }

    public final double getMarginRight() {
        return this.marginRight;
    }

    public final double getMarginTop() {
        return this.marginTop;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBackgroundImg(String str) {
        this.backgroundImg = str;
    }

    public final void setItemGapH(double d) {
        this.itemGapH = d;
    }

    public final void setItemGapV(double d) {
        this.itemGapV = d;
    }

    public final void setMarginBottom(double d) {
        this.marginBottom = d;
    }

    public final void setMarginLeft(double d) {
        this.marginLeft = d;
    }

    public final void setMarginRight(double d) {
        this.marginRight = d;
    }

    public final void setMarginTop(double d) {
        this.marginTop = d;
    }
}

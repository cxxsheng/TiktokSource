package com.ss.android.ugc.aweme.search;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.abtest.experiment.TopOneCardFoldOptStyle;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FoldButtonStyleInfo implements Serializable {

    @SerializedName("icon_image_url_dark")
    public String arrowRightDark;

    @SerializedName("icon_image_url_light")
    public String arrowRightLight;

    @SerializedName("btn_background_color_dark")
    public String btnBgColorDark;

    @SerializedName("btn_background_color_light")
    public String btnBgColorLight;

    @SerializedName("btn_text_color_dark")
    public String btnTxtColorDark;

    @SerializedName("btn_text_color_light")
    public String btnTxtColorLight;

    @SerializedName("bottom_padding_double")
    public int doubleBottomPadding;

    @SerializedName("fold_button_mask_height")
    public int foldButtonMaskHeight;

    @SerializedName("fold_button_horizontal_margin")
    public int foldHorizontalMargin;

    @SerializedName("mask_background_colors_dark")
    public String[] maskBgColorsDark;

    @SerializedName("mask_background_colors_light")
    public String[] maskBgColorsLight;

    @SerializedName("bottom_padding_single")
    public int singleBottomPadding;

    @SerializedName("style_id")
    public String styleId;

    public final String getArrowRightDark() {
        return this.arrowRightDark;
    }

    public final String getArrowRightLight() {
        return this.arrowRightLight;
    }

    public final String getBtnBgColorDark() {
        return this.btnBgColorDark;
    }

    public final String getBtnBgColorLight() {
        return this.btnBgColorLight;
    }

    public final String getBtnTxtColorDark() {
        return this.btnTxtColorDark;
    }

    public final String getBtnTxtColorLight() {
        return this.btnTxtColorLight;
    }

    public final int getDoubleBottomPadding() {
        return this.doubleBottomPadding;
    }

    public final int getFoldButtonMaskHeight() {
        return this.foldButtonMaskHeight;
    }

    public final int getFoldHorizontalMargin() {
        return this.foldHorizontalMargin;
    }

    public final String[] getMaskBgColorsDark() {
        return this.maskBgColorsDark;
    }

    public final String[] getMaskBgColorsLight() {
        return this.maskBgColorsLight;
    }

    public final int getSingleBottomPadding() {
        return this.singleBottomPadding;
    }

    public final String getStyleId() {
        return this.styleId;
    }

    public FoldButtonStyleInfo() {
        int i;
        if (TopOneCardFoldOptStyle.LIZ()) {
            i = 70;
        } else {
            i = 100;
        }
        this.foldButtonMaskHeight = i;
        this.singleBottomPadding = 12;
        this.doubleBottomPadding = 16;
        this.foldHorizontalMargin = -1;
        this.btnBgColorDark = "#0FFFFFFF";
        this.btnBgColorLight = "#FFFFFFFF";
        this.btnTxtColorDark = "#FFFFFF";
        this.btnTxtColorLight = "#161823";
        this.arrowRightDark = "";
        this.arrowRightLight = "";
    }

    public final void setArrowRightDark(String str) {
        this.arrowRightDark = str;
    }

    public final void setArrowRightLight(String str) {
        this.arrowRightLight = str;
    }

    public final void setBtnBgColorDark(String str) {
        this.btnBgColorDark = str;
    }

    public final void setBtnBgColorLight(String str) {
        this.btnBgColorLight = str;
    }

    public final void setBtnTxtColorDark(String str) {
        this.btnTxtColorDark = str;
    }

    public final void setBtnTxtColorLight(String str) {
        this.btnTxtColorLight = str;
    }

    public final void setDoubleBottomPadding(int i) {
        this.doubleBottomPadding = i;
    }

    public final void setFoldButtonMaskHeight(int i) {
        this.foldButtonMaskHeight = i;
    }

    public final void setFoldHorizontalMargin(int i) {
        this.foldHorizontalMargin = i;
    }

    public final void setMaskBgColorsDark(String[] strArr) {
        this.maskBgColorsDark = strArr;
    }

    public final void setMaskBgColorsLight(String[] strArr) {
        this.maskBgColorsLight = strArr;
    }

    public final void setSingleBottomPadding(int i) {
        this.singleBottomPadding = i;
    }

    public final void setStyleId(String str) {
        this.styleId = str;
    }
}

package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CommodityUIInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("activity_card_bottom")
    public int activityCardBottom;

    @SerializedName("background_img_url")
    public String backgroundImgUrl;

    @SerializedName("card_corner_type")
    public int cardCornerType;

    @SerializedName("dark_theme_style")
    public int darkThemeStyle;

    @SerializedName("is_in_background")
    public int isInBackground;

    @SerializedName("is_in_rectangle_background")
    public int isInRectangleBackground;

    @SerializedName("light_theme_style")
    public int lightThemeStyle;

    @SerializedName("magnifier_img_url")
    public String magnifierImgUrl;

    @SerializedName("pre_title")
    public String preTitle;

    @SerializedName("replace_query_after_click")
    public boolean replaceQueryAfterClick;

    @SerializedName("show_background_image")
    public Boolean showBackgroundImage;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("ui_style")
    public Integer uiStyle;

    public static final class Companion {
    }

    public final int getActivityCardBottom() {
        return this.activityCardBottom;
    }

    public final String getBackgroundImgUrl() {
        return this.backgroundImgUrl;
    }

    public final int getCardCornerType() {
        return this.cardCornerType;
    }

    public final int getDarkThemeStyle() {
        return this.darkThemeStyle;
    }

    public final int getLightThemeStyle() {
        return this.lightThemeStyle;
    }

    public final String getMagnifierImgUrl() {
        return this.magnifierImgUrl;
    }

    public final String getPreTitle() {
        return this.preTitle;
    }

    public final boolean getReplaceQueryAfterClick() {
        return this.replaceQueryAfterClick;
    }

    public final Boolean getShowBackgroundImage() {
        return this.showBackgroundImage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getUiStyle() {
        return this.uiStyle;
    }

    public final int isInBackground() {
        return this.isInBackground;
    }

    public final int isInRectangleBackground() {
        return this.isInRectangleBackground;
    }

    public final void setActivityCardBottom(int i) {
        this.activityCardBottom = i;
    }

    public final void setBackgroundImgUrl(String str) {
        this.backgroundImgUrl = str;
    }

    public final void setCardCornerType(int i) {
        this.cardCornerType = i;
    }

    public final void setDarkThemeStyle(int i) {
        this.darkThemeStyle = i;
    }

    public final void setInBackground(int i) {
        this.isInBackground = i;
    }

    public final void setInRectangleBackground(int i) {
        this.isInRectangleBackground = i;
    }

    public final void setLightThemeStyle(int i) {
        this.lightThemeStyle = i;
    }

    public final void setMagnifierImgUrl(String str) {
        this.magnifierImgUrl = str;
    }

    public final void setPreTitle(String str) {
        this.preTitle = str;
    }

    public final void setReplaceQueryAfterClick(boolean z) {
        this.replaceQueryAfterClick = z;
    }

    public final void setShowBackgroundImage(Boolean bool) {
        this.showBackgroundImage = bool;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUiStyle(Integer num) {
        this.uiStyle = num;
    }
}

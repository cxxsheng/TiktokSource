package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchResultAnimationBackgroundConfig implements Serializable {

    @SerializedName("background_dynamic_background_config_dark")
    public BackgroundAnimImageConfig backgroundAnimImageConfigDark;

    @SerializedName("background_dynamic_background_config_light")
    public BackgroundAnimImageConfig backgroundAnimImageConfigLight;

    @SerializedName("background_color_config_dark")
    public BackgroundColorConfig backgroundColorConfigDark;

    @SerializedName("background_color_config_light")
    public BackgroundColorConfig backgroundColorConfigLight;

    @SerializedName("background_gradient_config_dark")
    public BackgroundGradientConfig backgroundGradientConfigDark;

    @SerializedName("background_gradient_config_light")
    public BackgroundGradientConfig backgroundGradientConfigLight;

    @SerializedName("background_image_config_dark")
    public BackgroundImageConfig backgroundImageConfigDark;

    @SerializedName("background_image_config_light")
    public BackgroundImageConfig backgroundImageConfigLight;

    @SerializedName("background_mask_gradient_config_dark")
    public BackgroundGradientConfig darkMaskConfig;

    @SerializedName("header_content_type")
    public int headerContentType;

    @SerializedName("image_height")
    public Integer imageHeight;

    @SerializedName("background_mask_gradient_config_light")
    public BackgroundGradientConfig lightMaskConfig;

    public final BackgroundAnimImageConfig getBackgroundAnimImageConfigDark() {
        return this.backgroundAnimImageConfigDark;
    }

    public final BackgroundAnimImageConfig getBackgroundAnimImageConfigLight() {
        return this.backgroundAnimImageConfigLight;
    }

    public final BackgroundColorConfig getBackgroundColorConfigDark() {
        return this.backgroundColorConfigDark;
    }

    public final BackgroundColorConfig getBackgroundColorConfigLight() {
        return this.backgroundColorConfigLight;
    }

    public final BackgroundGradientConfig getBackgroundGradientConfigDark() {
        return this.backgroundGradientConfigDark;
    }

    public final BackgroundGradientConfig getBackgroundGradientConfigLight() {
        return this.backgroundGradientConfigLight;
    }

    public final BackgroundImageConfig getBackgroundImageConfigDark() {
        return this.backgroundImageConfigDark;
    }

    public final BackgroundImageConfig getBackgroundImageConfigLight() {
        return this.backgroundImageConfigLight;
    }

    public final BackgroundGradientConfig getDarkMaskConfig() {
        return this.darkMaskConfig;
    }

    public final int getHeaderContentType() {
        return this.headerContentType;
    }

    public final Integer getImageHeight() {
        return this.imageHeight;
    }

    public final BackgroundGradientConfig getLightMaskConfig() {
        return this.lightMaskConfig;
    }

    public final void setBackgroundAnimImageConfigDark(BackgroundAnimImageConfig backgroundAnimImageConfig) {
        this.backgroundAnimImageConfigDark = backgroundAnimImageConfig;
    }

    public final void setBackgroundAnimImageConfigLight(BackgroundAnimImageConfig backgroundAnimImageConfig) {
        this.backgroundAnimImageConfigLight = backgroundAnimImageConfig;
    }

    public final void setBackgroundColorConfigDark(BackgroundColorConfig backgroundColorConfig) {
        this.backgroundColorConfigDark = backgroundColorConfig;
    }

    public final void setBackgroundColorConfigLight(BackgroundColorConfig backgroundColorConfig) {
        this.backgroundColorConfigLight = backgroundColorConfig;
    }

    public final void setBackgroundGradientConfigDark(BackgroundGradientConfig backgroundGradientConfig) {
        this.backgroundGradientConfigDark = backgroundGradientConfig;
    }

    public final void setBackgroundGradientConfigLight(BackgroundGradientConfig backgroundGradientConfig) {
        this.backgroundGradientConfigLight = backgroundGradientConfig;
    }

    public final void setBackgroundImageConfigDark(BackgroundImageConfig backgroundImageConfig) {
        this.backgroundImageConfigDark = backgroundImageConfig;
    }

    public final void setBackgroundImageConfigLight(BackgroundImageConfig backgroundImageConfig) {
        this.backgroundImageConfigLight = backgroundImageConfig;
    }

    public final void setDarkMaskConfig(BackgroundGradientConfig backgroundGradientConfig) {
        this.darkMaskConfig = backgroundGradientConfig;
    }

    public final void setHeaderContentType(int i) {
        this.headerContentType = i;
    }

    public final void setImageHeight(Integer num) {
        this.imageHeight = num;
    }

    public final void setLightMaskConfig(BackgroundGradientConfig backgroundGradientConfig) {
        this.lightMaskConfig = backgroundGradientConfig;
    }
}

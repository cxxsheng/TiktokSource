package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchResultBackgroundConfig implements Serializable {

    @SerializedName("ambient_color_switch_distance")
    public Integer ambientColorSwitchDistance;

    @SerializedName("background_animation_config_dark")
    public BackgroundAnimationConfig backgroundAnimationConfigDark;

    @SerializedName("background_animation_config_light")
    public BackgroundAnimationConfig backgroundAnimationConfigLight;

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

    @SerializedName("corner_type")
    public int cornerType;

    @SerializedName("background_mask_gradient_config_dark")
    public BackgroundGradientConfig darkMaskConfig;

    @SerializedName("disable_mask_gradient")
    public boolean disableMaskGradient;

    @SerializedName("display_height")
    public Integer displayHeight;

    @SerializedName("extra_height")
    public int extraHeight;

    @SerializedName("feed_margin_top")
    public Integer feedMarginTop;

    @SerializedName("hide_corner")
    public int hideCorner = !SearchIterationCodeSettings.LIZIZ("fix_ambient_height") ? 1 : 0;

    @SerializedName("is_add_bg_color")
    public Boolean isAddBgColor;

    @SerializedName("background_mask_gradient_config_light")
    public BackgroundGradientConfig lightMaskConfig;

    @SerializedName("result_background_blank_offset")
    public int resultBackgroundBlankOffset;

    @SerializedName("round_corner")
    public Integer roundCorner;

    public final Integer getAmbientColorSwitchDistance() {
        return this.ambientColorSwitchDistance;
    }

    public final BackgroundAnimationConfig getBackgroundAnimationConfigDark() {
        return this.backgroundAnimationConfigDark;
    }

    public final BackgroundAnimationConfig getBackgroundAnimationConfigLight() {
        return this.backgroundAnimationConfigLight;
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

    public final int getCornerType() {
        return this.cornerType;
    }

    public final BackgroundGradientConfig getDarkMaskConfig() {
        return this.darkMaskConfig;
    }

    public final boolean getDisableMaskGradient() {
        return this.disableMaskGradient;
    }

    public final Integer getDisplayHeight() {
        return this.displayHeight;
    }

    public final int getExtraHeight() {
        return this.extraHeight;
    }

    public final Integer getFeedMarginTop() {
        return this.feedMarginTop;
    }

    public final int getHideCorner() {
        return this.hideCorner;
    }

    public final BackgroundGradientConfig getLightMaskConfig() {
        return this.lightMaskConfig;
    }

    public final int getResultBackgroundBlankOffset() {
        return this.resultBackgroundBlankOffset;
    }

    public final Integer getRoundCorner() {
        return this.roundCorner;
    }

    public final Boolean isAddBgColor() {
        return this.isAddBgColor;
    }

    public final boolean enableResultMask() {
        return !this.disableMaskGradient;
    }

    public final void setAddBgColor(Boolean bool) {
        this.isAddBgColor = bool;
    }

    public final void setAmbientColorSwitchDistance(Integer num) {
        this.ambientColorSwitchDistance = num;
    }

    public final void setBackgroundAnimationConfigDark(BackgroundAnimationConfig backgroundAnimationConfig) {
        this.backgroundAnimationConfigDark = backgroundAnimationConfig;
    }

    public final void setBackgroundAnimationConfigLight(BackgroundAnimationConfig backgroundAnimationConfig) {
        this.backgroundAnimationConfigLight = backgroundAnimationConfig;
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

    public final void setCornerType(int i) {
        this.cornerType = i;
    }

    public final void setDarkMaskConfig(BackgroundGradientConfig backgroundGradientConfig) {
        this.darkMaskConfig = backgroundGradientConfig;
    }

    public final void setDisableMaskGradient(boolean z) {
        this.disableMaskGradient = z;
    }

    public final void setDisplayHeight(Integer num) {
        this.displayHeight = num;
    }

    public final void setExtraHeight(int i) {
        this.extraHeight = i;
    }

    public final void setFeedMarginTop(Integer num) {
        this.feedMarginTop = num;
    }

    public final void setHideCorner(int i) {
        this.hideCorner = i;
    }

    public final void setLightMaskConfig(BackgroundGradientConfig backgroundGradientConfig) {
        this.lightMaskConfig = backgroundGradientConfig;
    }

    public final void setResultBackgroundBlankOffset(int i) {
        this.resultBackgroundBlankOffset = i;
    }

    public final void setRoundCorner(Integer num) {
        this.roundCorner = num;
    }
}

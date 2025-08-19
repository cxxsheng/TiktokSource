package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C869840Xxb;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.abtest.settings.RelatedSearchEnableStyleOptSettings;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes15.dex */
public final class SearchCardUiInfo implements Serializable {
    public static final C869840Xxb Companion = new C869840Xxb();

    @SerializedName("activity_card_bottom")
    public int activityCardBottom;
    public int alignStyleLayout;

    @SerializedName("card_background_dark")
    public String cardBackgroundDark;

    @SerializedName("card_background_light")
    public String cardBackgroundLight;

    @SerializedName("card_corner_type")
    public Integer cardCornerType;

    @SerializedName("contain_gs")
    public Integer containGS;

    @SerializedName("corner_force_by_clip")
    public boolean cornerForceByClip;

    @SerializedName("dark_theme_style")
    public int darkThemeStyle;

    @SerializedName("divider_transparent_need_clear")
    public int dividerTransparentNeedClear;

    @SerializedName("enable_card_strong_style")
    public int enableCardStrongStyle;

    @SerializedName("enable_quality_style")
    public Integer enableQualityStyle;

    @SerializedName("full_screen_width")
    public int fullScreenWidth;

    @SerializedName("hide_divider")
    public Integer hideDivider = 0;

    @SerializedName("hide_title")
    public Integer hideTitle = 0;

    @SerializedName("in_floating_bg_color")
    public int inFloatingBgColor;

    @SerializedName("is_in_background")
    public int isInBackGround;

    @SerializedName("is_in_rectangle_background")
    public int isInRectangleBackground;

    @SerializedName("is_single_range")
    public boolean isSingleRange;

    @SerializedName("is_stream_card")
    public boolean isStreamCard;

    @SerializedName("is_waterfall_layout")
    public int isWaterfallLayout;

    @SerializedName("light_theme_style")
    public int lightThemeStyle;

    @SerializedName("margin_bottom")
    public Integer marginBottom;

    @SerializedName("margin_end")
    public Integer marginEnd;

    @SerializedName("margin_start")
    public Integer marginStart;

    @SerializedName("margin_top")
    public Integer marginTop;

    @SerializedName("quality_style_corner_type")
    public Integer qualityStyleCornerType;

    @SerializedName("suggest_words_config")
    public int suggestWordsConfig;

    @SerializedName("use_card_background")
    public boolean useCardBackground;

    @SerializedName("use_card_origin_config")
    public int useCardOriginConfig;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CornerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CornerType[] $VALUES;
        public static final CornerType BottomCorner;
        public static final CornerType NoneCorner;
        public static final CornerType TopAndBottomCorner;
        public static final CornerType TopCorner;
        public final int value;

        public static EnumEntries<CornerType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CornerType[] values() {
            return (CornerType[]) $VALUES.clone();
        }

        static {
            CornerType cornerType = new CornerType("NoneCorner", 0, 0);
            NoneCorner = cornerType;
            CornerType cornerType2 = new CornerType("TopCorner", 1, 1);
            TopCorner = cornerType2;
            CornerType cornerType3 = new CornerType("BottomCorner", 2, 2);
            BottomCorner = cornerType3;
            CornerType cornerType4 = new CornerType("TopAndBottomCorner", 3, 3);
            TopAndBottomCorner = cornerType4;
            CornerType[] cornerTypeArr = {cornerType, cornerType2, cornerType3, cornerType4};
            $VALUES = cornerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cornerTypeArr);
        }

        public static CornerType valueOf(String str) {
            return (CornerType) Enum.valueOf(CornerType.class, str);
        }

        public CornerType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final int getActivityCardBottom() {
        return this.activityCardBottom;
    }

    public final int getAlignStyleLayout() {
        return this.alignStyleLayout;
    }

    public final String getCardBackgroundDark() {
        return this.cardBackgroundDark;
    }

    public final String getCardBackgroundLight() {
        return this.cardBackgroundLight;
    }

    public final Integer getCardCornerType() {
        return this.cardCornerType;
    }

    public final Integer getContainGS() {
        return this.containGS;
    }

    public final boolean getCornerForceByClip() {
        return this.cornerForceByClip;
    }

    public final int getDarkThemeStyle() {
        return this.darkThemeStyle;
    }

    public final int getDividerTransparentNeedClear() {
        return this.dividerTransparentNeedClear;
    }

    public final int getEnableCardStrongStyle() {
        return this.enableCardStrongStyle;
    }

    public final Integer getEnableQualityStyle() {
        return this.enableQualityStyle;
    }

    public final int getFullScreenWidth() {
        return this.fullScreenWidth;
    }

    public final Integer getHideDivider() {
        return this.hideDivider;
    }

    public final Integer getHideTitle() {
        return this.hideTitle;
    }

    public final int getInFloatingBgColor() {
        return this.inFloatingBgColor;
    }

    public final int getLightThemeStyle() {
        return this.lightThemeStyle;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final Integer getMarginEnd() {
        return this.marginEnd;
    }

    public final Integer getMarginStart() {
        return this.marginStart;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getQualityStyleCornerType() {
        return this.qualityStyleCornerType;
    }

    public final int getSuggestWordsConfig() {
        return this.suggestWordsConfig;
    }

    public final boolean getUseCardBackground() {
        return this.useCardBackground;
    }

    public final int getUseCardOriginConfig() {
        return this.useCardOriginConfig;
    }

    public final int isInBackGround() {
        return this.isInBackGround;
    }

    public final int isInRectangleBackground() {
        return this.isInRectangleBackground;
    }

    public final boolean isSingleRange() {
        return this.isSingleRange;
    }

    public final boolean isStreamCard() {
        return this.isStreamCard;
    }

    public final int isWaterfallLayout() {
        return this.isWaterfallLayout;
    }

    public SearchCardUiInfo() {
        String str;
        RelatedSearchEnableStyleOptSettings relatedSearchEnableStyleOptSettings = RelatedSearchEnableStyleOptSettings.INSTANCE;
        if (!relatedSearchEnableStyleOptSettings.getEnabled()) {
            str = "0";
        } else {
            str = null;
        }
        this.cardBackgroundLight = str;
        this.cardBackgroundDark = relatedSearchEnableStyleOptSettings.getEnabled() ? null : "0";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDivider = ");
        sb.append(this.hideDivider);
        sb.append(", hideTitle = ");
        sb.append(this.hideTitle);
        sb.append(", isInBackground = ");
        sb.append(this.isInBackGround);
        sb.append(", activityCardBottom = ");
        sb.append(this.activityCardBottom);
        return StringBuilderCache.release(sb);
    }

    public final void setActivityCardBottom(int i) {
        this.activityCardBottom = i;
    }

    public final void setAlignStyleLayout(int i) {
        this.alignStyleLayout = i;
    }

    public final void setCardBackgroundDark(String str) {
        this.cardBackgroundDark = str;
    }

    public final void setCardBackgroundLight(String str) {
        this.cardBackgroundLight = str;
    }

    public final void setCardCornerType(Integer num) {
        this.cardCornerType = num;
    }

    public final void setContainGS(Integer num) {
        this.containGS = num;
    }

    public final void setCornerForceByClip(boolean z) {
        this.cornerForceByClip = z;
    }

    public final void setDarkThemeStyle(int i) {
        this.darkThemeStyle = i;
    }

    public final void setDividerTransparentNeedClear(int i) {
        this.dividerTransparentNeedClear = i;
    }

    public final void setEnableCardStrongStyle(int i) {
        this.enableCardStrongStyle = i;
    }

    public final void setEnableQualityStyle(Integer num) {
        this.enableQualityStyle = num;
    }

    public final void setFullScreenWidth(int i) {
        this.fullScreenWidth = i;
    }

    public final void setHideDivider(Integer num) {
        this.hideDivider = num;
    }

    public final void setHideTitle(Integer num) {
        this.hideTitle = num;
    }

    public final void setInBackGround(int i) {
        this.isInBackGround = i;
    }

    public final void setInFloatingBgColor(int i) {
        this.inFloatingBgColor = i;
    }

    public final void setInRectangleBackground(int i) {
        this.isInRectangleBackground = i;
    }

    public final void setLightThemeStyle(int i) {
        this.lightThemeStyle = i;
    }

    public final void setMarginBottom(Integer num) {
        this.marginBottom = num;
    }

    public final void setMarginEnd(Integer num) {
        this.marginEnd = num;
    }

    public final void setMarginStart(Integer num) {
        this.marginStart = num;
    }

    public final void setMarginTop(Integer num) {
        this.marginTop = num;
    }

    public final void setQualityStyleCornerType(Integer num) {
        this.qualityStyleCornerType = num;
    }

    public final void setSingleRange(boolean z) {
        this.isSingleRange = z;
    }

    public final void setStreamCard(boolean z) {
        this.isStreamCard = z;
    }

    public final void setSuggestWordsConfig(int i) {
        this.suggestWordsConfig = i;
    }

    public final void setUseCardBackground(boolean z) {
        this.useCardBackground = z;
    }

    public final void setUseCardOriginConfig(int i) {
        this.useCardOriginConfig = i;
    }

    public final void setWaterfallLayout(int i) {
        this.isWaterfallLayout = i;
    }
}

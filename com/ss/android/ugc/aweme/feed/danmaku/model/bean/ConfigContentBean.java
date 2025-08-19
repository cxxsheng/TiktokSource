package com.ss.android.ugc.aweme.feed.danmaku.model.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ConfigContentBean {

    @SerializedName("blocking_word_list")
    public final String blockingWords;

    @SerializedName("blocking_words_switch")
    public final boolean blockingWordsSwitch;

    @SerializedName("conf_end_type")
    public final int confEndType;

    @SerializedName("font_size")
    public final int fontSize;

    @SerializedName("font_size_from_default")
    public final boolean fontSizeFromDefault;

    @SerializedName("from_default")
    public final boolean fromDefault;

    @SerializedName("anti_blocking_switch")
    public final boolean isMaskEnabled;

    @SerializedName("landscape_region")
    public final int landScapeRegion;

    @SerializedName("opacity")
    public final int opacity;

    @SerializedName("opacity_from_default")
    public final boolean opacityFromDefault;

    @SerializedName("region")
    public final int region;

    @SerializedName("region_from_default")
    public final boolean regionFromDefault;

    @SerializedName("smart_mode_switch")
    public final boolean smartModeSwitch;

    @SerializedName("smart_mode_switch_from_default")
    public final boolean smartModeSwitchFromDefault;
    public final SourceFrom sourceFrom;

    @SerializedName("speed")
    public final int speed;

    @SerializedName("speed_from_default")
    public final boolean speedFromDefault;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public final boolean f36switch;

    @SerializedName("switch_from")
    public final String switchFrom;

    @Deprecated(message = "防遮能力现在复用智能模式开关")
    public static /* synthetic */ void isMaskEnabled$annotations() {
    }

    public final ConfigContentBean copy(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, String str, int i6, String str2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, SourceFrom sourceFrom) {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        return new ConfigContentBean(i, i2, i3, i4, i5, z, z2, z3, z4, str, i6, str2, z5, z6, z7, z8, z9, z10, sourceFrom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigContentBean)) {
            return false;
        }
        ConfigContentBean configContentBean = (ConfigContentBean) obj;
        return this.confEndType == configContentBean.confEndType && this.opacity == configContentBean.opacity && this.fontSize == configContentBean.fontSize && this.speed == configContentBean.speed && this.region == configContentBean.region && this.f36switch == configContentBean.f36switch && this.fromDefault == configContentBean.fromDefault && this.isMaskEnabled == configContentBean.isMaskEnabled && this.blockingWordsSwitch == configContentBean.blockingWordsSwitch && Intrinsics.areEqual(this.blockingWords, configContentBean.blockingWords) && this.landScapeRegion == configContentBean.landScapeRegion && Intrinsics.areEqual(this.switchFrom, configContentBean.switchFrom) && this.smartModeSwitch == configContentBean.smartModeSwitch && this.opacityFromDefault == configContentBean.opacityFromDefault && this.fontSizeFromDefault == configContentBean.fontSizeFromDefault && this.speedFromDefault == configContentBean.speedFromDefault && this.regionFromDefault == configContentBean.regionFromDefault && this.smartModeSwitchFromDefault == configContentBean.smartModeSwitchFromDefault && this.sourceFrom == configContentBean.sourceFrom;
    }

    public int hashCode() {
        int i = ((((((((((((((((this.confEndType * 31) + this.opacity) * 31) + this.fontSize) * 31) + this.speed) * 31) + this.region) * 31) + (this.f36switch ? 1231 : 1237)) * 31) + (this.fromDefault ? 1231 : 1237)) * 31) + (this.isMaskEnabled ? 1231 : 1237)) * 31) + (this.blockingWordsSwitch ? 1231 : 1237)) * 31;
        String str = this.blockingWords;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.landScapeRegion) * 31;
        String str2 = this.switchFrom;
        return ((((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.smartModeSwitch ? 1231 : 1237)) * 31) + (this.opacityFromDefault ? 1231 : 1237)) * 31) + (this.fontSizeFromDefault ? 1231 : 1237)) * 31) + (this.speedFromDefault ? 1231 : 1237)) * 31) + (this.regionFromDefault ? 1231 : 1237)) * 31) + (this.smartModeSwitchFromDefault ? 1231 : 1237)) * 31) + this.sourceFrom.hashCode();
    }

    public String toString() {
        return "ConfigContentBean(confEndType=" + this.confEndType + ", opacity=" + this.opacity + ", fontSize=" + this.fontSize + ", speed=" + this.speed + ", region=" + this.region + ", switch=" + this.f36switch + ", fromDefault=" + this.fromDefault + ", isMaskEnabled=" + this.isMaskEnabled + ", blockingWordsSwitch=" + this.blockingWordsSwitch + ", blockingWords=" + this.blockingWords + ", landScapeRegion=" + this.landScapeRegion + ", switchFrom=" + this.switchFrom + ", smartModeSwitch=" + this.smartModeSwitch + ", opacityFromDefault=" + this.opacityFromDefault + ", fontSizeFromDefault=" + this.fontSizeFromDefault + ", speedFromDefault=" + this.speedFromDefault + ", regionFromDefault=" + this.regionFromDefault + ", smartModeSwitchFromDefault=" + this.smartModeSwitchFromDefault + ", sourceFrom=" + this.sourceFrom + ')';
    }

    public final String getBlockingWords() {
        return this.blockingWords;
    }

    public final boolean getBlockingWordsSwitch() {
        return this.blockingWordsSwitch;
    }

    public final int getConfEndType() {
        return this.confEndType;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final boolean getFontSizeFromDefault() {
        return this.fontSizeFromDefault;
    }

    public final boolean getFromDefault() {
        return this.fromDefault;
    }

    public final int getLandScapeRegion() {
        return this.landScapeRegion;
    }

    public final int getOpacity() {
        return this.opacity;
    }

    public final boolean getOpacityFromDefault() {
        return this.opacityFromDefault;
    }

    public final int getRegion() {
        return this.region;
    }

    public final boolean getRegionFromDefault() {
        return this.regionFromDefault;
    }

    public final boolean getSmartModeSwitch() {
        return this.smartModeSwitch;
    }

    public final boolean getSmartModeSwitchFromDefault() {
        return this.smartModeSwitchFromDefault;
    }

    public final SourceFrom getSourceFrom() {
        return this.sourceFrom;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public final boolean getSpeedFromDefault() {
        return this.speedFromDefault;
    }

    public final boolean getSwitch() {
        return this.f36switch;
    }

    public final String getSwitchFrom() {
        return this.switchFrom;
    }

    public final boolean isMaskEnabled() {
        return this.isMaskEnabled;
    }

    public ConfigContentBean() {
        this(0, 80, 2, 3, 3, false, false, false, true, null, 2, SourceFrom.Local.getReport(), true, true, true, true, true, true, SourceFrom.Setting);
    }

    public ConfigContentBean(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, String str, int i6, String str2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, SourceFrom sourceFrom) {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        this.confEndType = i;
        this.opacity = i2;
        this.fontSize = i3;
        this.speed = i4;
        this.region = i5;
        this.f36switch = z;
        this.fromDefault = z2;
        this.isMaskEnabled = z3;
        this.blockingWordsSwitch = z4;
        this.blockingWords = str;
        this.landScapeRegion = i6;
        this.switchFrom = str2;
        this.smartModeSwitch = z5;
        this.opacityFromDefault = z6;
        this.fontSizeFromDefault = z7;
        this.speedFromDefault = z8;
        this.regionFromDefault = z9;
        this.smartModeSwitchFromDefault = z10;
        this.sourceFrom = sourceFrom;
    }
}

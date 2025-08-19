package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class MallTabIconConfig implements Parcelable {
    public static final Parcelable.Creator<MallTabIconConfig> CREATOR = new C445510HSg(MallTabIconConfig.class);

    @SerializedName("bottom_theme_config")
    public List<BottomThemeConfig> bottomBarConfig;

    @SerializedName("bottom_icon_config")
    public List<IconConfig> bottomIconConfig;

    @SerializedName("daily_bottom_theme_config")
    public BottomThemeConfig dailyBottomThemeConfig;

    @SerializedName("daily_theme_config")
    public ThemeConfig dailyThemeConfig;

    @SerializedName("icon_config")
    public List<IconConfig> iconConfig;

    @SerializedName("mall_default_dark_data_config")
    public MallSkinInfoConfig mallDefaultDarkDataConfig;

    @SerializedName("preload_image")
    public List<PreloadBGImageConfig> preloadBGImage;

    @SerializedName("badge_config")
    public List<TextDotConfig> textDotConfig;

    @SerializedName("theme_config")
    public List<ThemeConfig> themeConfig;

    @SerializedName("trans_config")
    public List<TransConfig> transConfig;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.iconConfig);
        parcel.writeTypedList(this.bottomIconConfig);
        parcel.writeParcelable(this.dailyThemeConfig, i);
        parcel.writeTypedList(this.themeConfig);
        parcel.writeParcelable(this.dailyBottomThemeConfig, i);
        parcel.writeTypedList(this.bottomBarConfig);
        parcel.writeTypedList(this.textDotConfig);
        parcel.writeTypedList(this.transConfig);
        parcel.writeTypedList(this.preloadBGImage);
        parcel.writeParcelable(this.mallDefaultDarkDataConfig, i);
    }

    public MallTabIconConfig() {
    }

    public final List<BottomThemeConfig> getBottomBarConfig() {
        return this.bottomBarConfig;
    }

    public final List<IconConfig> getBottomIconConfig() {
        return this.bottomIconConfig;
    }

    public final BottomThemeConfig getDailyBottomThemeConfig() {
        return this.dailyBottomThemeConfig;
    }

    public final ThemeConfig getDailyThemeConfig() {
        return this.dailyThemeConfig;
    }

    public final List<IconConfig> getIconConfig() {
        return this.iconConfig;
    }

    public final MallSkinInfoConfig getMallDefaultDarkDataConfig() {
        return this.mallDefaultDarkDataConfig;
    }

    public final List<PreloadBGImageConfig> getPreloadBGImage() {
        return this.preloadBGImage;
    }

    public final List<TextDotConfig> getTextDotConfig() {
        return this.textDotConfig;
    }

    public final List<ThemeConfig> getThemeConfig() {
        return this.themeConfig;
    }

    public final List<TransConfig> getTransConfig() {
        return this.transConfig;
    }

    public final void setBottomBarConfig(List<BottomThemeConfig> list) {
        this.bottomBarConfig = list;
    }

    public final void setBottomIconConfig(List<IconConfig> list) {
        this.bottomIconConfig = list;
    }

    public final void setDailyBottomThemeConfig(BottomThemeConfig bottomThemeConfig) {
        this.dailyBottomThemeConfig = bottomThemeConfig;
    }

    public final void setDailyThemeConfig(ThemeConfig themeConfig) {
        this.dailyThemeConfig = themeConfig;
    }

    public final void setIconConfig(List<IconConfig> list) {
        this.iconConfig = list;
    }

    public final void setMallDefaultDarkDataConfig(MallSkinInfoConfig mallSkinInfoConfig) {
        this.mallDefaultDarkDataConfig = mallSkinInfoConfig;
    }

    public final void setPreloadBGImage(List<PreloadBGImageConfig> list) {
        this.preloadBGImage = list;
    }

    public final void setTextDotConfig(List<TextDotConfig> list) {
        this.textDotConfig = list;
    }

    public final void setThemeConfig(List<ThemeConfig> list) {
        this.themeConfig = list;
    }

    public final void setTransConfig(List<TransConfig> list) {
        this.transConfig = list;
    }

    public MallTabIconConfig(Parcel parcel) {
        Parcelable.Creator<IconConfig> creator = IconConfig.CREATOR;
        this.iconConfig = parcel.createTypedArrayList(creator);
        this.bottomIconConfig = parcel.createTypedArrayList(creator);
        this.dailyThemeConfig = (ThemeConfig) parcel.readParcelable(ThemeConfig.class.getClassLoader());
        this.themeConfig = parcel.createTypedArrayList(ThemeConfig.CREATOR);
        this.dailyBottomThemeConfig = (BottomThemeConfig) parcel.readParcelable(BottomThemeConfig.class.getClassLoader());
        this.bottomBarConfig = parcel.createTypedArrayList(BottomThemeConfig.CREATOR);
        this.textDotConfig = parcel.createTypedArrayList(TextDotConfig.CREATOR);
        this.transConfig = parcel.createTypedArrayList(TransConfig.CREATOR);
        this.preloadBGImage = parcel.createTypedArrayList(PreloadBGImageConfig.CREATOR);
        this.mallDefaultDarkDataConfig = (MallSkinInfoConfig) parcel.readParcelable(MallSkinInfoConfig.class.getClassLoader());
    }
}

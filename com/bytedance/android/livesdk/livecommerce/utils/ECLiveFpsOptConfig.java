package com.bytedance.android.livesdk.livecommerce.utils;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECLiveFpsOptConfig implements Serializable {

    @SerializedName("enable_cache_density")
    public boolean enableCacheDensity;

    @SerializedName("enable_clear_full_screen")
    public boolean enableClearFullScreen;

    @SerializedName("enalbe_idle_load_card")
    public boolean enableIdleLoadCard;

    @SerializedName("enalbe_idle_load_card_no_image")
    public boolean enableIdleLoadCardNoImage;

    @SerializedName("enable_common_opt")
    public boolean enableOpt;

    @SerializedName("enable_switch_resolution")
    public boolean enableSwitchResolution;

    public final boolean getEnableCacheDensity() {
        return this.enableCacheDensity;
    }

    public final boolean getEnableClearFullScreen() {
        return this.enableClearFullScreen;
    }

    public final boolean getEnableIdleLoadCard() {
        return this.enableIdleLoadCard;
    }

    public final boolean getEnableOpt() {
        return this.enableOpt;
    }

    public final boolean getEnableSwitchResolution() {
        return this.enableSwitchResolution;
    }

    public final boolean getEnableIdleLoadCardNoImage() {
        if (this.enableIdleLoadCardNoImage && this.enableIdleLoadCard) {
            return true;
        }
        return false;
    }

    public final void setEnableCacheDensity(boolean z) {
        this.enableCacheDensity = z;
    }

    public final void setEnableClearFullScreen(boolean z) {
        this.enableClearFullScreen = z;
    }

    public final void setEnableIdleLoadCard(boolean z) {
        this.enableIdleLoadCard = z;
    }

    public final void setEnableIdleLoadCardNoImage(boolean z) {
        this.enableIdleLoadCardNoImage = z;
    }

    public final void setEnableOpt(boolean z) {
        this.enableOpt = z;
    }

    public final void setEnableSwitchResolution(boolean z) {
        this.enableSwitchResolution = z;
    }
}

package com.ss.android.ugc.aweme.feed.snapshot;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes21.dex */
public final class SnapShotOptConfig {

    @SerializedName("ahead_feed_preload")
    public boolean aheadFeedPreload;

    @SerializedName("compatible_home")
    public boolean compatibleHome;

    @SerializedName("delay_ui_time")
    public int delayUITime;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_async_play")
    public boolean enableAsyncPlay;

    @SerializedName("enable_collection")
    public boolean enableCollection;

    @SerializedName("enable_network")
    public boolean enableNetWork;

    @SerializedName("need_mask_view")
    public boolean needMaskView;

    @SerializedName("play_strategy")
    public int playStrategy;

    @SerializedName("mob_fix")
    public boolean coldBootMobFix = true;

    @SerializedName("shot_component_fix")
    public boolean shotComponentFix = true;

    public final boolean getAheadFeedPreload() {
        return this.aheadFeedPreload;
    }

    public final boolean getColdBootMobFix() {
        return this.coldBootMobFix;
    }

    public final boolean getCompatibleHome() {
        return this.compatibleHome;
    }

    public final int getDelayUITime() {
        return this.delayUITime;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAsyncPlay() {
        return this.enableAsyncPlay;
    }

    public final boolean getEnableCollection() {
        return this.enableCollection;
    }

    public final boolean getEnableNetWork() {
        return this.enableNetWork;
    }

    public final boolean getNeedMaskView() {
        return this.needMaskView;
    }

    public final int getPlayStrategy() {
        return this.playStrategy;
    }

    public final boolean getShotComponentFix() {
        return this.shotComponentFix;
    }

    public final void setAheadFeedPreload(boolean z) {
        this.aheadFeedPreload = z;
    }

    public final void setColdBootMobFix(boolean z) {
        this.coldBootMobFix = z;
    }

    public final void setCompatibleHome(boolean z) {
        this.compatibleHome = z;
    }

    public final void setDelayUITime(int i) {
        this.delayUITime = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableAsyncPlay(boolean z) {
        this.enableAsyncPlay = z;
    }

    public final void setEnableCollection(boolean z) {
        this.enableCollection = z;
    }

    public final void setEnableNetWork(boolean z) {
        this.enableNetWork = z;
    }

    public final void setNeedMaskView(boolean z) {
        this.needMaskView = z;
    }

    public final void setPlayStrategy(int i) {
        this.playStrategy = i;
    }

    public final void setShotComponentFix(boolean z) {
        this.shotComponentFix = z;
    }
}

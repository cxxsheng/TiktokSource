package com.bytedance.locallife.groupon.fence;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class NearbyDualAbParam {

    @SerializedName("cover_load_num_to_play")
    public int coverLoadNumToPlay;

    @SerializedName("cover_update")
    public int coverUpdate;

    @SerializedName("disable_video_auto_play")
    public int disableVideoAutoPlay;

    @SerializedName("dual_card_style")
    public int dualCardStyle;

    @SerializedName("nearby_dual_dislike_switch")
    public boolean dualDislikeSwitch;

    @SerializedName("feed_cache")
    public int feedCache;

    @SerializedName("feed_inner_cache")
    public int feedInnerCache;

    @SerializedName("feed_preload")
    public int feedPreload;

    @SerializedName("nearby_feed_dual_switch")
    public int nearbyFeedDualSwitch;

    @SerializedName("remote_strategy_dual")
    public boolean remoteStrategyDual;

    @SerializedName("tab_icon_style")
    public int tabIconStyle;

    @SerializedName("feed_preload_conf")
    public String feedPreloadConf = "";

    @SerializedName("feed_inner_cache_conf")
    public String feedInnerCacheConf = "";

    @SerializedName("feed_cache_conf")
    public String feedCacheConf = "";

    @SerializedName("refresh_play_conf")
    public String refreshPlayConf = "";

    @SerializedName("cell_gap_conf")
    public String cellGapConf = "";

    @SerializedName("search_gap_conf")
    public String searchGapConf = "";

    public final String getCellGapConf() {
        return this.cellGapConf;
    }

    public final int getCoverLoadNumToPlay() {
        return this.coverLoadNumToPlay;
    }

    public final int getCoverUpdate() {
        return this.coverUpdate;
    }

    public final int getDisableVideoAutoPlay() {
        return this.disableVideoAutoPlay;
    }

    public final int getDualCardStyle() {
        return this.dualCardStyle;
    }

    public final boolean getDualDislikeSwitch() {
        return this.dualDislikeSwitch;
    }

    public final int getFeedCache() {
        return this.feedCache;
    }

    public final String getFeedCacheConf() {
        return this.feedCacheConf;
    }

    public final int getFeedInnerCache() {
        return this.feedInnerCache;
    }

    public final String getFeedInnerCacheConf() {
        return this.feedInnerCacheConf;
    }

    public final int getFeedPreload() {
        return this.feedPreload;
    }

    public final String getFeedPreloadConf() {
        return this.feedPreloadConf;
    }

    public final int getNearbyFeedDualSwitch() {
        return this.nearbyFeedDualSwitch;
    }

    public final String getRefreshPlayConf() {
        return this.refreshPlayConf;
    }

    public final boolean getRemoteStrategyDual() {
        return this.remoteStrategyDual;
    }

    public final String getSearchGapConf() {
        return this.searchGapConf;
    }

    public final int getTabIconStyle() {
        return this.tabIconStyle;
    }

    public final void setCellGapConf(String str) {
        this.cellGapConf = str;
    }

    public final void setCoverLoadNumToPlay(int i) {
        this.coverLoadNumToPlay = i;
    }

    public final void setCoverUpdate(int i) {
        this.coverUpdate = i;
    }

    public final void setDisableVideoAutoPlay(int i) {
        this.disableVideoAutoPlay = i;
    }

    public final void setDualCardStyle(int i) {
        this.dualCardStyle = i;
    }

    public final void setDualDislikeSwitch(boolean z) {
        this.dualDislikeSwitch = z;
    }

    public final void setFeedCache(int i) {
        this.feedCache = i;
    }

    public final void setFeedCacheConf(String str) {
        this.feedCacheConf = str;
    }

    public final void setFeedInnerCache(int i) {
        this.feedInnerCache = i;
    }

    public final void setFeedInnerCacheConf(String str) {
        this.feedInnerCacheConf = str;
    }

    public final void setFeedPreload(int i) {
        this.feedPreload = i;
    }

    public final void setFeedPreloadConf(String str) {
        this.feedPreloadConf = str;
    }

    public final void setNearbyFeedDualSwitch(int i) {
        this.nearbyFeedDualSwitch = i;
    }

    public final void setRefreshPlayConf(String str) {
        this.refreshPlayConf = str;
    }

    public final void setRemoteStrategyDual(boolean z) {
        this.remoteStrategyDual = z;
    }

    public final void setSearchGapConf(String str) {
        this.searchGapConf = str;
    }

    public final void setTabIconStyle(int i) {
        this.tabIconStyle = i;
    }
}

package com.ss.android.ugc.aweme.property;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public final class WeakNetworkRecordEffectLoadConfigModel {

    @SerializedName("fast_use_local_network_speed")
    public int fastUseLocalNetworkSpeed = 1200;

    @SerializedName("is_async_fetch_default_panel")
    public boolean isAsyncFetchDefaultPanel;

    @SerializedName("is_cover_use_custom_cache")
    public boolean isCoverUseCustomCache;

    @SerializedName("is_effect_use_local_custom_cache")
    public boolean isEffectUseLocalCustomCache;

    @SerializedName("is_effect_use_local_custom_cache_preload")
    public boolean isEffectUseLocalCustomCachePreload;

    @SerializedName("is_exist_effect_ahead_custom_cache")
    public boolean isExistEffectAheadCustomCache;

    @SerializedName("is_force_load_local_when_open")
    public boolean isForceLoadLocalWhenOpen;

    @SerializedName("is_load_more_remove_repeat")
    public boolean isLoadMoreRemoveRepeat;

    @SerializedName("is_not_update_cursor_when_cache")
    public boolean isNotUpdateCursorWhenCache;

    @SerializedName("is_opti_fetch_default_panel_info")
    public boolean isOptiFetchDefaultPanelInfo;

    @SerializedName("is_preload_effect_cover")
    public boolean isPreloadEffectCover;

    @SerializedName("not_show_first_unreal_error")
    public boolean notShowFirstUnrealError;

    public final int getFastUseLocalNetworkSpeed() {
        return this.fastUseLocalNetworkSpeed;
    }

    public final boolean getNotShowFirstUnrealError() {
        return this.notShowFirstUnrealError;
    }

    public final boolean isAsyncFetchDefaultPanel() {
        return this.isAsyncFetchDefaultPanel;
    }

    public final boolean isCoverUseCustomCache() {
        return this.isCoverUseCustomCache;
    }

    public final boolean isEffectUseLocalCustomCache() {
        return this.isEffectUseLocalCustomCache;
    }

    public final boolean isEffectUseLocalCustomCachePreload() {
        return this.isEffectUseLocalCustomCachePreload;
    }

    public final boolean isExistEffectAheadCustomCache() {
        return this.isExistEffectAheadCustomCache;
    }

    public final boolean isForceLoadLocalWhenOpen() {
        return this.isForceLoadLocalWhenOpen;
    }

    public final boolean isLoadMoreRemoveRepeat() {
        return this.isLoadMoreRemoveRepeat;
    }

    public final boolean isNotUpdateCursorWhenCache() {
        return this.isNotUpdateCursorWhenCache;
    }

    public final boolean isOptiFetchDefaultPanelInfo() {
        return this.isOptiFetchDefaultPanelInfo;
    }

    public final boolean isPreloadEffectCover() {
        return this.isPreloadEffectCover;
    }

    public final void setAsyncFetchDefaultPanel(boolean z) {
        this.isAsyncFetchDefaultPanel = z;
    }

    public final void setCoverUseCustomCache(boolean z) {
        this.isCoverUseCustomCache = z;
    }

    public final void setEffectUseLocalCustomCache(boolean z) {
        this.isEffectUseLocalCustomCache = z;
    }

    public final void setEffectUseLocalCustomCachePreload(boolean z) {
        this.isEffectUseLocalCustomCachePreload = z;
    }

    public final void setExistEffectAheadCustomCache(boolean z) {
        this.isExistEffectAheadCustomCache = z;
    }

    public final void setFastUseLocalNetworkSpeed(int i) {
        this.fastUseLocalNetworkSpeed = i;
    }

    public final void setForceLoadLocalWhenOpen(boolean z) {
        this.isForceLoadLocalWhenOpen = z;
    }

    public final void setLoadMoreRemoveRepeat(boolean z) {
        this.isLoadMoreRemoveRepeat = z;
    }

    public final void setNotShowFirstUnrealError(boolean z) {
        this.notShowFirstUnrealError = z;
    }

    public final void setNotUpdateCursorWhenCache(boolean z) {
        this.isNotUpdateCursorWhenCache = z;
    }

    public final void setOptiFetchDefaultPanelInfo(boolean z) {
        this.isOptiFetchDefaultPanelInfo = z;
    }

    public final void setPreloadEffectCover(boolean z) {
        this.isPreloadEffectCover = z;
    }
}

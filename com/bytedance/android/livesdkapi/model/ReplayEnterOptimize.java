package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class ReplayEnterOptimize {

    @SerializedName("enable_prepare_background")
    public boolean enablePrepareBackground;

    @SerializedName("enable_request_before_enter")
    public boolean enableRequestBeforeEnter;

    @SerializedName("replay_enable_uid_schema_optimize")
    public boolean schemaUidEnterOptimize;

    @SerializedName("vs_video_enable_enter_preload")
    public boolean enterPreload = true;

    @SerializedName("enable_preload_jsb")
    public boolean enablePreloadJsb = true;

    @SerializedName("vs_video_prepare_enable")
    public boolean enablePrepare = true;

    @SerializedName("schema_rid_cache_duration")
    public int ridCacheDuration = 1;

    @SerializedName("schema_uid_cache_duration")
    public int uidCacheDuration = 10;

    public final boolean getEnablePreloadJsb() {
        return this.enablePreloadJsb;
    }

    public final boolean getEnablePrepare() {
        return this.enablePrepare;
    }

    public final boolean getEnablePrepareBackground() {
        return this.enablePrepareBackground;
    }

    public final boolean getEnableRequestBeforeEnter() {
        return this.enableRequestBeforeEnter;
    }

    public final boolean getEnterPreload() {
        return this.enterPreload;
    }

    public final int getRidCacheDuration() {
        return this.ridCacheDuration;
    }

    public final boolean getSchemaUidEnterOptimize() {
        return this.schemaUidEnterOptimize;
    }

    public final int getUidCacheDuration() {
        return this.uidCacheDuration;
    }

    public final void setEnablePreloadJsb(boolean z) {
        this.enablePreloadJsb = z;
    }

    public final void setEnablePrepare(boolean z) {
        this.enablePrepare = z;
    }

    public final void setEnablePrepareBackground(boolean z) {
        this.enablePrepareBackground = z;
    }

    public final void setEnableRequestBeforeEnter(boolean z) {
        this.enableRequestBeforeEnter = z;
    }

    public final void setEnterPreload(boolean z) {
        this.enterPreload = z;
    }

    public final void setRidCacheDuration(int i) {
        this.ridCacheDuration = i;
    }

    public final void setSchemaUidEnterOptimize(boolean z) {
        this.schemaUidEnterOptimize = z;
    }

    public final void setUidCacheDuration(int i) {
        this.uidCacheDuration = i;
    }
}

package com.ss.android.ugc.aweme.playlet.tab.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes42.dex */
public final class PlayletTabColdStartPreloadConfig {

    @SerializedName("enable_playlet_tab_cold_start_preload")
    public final boolean enablePlayletTabColdStartPreload;

    @SerializedName("enable_skylight_cold_start_preload")
    public final boolean enableSkyLightColdStartPreload;

    @SerializedName("playlet_tab_cache_duration")
    public final int playletTabCacheDuration;

    @SerializedName("playlet_tab_request_delay")
    public final int playletTabRequestDelay;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.playletTabRequestDelay), Boolean.valueOf(this.enablePlayletTabColdStartPreload), Integer.valueOf(this.playletTabCacheDuration), Boolean.valueOf(this.enableSkyLightColdStartPreload)};
    }

    public final PlayletTabColdStartPreloadConfig copy(int i, boolean z, int i2, boolean z2) {
        return new PlayletTabColdStartPreloadConfig(i, z, i2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayletTabColdStartPreloadConfig) {
            return CheckNpe.checkEqual(((PlayletTabColdStartPreloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayletTabColdStartPreloadConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnablePlayletTabColdStartPreload() {
        return this.enablePlayletTabColdStartPreload;
    }

    public final boolean getEnableSkyLightColdStartPreload() {
        return this.enableSkyLightColdStartPreload;
    }

    public final int getPlayletTabCacheDuration() {
        return this.playletTabCacheDuration;
    }

    public final int getPlayletTabRequestDelay() {
        return this.playletTabRequestDelay;
    }

    public PlayletTabColdStartPreloadConfig() {
        this(5, true, 1800, true);
    }

    public PlayletTabColdStartPreloadConfig(int i, boolean z, int i2, boolean z2) {
        this.playletTabRequestDelay = i;
        this.enablePlayletTabColdStartPreload = z;
        this.playletTabCacheDuration = i2;
        this.enableSkyLightColdStartPreload = z2;
    }
}

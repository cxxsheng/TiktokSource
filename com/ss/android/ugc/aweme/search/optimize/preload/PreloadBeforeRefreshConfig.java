package com.ss.android.ugc.aweme.search.optimize.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* loaded from: classes15.dex */
public final class PreloadBeforeRefreshConfig implements Serializable {

    @SerializedName("enable_sync_reuse")
    public final boolean enableSyncReuse;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    @SerializedName("no_use_for_forecast_chunk")
    public final boolean noUseForForecastChunk;

    @SerializedName("preload_cachalot_cards")
    public final Set<PreloadCachalotCardConfig> preloadCachalotCardConfigs;

    @SerializedName("preload_cards")
    public final Set<PreloadCardConfig> preloadCardConfigs;

    @SerializedName("sub_scene_config")
    public final Set<SubScenePreloadCardConfig> subScenePreloadCardConfigs;

    @SerializedName("use_pending_js")
    public final boolean usePendingJs = true;

    public final boolean getEnableSyncReuse() {
        return this.enableSyncReuse;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final boolean getNoUseForForecastChunk() {
        return this.noUseForForecastChunk;
    }

    public final Set<PreloadCachalotCardConfig> getPreloadCachalotCardConfigs() {
        return this.preloadCachalotCardConfigs;
    }

    public final Set<PreloadCardConfig> getPreloadCardConfigs() {
        return this.preloadCardConfigs;
    }

    public final Set<SubScenePreloadCardConfig> getSubScenePreloadCardConfigs() {
        return this.subScenePreloadCardConfigs;
    }

    public final boolean getUsePendingJs() {
        return this.usePendingJs;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadBeforeRefreshConfig(usePendingJs=");
        sb.append(this.usePendingJs);
        sb.append(", preloadCardConfigs=");
        sb.append(this.preloadCardConfigs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

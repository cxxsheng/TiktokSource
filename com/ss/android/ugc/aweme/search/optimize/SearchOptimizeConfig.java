package com.ss.android.ugc.aweme.search.optimize;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.optimize.parallelRefresh.ParallelRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.PreloadBeforeRefreshConfig;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.PreloadForecastBeforeRefreshConfig;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchOptimizeConfig implements Serializable {

    @SerializedName("async_pending")
    public final SearchOptimizeAsyncPending asyncPendingConfig;

    @SerializedName("container_performance_config")
    public final Map<String, String> containerPerformanceConfig;

    @SerializedName("parallel_refresh")
    public final ParallelRefreshConfig parallelRefreshConfig;

    @SerializedName("preload_before_refresh")
    public final PreloadBeforeRefreshConfig preloadBeforeRefresh;

    @SerializedName("preload_forecast_before_refresh")
    public final PreloadForecastBeforeRefreshConfig preloadForecastBeforeRefresh;

    @SerializedName("refresh_thread_size")
    public final int refreshThreadSize;

    public final SearchOptimizeAsyncPending getAsyncPendingConfig() {
        return this.asyncPendingConfig;
    }

    public final Map<String, String> getContainerPerformanceConfig() {
        return this.containerPerformanceConfig;
    }

    public final ParallelRefreshConfig getParallelRefreshConfig() {
        return this.parallelRefreshConfig;
    }

    public final PreloadBeforeRefreshConfig getPreloadBeforeRefresh() {
        return this.preloadBeforeRefresh;
    }

    public final PreloadForecastBeforeRefreshConfig getPreloadForecastBeforeRefresh() {
        return this.preloadForecastBeforeRefresh;
    }

    public final int getRefreshThreadSize() {
        return this.refreshThreadSize;
    }

    public final boolean hasConfg() {
        if (this.preloadForecastBeforeRefresh == null && this.parallelRefreshConfig == null) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOptimizeConfig(preloadBeforeRefresh=");
        sb.append(this.preloadBeforeRefresh);
        sb.append(", parallelRefreshConfig=");
        sb.append(this.parallelRefreshConfig);
        sb.append(", containerPerformanceConfig=");
        sb.append(this.containerPerformanceConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

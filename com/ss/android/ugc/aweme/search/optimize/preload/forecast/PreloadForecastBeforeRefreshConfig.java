package com.ss.android.ugc.aweme.search.optimize.preload.forecast;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Set;

/* loaded from: classes15.dex */
public final class PreloadForecastBeforeRefreshConfig implements Serializable {

    @SerializedName("enable_pending_ui_op")
    public final boolean enablePendingUiOp;

    @SerializedName("enable_sync_reuse")
    public final boolean enableSyncReuse;

    @SerializedName("press_forecast_source")
    public final Set<String> pressForecastSearchSourceSet;

    @SerializedName("use_pending_js")
    public final boolean usePendingJs = true;

    public final boolean getEnablePendingUiOp() {
        return this.enablePendingUiOp;
    }

    public final boolean getEnableSyncReuse() {
        return this.enableSyncReuse;
    }

    public final Set<String> getPressForecastSearchSourceSet() {
        return this.pressForecastSearchSourceSet;
    }

    public final boolean getUsePendingJs() {
        return this.usePendingJs;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadBeforeRefreshConfig(usePendingJs=");
        sb.append(this.usePendingJs);
        sb.append(", pressForecastSearchSourceSet=");
        sb.append(this.pressForecastSearchSourceSet);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

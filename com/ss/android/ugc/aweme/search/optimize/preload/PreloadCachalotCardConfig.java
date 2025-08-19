package com.ss.android.ugc.aweme.search.optimize.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class PreloadCachalotCardConfig extends PreloadCardConfig {

    @SerializedName("cachalot_data")
    public final String cachalotData;

    public final String getCachalotData() {
        return this.cachalotData;
    }

    @Override // com.ss.android.ugc.aweme.search.optimize.preload.PreloadCardConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadCardConfig(cachalotData=");
        sb.append(this.cachalotData);
        sb.append(", preloadCount=");
        sb.append(getPreloadCount());
        sb.append(", firstScreenIndexLimit=");
        sb.append(getFirstScreenIndexLimit());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

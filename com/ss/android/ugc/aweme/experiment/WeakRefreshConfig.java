package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes44.dex */
public final class WeakRefreshConfig {

    @SerializedName("force_refresh_interval")
    public int forceRefreshInterval = OpenOptimizeTakePhotoMaxW.OPTION_W;

    @SerializedName("weak_refresh_count")
    public int weakRefreshCount = 20;

    public final int getForceRefreshInterval() {
        return this.forceRefreshInterval;
    }

    public final int getWeakRefreshCount() {
        return this.weakRefreshCount;
    }

    public final void setForceRefreshInterval(int i) {
        this.forceRefreshInterval = i;
    }

    public final void setWeakRefreshCount(int i) {
        this.weakRefreshCount = i;
    }
}

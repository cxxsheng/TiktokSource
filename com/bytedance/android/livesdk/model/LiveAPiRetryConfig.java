package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes52.dex */
public final class LiveAPiRetryConfig {

    @SerializedName("enable_retry")
    public boolean LIZ;

    @SerializedName("urls")
    public ArrayList<SingleLiveApiConfig> LIZIZ;

    @SerializedName("feed_retry_config")
    public LiveLoadMoreOptConfig LIZJ;

    public final boolean getEnableRetry() {
        return this.LIZ;
    }

    public final LiveLoadMoreOptConfig getFeedRetryConfig() {
        return this.LIZJ;
    }

    public final ArrayList<SingleLiveApiConfig> getUrls() {
        return this.LIZIZ;
    }
}

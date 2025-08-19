package com.ss.android.ugc.aweme.search.ai.specificbiz.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ABKey("AIGC_net_request_config")
/* loaded from: classes20.dex */
public final class SearchAiSseRequestConfigExperiment {
    public static final Config LIZ;

    public static final class Config implements Serializable {

        @SerializedName("interval_time_per_request")
        public final Integer intervalTimePerRequest = 2;

        @SerializedName("retry_request_max_count")
        public final Integer retryRequestMaxCount = 8;

        public final Integer getIntervalTimePerRequest() {
            return this.intervalTimePerRequest;
        }

        public final Integer getRetryRequestMaxCount() {
            return this.retryRequestMaxCount;
        }
    }

    static {
        Config config = new Config();
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "AIGC_net_request_config", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }
}

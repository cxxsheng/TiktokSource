package com.ss.android.ugc.aweme.trends.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;

@ABKey("TrendsDetailNewEntryFrequencyConfig")
/* loaded from: classes22.dex */
public final class TrendsDetailNewEntryFrequencyConfig {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("first_limit_days")
        public final int firstLimitDays = 1;

        @SerializedName("first_limit_count")
        public final int firstLimitCount = 3;

        @SerializedName("second_limit_days")
        public final int secondLimitDays = 10;

        @SerializedName("second_limit_count")
        public final int secondLimitCount = 10;

        public final int getFirstLimitCount() {
            return this.firstLimitCount;
        }

        public final int getFirstLimitDays() {
            return this.firstLimitDays;
        }

        public final int getSecondLimitCount() {
            return this.secondLimitCount;
        }

        public final int getSecondLimitDays() {
            return this.secondLimitDays;
        }
    }

    static {
        Config config = new Config();
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "TrendsDetailNewEntryFrequencyConfig", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }
}

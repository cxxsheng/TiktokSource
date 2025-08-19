package com.ss.android.ugc.aweme.music.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.v2.header.FrequencyType;
import kotlin.jvm.internal.Intrinsics;

@ABKey("MusicDetailNewEntryFrequencyConfig")
/* loaded from: classes22.dex */
public final class MusicDetailNewEntryFrequencyConfig {
    public static final Config LIZ;

    public static final class Config {

        @SerializedName("first_limit_days")
        public final int firstLimitDays = 1;

        @SerializedName("first_limit_count")
        public final int firstLimitCount = 3;

        @SerializedName("second_limit_days")
        public final int secondLimitDays = 30;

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
        Config config2 = (Config) ABManager.getInstance().getValueSafely(true, "MusicDetailNewEntryFrequencyConfig", 31744, Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }

    public static int LIZ(FrequencyType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FrequencyType.FIRST) {
            return LIZ.getFirstLimitCount();
        }
        return LIZ.getSecondLimitCount();
    }

    public static int LIZIZ(FrequencyType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == FrequencyType.FIRST) {
            return LIZ.getFirstLimitDays();
        }
        return LIZ.getSecondLimitDays();
    }
}

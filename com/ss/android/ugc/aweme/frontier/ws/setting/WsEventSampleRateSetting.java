package com.ss.android.ugc.aweme.frontier.ws.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ws_event_sample_rate")
/* loaded from: classes12.dex */
public final class WsEventSampleRateSetting {
    public static final WsEventSampleRateSetting INSTANCE = new WsEventSampleRateSetting();

    @Group(isDefault = true)
    public static final Config DEFAULT = new Config(new LinkedHashMap());
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(542));

    public static final class Config {

        @SerializedName("rate_map")
        public Map<String, Float> rateMap;

        public final Config copy(Map<String, Float> map) {
            return new Config(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Config) && Intrinsics.areEqual(this.rateMap, ((Config) obj).rateMap);
        }

        public int hashCode() {
            Map<String, Float> map = this.rateMap;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(rateMap=");
            sb.append(this.rateMap);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Map<String, Float> getRateMap() {
            return this.rateMap;
        }

        public Config() {
            this(new LinkedHashMap());
        }

        public final void setRateMap(Map<String, Float> map) {
            this.rateMap = map;
        }

        public Config(Map<String, Float> map) {
            this.rateMap = map;
        }
    }

    public final Config getDEFAULT() {
        return DEFAULT;
    }

    private final Config getConfig() {
        return (Config) config$delegate.getValue();
    }

    public final boolean shouldReport(String str, float f) {
        Float fValueOf;
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Float> rateMap = getConfig().getRateMap();
        if (rateMap == null || (fValueOf = rateMap.get(str)) == null) {
            fValueOf = Float.valueOf(f);
        }
        if (fValueOf.floatValue() >= 1.0d || Math.random() < fValueOf.floatValue()) {
            return true;
        }
        return false;
    }
}

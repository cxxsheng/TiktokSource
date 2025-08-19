package com.ss.android.ugc.aweme.search.ai.specificbiz.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_ai_query_keep_live_manager")
/* loaded from: classes20.dex */
public final class AiQueryKeepLiveExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(608));

    public static final class Config implements Serializable {

        @SerializedName("keep_live_time")
        public final long intervalKeepTimeTime = 1800;

        @SerializedName("keep_live_open")
        public final int keepLiveOpt = 1;

        public final long getIntervalKeepTimeTime() {
            return this.intervalKeepTimeTime;
        }

        public final int getKeepLiveOpt() {
            return this.keepLiveOpt;
        }
    }

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}

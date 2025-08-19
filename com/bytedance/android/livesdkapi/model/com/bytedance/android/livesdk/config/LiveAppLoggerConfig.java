package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes48.dex */
public final class LiveAppLoggerConfig {
    public static final Lazy<LiveAppLoggerConfig> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(51));

    @SerializedName("enable_pre_drop")
    public boolean LIZ;

    @SerializedName("pre_drop_events_whitelist")
    public Set<String> LIZIZ = SetsKt__SetsKt.emptySet();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZIZ;
    }
}

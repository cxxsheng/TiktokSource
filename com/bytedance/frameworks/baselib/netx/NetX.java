package com.bytedance.frameworks.baselib.netx;

import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetX {
    public static NetXConfig LIZIZ;
    public static final NetX INSTANCE = new NetX();
    public static volatile boolean LIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(14));

    public static class NetXConfig {
        public void LIZ() {
        }

        public <T> T LIZIZ(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return null;
        }

        public String LIZJ() {
            return "";
        }

        public void LIZLLL(SsResponse response, String key, Object value) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
        }

        public boolean LJ() {
            return false;
        }

        public Gson gson() {
            return new Gson();
        }
    }

    public final NetXConfig getNetXConfig() {
        if (LIZ) {
            return (NetXConfig) LIZJ.getValue();
        }
        NetXConfig netXConfig = LIZIZ;
        if (netXConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        return netXConfig;
    }
}

package com.bytedance.bdp.appbase.settings;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppInitAb {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;

    public static final boolean getAsyncInitAd() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static final JSONObject getLibraConfig() {
        return (JSONObject) LIZ.getValue();
    }

    static {
        new MiniAppInitAb();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(214));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(213));
    }
}

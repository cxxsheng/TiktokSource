package com.bytedance.tools.kcp.ultrasettings.runtime;

import X.C669110Q6g;
import X.InterfaceC923310a1e;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UltraSettingsManager {
    public static final ConcurrentHashMap<String, C669110Q6g> LIZ = new ConcurrentHashMap<>();
    public static InterfaceC923310a1e LIZIZ = InterfaceC923310a1e.LIZ;
    public static final Lazy<Unit> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS306S0000000_10.get$arr$(103));

    public static InterfaceC923310a1e LIZ() {
        if (Intrinsics.areEqual(LIZIZ, InterfaceC923310a1e.LIZ)) {
            Lazy<Unit> lazy = LIZJ;
            if (!lazy.isInitialized()) {
                lazy.getValue();
                return LIZIZ;
            }
        }
        return LIZIZ;
    }

    public static void LIZIZ(String key, C669110Q6g value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ.put(key, value);
    }
}

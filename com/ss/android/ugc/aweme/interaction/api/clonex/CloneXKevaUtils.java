package com.ss.android.ugc.aweme.interaction.api.clonex;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CloneXKevaUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(362));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ().getString(key, null);
    }

    public static void LIZJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().storeString(key, value);
    }
}

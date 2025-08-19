package com.ss.android.ugc.aweme.o.pip.utils;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OPiPKevaUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(587));
    public static final Keva LIZIZ = Keva.getRepo("pip_keva");

    public static Keva LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static boolean LIZIZ() {
        Keva keva = LIZIZ;
        if (keva.getBoolean("first_from_old_key", true)) {
            if (Keva.getRepo("pad_pip_keva").getBoolean("pad_pip_enable_key", false)) {
                keva.storeBoolean("pip_key_switch", true);
                keva.storeBoolean("first_from_old_key", false);
            } else {
                keva.storeBoolean("first_from_old_key", false);
            }
        }
        return keva.getBoolean("pip_key_switch", false);
    }
}

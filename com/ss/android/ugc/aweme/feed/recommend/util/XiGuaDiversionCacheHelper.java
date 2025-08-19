package com.ss.android.ugc.aweme.feed.recommend.util;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class XiGuaDiversionCacheHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(551));

    public static boolean LIZ() {
        return ((Keva) LIZ.getValue()).contains("xg_native_diversion_checked");
    }

    public static int LIZIZ() {
        return ((Keva) LIZ.getValue()).getInt("xg_native_diversion_enter_type", 0);
    }

    public static boolean LIZJ() {
        return ((Keva) LIZ.getValue()).getBoolean("xg_native_diversion_checked", false);
    }

    public static void LIZLLL(int i) {
        ((Keva) LIZ.getValue()).storeInt("xg_native_diversion_enter_type", i);
    }

    public static void LJ(boolean z) {
        ((Keva) LIZ.getValue()).storeBoolean("xg_native_diversion_checked", z);
    }
}

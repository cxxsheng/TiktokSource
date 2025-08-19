package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("res_preload_opt_1")
/* loaded from: classes13.dex */
public final class ResPreloadOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(248));

    @JvmStatic
    public static final boolean LIZ() {
        int iIntValue = ((Number) LIZ.getValue()).intValue();
        int value = ResPreloadOptType.Font.getValue();
        if ((iIntValue & value) == value) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        int iIntValue = ((Number) LIZ.getValue()).intValue();
        int value = ResPreloadOptType.EnableMainOnly.getValue();
        if ((iIntValue & value) == value) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        int iIntValue = ((Number) LIZ.getValue()).intValue();
        int value = ResPreloadOptType.EnableMainNita.getValue();
        if ((iIntValue & value) == value) {
            return true;
        }
        return false;
    }
}

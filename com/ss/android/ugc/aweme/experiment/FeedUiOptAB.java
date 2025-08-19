package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_ui_opt_v2")
/* loaded from: classes21.dex */
public final class FeedUiOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(666));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(665));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(664));

    @JvmStatic
    public static final boolean LIZJ() {
        if (!((Boolean) LIZJ.getValue()).booleanValue() || ((Number) LIZIZ.getValue()).floatValue() == Float.MIN_VALUE) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final float LIZ(float f) {
        if (!LIZJ()) {
            return f;
        }
        return f * (1 - ((Number) LIZIZ.getValue()).floatValue());
    }

    @JvmStatic
    public static final int LIZIZ(int i) {
        if (!LIZJ()) {
            return i;
        }
        return (int) (i * (1 - ((Number) LIZIZ.getValue()).floatValue()));
    }
}

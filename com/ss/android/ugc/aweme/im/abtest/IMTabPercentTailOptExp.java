package com.ss.android.ugc.aweme.im.abtest;

import X.C1857670yKg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("im_percent_tail_opt_exp")
/* loaded from: classes31.dex */
public final class IMTabPercentTailOptExp {

    @Group(isDefault = true, value = "线上")
    public static final C1857670yKg LIZ = new C1857670yKg(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(308));

    public static boolean LIZ() {
        return ((C1857670yKg) LIZIZ.getValue()).LIZIZ();
    }
}

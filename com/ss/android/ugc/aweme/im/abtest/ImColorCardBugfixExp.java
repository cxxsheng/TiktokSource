package com.ss.android.ugc.aweme.im.abtest;

import X.C0MO2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_color_card_bug_fix_exp")
/* loaded from: classes6.dex */
public final class ImColorCardBugfixExp {

    @Group(isDefault = true, value = "线上")
    public static final C0MO2 LIZ = new C0MO2(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(175));

    public static boolean LIZ() {
        return ((C0MO2) LIZIZ.getValue()).LIZIZ();
    }
}

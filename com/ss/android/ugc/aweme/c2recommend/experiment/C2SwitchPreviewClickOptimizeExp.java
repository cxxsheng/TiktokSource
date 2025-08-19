package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C959000axD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("c2_switch_preview_click_opt")
/* loaded from: classes17.dex */
public final class C2SwitchPreviewClickOptimizeExp {

    @Group(isDefault = true, value = "线上")
    public static final C959000axD LIZ = new C959000axD(0, 300, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(397));

    public static boolean LIZ() {
        if (((C959000axD) LIZIZ.getValue()).LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (!LIZ() || ((C959000axD) LIZIZ.getValue()).LIZJ() != 1) {
            return false;
        }
        return true;
    }
}

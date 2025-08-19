package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize;

import X.AbstractC807080VeZ;
import X.C805640VcF;
import X.C814380VqL;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class FeedRightAreaSizeHelper {
    public static final C814380VqL LIZ = new AbstractC807080VeZ() { // from class: X.0VqL
        @Override // X.AbstractC807080VeZ
        public final void LIZIZ(View root) {
            Intrinsics.checkNotNullParameter(root, "root");
            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, root);
            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, null, Float.valueOf(51.0f), 1);
            Float fValueOf = Float.valueOf(3.0f);
            UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, null, null, fValueOf);
            UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, null, null, null, fValueOf);
            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
            UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ);
            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, Float.valueOf(65.0f), null, 2);
            Float fValueOf2 = Float.valueOf(0.0f);
            UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        }

        @Override // X.AbstractC807080VeZ
        public final void LIZJ(View root) {
            Intrinsics.checkNotNullParameter(root, "root");
            View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, root);
            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, null, Float.valueOf(50.0f), 1);
            UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, null, null, Float.valueOf(3.5f));
            UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, null, null, null, Float.valueOf(2.0f));
            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
            UiSizeChangeExtKt.LJIILLIIL(viewLJIIZILJ);
            View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v_3, root);
            UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ2, Float.valueOf(67.0f), null, 2);
            Float fValueOf = Float.valueOf(0.0f);
            UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf, fValueOf, fValueOf, fValueOf);
            UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        }
    };
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(598));

    @JvmStatic
    public static final boolean LIZ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C805640VcF.LIZ(null, new ALambdaS850S0100000_19(booleanRef, 440), null, null);
        return booleanRef.element;
    }
}

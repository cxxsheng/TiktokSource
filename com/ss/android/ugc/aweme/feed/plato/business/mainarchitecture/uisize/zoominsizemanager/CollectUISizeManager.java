package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager;

import X.AbstractC807080VeZ;
import X.C805640VcF;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class CollectUISizeManager extends AbstractC807080VeZ {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        @JvmStatic
        public static float LIZ() {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = 12.0f;
            C805640VcF.LIZ(null, new ALambdaS850S0100000_19(floatRef, 445), null, null);
            return floatRef.element;
        }
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d68, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(65.0f), Float.valueOf(66.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5v, root);
        Float fValueOf2 = Float.valueOf(55.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(5.0f), Float.valueOf(-2.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LIZJ(root, R.id.d5n, fValueOf2, fValueOf2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-9.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d68, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(67.0f), Float.valueOf(64.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5v, root);
        Float fValueOf2 = Float.valueOf(55.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(6.0f), Float.valueOf(-3.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LIZJ(root, R.id.d5n, fValueOf2, fValueOf2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-10.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }
}

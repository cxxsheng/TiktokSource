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
public final class DislikeUISizeManager extends AbstractC807080VeZ {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        @JvmStatic
        public static float LIZ() {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = 12.0f;
            C805640VcF.LIZ(null, new ALambdaS850S0100000_19(floatRef, 448), null, null);
            return floatRef.element;
        }
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f8_, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(65.0f), Float.valueOf(66.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f8u, root);
        Float fValueOf2 = Float.valueOf(34.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf, Float.valueOf(8.0f), fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.f8t, fValueOf2, fValueOf2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f8__res_0x7f0a2c3b, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(2.0f), null, null);
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f8_, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(67.0f), Float.valueOf(64.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f8u, root);
        Float fValueOf2 = Float.valueOf(32.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf, Float.valueOf(8.0f), fValueOf, fValueOf);
        Float fValueOf3 = Float.valueOf(50.0f);
        UiSizeChangeExtKt.LIZJ(root, R.id.f8t, fValueOf3, fValueOf3);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f8__res_0x7f0a2c3b, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(2.0f), null, null);
    }
}

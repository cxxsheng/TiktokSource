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
public final class ReplyUISizeManager extends AbstractC807080VeZ {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        @JvmStatic
        public static int LIZ() {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 12;
            C805640VcF.LIZ(null, new ALambdaS850S0100000_19(intRef, 449), null, null);
            return intRef.element;
        }
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v2w, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(65.0f), Float.valueOf(66.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1q, root);
        Float fValueOf2 = Float.valueOf(34.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(15.5f), Float.valueOf(8.0f), fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ2, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.v2b, fValueOf2, fValueOf2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(2.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.v2w, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(67.0f), Float.valueOf(64.0f), 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1q, root);
        Float fValueOf2 = Float.valueOf(32.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(17.5f), Float.valueOf(8.0f), fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ2, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LIZJ(root, R.id.v2b, fValueOf2, fValueOf2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.v1x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(2.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }
}

package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre;

import X.AbstractC814770Vqy;
import X.C805640VcF;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class CollectPadUISizeManager extends AbstractC814770Vqy {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        @JvmStatic
        public static float LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = 13.0f;
            C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 59), null, null, null);
            return floatRef.element;
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d68, root);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, Float.valueOf(61.0f), null, 2);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5n, root);
        Float fValueOf2 = Float.valueOf(60.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf, Float.valueOf(-4.0f), fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-8.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, Float.valueOf(5.0f));
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d68, root);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, Float.valueOf(61.0f), null, 2);
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5n, root);
        Float fValueOf2 = Float.valueOf(60.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf2, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf, Float.valueOf(-2.0f), fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, root);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, null, Float.valueOf(-11.0f), null, null);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, Float.valueOf(7.0f));
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (from == PadUISizeChangeFrom.VIEW_CREATED) {
            View viewLJIJ = UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.d6d, root));
            UiSizeChangeExtKt.LJIILL(viewLJIJ);
            UiSizeChangeExtKt.LIZ(viewLJIJ);
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 2);
        float f = 1.7f * fLIZJ;
        float f2 = 2;
        float f3 = (f - fLIZJ) / f2;
        float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 5) / f2;
        float fLIZJ3 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 4);
        View viewLJIJ = UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.d68, root));
        Float fValueOf = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIJ, fValueOf, Float.valueOf(fLIZJ2), fValueOf, Float.valueOf(fLIZJ2));
        UiSizeChangeExtKt.LJIILL(viewLJIJ);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.d5n, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(f), Float.valueOf(f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        UiSizeChangeExtKt.LIZ(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5v, root);
        UiSizeChangeExtKt.LJIIL(viewLJIIZILJ2, -2, -2);
        float f4 = -f3;
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(f4), Float.valueOf(f4), Float.valueOf(f4), Float.valueOf(f4 + fLIZJ3));
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LIZ(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.d5x, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf, fValueOf, fValueOf, fValueOf);
    }
}

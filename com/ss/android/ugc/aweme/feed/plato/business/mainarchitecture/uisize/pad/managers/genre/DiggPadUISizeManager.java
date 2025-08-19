package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre;

import X.AbstractC814770Vqy;
import X.C471180ISz;
import X.C805640VcF;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.PadUISizeChangeFrom;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class DiggPadUISizeManager extends AbstractC814770Vqy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final float LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 13.0f;
        C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 61), null, null, null);
        return floatRef.element;
    }

    public static final class Companion {
        @JvmStatic
        public static int LIZ(Context context) {
            float f;
            Intrinsics.checkNotNullParameter(context, "context");
            Ref.FloatRef floatRef = new Ref.FloatRef();
            if (C471180ISz.LIZJ()) {
                f = 60.0f;
            } else {
                f = 66.0f;
            }
            floatRef.element = f;
            C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 62), null, null, null);
            return DimensUtilKt.dp2Px(context, floatRef.element);
        }

        @JvmStatic
        public static int LIZIZ(Context context) {
            float f;
            Intrinsics.checkNotNullParameter(context, "context");
            Ref.FloatRef floatRef = new Ref.FloatRef();
            if (C471180ISz.LIZJ()) {
                f = 36.0f;
            } else {
                f = 50.0f;
            }
            floatRef.element = f;
            C805640VcF.LIZ(new ALambdaS544S0200000_19(floatRef, context, 63), null, null, null);
            return DimensUtilKt.dp2Px(context, floatRef.element);
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f64, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root);
        Float fValueOf2 = Float.valueOf(50.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, fValueOf2, 1.0f);
        Float fValueOf3 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, fValueOf3, fValueOf3, null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ3, fValueOf, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
        View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id.f55, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ4, fValueOf, fValueOf2, 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ4);
        View viewLJIIZILJ5 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, root);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ5, fValueOf3, fValueOf3, fValueOf3, Float.valueOf(7.0f));
        UiSizeChangeExtKt.LJ(viewLJIIZILJ5, fValueOf3, Float.valueOf(-3.0f), fValueOf3, fValueOf3);
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIIJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f64, root);
        Float fValueOf = Float.valueOf(61.0f);
        UiSizeChangeExtKt.LJIIJJI(viewLJIIZILJ, fValueOf, null, 2);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, Float.valueOf(54.0f), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f55, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ3, fValueOf, Float.valueOf(46.0f), 1.0f);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ3);
        View viewLJIIZILJ4 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, root);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ4, fValueOf2, fValueOf2, fValueOf2, Float.valueOf(5.0f));
        UiSizeChangeExtKt.LJ(viewLJIIZILJ4, fValueOf2, Float.valueOf(-4.0f), fValueOf2, fValueOf2);
    }

    @Override // X.AbstractC814770Vqy
    public final void LIZLLL(PadUISizeChangeFrom from, View root) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(root, "root");
        if (from == PadUISizeChangeFrom.VIEW_CREATED) {
            UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.f64, root));
            View viewLJIIL = UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.f55, root), -2, -2);
            UiSizeChangeExtKt.LJIILL(viewLJIIL);
            if (viewLJIIL != null) {
                LayoutParamsExtKt.setLayoutGravity(viewLJIIL, 81);
            }
            UiSizeChangeExtKt.LJIILL(UiSizeChangeExtKt.LJIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.f6p, root)));
        }
    }

    @Override // X.AbstractC814770Vqy
    public final void LJIILIIL(View root, View view, VerticalScale verticalScale) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(verticalScale, "verticalScale");
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Intrinsics.checkNotNullExpressionValue(root.getContext(), "getContext(...)");
        int iLIZLLL = DuxUnitExtensionKt.LIZLLL(context, Companion.LIZIZ(r0));
        float fLIZJ = LargeScreenRightSizeHelper.LIZJ(verticalScale, 5);
        float fLIZJ2 = LargeScreenRightSizeHelper.LIZJ(verticalScale, 4);
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f55, root);
        if (viewLJIIZILJ != null && (viewLJIIZILJ instanceof ViewGroup)) {
            for (View view2 : ViewGroupKt.getChildren((ViewGroup) viewLJIIZILJ)) {
                if (view2 instanceof DiggAnimationViewV2) {
                    Context context2 = root.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Intrinsics.checkNotNullExpressionValue(root.getContext(), "getContext(...)");
                    float fLIZLLL = DuxUnitExtensionKt.LIZLLL(context2, Companion.LIZ(r0));
                    UiSizeChangeExtKt.LJIIJ(view2, Float.valueOf(fLIZLLL), Float.valueOf(fLIZLLL));
                } else {
                    float f = iLIZLLL;
                    UiSizeChangeExtKt.LJIIJ(view2, Float.valueOf(f), Float.valueOf(f));
                }
            }
        }
        float f2 = fLIZJ / 2;
        View viewLJIIL = UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root), -1, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iLIZLLL + f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        UiSizeChangeExtKt.LJ(viewLJIIL, null, null, null, Float.valueOf(fLIZJ2));
        UiSizeChangeExtKt.LJIILL(UiSizeChangeExtKt.LIZ(viewLJIIL));
        View viewLJIIL2 = UiSizeChangeExtKt.LJIIL(UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, root), -2, -2);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIL2, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
        UiSizeChangeExtKt.LJ(viewLJIIL2, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(f2));
    }
}

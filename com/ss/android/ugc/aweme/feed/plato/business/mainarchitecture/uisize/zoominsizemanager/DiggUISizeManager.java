package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager;

import X.AbstractC807080VeZ;
import X.C471180ISz;
import X.C805640VcF;
import android.content.Context;
import android.view.View;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class DiggUISizeManager extends AbstractC807080VeZ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZLLL() {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 12;
        C805640VcF.LIZ(null, new ALambdaS850S0100000_19(intRef, 447), null, null);
        return intRef.element;
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Float] */
        @JvmStatic
        public static int LIZ(Context context) {
            float fFloatValue;
            Intrinsics.checkNotNullParameter(context, "context");
            Ref.FloatRef floatRef = new Ref.FloatRef();
            if (C471180ISz.LIZJ()) {
                fFloatValue = 60.0f;
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Float.valueOf(66.0f);
                }
                fFloatValue = ((Number) callScope.getCallResult().value).floatValue();
            }
            floatRef.element = fFloatValue;
            C805640VcF.LIZ(null, new ALambdaS847S0100000_16(floatRef, 305), null, null);
            return DimensUtilKt.dp2Px(context, floatRef.element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Float] */
        @JvmStatic
        public static int LIZIZ(Context context) {
            float fFloatValue;
            Intrinsics.checkNotNullParameter(context, "context");
            Ref.FloatRef floatRef = new Ref.FloatRef();
            if (C471180ISz.LIZJ()) {
                fFloatValue = 36.0f;
            } else {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Float.valueOf(50.0f);
                }
                fFloatValue = ((Number) callScope.getCallResult().value).floatValue();
            }
            floatRef.element = fFloatValue;
            C805640VcF.LIZ(null, new ALambdaS847S0100000_16(floatRef, 306), null, null);
            return DimensUtilKt.dp2Px(context, floatRef.element);
        }
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f64, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(65.0f), Float.valueOf(66.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, Float.valueOf(3.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root);
        Float fValueOf = Float.valueOf(34.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, fValueOf, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(15.5f), Float.valueOf(8.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LIZJ(root, R.id.f55, fValueOf, fValueOf);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, root);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf2, Float.valueOf(2.0f), fValueOf2, fValueOf2);
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.f64, root);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ, Float.valueOf(67.0f), Float.valueOf(64.0f), 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ, null, Float.valueOf(3.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ);
        View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6f, root);
        Float fValueOf = Float.valueOf(32.0f);
        UiSizeChangeExtKt.LJIILJJIL(viewLJIIZILJ2, fValueOf, fValueOf, 1.0f);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ2, Float.valueOf(17.5f), Float.valueOf(8.0f), null, null);
        UiSizeChangeExtKt.LJIILL(viewLJIIZILJ2);
        UiSizeChangeExtKt.LIZJ(root, R.id.f55, fValueOf, fValueOf);
        View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.f6g, root);
        Float fValueOf2 = Float.valueOf(0.0f);
        UiSizeChangeExtKt.LJIIIIZZ(viewLJIIZILJ3, fValueOf2, fValueOf2, fValueOf2, fValueOf2);
        UiSizeChangeExtKt.LJ(viewLJIIZILJ3, fValueOf2, Float.valueOf(2.0f), fValueOf2, fValueOf2);
    }
}

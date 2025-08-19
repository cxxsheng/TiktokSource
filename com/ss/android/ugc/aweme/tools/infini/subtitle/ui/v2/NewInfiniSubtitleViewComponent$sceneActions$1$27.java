package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C767190TwQ;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$27 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$27(Object obj) {
        super(1, obj, NewInfiniSubtitleViewComponent.class, "scaleDownPreviewTo", "scaleDownPreviewTo(Ljava/lang/Float;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke2(f);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Float f) {
        float fD0;
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiO0 = newInfiniSubtitleViewComponent.O0();
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (f != null) {
            fD0 = f.floatValue();
        } else {
            fD0 = newInfiniSubtitleViewComponent.D0();
        }
        infiniWindowsPreviewApiO0.rL(null, new C767190TwQ(false, fRoundToInt, fD0, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, true, false, null, 245752), true, null);
        newInfiniSubtitleViewComponent.E0().Kv(InfiniGesturesApi.GesturesMode.DEALER_VIEW_ONLY);
    }
}

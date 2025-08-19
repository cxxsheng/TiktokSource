package com.ss.android.ugc.aweme.o.oseekbar.presenter;

import X.InterfaceC1366170lXw;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final /* synthetic */ class OSeekbarPresenter$tryAddDrawers$1$3$1 extends FunctionReferenceImpl implements Function2<MotionEvent, Float, Integer> {
    public OSeekbarPresenter$tryAddDrawers$1$3$1(Object obj) {
        super(2, obj, InterfaceC1366170lXw.class, "mapping", "mapping(Landroid/view/MotionEvent;F)I", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Integer invoke(MotionEvent motionEvent, Float f) {
        return invoke(motionEvent, f.floatValue());
    }

    public final Integer invoke(MotionEvent p0, float f) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Integer.valueOf(((InterfaceC1366170lXw) this.receiver).LIZIZ(f, p0));
    }
}

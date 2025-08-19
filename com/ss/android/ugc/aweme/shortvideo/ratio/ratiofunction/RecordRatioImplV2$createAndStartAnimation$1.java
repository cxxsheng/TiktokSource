package com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction;

import X.C695360R9f;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordRatioImplV2$createAndStartAnimation$1 extends FunctionReferenceImpl implements Function6<C695360R9f, C695360R9f, Float, Integer, Integer, Float, Unit> {
    public RecordRatioImplV2$createAndStartAnimation$1(Object obj) {
        super(6, obj, RecordRatioImplV2.class, "onAnimateProgress", "onAnimateProgress(Lcom/ss/android/ugc/aweme/shortvideo/record/MaskViewData;Lcom/ss/android/ugc/aweme/shortvideo/record/MaskViewData;FIIF)V", 0);
    }

    public final void invoke(C695360R9f c695360R9f, C695360R9f p1, float f, int i, int i2, float f2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((RecordRatioImplV2) this.receiver).LJIL(c695360R9f, p1, f, i, i2, f2);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Unit invoke(C695360R9f c695360R9f, C695360R9f c695360R9f2, Float f, Integer num, Integer num2, Float f2) {
        invoke(c695360R9f, c695360R9f2, f.floatValue(), num.intValue(), num2.intValue(), f2.floatValue());
        return Unit.INSTANCE;
    }
}

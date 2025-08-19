package com.ss.android.ugc.aweme.ecommerce.im.edit.preview;

import X.C717580Ryb;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ECommerceIMPreviewComponent$scaleHelper$2$1 extends FunctionReferenceImpl implements Function3<Float, Float, Float, Unit> {
    public ECommerceIMPreviewComponent$scaleHelper$2$1(Object obj) {
        super(3, obj, C717580Ryb.class, "scaleAnimLayouts", "scaleAnimLayouts(FFF)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2, Float f3) {
        invoke(f.floatValue(), f2.floatValue(), f3.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2, float f3) {
        ((C717580Ryb) this.receiver).p2.LJI(new Triple<>(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
    }
}

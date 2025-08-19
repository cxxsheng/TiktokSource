package com.ss.android.ugc.aweme.ecommerce.edit.preview;

import X.C717570Rya;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ECommercePreviewComponent$scaleHelper$2$2 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public ECommercePreviewComponent$scaleHelper$2$2(Object obj) {
        super(1, obj, C717570Rya.class, "scaleAnimLayoutsSimple", "scaleAnimLayoutsSimple(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((C717570Rya) this.receiver).u2.LJI(new Pair<>(Float.valueOf(f), 300L));
    }
}

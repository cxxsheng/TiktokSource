package com.ss.android.ugc.aweme.ecommerce.im.edit.preview;

import X.C717580Ryb;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class ECommerceIMPreviewComponent$scaleHelper$2$2 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public ECommerceIMPreviewComponent$scaleHelper$2$2(Object obj) {
        super(1, obj, C717580Ryb.class, "scaleAnimLayoutsSimple", "scaleAnimLayoutsSimple(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((C717580Ryb) this.receiver).u2.LJI(new Pair<>(Float.valueOf(f), 300L));
    }
}

package com.bytedance.creativex.mediaimport.repository.internal.publisher;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class DefaultMaterialPublisher$actualIterate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public DefaultMaterialPublisher$actualIterate$1(Object obj) {
        super(0, obj, DefaultMaterialPublisher.class, "actualIterate", "actualIterate()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((DefaultMaterialPublisher) this.receiver).LIZIZ();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}

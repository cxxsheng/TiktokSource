package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public /* synthetic */ class CollectController$bindView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public CollectController$bindView$1(Object obj) {
        super(0, obj, CollectController.class, "onClickCollectView", "onClickCollectView()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CollectController collectController = (CollectController) this.receiver;
        Function2<? super Function1<? super T, Unit>, ? super Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>, Unit> function2 = collectController.LIZIZ;
        if (function2 != 0) {
            function2.invoke(new ALambdaS912S0100000_28(collectController, (CollectController<InterfaceC1340790kt0, InterfaceC1340780ksz>) 314), new CollectController$onClickCollectView$2(collectController));
        }
    }
}

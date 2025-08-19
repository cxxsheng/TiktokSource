package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final /* synthetic */ class CollectController$onClickCollectView$2 extends FunctionReferenceImpl implements Function2<Integer, Function1<? super Context, ? extends Unit>, Unit> {
    public CollectController$onClickCollectView$2(Object obj) {
        super(2, obj, CollectController.class, "dealCheckAllowFail", "dealCheckAllowFail(ILkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Function1<? super Context, ? extends Unit> function1) {
        invoke(num.intValue(), (Function1<? super Context, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Function1<? super Context, Unit> p1) {
        Context context;
        Intrinsics.checkNotNullParameter(p1, "p1");
        CollectController collectController = (CollectController) this.receiver;
        collectController.getClass();
        V v = collectController.LIZJ;
        if (v != 0 && (context = v.context()) != null) {
            p1.invoke(context);
        }
    }
}

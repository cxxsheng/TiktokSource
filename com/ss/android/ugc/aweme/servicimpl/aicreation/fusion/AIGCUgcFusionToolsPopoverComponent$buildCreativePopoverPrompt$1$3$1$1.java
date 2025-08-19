package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C1385900m3l;
import X.C824040WEd;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public /* synthetic */ class AIGCUgcFusionToolsPopoverComponent$buildCreativePopoverPrompt$1$3$1$1 extends FunctionReferenceImpl implements Function1<Function1<? super C1385900m3l, ? extends Unit>, Unit> {
    public AIGCUgcFusionToolsPopoverComponent$buildCreativePopoverPrompt$1$3$1$1(Object obj) {
        super(1, obj, C824040WEd.class, "itemConfig", "itemConfig(Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super C1385900m3l, ? extends Unit> function1) {
        invoke2((Function1<? super C1385900m3l, Unit>) function1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Function1<? super C1385900m3l, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C824040WEd c824040WEd = (C824040WEd) this.receiver;
        c824040WEd.getClass();
        C1385900m3l c1385900m3l = new C1385900m3l(null);
        p0.invoke(c1385900m3l);
        ((ArrayList) c824040WEd.LIZ.b).add(c1385900m3l);
    }
}

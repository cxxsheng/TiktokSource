package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.InterfaceC2247311Cqs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final /* synthetic */ class IMGreetCardView$initAwemeRecyclerView$1$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public IMGreetCardView$initAwemeRecyclerView$1$2$1(Object obj) {
        super(1, obj, InterfaceC2247311Cqs.class, "onCardLongPress", "onCardLongPress(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InterfaceC2247311Cqs) this.receiver).LIZIZ(p0);
    }
}

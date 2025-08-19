package com.bytedance.locallife.tempo2.view.span;

import X.C1872490yia;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class NetworkImageSpan$uri$1$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public NetworkImageSpan$uri$1$2(Object obj) {
        super(1, obj, C1872490yia.class, "failed", "failed(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        Function1<? super Throwable, Unit> function1;
        C1872490yia c1872490yia = (C1872490yia) this.receiver;
        NetworkImageSpan networkImageSpan = c1872490yia.LIZIZ.get();
        if (networkImageSpan != null && c1872490yia.LIZ == networkImageSpan.k.get() && (function1 = networkImageSpan.j) != null) {
            function1.invoke(th);
        }
    }
}

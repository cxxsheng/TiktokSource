package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public final /* synthetic */ class ServerPaidDataMessageChannel$await$2$disposable$1 extends FunctionReferenceImpl implements Function1<Object, Unit> {
    public ServerPaidDataMessageChannel$await$2$disposable$1(Object obj) {
        super(1, obj, ContinuationKt.class, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke2(obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Object obj) {
        Continuation continuation = (Continuation) this.receiver;
        Result.m1866constructorimpl(obj);
        continuation.resumeWith(obj);
    }
}

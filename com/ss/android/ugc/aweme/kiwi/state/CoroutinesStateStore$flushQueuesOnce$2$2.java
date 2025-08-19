package com.ss.android.ugc.aweme.kiwi.state;

import X.C374090Eeq;
import X.InterfaceC374080Eep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.CoroutinesStateStore$flushQueuesOnce$2$2", f = "CoroutinesStateStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CoroutinesStateStore$flushQueuesOnce$2$2 extends SuspendLambda implements Function2<Function1<InterfaceC374080Eep, ? extends Unit>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C374090Eeq<InterfaceC374080Eep> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesStateStore$flushQueuesOnce$2$2(C374090Eeq<InterfaceC374080Eep> c374090Eeq, Continuation<? super CoroutinesStateStore$flushQueuesOnce$2$2> continuation) {
        super(2, continuation);
        this.this$0 = c374090Eeq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesStateStore$flushQueuesOnce$2$2 coroutinesStateStore$flushQueuesOnce$2$2 = new CoroutinesStateStore$flushQueuesOnce$2$2(this.this$0, continuation);
        coroutinesStateStore$flushQueuesOnce$2$2.L$0 = obj;
        return coroutinesStateStore$flushQueuesOnce$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Function1<InterfaceC374080Eep, ? extends Unit> function1, Continuation<? super Unit> continuation) {
        return invoke2((Function1<InterfaceC374080Eep, Unit>) function1, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Function1<InterfaceC374080Eep, Unit> function1, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((Function1) this.L$0).invoke(this.this$0.LJFF);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

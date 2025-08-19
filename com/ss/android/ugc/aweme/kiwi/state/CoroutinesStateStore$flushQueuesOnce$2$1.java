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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.CoroutinesStateStore$flushQueuesOnce$2$1", f = "CoroutinesStateStore.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CoroutinesStateStore$flushQueuesOnce$2$1 extends SuspendLambda implements Function2<Function1<InterfaceC374080Eep, InterfaceC374080Eep>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C374090Eeq<InterfaceC374080Eep> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesStateStore$flushQueuesOnce$2$1(C374090Eeq<InterfaceC374080Eep> c374090Eeq, Continuation<? super CoroutinesStateStore$flushQueuesOnce$2$1> continuation) {
        super(2, continuation);
        this.this$0 = c374090Eeq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesStateStore$flushQueuesOnce$2$1 coroutinesStateStore$flushQueuesOnce$2$1 = new CoroutinesStateStore$flushQueuesOnce$2$1(this.this$0, continuation);
        coroutinesStateStore$flushQueuesOnce$2$1.L$0 = obj;
        return coroutinesStateStore$flushQueuesOnce$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1<InterfaceC374080Eep, InterfaceC374080Eep> function1, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            S s = (S) ((Function1) this.L$0).invoke(this.this$0.LJFF);
            if (!Intrinsics.areEqual(s, this.this$0.LJFF)) {
                C374090Eeq<InterfaceC374080Eep> c374090Eeq = this.this$0;
                c374090Eeq.getClass();
                Intrinsics.checkNotNullParameter(s, "<set-?>");
                c374090Eeq.LJFF = s;
                FlowCollector flowCollector = this.this$0.LJ;
                this.label = 1;
                if (flowCollector.emit(s, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.selects.SelectImplementation;

@DebugMetadata(c = "com.ss.android.ugc.aweme.kiwi.state.CoroutinesStateStore$setupTriggerFlushQueues$1", f = "CoroutinesStateStore.kt", i = {0}, l = {65}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class CoroutinesStateStore$setupTriggerFlushQueues$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C374090Eeq<InterfaceC374080Eep> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutinesStateStore$setupTriggerFlushQueues$1(C374090Eeq<InterfaceC374080Eep> c374090Eeq, Continuation<? super CoroutinesStateStore$setupTriggerFlushQueues$1> continuation) {
        super(2, continuation);
        this.this$0 = c374090Eeq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CoroutinesStateStore$setupTriggerFlushQueues$1 coroutinesStateStore$setupTriggerFlushQueues$1 = new CoroutinesStateStore$setupTriggerFlushQueues$1(this.this$0, continuation);
        coroutinesStateStore$setupTriggerFlushQueues$1.L$0 = obj;
        return coroutinesStateStore$setupTriggerFlushQueues$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
        }
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            C374090Eeq<InterfaceC374080Eep> c374090Eeq = this.this$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            c374090Eeq.getClass();
            SelectImplementation selectImplementation = new SelectImplementation(getContext());
            selectImplementation.invoke(c374090Eeq.LIZJ.getOnReceive(), new CoroutinesStateStore$flushQueuesOnce$2$1(c374090Eeq, null));
            selectImplementation.invoke(c374090Eeq.LIZLLL.getOnReceive(), new CoroutinesStateStore$flushQueuesOnce$2$2(c374090Eeq, null));
            Object objDoSelect = selectImplementation.doSelect(this);
            if (objDoSelect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objDoSelect = Unit.INSTANCE;
            }
            if (objDoSelect == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

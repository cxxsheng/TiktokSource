package com.bytedance.kmp.live.klivedataflow;

import X.C969090bDU;
import X.InterfaceC374330EfE;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.klivedataflow.KLiveDataFlow$observe$job$1", f = "KLiveDataFlow.kt", i = {}, l = {218, 224}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KLiveDataFlow$observe$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC374330EfE<T> $kmpLiveObserver;
    public final /* synthetic */ C969090bDU<T> $liveDataFlowJob;
    public final /* synthetic */ Boolean $sticky;
    public int label;
    public final /* synthetic */ KLiveDataFlow<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KLiveDataFlow$observe$job$1(KLiveDataFlow<T> kLiveDataFlow, Boolean bool, C969090bDU<T> c969090bDU, InterfaceC374330EfE<T> interfaceC374330EfE, Continuation<? super KLiveDataFlow$observe$job$1> continuation) {
        super(2, continuation);
        this.this$0 = kLiveDataFlow;
        this.$sticky = bool;
        this.$liveDataFlowJob = c969090bDU;
        this.$kmpLiveObserver = interfaceC374330EfE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KLiveDataFlow$observe$job$1(this.this$0, this.$sticky, this.$liveDataFlowJob, this.$kmpLiveObserver, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SharedFlow sharedFlow = this.this$0.LIZ;
        Boolean bool = this.$sticky;
        final C969090bDU<T> c969090bDU = this.$liveDataFlowJob;
        final InterfaceC374330EfE<T> interfaceC374330EfE = this.$kmpLiveObserver;
        if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
            Flow flowDrop = FlowKt.drop(sharedFlow, 1);
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EfC
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(T t2, Continuation<? super Unit> continuation) {
                    if (c969090bDU.LJ.invoke(t2).booleanValue()) {
                        interfaceC374330EfE.onChanged(t2);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDrop.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        FlowCollector flowCollector2 = new FlowCollector() { // from class: X.0EfD
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(T t2, Continuation<? super Unit> continuation) {
                if (c969090bDU.LJ.invoke(t2).booleanValue()) {
                    interfaceC374330EfE.onChanged(t2);
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (sharedFlow.collect(flowCollector2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}

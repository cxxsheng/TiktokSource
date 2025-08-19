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
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.bytedance.kmp.live.klivedataflow.KLiveDataFlow$observeForever$job$1", f = "KLiveDataFlow.kt", i = {}, l = {263, 271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KLiveDataFlow$observeForever$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C969090bDU<Object> $liveDataFlowJob;
    public final /* synthetic */ InterfaceC374330EfE<Object> $observer;
    public final /* synthetic */ Boolean $sticky;
    public int label;
    public final /* synthetic */ KLiveDataFlow<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KLiveDataFlow$observeForever$job$1(KLiveDataFlow<Object> kLiveDataFlow, Boolean bool, C969090bDU<Object> c969090bDU, InterfaceC374330EfE<Object> interfaceC374330EfE, Continuation<? super KLiveDataFlow$observeForever$job$1> continuation) {
        super(2, continuation);
        this.this$0 = kLiveDataFlow;
        this.$sticky = bool;
        this.$liveDataFlowJob = c969090bDU;
        this.$observer = interfaceC374330EfE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KLiveDataFlow$observeForever$job$1(this.this$0, this.$sticky, this.$liveDataFlowJob, this.$observer, continuation);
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
        MutableSharedFlow<Object> mutableSharedFlow = this.this$0.LIZ;
        Boolean bool = this.$sticky;
        final C969090bDU<Object> c969090bDU = this.$liveDataFlowJob;
        final InterfaceC374330EfE<Object> interfaceC374330EfE = this.$observer;
        if (!Intrinsics.areEqual(bool, Boxing.boxBoolean(true))) {
            Flow flowDrop = FlowKt.drop(mutableSharedFlow, 1);
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EfF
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
        FlowCollector<? super Object> flowCollector2 = new FlowCollector() { // from class: X.0EfG
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(T t2, Continuation<? super Unit> continuation) {
                if (c969090bDU.LJ.invoke(t2).booleanValue()) {
                    interfaceC374330EfE.onChanged(t2);
                }
                return Unit.INSTANCE;
            }
        };
        this.label = 2;
        if (mutableSharedFlow.collect(flowCollector2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new KotlinNothingValueException();
    }
}

package com.bytedance.ies.ezviewmodel.list;

import X.InterfaceC850150XGo;
import Y.AObjectS311S0100000_20;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.bytedance.ies.ezviewmodel.list.EzListViewModel$paging$2$1", f = "EzListViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class EzListViewModel$paging$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC850150XGo<Key, Value> $p;
    public int label;
    public final /* synthetic */ EzListViewModel<Key, Value> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EzListViewModel$paging$2$1(InterfaceC850150XGo<Key, Value> interfaceC850150XGo, EzListViewModel<Key, Value> ezListViewModel, Continuation<? super EzListViewModel$paging$2$1> continuation) {
        super(2, continuation);
        this.$p = interfaceC850150XGo;
        this.this$0 = ezListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EzListViewModel$paging$2$1(this.$p, this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableSharedFlow flow = this.$p.getFlow();
            final EzListViewModel<Key, Value> ezListViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0X7h
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ezListViewModel.setState(new AObjectS311S0100000_20((EzPagingEvent) obj2, 0));
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}

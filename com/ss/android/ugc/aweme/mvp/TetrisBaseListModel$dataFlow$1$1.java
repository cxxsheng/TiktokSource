package com.ss.android.ugc.aweme.mvp;

import X.C1020750cYo;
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
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$dataFlow$1$1", f = "TetrisBaseListModel.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class TetrisBaseListModel$dataFlow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MutableSharedFlow<C1020750cYo<DATA>> $this_apply;
    public int label;
    public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TetrisBaseListModel$dataFlow$1$1(MutableSharedFlow<C1020750cYo<DATA>> mutableSharedFlow, TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> tetrisBaseListModel, Continuation<? super TetrisBaseListModel$dataFlow$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = mutableSharedFlow;
        this.this$0 = tetrisBaseListModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TetrisBaseListModel$dataFlow$1$1(this.$this_apply, this.this$0, continuation);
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
            SharedFlow sharedFlow = this.$this_apply;
            final TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> tetrisBaseListModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0cYC
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objLJJ = tetrisBaseListModel.LJJ((C1020750cYo) obj2, continuation);
                    if (objLJJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return Unit.INSTANCE;
                    }
                    return objLJJ;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}

package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import X.C0FSV;
import X.C394640FSp;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatStickTopBlock$bindItemView$1", f = "SingleChatStickTopBlock.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleChatStickTopBlock$bindItemView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SingleChatStickTopBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatStickTopBlock$bindItemView$1(SingleChatStickTopBlock singleChatStickTopBlock, Continuation<? super SingleChatStickTopBlock$bindItemView$1> continuation) {
        super(2, continuation);
        this.this$0 = singleChatStickTopBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatStickTopBlock$bindItemView$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ;
        MutableSharedFlow mutableSharedFlowLJIIIIZZ;
        Flow flowFilterNotNull;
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
            C394640FSp c394640FSp = this.this$0.d;
            if (c394640FSp != null) {
                objLIZ = c394640FSp.LIZ(C0FSV.class);
            } else {
                objLIZ = null;
            }
            C0FSV c0fsv = (C0FSV) objLIZ;
            if (c0fsv != null && (mutableSharedFlowLJIIIIZZ = c0fsv.LJIIIIZZ()) != null && (flowFilterNotNull = FlowKt.filterNotNull(mutableSharedFlowLJIIIIZZ)) != null) {
                final SingleChatStickTopBlock singleChatStickTopBlock = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0FSe
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        singleChatStickTopBlock.LJJJI();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowFilterNotNull.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}

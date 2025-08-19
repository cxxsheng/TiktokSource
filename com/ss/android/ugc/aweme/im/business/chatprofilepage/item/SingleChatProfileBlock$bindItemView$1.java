package com.ss.android.ugc.aweme.im.business.chatprofilepage.item;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatprofilepage.item.SingleChatProfileBlock$bindItemView$1", f = "SingleChatProfileBlock.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SingleChatProfileBlock$bindItemView$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SingleChatProfileBlock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatProfileBlock$bindItemView$1(SingleChatProfileBlock singleChatProfileBlock, Continuation<? super SingleChatProfileBlock$bindItemView$1> continuation) {
        super(2, continuation);
        this.this$0 = singleChatProfileBlock;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatProfileBlock$bindItemView$1(this.this$0, continuation);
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
            final SingleChatProfileBlock singleChatProfileBlock = this.this$0;
            MutableSharedFlow<IMUser> mutableSharedFlow = singleChatProfileBlock.v;
            FlowCollector<? super IMUser> flowCollector = new FlowCollector() { // from class: X.0EYT
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    singleChatProfileBlock.LJJIJLIJ((IMUser) obj2);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}

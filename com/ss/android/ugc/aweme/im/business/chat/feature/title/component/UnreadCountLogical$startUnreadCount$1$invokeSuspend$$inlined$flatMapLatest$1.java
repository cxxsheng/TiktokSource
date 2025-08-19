package com.ss.android.ugc.aweme.im.business.chat.feature.title.component;

import X.AbstractC1721230umc;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1", f = "UnreadCountUI.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, AbstractC1721230umc, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ UnreadCountLogical this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation, UnreadCountLogical unreadCountLogical) {
        super(3, continuation);
        this.this$0 = unreadCountLogical;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Integer> flowCollector, AbstractC1721230umc abstractC1721230umc, Continuation<? super Unit> continuation) {
        UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1 unreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1 = new UnreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1(continuation, this.this$0);
        unreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = flowCollector;
        unreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = abstractC1721230umc;
        return unreadCountLogical$startUnreadCount$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow<Integer> unreadCountFlow;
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
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            if (((AbstractC1721230umc) this.L$1).LIZ()) {
                unreadCountFlow = FlowKt.flow(new UnreadCountLogical$startUnreadCount$1$1$1(null));
            } else {
                unreadCountFlow = this.this$0.getUnreadCountFlow();
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, unreadCountFlow, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

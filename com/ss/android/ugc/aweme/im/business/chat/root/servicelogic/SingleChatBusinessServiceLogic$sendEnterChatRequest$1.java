package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.abtest.ImEnterChatStayDurationSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleChatBusinessServiceLogic$sendEnterChatRequest$1", f = "SingleChatBusinessServiceLogic.kt", i = {0}, l = {320}, m = "invokeSuspend", n = {"delayTimeSec"}, s = {"J$0"})
/* loaded from: classes17.dex */
public final class SingleChatBusinessServiceLogic$sendEnterChatRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public long J$0;
    public int label;
    public final /* synthetic */ SingleChatBusinessServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatBusinessServiceLogic$sendEnterChatRequest$1(SingleChatBusinessServiceLogic singleChatBusinessServiceLogic, Conversation conversation, Continuation<? super SingleChatBusinessServiceLogic$sendEnterChatRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = singleChatBusinessServiceLogic;
        this.$conversation = conversation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleChatBusinessServiceLogic$sendEnterChatRequest$1(this.this$0, this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jLongValue = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jLongValue = ((Number) ImEnterChatStayDurationSettings.LIZ.getValue()).longValue();
            this.J$0 = jLongValue;
            this.label = 1;
            if (DelayKt.delay(1000 * jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        SingleChatBusinessServiceLogic singleChatBusinessServiceLogic = this.this$0;
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) singleChatBusinessServiceLogic.f10518m.getValue(singleChatBusinessServiceLogic, SingleChatBusinessServiceLogic.r[1]);
        if (absEnterChatRequestServiceLogic != null) {
            absEnterChatRequestServiceLogic.LJIJI(this.$conversation, 3, this.this$0.LJIJI(), null, null, Boxing.boxLong(jLongValue), Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}

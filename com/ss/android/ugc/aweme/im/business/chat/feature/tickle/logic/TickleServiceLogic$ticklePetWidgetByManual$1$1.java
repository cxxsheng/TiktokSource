package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import com.bytedance.im.core.model.Conversation;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$ticklePetWidgetByManual$1$1", f = "TickleServiceLogic.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TickleServiceLogic$ticklePetWidgetByManual$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $botUid;
    public int label;
    public final /* synthetic */ TickleServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic$ticklePetWidgetByManual$1$1(TickleServiceLogic tickleServiceLogic, long j, Continuation<? super TickleServiceLogic$ticklePetWidgetByManual$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tickleServiceLogic;
        this.$botUid = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleServiceLogic$ticklePetWidgetByManual$1$1(this.this$0, this.$botUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lBoxLong;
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
            TickleServiceLogic tickleServiceLogic = this.this$0;
            long j = this.$botUid;
            Conversation conversation = tickleServiceLogic.e;
            if (conversation != null) {
                lBoxLong = Boxing.boxLong(conversation.getConversationShortId());
            } else {
                lBoxLong = null;
            }
            Intrinsics.checkNotNull(lBoxLong);
            long jLongValue = lBoxLong.longValue();
            this.label = 1;
            if (tickleServiceLogic.LJIJJ(j, jLongValue, "2", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

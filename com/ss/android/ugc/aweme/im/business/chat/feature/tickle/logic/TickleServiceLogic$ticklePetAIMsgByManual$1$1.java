package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$ticklePetAIMsgByManual$1$1", f = "TickleServiceLogic.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TickleServiceLogic$ticklePetAIMsgByManual$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public int label;
    public final /* synthetic */ TickleServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic$ticklePetAIMsgByManual$1$1(TickleServiceLogic tickleServiceLogic, Message message, Continuation<? super TickleServiceLogic$ticklePetAIMsgByManual$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tickleServiceLogic;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleServiceLogic$ticklePetAIMsgByManual$1$1(this.this$0, this.$message, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            TickleServiceLogic tickleServiceLogic = this.this$0;
            long sender = this.$message.getSender();
            long conversationShortId = this.$message.getConversationShortId();
            this.label = 1;
            if (tickleServiceLogic.LJIJJ(sender, conversationShortId, ProfileManager.VERSION, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$sendAIProcessRequest$1$1", f = "AICreationQueueInfoActivity.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$sendAIProcessRequest$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ AiProfileTaskResponse $fakeResponse;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$sendAIProcessRequest$1$1(AICreationQueueInfoActivity aICreationQueueInfoActivity, AiProfileTaskResponse aiProfileTaskResponse, Effect effect, Continuation<? super AICreationQueueInfoActivity$sendAIProcessRequest$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aICreationQueueInfoActivity;
        this.$fakeResponse = aiProfileTaskResponse;
        this.$effect = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$sendAIProcessRequest$1$1(this.this$0, this.$fakeResponse, this.$effect, continuation);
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
            AICreationQueueInfoActivity aICreationQueueInfoActivity = this.this$0;
            AiProfileTaskResponse aiProfileTaskResponse = this.$fakeResponse;
            Effect effect = this.$effect;
            this.label = 1;
            if (aICreationQueueInfoActivity.c4(aiProfileTaskResponse, effect, null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

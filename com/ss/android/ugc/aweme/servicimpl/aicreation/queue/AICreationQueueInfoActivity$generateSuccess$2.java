package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$generateSuccess$2", f = "AICreationQueueInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$generateSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $serverWaitingTip;
    public final /* synthetic */ boolean $shouldMob;
    public final /* synthetic */ long $waitingTimeMs;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$generateSuccess$2(AICreationQueueInfoActivity aICreationQueueInfoActivity, long j, boolean z, String str, Continuation<? super AICreationQueueInfoActivity$generateSuccess$2> continuation) {
        super(2, continuation);
        this.this$0 = aICreationQueueInfoActivity;
        this.$waitingTimeMs = j;
        this.$shouldMob = z;
        this.$serverWaitingTip = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$generateSuccess$2(this.this$0, this.$waitingTimeMs, this.$shouldMob, this.$serverWaitingTip, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AICreationQueueDialog aICreationQueueDialog = this.this$0.a;
            if (aICreationQueueDialog != null) {
                QueueState queueState = QueueState.Success;
                String str = this.$serverWaitingTip;
                queueState.setCode("0");
                queueState.setDescription(str);
                aICreationQueueDialog.setQueueState(queueState, Boxing.boxLong(this.$waitingTimeMs), this.$shouldMob);
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

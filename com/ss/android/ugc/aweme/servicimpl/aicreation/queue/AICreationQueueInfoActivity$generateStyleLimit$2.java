package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueDialog;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$generateStyleLimit$2", f = "AICreationQueueInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$generateStyleLimit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $code;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ boolean $shouldMob;
    public final /* synthetic */ String $toast;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$generateStyleLimit$2(AICreationQueueInfoActivity aICreationQueueInfoActivity, String str, boolean z, Integer num, String str2, Continuation<? super AICreationQueueInfoActivity$generateStyleLimit$2> continuation) {
        super(2, continuation);
        this.this$0 = aICreationQueueInfoActivity;
        this.$toast = str;
        this.$shouldMob = z;
        this.$code = num;
        this.$errorMsg = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationQueueInfoActivity$generateStyleLimit$2(this.this$0, this.$toast, this.$shouldMob, this.$code, this.$errorMsg, continuation);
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
            String string = null;
            if (aICreationQueueDialog == null) {
                return null;
            }
            QueueState queueState = QueueState.CountLimit;
            Integer num = this.$code;
            String str = this.$errorMsg;
            if (num != null) {
                string = num.toString();
            }
            queueState.setCode(string);
            queueState.setDescription(str);
            aICreationQueueDialog.setQueueState(queueState, this.$toast, this.$shouldMob);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

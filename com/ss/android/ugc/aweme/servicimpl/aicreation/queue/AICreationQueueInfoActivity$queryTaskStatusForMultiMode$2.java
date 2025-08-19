package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C0GEN;
import X.C0GGF;
import X.C1G59;
import X.C2268221DjV;
import X.C416440GEl;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.port.in.common.AigcQuerySource;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2", f = "AICreationQueueInfoActivity.kt", i = {}, l = {1025}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0GEN>, Object> {
    public final /* synthetic */ String $taskId;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AICreationQueueInfoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2(String str, AICreationQueueInfoActivity aICreationQueueInfoActivity, Continuation<? super AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.this$0 = aICreationQueueInfoActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2 aICreationQueueInfoActivity$queryTaskStatusForMultiMode$2 = new AICreationQueueInfoActivity$queryTaskStatusForMultiMode$2(this.$taskId, this.this$0, continuation);
        aICreationQueueInfoActivity$queryTaskStatusForMultiMode$2.L$0 = obj;
        return aICreationQueueInfoActivity$queryTaskStatusForMultiMode$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0GEN> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        AICreationTaskInfo aICreationTaskInfo;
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
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null && (aICreationTaskInfo = iAICreationQueueServiceAiCreationQueueService.getAICreationTaskInfo(this.$taskId)) != null) {
                C0GGF c0ggfLIZIZ = C2268221DjV.LIZ().LJIIIIZZ().LIZIZ();
                String value = AigcQuerySource.EDIT_PAGE.getValue();
                this.label = 1;
                obj = c0ggfLIZIZ.LIZJ(aICreationTaskInfo, value, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.this$0.getClass();
                C1G59.LJIILJJIL(C416440GEl.LIZIZ, "AICreationQueueActivity", "[queryTaskStatus] no taskInfo");
                return new C0GEN(false, null);
            }
        }
        return obj;
    }
}

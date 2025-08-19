package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.RetryManager;
import kotlin.Lazy;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.submit.AIGCSubmitTaskManager$onAIGCProcessResponse$2", f = "AIGCSubmitTaskManager.kt", i = {}, l = {338, 346}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCSubmitTaskManager$onAIGCProcessResponse$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<AICreationTaskInfo> $aiCreationTaskInfo;
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ EditPageSlideEffectMobModel $editSlideModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSubmitTaskManager$onAIGCProcessResponse$2(AwemeDraft awemeDraft, EditPageSlideEffectMobModel editPageSlideEffectMobModel, Ref.ObjectRef<AICreationTaskInfo> objectRef, Continuation<? super AIGCSubmitTaskManager$onAIGCProcessResponse$2> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$editSlideModel = editPageSlideEffectMobModel;
        this.$aiCreationTaskInfo = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCSubmitTaskManager$onAIGCProcessResponse$2(this.$draft, this.$editSlideModel, this.$aiCreationTaskInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            Lazy lazy = RetryManager.LIZ;
            AIProcessResultForRetryHandler aIProcessResultForRetryHandler = AIProcessResultForRetryHandler.LIZ;
            String strLJJIII = this.$draft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.$editSlideModel;
            AICreationTaskInfo aICreationTaskInfo = this.$aiCreationTaskInfo.element;
            this.label = 1;
            if (!AIGCRetryConfig.LIZ()) {
                objLIZLLL = Boxing.boxBoolean(false);
            } else {
                objLIZLLL = aIProcessResultForRetryHandler.LIZLLL(strLJJIII, editPageSlideEffectMobModel, aICreationTaskInfo, this);
            }
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        boolean zBooleanValue = ((Boolean) objLIZLLL).booleanValue();
        AIGCSubmitTaskManager aIGCSubmitTaskManager = AIGCSubmitTaskManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDraft, isRetryHandled: ");
        sb.append(zBooleanValue);
        String strRelease = StringBuilderCache.release(sb);
        aIGCSubmitTaskManager.getClass();
        AIGCSubmitTaskManager.LJI(strRelease);
        if (!zBooleanValue && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            AICreationTaskInfo aICreationTaskInfo2 = this.$aiCreationTaskInfo.element;
            String strLJJIII2 = this.$draft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
            String savePath = this.$aiCreationTaskInfo.element.getSavePath();
            this.label = 2;
            if (iAICreationQueueServiceAiCreationQueueService.updateDraft(aICreationTaskInfo2, strLJJIII2, 1, savePath, null, null, null, null, null, null, null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

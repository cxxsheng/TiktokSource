package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler$replaceDraftAndTask$2", f = "AIProcessResultForRetryHandler.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProcessResultForRetryHandler$replaceDraftAndTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AwemeDraft>, Object> {
    public final /* synthetic */ IAICreationQueueService $aiCreationQueueService;
    public final /* synthetic */ AICreationTaskInfo $aiCreationTaskInfo;
    public final /* synthetic */ String $draftId;
    public final /* synthetic */ String $failedTaskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProcessResultForRetryHandler$replaceDraftAndTask$2(IAICreationQueueService iAICreationQueueService, String str, AICreationTaskInfo aICreationTaskInfo, String str2, Continuation<? super AIProcessResultForRetryHandler$replaceDraftAndTask$2> continuation) {
        super(2, continuation);
        this.$aiCreationQueueService = iAICreationQueueService;
        this.$failedTaskId = str;
        this.$aiCreationTaskInfo = aICreationTaskInfo;
        this.$draftId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProcessResultForRetryHandler$replaceDraftAndTask$2(this.$aiCreationQueueService, this.$failedTaskId, this.$aiCreationTaskInfo, this.$draftId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AwemeDraft> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objUpdateDraft = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objUpdateDraft);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objUpdateDraft);
            this.$aiCreationQueueService.clearTaskInfo(CollectionsKt__CollectionsJVMKt.listOf(this.$failedTaskId));
            this.$aiCreationQueueService.updateTaskInfoStatus(CollectionsKt__CollectionsJVMKt.listOf(this.$aiCreationTaskInfo));
            IAICreationQueueService iAICreationQueueService = this.$aiCreationQueueService;
            AICreationTaskInfo aICreationTaskInfo = this.$aiCreationTaskInfo;
            String str = this.$draftId;
            String savePath = aICreationTaskInfo.getSavePath();
            this.label = 1;
            objUpdateDraft = iAICreationQueueService.updateDraft(aICreationTaskInfo, str, 1, savePath, null, null, null, null, null, null, null, this);
            if (objUpdateDraft == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objUpdateDraft;
    }
}

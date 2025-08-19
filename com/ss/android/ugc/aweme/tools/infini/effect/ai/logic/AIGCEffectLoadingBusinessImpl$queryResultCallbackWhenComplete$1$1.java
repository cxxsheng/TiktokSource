package com.ss.android.ugc.aweme.tools.infini.effect.ai.logic;

import X.C0GH0;
import X.C416630GFe;
import X.C418330GLs;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.loading.AIGCLoadingEnum;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcClickType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.logic.AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1", f = "AIGCEffectLoadingBusinessImpl.kt", i = {}, l = {718}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C416630GFe $queryResult;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public int label;
    public final /* synthetic */ AIGCEffectLoadingBusinessImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1(C416630GFe c416630GFe, AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl, AICreationTaskInfo aICreationTaskInfo, Continuation<? super AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1> continuation) {
        super(2, continuation);
        this.$queryResult = c416630GFe;
        this.this$0 = aIGCEffectLoadingBusinessImpl;
        this.$taskInfo = aICreationTaskInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCEffectLoadingBusinessImpl$queryResultCallbackWhenComplete$1$1(this.$queryResult, this.this$0, this.$taskInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String taskIdImpl;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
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
            IExternalService.Companion companion = IExternalService.Companion;
            C0GH0 c0gh0LIZIZ = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).aiCreationQueueService().getRetryController().LIZIZ();
            AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = this.$queryResult.LJ;
            if (aigcProcessTaskInfoResponse == null || (taskIdImpl = aigcProcessTaskInfoResponse.getTaskIdImpl()) == null) {
                taskIdImpl = "";
            }
            this.this$0.LJJI(new C418330GLs((UnifyAIGCLoadingSceneDisplay) null, AIGCLoadingEnum.AIGC_ERROR, (String) null, (String) null, (String) null, UnifyAIGCEditLoadingRetryState.RETRY, (AigcClickType) null, (AICreationTaskInfo) null, (Function0) null, c0gh0LIZIZ.LIZIZ(taskIdImpl), 1501));
            IExternalService orNull = companion.getOrNull();
            if (orNull != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
                AICreationTaskInfo aICreationTaskInfo = this.$taskInfo;
                AIGCEffectLoadingBusinessImpl aIGCEffectLoadingBusinessImpl = this.this$0;
                iAICreationQueueServiceAiCreationQueueService.updateTaskInfoStatus(CollectionsKt__CollectionsJVMKt.listOf(aICreationTaskInfo));
                UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
                if (UnifyAIGCEffectConfig.LJIILL(aIGCEffectLoadingBusinessImpl.LJIIZILJ())) {
                    String draftPrimaryKey = aIGCEffectLoadingBusinessImpl.LJIIZILJ().getDraftPrimaryKey();
                    if (draftPrimaryKey == null) {
                        draftPrimaryKey = aICreationTaskInfo.getDraftId();
                    }
                    this.label = 1;
                    if (iAICreationQueueServiceAiCreationQueueService.updateDraft(aICreationTaskInfo, draftPrimaryKey, -1, null, null, null, null, null, null, null, null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

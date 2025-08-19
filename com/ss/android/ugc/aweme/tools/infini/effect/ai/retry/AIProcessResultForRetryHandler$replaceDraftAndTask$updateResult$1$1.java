package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCRetryFromTaskInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1", f = "AIProcessResultForRetryHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ EditPageSlideEffectMobModel $editSlideModel;
    public final /* synthetic */ AIGCRetryFromTaskInfo $retryFromTaskInfo;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1(EditPageSlideEffectMobModel editPageSlideEffectMobModel, AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo, Continuation<? super AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1> continuation) {
        super(2, continuation);
        this.$editSlideModel = editPageSlideEffectMobModel;
        this.$retryFromTaskInfo = aIGCRetryFromTaskInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1 aIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1 = new AIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1(this.$editSlideModel, this.$retryFromTaskInfo, continuation);
        aIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1.L$0 = obj;
        return aIProcessResultForRetryHandler$replaceDraftAndTask$updateResult$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AwemeDraft awemeDraft, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(awemeDraft, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = ((AwemeDraft) this.L$0).LJJLIIIIJ();
            AICreationQueueInfo aiCreationQueueInfo = null;
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = this.$editSlideModel;
                AIGCRetryFromTaskInfo aIGCRetryFromTaskInfo = this.$retryFromTaskInfo;
                AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel();
                    if (aiCreationEditModel2 != null) {
                        aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo();
                    }
                    aiCreationEditModel.setAiCreationQueueInfo(aiCreationQueueInfo);
                }
                AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel3 != null) {
                    aiCreationEditModel3.setRetryFromTaskInfo(aIGCRetryFromTaskInfo);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

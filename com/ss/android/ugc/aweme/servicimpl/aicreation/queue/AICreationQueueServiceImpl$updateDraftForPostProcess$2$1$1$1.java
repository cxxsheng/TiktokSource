package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1", f = "AICreationQueueServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1 extends SuspendLambda implements Function2<AwemeDraft, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $postFirstFramePath;
    public final /* synthetic */ Effect $postProcessEffect;
    public final /* synthetic */ String $postResultPath;
    public final /* synthetic */ String $postWatermarkResultPath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1(String str, String str2, Effect effect, String str3, Continuation<? super AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1> continuation) {
        super(2, continuation);
        this.$postResultPath = str;
        this.$postWatermarkResultPath = str2;
        this.$postProcessEffect = effect;
        this.$postFirstFramePath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1 aICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1 = new AICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1(this.$postResultPath, this.$postWatermarkResultPath, this.$postProcessEffect, this.$postFirstFramePath, continuation);
        aICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1.L$0 = obj;
        return aICreationQueueServiceImpl$updateDraftForPostProcess$2$1$1$1;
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
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AwemeDraft awemeDraft = (AwemeDraft) this.L$0;
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraft.LJJLIIIIJ();
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                String str = this.$postResultPath;
                String str2 = this.$postWatermarkResultPath;
                Effect effect = this.$postProcessEffect;
                String str3 = this.$postFirstFramePath;
                AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
                if (aiCreationEditModel != null) {
                    if (StringExtKt.isNotNullOrEmpty(str)) {
                        AIGCUGCLORAData ugcLoraData = aiCreationEditModel.getUgcLoraData();
                        if (ugcLoraData == null) {
                            ugcLoraData = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        ugcLoraData.setPostResultPath(str);
                        aiCreationEditModel.setUgcLoraData(ugcLoraData);
                        PublishModel publishModelLJLJLJ = awemeDraft.LJLJLJ();
                        if (publishModelLJLJLJ != null) {
                            publishModelLJLJLJ.setCoverImagePath(str);
                        }
                        PublishModel publishModelLJLJLJ2 = awemeDraft.LJLJLJ();
                        if (publishModelLJLJLJ2 != null && (coverImgModel = publishModelLJLJLJ2.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                            aigcLoraCoverImgModel.setAigcResultImg(str);
                        }
                    }
                    if (StringExtKt.isNotNullOrEmpty(str2)) {
                        AIGCUGCLORAData ugcLoraData2 = aiCreationEditModel.getUgcLoraData();
                        if (ugcLoraData2 == null) {
                            ugcLoraData2 = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        ugcLoraData2.setPostWatermarkResultPath(str2);
                        aiCreationEditModel.setUgcLoraData(ugcLoraData2);
                    }
                    if (effect != null) {
                        AIGCUGCLORAData ugcLoraData3 = aiCreationEditModel.getUgcLoraData();
                        if (ugcLoraData3 == null) {
                            ugcLoraData3 = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        ugcLoraData3.setPostProcessEffect(effect);
                        aiCreationEditModel.setUgcLoraData(ugcLoraData3);
                    }
                    if (StringExtKt.isNotNullOrEmpty(str3)) {
                        AIGCUGCLORAData ugcLoraData4 = aiCreationEditModel.getUgcLoraData();
                        if (ugcLoraData4 == null) {
                            ugcLoraData4 = new AIGCUGCLORAData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        ugcLoraData4.setPostFirstFramePath(str3);
                        aiCreationEditModel.setUgcLoraData(ugcLoraData4);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

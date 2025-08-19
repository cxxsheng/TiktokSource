package com.ss.android.ugc.aweme.tools.infini.effect.ai.task;

import X.C098S;
import X.C0GHU;
import X.C0GJ3;
import X.C0GJI;
import X.C1776250wDM;
import X.C1G59;
import X.C2317371Fga;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionAIIntentExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MultiModeCreationDataAIGCResultDataProcessor implements C0GJ3 {
    public final AICreationTaskInfo LIZ;
    public final CreationData LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C0GJ3
    public final AICreationTaskInfo LJI() {
        return this.LIZ;
    }

    public final EditPageSlideEffectMobModel LJIILJJIL() {
        return (EditPageSlideEffectMobModel) this.LIZJ.getValue();
    }

    @Override // X.C0GJ3
    public final Effect LIZ() {
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            return C0GJI.LIZ(fusionToolsData);
        }
        return null;
    }

    @Override // X.C0GJ3
    public final String LIZIZ() {
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null) {
            return aiCreationEditModel.getCoverPath();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final String LIZLLL() {
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null) {
            return aiCreationEditModel.getStaticFirstFramePath();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final List<UGCFusionPostProcessResource> LJ() {
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            return fusionToolsData.getPostProcessResources();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final String LJFF() {
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null) {
            return aiCreationEditModel.getPublishModePicPath();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final String LJII() {
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null) {
            return aiCreationEditModel.getEffectExtra();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final Effect LJIIIIZZ() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && editPageSlideEffectMobModelLJIILJJIL.getCustomizedPropId() != null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL2 = LJIILJJIL();
            Intrinsics.checkNotNull(editPageSlideEffectMobModelLJIILJJIL2);
            return editPageSlideEffectMobModelLJIILJJIL2.getEffect();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final String LJIIIZ() {
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null) {
            return aiCreationEditModel.getAipOutput();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final SaveLocalMedias LJIIJ() {
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            return fusionToolsData.getSaveLocalMedias();
        }
        return null;
    }

    @Override // X.C0GJ3
    public final boolean LJIIL() {
        Boolean needRequestMultiSlotTemplate;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            needRequestMultiSlotTemplate = fusionToolsData.getNeedRequestMultiSlotTemplate();
        } else {
            needRequestMultiSlotTemplate = null;
        }
        return C098S.LIZIZ(needRequestMultiSlotTemplate);
    }

    @Override // X.C0GJ3
    public final List<String> LJIILIIL() {
        AICreationEditModel aiCreationEditModel;
        List<String> rawMediaList;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL == null || (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) == null || (rawMediaList = aiCreationEditModel.getRawMediaList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return rawMediaList;
    }

    @Override // X.C0GJ3
    public final AiGenerationTaskMediaEnum getMediaType() {
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLIZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL == null || (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || (aiGenerationTaskMediaEnumLIZ = C0GHU.LIZ(aiCreationQueueInfo.getMediaType())) == null) {
            return AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
        }
        return aiGenerationTaskMediaEnumLIZ;
    }

    @Override // X.C0GJ3
    public final UGCFusionResultAlgorithmLabel LIZJ() {
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        UGCFusionAIIntentExtra uGCFusionAIIntentExtra;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL == null || (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) == null || (fusionToolsData = aiCreationEditModel.getFusionToolsData()) == null) {
            return null;
        }
        UGCFusionResultAlgorithmLabel resultAlgorithmLabel = fusionToolsData.getResultAlgorithmLabel();
        if (resultAlgorithmLabel == null) {
            String aiAutoExtraInfo = fusionToolsData.getAiAutoExtraInfo();
            if (aiAutoExtraInfo == null || !StringExtKt.isNotNullOrEmpty(aiAutoExtraInfo) || (uGCFusionAIIntentExtra = (UGCFusionAIIntentExtra) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, aiAutoExtraInfo, UGCFusionAIIntentExtra.class)) == null) {
                return null;
            }
            return uGCFusionAIIntentExtra.getAlgorithmLabel();
        }
        return resultAlgorithmLabel;
    }

    @Override // X.C0GJ3
    public final List<AigcMedia> LJIIJJI() {
        AICreationEditModel aiCreationEditModel;
        List<AigcMedia> synGeneratedResult;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        List<AigcMedia> asyncGeneratedResult;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL == null || (aiCreationEditModel2 = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) == null || (asyncGeneratedResult = aiCreationQueueInfo.getAsyncGeneratedResult()) == null) {
            EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL2 = LJIILJJIL();
            if (editPageSlideEffectMobModelLJIILJJIL2 == null || (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL2.getAiCreationEditModel()) == null || (synGeneratedResult = aiCreationEditModel.getSynGeneratedResult()) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return synGeneratedResult;
        }
        return asyncGeneratedResult;
    }

    @Override // X.C0GJ3
    public final ProcessType processType() {
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        EditPageSlideEffectMobModel editPageSlideEffectMobModelLJIILJJIL = LJIILJJIL();
        if (editPageSlideEffectMobModelLJIILJJIL != null && (aiCreationEditModel = editPageSlideEffectMobModelLJIILJJIL.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.getAsyncGeneratedResult() != null) {
            C1G59.LJII(C1776250wDM.LIZIZ, "aigc_unify", "call CreationDataAIGCResultDataProcessor wrong: old creationData or no result or sync");
        }
        return ProcessType.MULTI_MODE;
    }

    public MultiModeCreationDataAIGCResultDataProcessor(AICreationTaskInfo taskInfo, CreationData creationData) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = taskInfo;
        this.LIZIZ = creationData;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 435));
    }
}

package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import X.C0GH0;
import X.C0GIE;
import X.C1748690vUu;
import X.C416920GGh;
import X.C416950GGk;
import X.C417030GGs;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitTaskStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.CustomParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCRetryFromTaskInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIProcessResultForRetryHandler {
    public static final AIProcessResultForRetryHandler LIZ = new AIProcessResultForRetryHandler();

    public static C416920GGh LIZIZ(AiProfileTaskResponse aiProfileTaskResponse) {
        String taskIdImpl;
        String aigcServerCodeImpl = null;
        if (!AIGCRetryConfig.LIZ() || aiProfileTaskResponse == null || aiProfileTaskResponse.getStatusCodeImpl() == 0) {
            return null;
        }
        AiPortraitTaskStruct taskImpl = aiProfileTaskResponse.getTaskImpl();
        if (taskImpl != null) {
            taskIdImpl = taskImpl.getTaskIdImpl();
        } else {
            taskIdImpl = null;
        }
        C416920GGh c416920GGh = new C416920GGh(taskIdImpl);
        c416920GGh.LIZJ = C416950GGk.LIZ(aiProfileTaskResponse.getRetryDetailImpl());
        c416920GGh.LIZLLL = C416950GGk.LIZIZ(aiProfileTaskResponse.getRetryInfoImpl());
        AigcTaskCodeInfo codeInfoImpl = aiProfileTaskResponse.getCodeInfoImpl();
        if (codeInfoImpl != null) {
            aigcServerCodeImpl = codeInfoImpl.getAigcServerCodeImpl();
        }
        c416920GGh.LJ = aigcServerCodeImpl;
        c416920GGh.LJI = aiProfileTaskResponse.getStickerIdImpl();
        c416920GGh.LIZIZ = true;
        return c416920GGh;
    }

    public static C417030GGs LIZJ(EditPageSlideEffectMobModel editSlideModel) {
        AICreationQueueInfo aiCreationQueueInfo;
        AIGCRetryFromTaskInfo retryFromTaskInfo;
        String taskId;
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        AICreationEditModel aiCreationEditModel = editSlideModel.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        AICreationEditModel aiCreationEditModel2 = editSlideModel.getAiCreationEditModel();
        if (aiCreationEditModel2 != null) {
            retryFromTaskInfo = aiCreationEditModel2.getRetryFromTaskInfo();
        } else {
            retryFromTaskInfo = null;
        }
        if (aiCreationQueueInfo != null) {
            taskId = aiCreationQueueInfo.getTaskId();
        } else {
            taskId = null;
        }
        AICreationEditModel aiCreationEditModel3 = editSlideModel.getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            aiCreationEditModel3.setAiCreationQueueInfo(null);
        }
        AICreationEditModel aiCreationEditModel4 = editSlideModel.getAiCreationEditModel();
        if (aiCreationEditModel4 != null) {
            aiCreationEditModel4.setRetryFromTaskInfo(new AIGCRetryFromTaskInfo(taskId, null, false, false));
        }
        return new C417030GGs(aiCreationQueueInfo, retryFromTaskInfo);
    }

    public static C416920GGh LJ(AIProcessResultForRetryHandler aIProcessResultForRetryHandler, C416920GGh c416920GGh) {
        String str;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        C0GIE retryController;
        C0GH0 c0gh0LIZIZ;
        aIProcessResultForRetryHandler.getClass();
        if (c416920GGh == null || (str = c416920GGh.LIZ) == null) {
            return null;
        }
        if (c416920GGh.LJFF == null) {
            c416920GGh.LJFF = Long.valueOf(System.currentTimeMillis() / 1000);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) == null || (retryController = iAICreationQueueServiceAiCreationQueueService.getRetryController()) == null || (c0gh0LIZIZ = retryController.LIZIZ()) == null) {
            return null;
        }
        return c0gh0LIZIZ.LJ(c416920GGh, str);
    }

    public static void LIZ(CustomParams customParams, EditPageSlideEffectMobModel editPageSlideEffectModel) {
        String effectId;
        List<String> modelIdList;
        String retryScene;
        AIGCUGCLORAData ugcLoraData;
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AIGCRetryFromTaskInfo retryFromTaskInfo;
        Intrinsics.checkNotNullParameter(editPageSlideEffectModel, "editPageSlideEffectModel");
        if (AIGCRetryConfig.LIZ() && customParams != null) {
            UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
            Effect effect = editPageSlideEffectModel.getEffect();
            String taskId = null;
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            if (!(!UnifyAIGCEffectConfig.LJIILJJIL(effectId))) {
                return;
            }
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                modelIdList = aiCreationEditModel3.getModelIdList();
            } else {
                modelIdList = null;
            }
            if (C1748690vUu.LIZIZ(modelIdList)) {
                return;
            }
            AICreationEditModel aiCreationEditModel4 = editPageSlideEffectModel.getAiCreationEditModel();
            if (aiCreationEditModel4 != null) {
                retryScene = aiCreationEditModel4.getRetryScene();
                if (retryScene == null || retryScene.length() == 0) {
                }
                customParams.setRetryScene(retryScene);
                aiCreationEditModel = editPageSlideEffectModel.getAiCreationEditModel();
                if (aiCreationEditModel != null && (retryFromTaskInfo = aiCreationEditModel.getRetryFromTaskInfo()) != null) {
                    taskId = retryFromTaskInfo.getTaskId();
                }
                customParams.setFailedTaskId(taskId);
                aiCreationEditModel2 = editPageSlideEffectModel.getAiCreationEditModel();
                if (aiCreationEditModel2 == null && aiCreationEditModel2.isCreateRole()) {
                    customParams.setWithGenerateModel(Boolean.TRUE);
                    return;
                }
            }
            retryScene = null;
            AICreationEditModel aiCreationEditModel5 = editPageSlideEffectModel.getAiCreationEditModel();
            if (aiCreationEditModel5 != null && (ugcLoraData = aiCreationEditModel5.getUgcLoraData()) != null && Intrinsics.areEqual(ugcLoraData.getFromCustomKeywords(), Boolean.TRUE)) {
                retryScene = "custom_ugc_lora";
            } else if (retryScene == null) {
                retryScene = "default";
            }
            customParams.setRetryScene(retryScene);
            aiCreationEditModel = editPageSlideEffectModel.getAiCreationEditModel();
            if (aiCreationEditModel != null) {
                taskId = retryFromTaskInfo.getTaskId();
            }
            customParams.setFailedTaskId(taskId);
            aiCreationEditModel2 = editPageSlideEffectModel.getAiCreationEditModel();
            if (aiCreationEditModel2 == null) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0201 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r16, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r17, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r18, kotlin.coroutines.Continuation<? super java.lang.Boolean> r19) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler.LIZLLL(java.lang.String, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

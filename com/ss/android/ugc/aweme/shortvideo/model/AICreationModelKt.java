package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc.model.AICreationInfiniAvatar;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRecordParams;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationModelKt {
    public static final AICreationModel LIZ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        String publishModePicPath;
        String json;
        String suiteEffectId;
        String aIType;
        List<String> rawMediaList;
        String coverPath;
        String aigcFromGroupId;
        String fromScenario;
        AIGCUGCLORAData ugcLoraData;
        List<LoraAigcResource> loraPortraitPic;
        AICreationQueueInfo aiCreationQueueInfo;
        AIGCNewPipelineData newPipelineData;
        List<AigcMedia> aigcInputResource;
        AVMusic initInsertTopMusic;
        List<String> modelIdList;
        Effect backupEffect;
        String aigcGeneratedMode;
        String publishModelId;
        String publishModePicPath2;
        List<AICreationInfiniAvatar> listEmptyList;
        String aigcGenerateResourceType;
        List<AIGenerationLivePhotoInfo> aigcGenerateLivePhotoList;
        String effectExtra;
        String unifyLoadingCover;
        AIGCUgcFusionToolsData fusionToolsData;
        String aipOutput;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishModePicPath: ");
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        String retryScene = null;
        if (aiCreationEditModel != null) {
            publishModePicPath = aiCreationEditModel.getPublishModePicPath();
        } else {
            publishModePicPath = null;
        }
        sb.append(publishModePicPath);
        StringBuilderCache.release(sb);
        boolean zIsAICreationProp = editPageSlideEffectMobModel.isAICreationProp();
        Effect effect = editPageSlideEffectMobModel.getEffect();
        String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
        String str = "";
        if (customizedPropId == null && (customizedPropId = editPageSlideEffectMobModel.getEffectListString()) == null) {
            customizedPropId = "";
        }
        List<String> customizedKeywords = editPageSlideEffectMobModel.getCustomizedKeywords();
        if (customizedKeywords == null) {
            customizedKeywords = CollectionsKt__CollectionsKt.emptyList();
        }
        if (editPageSlideEffectMobModel.getEffect() != null) {
            json = GsonUtil.toJson(editPageSlideEffectMobModel.getEffect());
        } else {
            json = null;
        }
        String aigcCreateWay = editPageSlideEffectMobModel.getAigcCreateWay();
        String fromPropId = editPageSlideEffectMobModel.getFromPropId();
        AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel2 != null) {
            suiteEffectId = aiCreationEditModel2.getSuiteEffectId();
        } else {
            suiteEffectId = null;
        }
        AIGCMobData aigcMobData = editPageSlideEffectMobModel.getAigcMobData();
        Effect effect2 = editPageSlideEffectMobModel.getEffect();
        if (effect2 != null) {
            aIType = EditReportModelKt.getAIType(effect2);
        } else {
            aIType = null;
        }
        AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            rawMediaList = aiCreationEditModel3.getRawMediaList();
        } else {
            rawMediaList = null;
        }
        AICreationEditModel aiCreationEditModel4 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel4 != null) {
            coverPath = aiCreationEditModel4.getCoverPath();
        } else {
            coverPath = null;
        }
        AICreationEditModel aiCreationEditModel5 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel5 != null) {
            aigcFromGroupId = aiCreationEditModel5.getAigcFromGroupId();
        } else {
            aigcFromGroupId = null;
        }
        AICreationEditModel aiCreationEditModel6 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel6 != null) {
            fromScenario = aiCreationEditModel6.getFromScenario();
        } else {
            fromScenario = null;
        }
        AICreationEditModel aiCreationEditModel7 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel7 != null) {
            ugcLoraData = aiCreationEditModel7.getUgcLoraData();
        } else {
            ugcLoraData = null;
        }
        AigcRecordParams aigcRecordParams = editPageSlideEffectMobModel.getAigcRecordParams();
        AICreationEditModel aiCreationEditModel8 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel8 != null) {
            loraPortraitPic = aiCreationEditModel8.getLoraPortraitPic();
        } else {
            loraPortraitPic = null;
        }
        AICreationEditModel aiCreationEditModel9 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel9 != null) {
            aiCreationQueueInfo = aiCreationEditModel9.getAiCreationQueueInfo();
        } else {
            aiCreationQueueInfo = null;
        }
        AICreationEditModel aiCreationEditModel10 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel10 != null) {
            newPipelineData = aiCreationEditModel10.getNewPipelineData();
        } else {
            newPipelineData = null;
        }
        AICreationEditModel aiCreationEditModel11 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel11 != null) {
            aigcInputResource = aiCreationEditModel11.getAigcInputResource();
        } else {
            aigcInputResource = null;
        }
        AICreationEditModel aiCreationEditModel12 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel12 != null) {
            initInsertTopMusic = aiCreationEditModel12.getInitInsertTopMusic();
        } else {
            initInsertTopMusic = null;
        }
        AICreationEditModel aiCreationEditModel13 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel13 != null) {
            modelIdList = aiCreationEditModel13.getModelIdList();
        } else {
            modelIdList = null;
        }
        AICreationEditModel aiCreationEditModel14 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel14 != null) {
            backupEffect = aiCreationEditModel14.getBackupEffect();
        } else {
            backupEffect = null;
        }
        AICreationEditModel aiCreationEditModel15 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel15 != null) {
            aigcGeneratedMode = aiCreationEditModel15.getAigcGeneratedMode();
        } else {
            aigcGeneratedMode = null;
        }
        AICreationEditModel aiCreationEditModel16 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel16 != null) {
            publishModelId = aiCreationEditModel16.getPublishModelId();
        } else {
            publishModelId = null;
        }
        AICreationEditModel aiCreationEditModel17 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel17 != null) {
            publishModePicPath2 = aiCreationEditModel17.getPublishModePicPath();
        } else {
            publishModePicPath2 = null;
        }
        AICreationEditModel aiCreationEditModel18 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel18 == null || (listEmptyList = aiCreationEditModel18.getInfiniAvatarList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AICreationEditModel aiCreationEditModel19 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel19 != null) {
            aigcGenerateResourceType = aiCreationEditModel19.getAigcGenerateResourceType();
        } else {
            aigcGenerateResourceType = null;
        }
        AICreationEditModel aiCreationEditModel20 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel20 != null) {
            aigcGenerateLivePhotoList = aiCreationEditModel20.getAigcGenerateLivePhotoList();
        } else {
            aigcGenerateLivePhotoList = null;
        }
        Pair[] pairArr = new Pair[2];
        AICreationEditModel aiCreationEditModel21 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel21 == null || (effectExtra = aiCreationEditModel21.getEffectExtra()) == null) {
            effectExtra = "";
        }
        pairArr[0] = TuplesKt.to("effect_extra", effectExtra);
        AICreationEditModel aiCreationEditModel22 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel22 != null && (aipOutput = aiCreationEditModel22.getAipOutput()) != null) {
            str = aipOutput;
        }
        pairArr[1] = TuplesKt.to("aip_output", str);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        AICreationEditModel aiCreationEditModel23 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel23 != null) {
            unifyLoadingCover = aiCreationEditModel23.getUnifyLoadingCover();
        } else {
            unifyLoadingCover = null;
        }
        AICreationEditModel aiCreationEditModel24 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel24 != null) {
            fusionToolsData = aiCreationEditModel24.getFusionToolsData();
        } else {
            fusionToolsData = null;
        }
        AICreationModel aICreationModel = new AICreationModel(zIsAICreationProp, effect, customizedPropId, customizedKeywords, json, aigcCreateWay, fromPropId, null, null, suiteEffectId, aigcMobData, aIType, rawMediaList, coverPath, mapMapOf, aigcFromGroupId, fromScenario, ugcLoraData, null, null, null, aigcRecordParams, loraPortraitPic, aiCreationQueueInfo, newPipelineData, aigcInputResource, null, null, initInsertTopMusic, modelIdList, backupEffect, aigcGeneratedMode, publishModelId, publishModePicPath2, listEmptyList, aigcGenerateResourceType, null, null, aigcGenerateLivePhotoList, unifyLoadingCover, fusionToolsData);
        if (AIGCRetryConfig.LIZ()) {
            AICreationEditModel aiCreationEditModel25 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel25 != null) {
                retryScene = aiCreationEditModel25.getRetryScene();
            }
            aICreationModel.setRetryScene(retryScene);
        }
        return aICreationModel;
    }
}

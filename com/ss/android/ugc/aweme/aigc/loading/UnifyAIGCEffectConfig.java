package com.ss.android.ugc.aweme.aigc.loading;

import X.C098S;
import X.C0GHU;
import X.C0RQX;
import X.C1G59;
import X.C416440GEl;
import X.C417890GKa;
import X.C417920GKd;
import X.C418080GKt;
import X.C418540GMn;
import X.C419430GPy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.AigcFusionVideoSupportMutilSlot;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationPicRefetchSlideSlip;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationVideoRefetchSlideSlip;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionOtherRefetchSlideSlip;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.property.AICreationFixLoraPostProcessImage;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.setting.SupportUnifyAIGCEditLoadingEffectBlackList;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UnifyAIGCEffectConfig {
    public static final UnifyAIGCEffectConfig LIZ = new UnifyAIGCEffectConfig();
    public static final String LIZIZ;

    static {
        String str;
        if (AICreationFixLoraPostProcessImage.LIZ()) {
            str = "image_1.png";
        } else {
            str = "image_0.png";
        }
        LIZIZ = str;
    }

    public static boolean LJIJJLI(String str) {
        return !LJIILJJIL(str);
    }

    public static boolean LJIILJJIL(String str) {
        if (str == null) {
            return false;
        }
        return SupportUnifyAIGCEditLoadingEffectBlackList.INSTANCE.getList().contains(str);
    }

    public static boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LIZJ(creationData) && !LIZ(creationData)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!creationData.realFromDraft() && !CreationReviewerExtKt.LLLIIII(creationData) && !creationData.fromDraft()) {
            return false;
        }
        return true;
    }

    public static boolean LJIJ(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        Effect effect;
        if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && C418540GMn.LJJJJIZL(effect)) {
            return true;
        }
        return false;
    }

    public static AIGCRenderStrategy LJIIIIZZ(Effect effect) {
        AIGCRenderStrategy aIGCRenderStrategy;
        if (C418540GMn.LJIILL(effect)) {
            aIGCRenderStrategy = AIGCRenderStrategy.CLIENT_RENDER;
        } else {
            aIGCRenderStrategy = AIGCRenderStrategy.EFFECT_RENDER;
        }
        C416440GEl c416440GEl = C416440GEl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get aigc renderMode: ");
        sb.append(aIGCRenderStrategy);
        C1G59.LJIILJJIL(c416440GEl, "multi_mode", StringBuilderCache.release(sb));
        return aIGCRenderStrategy;
    }

    public static AiGenerationTaskMediaEnum LJIIJ(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniEditEffectData editPageEffectData = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || (aiGenerationTaskMediaEnumLIZ = C0GHU.LIZ(aiCreationQueueInfo.getMediaType())) == null) {
            return AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
        }
        return aiGenerationTaskMediaEnumLIZ;
    }

    public static boolean LJIILIIL(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        Effect effectLJJIIZI;
        if (editPageSlideEffectMobModel != null) {
            effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModel);
        } else {
            effectLJJIIZI = null;
        }
        if (effectLJJIIZI == null) {
            C1G59.LJI(C416440GEl.LIZIZ, "dependEffectMsg effect is null");
            return false;
        }
        Effect effectLJJIIZI2 = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModel);
        if (effectLJJIIZI2 == null || !C418540GMn.LIZ(effectLJJIIZI2)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(CreationData creationData) {
        String aigcGenerateResourceType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!AigcUgcFusionMainConfig.LIZ() || !AigcFusionVideoSupportMutilSlot.LIZ() || !CreationReviewerExtKt.w(creationData)) {
            return false;
        }
        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(creationData);
        AIGCUgcFusionToolsData.ContentType createObjectType = null;
        if (aICreationEditModelLJJIFFI != null) {
            aigcGenerateResourceType = aICreationEditModelLJJIFFI.getAigcGenerateResourceType();
        } else {
            aigcGenerateResourceType = null;
        }
        AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLIZ = C419430GPy.LIZ(creationData);
        if (AigcUgcFusionMainConfig.LIZ() && AigcFusionVideoSupportMutilSlot.LIZ()) {
            if (aIGCUgcFusionToolsDataLIZ != null) {
                createObjectType = aIGCUgcFusionToolsDataLIZ.getCreateObjectType();
            }
            if (createObjectType == AIGCUgcFusionToolsData.ContentType.Medias && Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.Video.getValue())) {
                return C098S.LIZIZ(aIGCUgcFusionToolsDataLIZ.getNeedRequestMultiSlotTemplate());
            }
        }
        return false;
    }

    public static boolean LIZIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationEditModel aiCreationEditModel2;
        Effect effect;
        String strLJJI;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || aiCreationQueueInfo.getMediaType() != AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage.getValue() || ((((aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (effect = aiCreationEditModel2.getBackupEffect()) == null) && (effect = editPageSlideEffectMobModel.getEffect()) == null) || (strLJJI = C418540GMn.LJJI(effect)) == null || !StringExtKt.isNotNullOrEmpty(strLJJI))) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LIZJ(creationData)) {
            if (((Boolean) AigcUgcFusionCreationPicRefetchSlideSlip.LIZ.getValue()).booleanValue() && AigcUgcFusionMainConfig.LIZ()) {
                return true;
            }
            return false;
        }
        if (LIZ(creationData)) {
            if (((Boolean) AigcUgcFusionCreationVideoRefetchSlideSlip.LIZ.getValue()).booleanValue() && AigcUgcFusionMainConfig.LIZ()) {
                return true;
            }
            return false;
        }
        if (((Boolean) AigcUgcFusionOtherRefetchSlideSlip.LIZ.getValue()).booleanValue() && AigcUgcFusionMainConfig.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!AigcUgcFusionMainConfig.LIZ()) {
            return false;
        }
        if (!CreationReviewerExtKt.w(creationData) && !CreationReviewerExtKt.LLJJJ(creationData)) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
                editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
            } else {
                editPageSlideEffectMobModel = null;
            }
            if (!LJIILIIL(editPageSlideEffectMobModel) || !CreationReviewerExtKt.LLJJJJ(creationData)) {
                return false;
            }
        }
        return true;
    }

    public static AIGCRenderStrategy LJII(CreationData creationData) {
        AIGCRenderStrategy aIGCRenderStrategyLJIIIIZZ;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniEditEffectData editPageEffectData = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        Effect effect = null;
        if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effect = editPageSlideEffectMobModel.getEffect()) == null || (aIGCRenderStrategyLJIIIIZZ = LJIIIIZZ(effect)) == null) {
            C1G59.LJIILJJIL(C416440GEl.LIZIZ, "multi_mode", "no effect, return default clientRender");
            aIGCRenderStrategyLJIIIIZZ = AIGCRenderStrategy.CLIENT_RENDER;
        }
        if (CreationReviewerExtKt.LLJILLL(creationData) || Intrinsics.areEqual(C0RQX.LIZLLL(effect), AigcMediaEnum.LivePhoto.getValue())) {
            aIGCRenderStrategyLJIIIIZZ = AIGCRenderStrategy.CLIENT_RENDER;
        }
        C417920GKd.LIZLLL("aigc render strategy is " + aIGCRenderStrategyLJIIIIZZ);
        return aIGCRenderStrategyLJIIIIZZ;
    }

    public static boolean LIZJ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effectLJJIIZI;
        String aigcGenerateResourceType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        boolean z = false;
        if (!AigcUgcFusionMainConfig.LIZ()) {
            return false;
        }
        if (CreationReviewerExtKt.LLJJJ(creationData)) {
            C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", "isAILoraUgc");
            return false;
        }
        if (CreationReviewerExtKt.LLJJIJIL(creationData)) {
            C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", "isAILora");
            return false;
        }
        AIGCUgcFusionToolsData.ContentType createObjectType = null;
        if (CreationReviewerExtKt.w(creationData)) {
            AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(creationData);
            if (aICreationEditModelLJJIFFI != null) {
                aigcGenerateResourceType = aICreationEditModelLJJIFFI.getAigcGenerateResourceType();
            } else {
                aigcGenerateResourceType = null;
            }
            if (Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.Image.getValue())) {
                AIGCUgcFusionToolsData aIGCUgcFusionToolsDataLIZ = C419430GPy.LIZ(creationData);
                if (aIGCUgcFusionToolsDataLIZ != null) {
                    createObjectType = aIGCUgcFusionToolsDataLIZ.getCreateObjectType();
                }
                if (createObjectType == AIGCUgcFusionToolsData.ContentType.Medias) {
                    z = true;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUGCFusion:");
            sb.append(z);
            C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", StringBuilderCache.release(sb));
            return z;
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(editPageSlideEffectMobModel)) != null) {
            if (C418540GMn.LJJIJL(effectLJJIIZI)) {
                C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", "aiDance  always is false");
                return false;
            }
            if (C418540GMn.LJJJJIZL(effectLJJIIZI)) {
                C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", "isNewAIGCPipeLine true");
                return true;
            }
        }
        C417920GKd.LJI("aigcUgcFusionExperimentCreationGP", "default false");
        return false;
    }

    public static boolean LJI(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        boolean z;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        List<AigcMedia> asyncGeneratedResult;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniEditEffectData editPageEffectData = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
        Effect effect = null;
        if (editPageEffectData != null) {
            editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel();
            if (editPageSlideEffectMobModel != null) {
                effect = editPageSlideEffectMobModel.getEffect();
            }
        } else {
            editPageSlideEffectMobModel = null;
        }
        if (LJII(creationData) == AIGCRenderStrategy.CLIENT_RENDER) {
            z = true;
        } else {
            z = false;
        }
        if (!CreationReviewerExtKt.LLJILLL(creationData) && !Intrinsics.areEqual(C0RQX.LIZLLL(effect), AigcMediaEnum.LivePhoto.getValue())) {
            if (z || editPageSlideEffectMobModel == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) == null || (asyncGeneratedResult = aiCreationQueueInfo.getAsyncGeneratedResult()) == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : asyncGeneratedResult) {
                if (Intrinsics.areEqual(((AigcMedia) obj).getType(), UGCMonitor.TYPE_VIDEO)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() <= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (X.C418540GMn.LJJJJL(r3) == true) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIL(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r7) {
        /*
            r6 = this;
            r4 = 0
            if (r7 == 0) goto L53
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = r7.getEffect()
        L7:
            boolean r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig.LIZ()
            java.lang.String r5 = "is_async"
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L55
            if (r3 == 0) goto L26
            java.lang.String r0 = r3.getSdkExtra()
            boolean r0 = X.C699860RQn.LJIILL(r0, r5)
            if (r0 != 0) goto L28
            if (r3 == 0) goto L26
            boolean r0 = X.C418540GMn.LJJJJL(r3)
            if (r0 != r1) goto L2a
        L25:
            return r1
        L26:
            r3 = r4
            goto L2e
        L28:
            if (r3 == 0) goto L26
        L2a:
            java.lang.String r3 = r3.getEffectId()
        L2e:
            java.lang.String r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L25
            if (r7 == 0) goto Lda
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r7.getAiCreationEditModel()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r0 = r0.getFusionToolsData()
            if (r0 == 0) goto L57
            java.lang.Boolean r3 = r0.getNeedGenerateSticker()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L55
            return r1
        L53:
            r3 = r4
            goto L7
        L55:
            if (r7 == 0) goto Lda
        L57:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r7.getEffect()
            if (r0 == 0) goto L86
            boolean r0 = X.C418540GMn.LJJIJLIJ(r0)
            if (r0 != r1) goto L86
        L63:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r7.getAiCreationEditModel()
            if (r0 == 0) goto L84
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto L84
            java.lang.Boolean r1 = r0.getHasRole()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L84
            r6.getClass()
            boolean r0 = LJIILLIIL(r7, r4, r2, r2)
            if (r0 != 0) goto L85
        L84:
            r2 = 1
        L85:
            return r2
        L86:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r7.getAiCreationEditModel()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto La3
            java.lang.Boolean r3 = r0.isLoraUGC()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto La1
            if (r7 == 0) goto L84
            goto L63
        La1:
            if (r7 == 0) goto Lda
        La3:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r7.getEffect()
            if (r0 == 0) goto Lc6
            java.lang.String r0 = r0.getSdkExtra()
            boolean r0 = X.C699860RQn.LJIILL(r0, r5)
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.setting.SupportAIDanceSubmitSyncTask r0 = com.ss.android.ugc.aweme.setting.SupportAIDanceSubmitSyncTask.INSTANCE
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto Lc6
            if (r7 == 0) goto Lc1
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = r7.getEffect()
        Lc1:
            boolean r2 = X.C699860RQn.LIZIZ(r4, r5, r2)
            return r2
        Lc6:
            if (r7 == 0) goto Lda
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r7.getEffect()
            if (r0 == 0) goto Lda
            boolean r0 = X.C418540GMn.LJJIJL(r0)
            if (r0 != r1) goto Lda
            boolean r0 = LJIJ(r7)
            if (r0 != 0) goto L84
        Lda:
            if (r7 == 0) goto Le0
            com.ss.android.ugc.effectmanager.effect.model.Effect r4 = r7.getEffect()
        Le0:
            boolean r0 = X.C417890GKa.LIZ(r4)
            if (r0 == 0) goto L85
            if (r7 == 0) goto L85
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r7.getEffect()
            if (r0 == 0) goto L85
            boolean r0 = X.C418080GKt.LIZ(r0)
            if (r0 != r1) goto L85
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIIL(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIJI(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r6, boolean r7) {
        /*
            r2 = 0
            if (r6 == 0) goto L17
            com.ss.android.ugc.effectmanager.effect.model.Effect r5 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIIZI(r6)
            if (r5 == 0) goto L18
            java.lang.String r0 = r5.getEffectId()
        Ld:
            boolean r0 = LJIILJJIL(r0)
            r4 = 0
            if (r0 == 0) goto L1a
            if (r7 != 0) goto L1a
            return r4
        L17:
            r5 = r2
        L18:
            r0 = r2
            goto Ld
        L1a:
            if (r6 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r6.getAiCreationEditModel()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto L54
            java.lang.Boolean r1 = r0.isLoraUGC()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L32:
            r1 = 1
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r6.getAiCreationEditModel()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto L56
            java.lang.Boolean r3 = r0.getNeedGenerateSticker()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L56
            boolean r0 = com.ss.android.ugc.aweme.property.AigcLoraEnableAiProcess.LIZ()
            if (r0 == 0) goto L56
            return r1
        L54:
            r0 = 0
            goto L32
        L56:
            if (r5 == 0) goto L94
            boolean r0 = X.C418540GMn.LJJJIL(r5)
            if (r0 == r1) goto L64
            boolean r0 = X.C418540GMn.LJJIJLIJ(r5)
            if (r0 != r1) goto L7b
        L64:
            if (r6 == 0) goto L79
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r6.getEffect()
            if (r0 == 0) goto L79
            boolean r0 = X.C418540GMn.LJJIIJ(r0)
            if (r0 != r1) goto L79
            boolean r0 = com.ss.android.ugc.aweme.property.AigcLoraEnableAiProcess.LIZ()
            if (r0 == 0) goto L79
            return r1
        L79:
            if (r5 == 0) goto L94
        L7b:
            boolean r0 = X.C418540GMn.LJJIJL(r5)
            if (r0 != r1) goto L90
            boolean r0 = LJIJ(r6)
            if (r0 == 0) goto L8e
            boolean r0 = X.C418540GMn.LIZ(r5)
            if (r0 != 0) goto L8e
            return r1
        L8e:
            if (r5 == 0) goto L94
        L90:
            java.lang.String r2 = X.C418540GMn.LJJIIJZLJL(r5)
        L94:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L9d
            return r1
        L9d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIJI(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJJI(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIIJJI(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, boolean):boolean");
    }

    public static boolean LJIJJ(Effect effect, EditPageSlideEffectMobModel editSlideModel, CreationData creationData) {
        AICreationEditModel aiCreationEditModel;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        AICreationQueueInfo aiCreationQueueInfo2;
        List<AigcMedia> asyncGeneratedResult;
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (effect == null || C418540GMn.LJJIJLIJ(effect) || C418540GMn.LJJJIL(effect) || C418540GMn.LJJIJL(effect) || LJFF(creationData)) {
            return false;
        }
        String aigcGenerateResourceType = null;
        if (!AigcRefactorMultiModeEnable.LIZ() && ((aiCreationEditModel = editSlideModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo2 = aiCreationEditModel.getAiCreationQueueInfo()) == null || (asyncGeneratedResult = aiCreationQueueInfo2.getAsyncGeneratedResult()) == null || asyncGeneratedResult.isEmpty())) {
            if (C417890GKa.LIZ(effect) && C418080GKt.LIZ(effect) && (!editSlideModel.isAICreationProp() || (aiCreationEditModel2 = editSlideModel.getAiCreationEditModel()) == null || (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) == null || !aiCreationQueueInfo.isSuccess())) {
                return false;
            }
            return true;
        }
        AIGCRenderStrategy aIGCRenderStrategyLJIIIIZZ = LJIIIIZZ(effect);
        AICreationEditModel aiCreationEditModel3 = editSlideModel.getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            aigcGenerateResourceType = aiCreationEditModel3.getAigcGenerateResourceType();
        }
        AigcMediaEnum aigcMediaEnum = AigcMediaEnum.LivePhoto;
        if (Intrinsics.areEqual(aigcGenerateResourceType, aigcMediaEnum.getValue()) || Intrinsics.areEqual(C0RQX.LIZLLL(effect), aigcMediaEnum.getValue())) {
            aIGCRenderStrategyLJIIIIZZ = AIGCRenderStrategy.CLIENT_RENDER;
        }
        if (aIGCRenderStrategyLJIIIIZZ == AIGCRenderStrategy.CLIENT_RENDER) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJIIIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r6, X.C0GK8 r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIIIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, X.0GK8, boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0196 A[PHI: r6
      0x0196: PHI (r6v1 java.util.List<java.lang.String>) = (r6v0 java.util.List<java.lang.String>), (r6v3 java.util.List<java.lang.String>) binds: [B:119:0x0192, B:70:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013c A[PHI: r7
      0x013c: PHI (r7v5 boolean) = (r7v1 boolean), (r7v1 boolean), (r7v1 boolean), (r7v1 boolean), (r7v1 boolean), (r7v6 boolean), (r7v7 boolean) binds: [B:102:0x0157, B:104:0x015d, B:106:0x0163, B:108:0x016f, B:116:0x0187, B:90:0x013b, B:101:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013e A[PHI: r7
      0x013e: PHI (r7v4 boolean) = (r7v1 boolean), (r7v1 boolean), (r7v5 boolean) binds: [B:111:0x0177, B:113:0x017d, B:91:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILLIIL(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r9, java.lang.String r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJIILLIIL(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, java.lang.String, boolean, boolean):boolean");
    }
}

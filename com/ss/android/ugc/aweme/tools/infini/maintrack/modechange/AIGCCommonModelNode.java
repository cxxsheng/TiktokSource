package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C418540GMn;
import X.C680150QfK;
import X.C680170QfM;
import X.C699860RQn;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCCommonModelNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIIZ;
    public final List<AigcMedia> LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final AIGCRenderStrategy LJI;
    public final C680150QfK LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.MODEL;
    }

    public final CreationData LJ() {
        return (CreationData) this.LJII.getValue(this, LJIIIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCCommonModelNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIIIZ = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        boolean z;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        boolean z2;
        boolean z3;
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        InfiniPackData infiniPackData;
        String taskId;
        int aigcType;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Effect effect;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        AICreationEditModel aiCreationEditModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        AICreationEditModel aiCreationEditModel2;
        AICreationQueueInfo aiCreationQueueInfo;
        String strLJJI;
        String effectId;
        String strLJIIJ;
        String strLJJ;
        String extra;
        String json;
        String string;
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLJIIJ = UnifyAIGCEffectConfig.LJIIJ(LJ());
        AIGCRenderStrategy aIGCRenderStrategy = this.LJI;
        AIGCRenderStrategy aIGCRenderStrategy2 = AIGCRenderStrategy.CLIENT_RENDER;
        if (aIGCRenderStrategy == aIGCRenderStrategy2) {
            CreationReviewerExtKt.g(LJ());
        }
        if (aiGenerationTaskMediaEnumLJIIJ == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
            z = true;
        } else {
            z = false;
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJ().getEditorData().getPackData());
        if (infiniPackData2 != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (!z && this.LJI != aIGCRenderStrategy2) {
                z2 = true;
            } else {
                z2 = false;
            }
            editPageSlideEffectMobModel.setAICreationProp(z2);
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                aiCreationEditModel3.setRawMediaList(this.LJ);
            }
            if (!z && this.LJI == AIGCRenderStrategy.EFFECT_RENDER) {
                z3 = true;
            } else {
                z3 = false;
            }
            editPageSlideEffectMobModel.setAICreationForSave(z3);
            Effect backupEffect = null;
            if (!editPageSlideEffectMobModel.isAICreationProp()) {
                RecordPropModel recordPropModel = LJ().getRecordPropModel();
                String customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
                if (customizedPropId == null) {
                    customizedPropId = editPageSlideEffectMobModel.getEffectListString();
                }
                recordPropModel.setPropId(customizedPropId);
                RecordSegmentStickerModel[] recordSegmentStickerModelArr = new RecordSegmentStickerModel[1];
                String customizedPropId2 = editPageSlideEffectMobModel.getCustomizedPropId();
                if (customizedPropId2 == null) {
                    customizedPropId2 = editPageSlideEffectMobModel.getEffectListString();
                }
                Effect effect3 = editPageSlideEffectMobModel.getEffect();
                if (effect3 != null) {
                    effectId = effect3.getEffectId();
                } else {
                    effectId = null;
                }
                Effect effect4 = editPageSlideEffectMobModel.getEffect();
                if (effect4 != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect4);
                } else {
                    strLJIIJ = null;
                }
                Effect effect5 = editPageSlideEffectMobModel.getEffect();
                if (effect5 != null) {
                    strLJJ = C418540GMn.LJJ(effect5);
                } else {
                    strLJJ = null;
                }
                Effect effect6 = editPageSlideEffectMobModel.getEffect();
                if (effect6 != null) {
                    extra = effect6.getExtra();
                } else {
                    extra = null;
                }
                Float fValueOf = Float.valueOf(C699860RQn.LIZ(-1.0f, extra));
                Effect effect7 = editPageSlideEffectMobModel.getEffect();
                if (effect7 != null) {
                    json = GsonProtectorUtils.toJson((Gson) this.LJIIIIZZ.getValue(), FormatExtensionKtKt.toJSONString(new AigcInfoExtra(EditReportModelKt.LJI(effect7), null)));
                } else {
                    json = null;
                }
                recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effectId, strLJIIJ, strLJJ, fValueOf, json, null);
                recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
                LJ().getEditorData().setEnterFrom("aigc_sync_image");
                LJ().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
                LJ().getEditReportModel().setEnterMethod("aigc_edit_sync");
                LJ().getEditReportModel().setContentSource("upload");
                LJ().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
                StickerInfo stickerInfo = LJ().getStickerInfo();
                Effect effect8 = editPageSlideEffectMobModel.getEffect();
                if (effect8 != null) {
                    string = Integer.valueOf(effect8.getProvider()).toString();
                } else {
                    string = null;
                }
                stickerInfo.setPropProvider(string);
            }
            if (aiGenerationTaskMediaEnumLJIIJ == AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJ().getEditorData().getPackData())) != null) {
                String path = this.LJFF;
                if (path == null) {
                    path = this.LIZLLL.get(0).getPath();
                }
                infiniPackData.setCoverUrl(path);
                if (CreationReviewerExtKt.LJIIJJI(LJ(), true) && (effect2 == null || (strLJJI = C418540GMn.LJJI(effect2)) == null || strLJJI.length() == 0)) {
                    CreationData creationDataLJ = LJ();
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL = CreationReviewerExtKt.LJJJJLL(LJ());
                    if (infiniEditEffectDataLJJJJLL != null && (editPageSlideEffectMobModel4 = infiniEditEffectDataLJJJJLL.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel4.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    } else {
                        taskId = null;
                    }
                    String path2 = this.LIZLLL.get(0).getPath();
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL2 = CreationReviewerExtKt.LJJJJLL(LJ());
                    if (infiniEditEffectDataLJJJJLL2 != null && (editPageSlideEffectMobModel3 = infiniEditEffectDataLJJJJLL2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
                        aigcType = aiCreationEditModel.getAigcType();
                    } else {
                        aigcType = -1;
                    }
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL3 = CreationReviewerExtKt.LJJJJLL(LJ());
                    if (infiniEditEffectDataLJJJJLL3 != null && (editPageSlideEffectMobModel2 = infiniEditEffectDataLJJJJLL3.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel2.getEffect()) != null) {
                        backupEffect = effect;
                    } else {
                        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(LJ());
                        if (aICreationEditModelLJJIFFI != null) {
                            backupEffect = aICreationEditModelLJJIFFI.getBackupEffect();
                        }
                    }
                    CreationReviewerExtKt.d0(creationDataLJ, new AigcLivePhotoInfo(-1, taskId, null, 0, backupEffect, 0, 0, false, path2, null, aigcType, "lora", true, false, false, null, null));
                }
            }
            LJ().getPublishModel().setCoverImagePath(this.LJFF);
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJ().getEditorData().getPackData());
            if (infiniPackData3 != null) {
                infiniPackData3.setCoverUrl(this.LJFF);
            }
            PublishModel publishModel = LJ().getPublishModel();
            if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg(this.LJFF);
            }
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCCommonModelNode(ModeChangeChain chain, List<AigcMedia> resultMedias, List<String> downloadPaths, String str, AIGCRenderStrategy renderType) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(resultMedias, "resultMedias");
        Intrinsics.checkNotNullParameter(downloadPaths, "downloadPaths");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        this.LIZLLL = resultMedias;
        this.LJ = downloadPaths;
        this.LJFF = str;
        this.LJI = renderType;
        this.LJII = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(800));
    }
}

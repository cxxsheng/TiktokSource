package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GI1;
import X.C0GM1;
import X.C0SG4;
import X.C0SH7;
import X.C0UCM;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C2276561Dwx;
import X.C417920GKd;
import X.C418540GMn;
import X.C429440Glv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691240QxD;
import X.C699860RQn;
import X.C723090SHw;
import X.InterfaceC716520Rwt;
import X.InterfaceC730580SeT;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.property.AICreationUgcLoraFixMusic;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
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
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditKitModeChangeBizList;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeScene;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCCommonEditorNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCCommonModelNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCLivePhotoEditorNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCMusicDurationComponentNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.AIGCMusicSwitchPlayerComponentNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.GestureModeResetComponentNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.PreviewFrameCacheResetComponentNode;
import com.ss.android.ugc.aweme.tools.infini.maintrack.modechange.PreviewLoopResetComponentNode;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.AigcLoraCoverImgModel;
import com.ss.ugc.aweme.creative.CoverImgModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordPropModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.ShootModel;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS39S0210000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class MultiModeAIGCEditUpdateHelper {
    public static final /* synthetic */ KProperty<Object>[] LJIIL;
    public final Activity LIZ;
    public final ObjectContainer LIZIZ;
    public final C680150QfK LIZJ;
    public final C680150QfK LIZLLL;
    public final C680160QfL LJ;
    public final C680160QfL LJFF;
    public final C680160QfL LJI;
    public final C680160QfL LJII;
    public final C680150QfK LJIIIIZZ;
    public final C680160QfL LJIIIZ;
    public final C680160QfL LJIIJ;
    public final Lazy LJIIJJI;

    public final CreationData LIZIZ() {
        return (CreationData) this.LIZJ.getValue(this, LJIIL[0]);
    }

    public final C0SG4 LIZJ() {
        return (C0SG4) this.LJIIIZ.getValue(this, LJIIL[8]);
    }

    public final InfiniWindowsPreviewApi LIZLLL() {
        return (InfiniWindowsPreviewApi) this.LIZLLL.getValue(this, LJIIL[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "musicPlayApi", "getMusicPlayApi()Lcom/ss/android/ugc/aweme/tools/infini/music/InfiniAudioPlayApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(MultiModeAIGCEditUpdateHelper.class, "infiniAIGCSlidesApi", "getInfiniAIGCSlidesApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAISlidesApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        LJIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.util.List<com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo> r30) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper.LJII(java.util.List):void");
    }

    public MultiModeAIGCEditUpdateHelper(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = activity;
        this.LIZIZ = diContainer;
        this.LIZJ = C680170QfM.LIZ(diContainer, CreationData.class);
        this.LIZLLL = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.LJ = new C680160QfL(diContainer.LJIILJJIL(InterfaceC756950Tfu.class));
        this.LJFF = new C680160QfL(diContainer.LJIILJJIL(InterfaceC716520Rwt.class));
        this.LJI = new C680160QfL(diContainer.LJIILJJIL(InfiniGesturesApi.class));
        new C680160QfL(diContainer.LJIILJJIL(C0UCM.class));
        this.LJII = new C680160QfL(diContainer.LJIILJJIL(InterfaceC730580SeT.class));
        this.LJIIIIZZ = C680170QfM.LIZ(diContainer, C0SH7.class);
        this.LJIIIZ = new C680160QfL(diContainer.LJIILJJIL(C0SG4.class));
        this.LJIIJ = new C680160QfL(diContainer.LJIILJJIL(C0GM1.class));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(758));
    }

    public final ClipComposer LIZ(Activity activity, AigcMedia media) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(media, "media");
        if (Intrinsics.areEqual(media.getType(), "image")) {
            String path = media.getPath();
            TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(activity.getContentResolver(), path);
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setFileUrl(path);
            clipComposer.setFileUri(path);
            clipComposer.setOriginWidth(imageInfo.getWidth());
            clipComposer.setOriginHeight(imageInfo.getHeight());
            clipComposer.setOriginMimeType(imageInfo.getMimeType());
            clipComposer.setOriginOrientation(imageInfo.getRotation());
            clipComposer.setFastImport(true);
            clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
            clipComposer.setType(InfiniResourceMode.IMAGE);
            clipComposer.setAigcEffectId(LIZIZ().getRecordPropModel().getPropId());
            return clipComposer;
        }
        String zipPath = null;
        if (Intrinsics.areEqual(media.getType(), UGCMonitor.TYPE_VIDEO)) {
            String path2 = media.getPath();
            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(path2);
            if (videoFileInfo != null) {
                ClipComposer clipComposer2 = new ClipComposer();
                clipComposer2.setType(InfiniResourceMode.VIDEO);
                clipComposer2.setFrom(InfiniResourceFrom.UPLOAD);
                clipComposer2.setFileUri(path2);
                clipComposer2.setFileUrl(path2);
                clipComposer2.setOriginWidth(videoFileInfo.width);
                clipComposer2.setOriginHeight(videoFileInfo.height);
                clipComposer2.setOriginRotation(videoFileInfo.rotation);
                clipComposer2.setDuration(videoFileInfo.duration);
                clipComposer2.setEndTime(videoFileInfo.duration);
                clipComposer2.setOriginFps(videoFileInfo.fps);
                clipComposer2.setOriginBitrate(videoFileInfo.bitrate);
                clipComposer2.setNeedTranscode(true);
                clipComposer2.setFastImport(true);
                clipComposer2.setAigcEffectId(LIZIZ().getRecordPropModel().getPropId());
                Long lValueOf = Long.valueOf(UGCLoraLivePhotoImageDuration.INSTANCE.getConfig().getTransitionDuration());
                Boolean bool = Boolean.TRUE;
                Lazy lazy = AlbumLivePhotoRepo.LIZ;
                Effect effect = AlbumLivePhotoRepo.LIZJ;
                if (effect != null) {
                    zipPath = effect.getZipPath();
                }
                clipComposer2.setEndTransition(new Triple<>(lValueOf, bool, zipPath));
                return clipComposer2;
            }
            C1G59.LJII(C1776250wDM.LIZIZ, "AICreation_aigc_unify_2", "updatePacks getVideoInfo error");
            return null;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacks not supported media: ");
        sb.append(media.getType());
        C1G59.LJII(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        return null;
    }

    public final void LJFF(String firstFramePath, String str, List downloadPaths) {
        Intrinsics.checkNotNullParameter(firstFramePath, "firstFramePath");
        Intrinsics.checkNotNullParameter(downloadPaths, "downloadPaths");
        LJI(CollectionsKt__CollectionsJVMKt.listOf(new AigcMedia("image", firstFramePath, null, null, null, null, null)), downloadPaths, str, AIGCRenderStrategy.EFFECT_RENDER, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(List<AigcMedia> list, AIGCRenderStrategy aIGCRenderStrategy, boolean z) {
        int i;
        AVMusic aVMusic;
        if ((!AICreationUgcLoraFixMusic.LIZ() || z) && aIGCRenderStrategy == AIGCRenderStrategy.CLIENT_RENDER) {
            if (list.size() == 1 && Intrinsics.areEqual(list.get(0).getType(), UGCMonitor.TYPE_VIDEO)) {
                long jLJJIL = LIZLLL().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIL();
                LIZLLL().r5().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, jLJJIL, 0L, jLJJIL, "AICreationProcessMusicDuration");
                LIZIZ().getPublishModel().setCoverTsp(jLJJIL / 1000.0f);
            } else {
                if (list.size() != 1) {
                    return;
                }
                C723090SHw c723090SHw = (C723090SHw) ((C0SH7) this.LJIIIIZZ.getValue(this, LJIIL[7])).dg0().getValue();
                if (c723090SHw != null && (aVMusic = c723090SHw.LIZ) != null) {
                    i = aVMusic.duration;
                } else {
                    i = 30000;
                }
                int iMin = Math.min(i / 1000, 30);
                long j = iMin * 1000;
                LIZLLL().r5().getEditor().LJIIJ().LJJLIIIIJ().LJIIJJI(1.0f, 0L, j, 0L, j, "AICreationProcessMusicDuration");
                LIZIZ().getPublishModel().setCoverTsp(iMin);
            }
        }
    }

    public final void LJI(List<AigcMedia> list, List<String> list2, String str, AIGCRenderStrategy aIGCRenderStrategy, boolean z) {
        ModeChangeScene modeChangeScene;
        boolean z2;
        boolean z3;
        boolean zIsPlaying;
        boolean z4;
        VEVideoEditor vEVideoEditorSA;
        Object next;
        String path;
        Object next2;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        boolean z5;
        boolean z6;
        CoverImgModel coverImgModel;
        AigcLoraCoverImgModel aigcLoraCoverImgModel;
        InfiniPackData infiniPackData;
        String path2;
        String taskId;
        int aigcType;
        Effect backupEffect;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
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
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePacksForImage resultPaths: ");
        sb.append(list.size());
        sb.append(" downloadPaths: ");
        sb.append(list2.size());
        sb.append(' ');
        sb.append(list2);
        C1G59.LJIILJJIL(c1776250wDM, "AICreation_aigc_unify_2", StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(this, (MultiModeAIGCEditUpdateHelper) list, (List<AIGenerationLivePhotoInfo>) 84));
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnumLJIIJ = UnifyAIGCEffectConfig.LJIIJ(LIZIZ());
        int[] iArr = C0GI1.LIZ;
        if (iArr[aiGenerationTaskMediaEnumLJIIJ.ordinal()] == 1) {
            modeChangeScene = ModeChangeScene.AIGC_LIVEPHOTO.LIZIZ;
        } else {
            modeChangeScene = ModeChangeScene.AIGC.LIZIZ;
        }
        if (EditKitModeChangeBizList.LIZ(modeChangeScene)) {
            if (iArr[aiGenerationTaskMediaEnumLJIIJ.ordinal()] == 1) {
                ModeChangeChain modeChangeChain = new ModeChangeChain(modeChangeScene, this.LIZIZ);
                ModeChangeChain.LIZ(modeChangeChain, new AIGCCommonModelNode(modeChangeChain, list, list2, str, aIGCRenderStrategy));
                ModeChangeChain.LIZ(modeChangeChain, new AIGCLivePhotoEditorNode(modeChangeChain, list));
                ModeChangeChain.LIZ(modeChangeChain, new PreviewFrameCacheResetComponentNode(modeChangeChain, CollectionsKt__CollectionsJVMKt.listOf(LIZLLL().r5()), "aigc_sync"));
                ModeChangeChain.LIZ(modeChangeChain, new PreviewLoopResetComponentNode(modeChangeChain));
                ModeChangeChain.LIZ(modeChangeChain, new GestureModeResetComponentNode(modeChangeChain));
                ModeChangeChain.LIZ(modeChangeChain, new PreviewFrameCacheResetComponentNode(modeChangeChain, CollectionsKt__CollectionsJVMKt.listOf(LIZLLL().r5()), "aigc_sync"));
                ModeChangeChain.LIZ(modeChangeChain, new AIGCMusicDurationComponentNode(modeChangeChain, list, aIGCRenderStrategy));
                ModeChangeChain.LIZ(modeChangeChain, new AIGCMusicSwitchPlayerComponentNode(modeChangeChain));
                InterfaceC730580SeT interfaceC730580SeT = (InterfaceC730580SeT) this.LJII.getValue(this, LJIIL[6]);
                if (interfaceC730580SeT != null) {
                    interfaceC730580SeT.rG(modeChangeChain);
                    return;
                }
                return;
            }
            ModeChangeChain modeChangeChain2 = new ModeChangeChain(modeChangeScene, this.LIZIZ);
            ModeChangeChain.LIZ(modeChangeChain2, new AIGCCommonModelNode(modeChangeChain2, list, list2, str, aIGCRenderStrategy));
            if (z) {
                ModeChangeChain.LIZ(modeChangeChain2, new AIGCCommonEditorNode(modeChangeChain2, list, aIGCRenderStrategy));
            }
            ModeChangeChain.LIZ(modeChangeChain2, new PreviewLoopResetComponentNode(modeChangeChain2));
            ModeChangeChain.LIZ(modeChangeChain2, new GestureModeResetComponentNode(modeChangeChain2));
            ModeChangeChain.LIZ(modeChangeChain2, new PreviewFrameCacheResetComponentNode(modeChangeChain2, CollectionsKt__CollectionsJVMKt.listOf(LIZLLL().r5()), "aigc_sync"));
            ModeChangeChain.LIZ(modeChangeChain2, new AIGCMusicDurationComponentNode(modeChangeChain2, list, aIGCRenderStrategy));
            ModeChangeChain.LIZ(modeChangeChain2, new AIGCMusicSwitchPlayerComponentNode(modeChangeChain2));
            InterfaceC730580SeT interfaceC730580SeT2 = (InterfaceC730580SeT) this.LJII.getValue(this, LJIIL[6]);
            if (interfaceC730580SeT2 == null) {
                return;
            }
            interfaceC730580SeT2.rG(modeChangeChain2);
            return;
        }
        AIGCRenderStrategy aIGCRenderStrategy2 = AIGCRenderStrategy.CLIENT_RENDER;
        if (aIGCRenderStrategy == aIGCRenderStrategy2 && !CreationReviewerExtKt.g(LIZIZ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (aiGenerationTaskMediaEnumLJIIJ == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
            z3 = true;
        } else {
            z3 = false;
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LIZIZ().getEditorData().getPackData());
        String path3 = null;
        if (infiniPackData2 != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            Effect effect = editPageSlideEffectMobModel.getEffect();
            if (!z3 && aIGCRenderStrategy != aIGCRenderStrategy2) {
                z5 = true;
            } else {
                z5 = false;
            }
            editPageSlideEffectMobModel.setAICreationProp(z5);
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                aiCreationEditModel3.setRawMediaList(list2);
            }
            if (!z3 && aIGCRenderStrategy == AIGCRenderStrategy.EFFECT_RENDER) {
                z6 = true;
            } else {
                z6 = false;
            }
            editPageSlideEffectMobModel.setAICreationForSave(z6);
            if (!editPageSlideEffectMobModel.isAICreationProp()) {
                RecordPropModel recordPropModel = LIZIZ().getRecordPropModel();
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
                Effect effect2 = editPageSlideEffectMobModel.getEffect();
                if (effect2 != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                Effect effect3 = editPageSlideEffectMobModel.getEffect();
                if (effect3 != null) {
                    strLJIIJ = C418540GMn.LJIIJ(effect3);
                } else {
                    strLJIIJ = null;
                }
                Effect effect4 = editPageSlideEffectMobModel.getEffect();
                if (effect4 != null) {
                    strLJJ = C418540GMn.LJJ(effect4);
                } else {
                    strLJJ = null;
                }
                Effect effect5 = editPageSlideEffectMobModel.getEffect();
                if (effect5 != null) {
                    extra = effect5.getExtra();
                } else {
                    extra = null;
                }
                Float fValueOf = Float.valueOf(C699860RQn.LIZ(-1.0f, extra));
                Effect effect6 = editPageSlideEffectMobModel.getEffect();
                if (effect6 != null) {
                    json = GsonProtectorUtils.toJson((Gson) this.LJIIJJI.getValue(), FormatExtensionKtKt.toJSONString(new AigcInfoExtra(EditReportModelKt.LJI(effect6), null)));
                } else {
                    json = null;
                }
                recordSegmentStickerModelArr[0] = new RecordSegmentStickerModel(customizedPropId2, effectId, strLJIIJ, strLJJ, fValueOf, json, null);
                recordPropModel.setRecordStickerModel(new RecordStickerModel(CollectionsKt__CollectionsKt.mutableListOf(recordSegmentStickerModelArr)));
                LIZIZ().getEditorData().setEnterFrom("aigc_sync_image");
                LIZIZ().setShootModel(new InfiniShootModel(new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null), "", new ExtraMentionUserModel(), null, null, 0, null, false, false, null, null, false, null, 0, 0, -1.0f, null, false, null, 0, false, null, null, null, null, null));
                LIZIZ().getEditReportModel().setEnterMethod("aigc_edit_sync");
                LIZIZ().getEditReportModel().setContentSource("upload");
                LIZIZ().getEditContextModel().setDisableAddThumbnail(Boolean.TRUE);
                StickerInfo stickerInfo = LIZIZ().getStickerInfo();
                Effect effect7 = editPageSlideEffectMobModel.getEffect();
                if (effect7 != null) {
                    string = Integer.valueOf(effect7.getProvider()).toString();
                } else {
                    string = null;
                }
                stickerInfo.setPropProvider(string);
            }
            if (aiGenerationTaskMediaEnumLJIIJ == AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LIZIZ().getEditorData().getPackData())) != null) {
                if (str == null) {
                    path2 = list.get(0).getPath();
                } else {
                    path2 = str;
                }
                infiniPackData.setCoverUrl(path2);
                if (CreationReviewerExtKt.LJIIJJI(LIZIZ(), true) && (effect == null || (strLJJI = C418540GMn.LJJI(effect)) == null || strLJJI.length() == 0)) {
                    CreationData creationDataLIZIZ = LIZIZ();
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL = CreationReviewerExtKt.LJJJJLL(LIZIZ());
                    if (infiniEditEffectDataLJJJJLL != null && (editPageSlideEffectMobModel4 = infiniEditEffectDataLJJJJLL.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel4.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel2.getAiCreationQueueInfo()) != null) {
                        taskId = aiCreationQueueInfo.getTaskId();
                    } else {
                        taskId = null;
                    }
                    String path4 = list.get(0).getPath();
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL2 = CreationReviewerExtKt.LJJJJLL(LIZIZ());
                    if (infiniEditEffectDataLJJJJLL2 != null && (editPageSlideEffectMobModel3 = infiniEditEffectDataLJJJJLL2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null) {
                        aigcType = aiCreationEditModel.getAigcType();
                    } else {
                        aigcType = -1;
                    }
                    InfiniEditEffectData infiniEditEffectDataLJJJJLL3 = CreationReviewerExtKt.LJJJJLL(LIZIZ());
                    if (infiniEditEffectDataLJJJJLL3 == null || (editPageSlideEffectMobModel2 = infiniEditEffectDataLJJJJLL3.getEditPageSlideEffectMobModel()) == null || (backupEffect = editPageSlideEffectMobModel2.getEffect()) == null) {
                        AICreationEditModel aICreationEditModelLJJIFFI = CreationReviewerExtKt.LJJIFFI(LIZIZ());
                        if (aICreationEditModelLJJIFFI != null) {
                            backupEffect = aICreationEditModelLJJIFFI.getBackupEffect();
                        } else {
                            backupEffect = null;
                        }
                    }
                    CreationReviewerExtKt.d0(creationDataLIZIZ, new AigcLivePhotoInfo(-1, taskId, null, 0, backupEffect, 0, 0, false, path4, null, aigcType, "lora", true, false, false, null, null));
                }
            }
            LIZIZ().getPublishModel().setCoverImagePath(str);
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LIZIZ().getEditorData().getPackData());
            if (infiniPackData3 != null) {
                infiniPackData3.setCoverUrl(str);
            }
            PublishModel publishModel = LIZIZ().getPublishModel();
            if (publishModel != null && (coverImgModel = publishModel.getCoverImgModel()) != null && (aigcLoraCoverImgModel = coverImgModel.getAigcLoraCoverImgModel()) != null) {
                aigcLoraCoverImgModel.setAigcResultImg(str);
            }
        }
        if (iArr[aiGenerationTaskMediaEnumLJIIJ.ordinal()] == 1) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AigcMedia) next).getType(), "image")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AigcMedia aigcMedia = (AigcMedia) next;
            if (aigcMedia != null) {
                path = aigcMedia.getPath();
            } else {
                path = null;
            }
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((AigcMedia) next2).getType(), UGCMonitor.TYPE_VIDEO)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            AigcMedia aigcMedia2 = (AigcMedia) next2;
            if (aigcMedia2 != null) {
                path3 = aigcMedia2.getPath();
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AIGenerationLivePhotoInfo(path, path3, null, null, null));
            Lazy lazy = AlbumLivePhotoRepo.LIZ;
            LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
            C691240QxD.LIZ();
            C429440Glv.LIZ(livePhotoModel, new ALambdaS482S0200000_9(this, (MultiModeAIGCEditUpdateHelper) listListOf, (List<AIGenerationLivePhotoInfo>) 214), new ALambdaS534S0200000_9(this, (MultiModeAIGCEditUpdateHelper) listListOf, (List<AIGenerationLivePhotoInfo>) 83));
        } else if (z) {
            ALambdaS39S0210000_9 aLambdaS39S0210000_9 = new ALambdaS39S0210000_9(z2, (boolean) list, (List<AigcMedia>) this, (MultiModeAIGCEditUpdateHelper) 12);
            if (list.isEmpty()) {
                C417920GKd.LIZLLL("updatePacksByBuildComposer resultMedias is empty");
            } else {
                ClipComposer clipComposerLIZ = LIZ(this.LIZ, list.get(0));
                if (clipComposerLIZ != null) {
                    InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL = LIZLLL();
                    if (infiniWindowsPreviewApiLIZLLL != null) {
                        PackEditorRuntime editor = infiniWindowsPreviewApiLIZLLL.r5().getEditor();
                        editor.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
                        ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL = editor.LJIIJ().LJJLIIIIJ().LJIILIIL();
                        if (list.size() == 1) {
                            aLambdaS39S0210000_9.invoke(CollectionsKt__CollectionsJVMKt.listOf(LIZLLL().r5()));
                        }
                        infiniWindowsPreviewApiLIZLLL.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS24S0500000_9(clipComposerLIZ, infiniWindowsPreviewApiLIZLLL, this, clipGenericTemplateDecorationLJIILIIL, editor, 9));
                    }
                    if (list.size() > 1) {
                        InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS482S0200000_9((List) list, (List<AigcMedia>) this, (MultiModeAIGCEditUpdateHelper) 216));
                        Pair<Integer, Integer> pairLIZIZ = C2276561Dwx.LIZIZ(LIZIZ());
                        InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) this.LJ.getValue(this, LJIIL[2]);
                        if (interfaceC756950Tfu != null) {
                            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(LIZLLL().r5());
                            List<PackComposer> packs = infiniComposerInfini.getPacks();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                            Iterator<T> it3 = packs.iterator();
                            while (it3.hasNext()) {
                                arrayList.add(interfaceC756950Tfu.LJIILIIL((PackComposer) it3.next(), pairLIZIZ));
                            }
                            listMutableListOf.addAll(arrayList);
                            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL2 = LIZLLL();
                            InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
                            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL3 = LIZLLL();
                            if (infiniWindowsPreviewApiLIZLLL3 != null) {
                                zIsPlaying = infiniWindowsPreviewApiLIZLLL3.isPlaying();
                            } else {
                                zIsPlaying = false;
                            }
                            infiniWindowsPreviewApiLIZLLL2.K81(packFrom, true, zIsPlaying, new ALambdaS232S0300000_9((Function1) aLambdaS39S0210000_9, (Function1<? super List<? extends InterfaceC741680SwN>, Unit>) listMutableListOf, (List<InterfaceC741680SwN>) interfaceC756950Tfu, (InterfaceC756950Tfu) 89));
                        }
                    }
                }
            }
        }
        LIZLLL().Mc0(LIZLLL().YT(), "aigc_sync");
        C680160QfL c680160QfL = this.LJFF;
        KProperty<?>[] kPropertyArr = LJIIL;
        InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC716520Rwt != null && (vEVideoEditorSA = interfaceC716520Rwt.sA()) != null) {
            vEVideoEditorSA.LJJ().LJIIL(true);
        }
        InfiniGesturesApi infiniGesturesApi = (InfiniGesturesApi) this.LJI.getValue(this, kPropertyArr[4]);
        if (infiniGesturesApi != null) {
            infiniGesturesApi.Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        }
        LIZLLL().r5().getEditor().LJIIJ().LJJJLL("aigc_sync");
        if (aIGCRenderStrategy == AIGCRenderStrategy.CLIENT_RENDER && aiGenerationTaskMediaEnumLJIIJ != AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ(list, aIGCRenderStrategy, z4);
        if (!AiCreationFixLoadMusicConfig.LIZ()) {
            return;
        }
        CreationReviewerExtKt.Y(LIZIZ());
        ((C0SH7) this.LJIIIIZZ.getValue(this, kPropertyArr[7])).X3();
    }
}

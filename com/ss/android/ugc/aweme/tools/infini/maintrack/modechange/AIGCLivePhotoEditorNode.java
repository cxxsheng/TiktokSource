package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C0SG4;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C422670Gb0;
import X.C429440Glv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C691240QxD;
import X.C702620RaT;
import X.C789340Ur3;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS48S0500000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS85S0201000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCLivePhotoEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public final List<AigcMedia> LIZLLL;
    public final C680150QfK LJ;
    public final C680150QfK LJFF;
    public final C680150QfK LJI;
    public final C680160QfL LJII;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    public final CreationData LJFF() {
        return (CreationData) this.LJ.getValue(this, LJIIIIZZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCLivePhotoEditorNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCLivePhotoEditorNode.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCLivePhotoEditorNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCLivePhotoEditorNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCLivePhotoEditorNode.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        String path;
        Object next;
        String path2;
        Object next2;
        Iterator<T> it = this.LIZLLL.iterator();
        while (true) {
            path = null;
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
            path2 = aigcMedia.getPath();
        } else {
            path2 = null;
        }
        Iterator<T> it2 = this.LIZLLL.iterator();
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
            path = aigcMedia2.getPath();
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AIGenerationLivePhotoInfo(path2, path, null, null, null));
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
        C691240QxD.LIZ();
        C429440Glv.LIZ(livePhotoModel, new ALambdaS482S0200000_9(this, (AIGCLivePhotoEditorNode) listListOf, (List<AIGenerationLivePhotoInfo>) 252), new ALambdaS534S0200000_9(this, (AIGCLivePhotoEditorNode) listListOf, (List<AIGenerationLivePhotoInfo>) 104));
        return ModeChangeNode.ExecuteType.CONTINUE;
    }

    public final void LJI(List<AIGenerationLivePhotoInfo> resultPaths) {
        String imagePath;
        ClipTransformDecoration clipTransformDecoration;
        int iLIZJ;
        boolean z;
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(resultPaths, "resultPaths");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) LJFF().getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            aiCreationEditModel.setAigcGenerateResourceType(AigcMediaEnum.LivePhoto.getValue());
        }
        String videoPath = resultPaths.get(0).getVideoPath();
        if (videoPath == null || (imagePath = resultPaths.get(0).getImagePath()) == null) {
            return;
        }
        C680150QfK c680150QfK = this.LJI;
        KProperty<?>[] kPropertyArr = LJIIIIZZ;
        InterfaceC741680SwN interfaceC741680SwNR52 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[2])).r5();
        Object objLIZ = C789340Ur3.LIZ(((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR52.getEditor().LJIIJ().LLJ())).LJIIL(), AFLambdaS422S0000000_9.get$arr$(78));
        if (objLIZ instanceof ClipTransformDecoration) {
            clipTransformDecoration = (ClipTransformDecoration) objLIZ;
        } else {
            clipTransformDecoration = null;
        }
        if (StudioLivePhotoCompileSwitch.LIZ().getAiCreationLoraSupport()) {
            iLIZJ = C702620RaT.LIZJ(LJFF(), null, 2);
        } else {
            iLIZJ = 0;
        }
        if (iLIZJ == 1) {
            z = true;
        } else {
            z = false;
        }
        ClipComposer clipComposerLJ = LJ((Activity) this.LJFF.getValue(this, kPropertyArr[1]), new AigcMedia("image", imagePath, null, null, null, null, null));
        ClipComposer clipComposerLJ2 = LJ((Activity) this.LJFF.getValue(this, kPropertyArr[1]), new AigcMedia(UGCMonitor.TYPE_VIDEO, videoPath, null, null, null, null, null));
        if (clipComposerLJ == null || clipComposerLJ2 == null) {
            return;
        }
        if (!resultPaths.isEmpty()) {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS534S0200000_9(this, (AIGCLivePhotoEditorNode) resultPaths, (List<AIGenerationLivePhotoInfo>) 105));
        }
        PackComposer packComposer = new PackComposer();
        packComposer.livePhoto(new ALambdaS85S0201000_37(clipComposerLJ2, clipComposerLJ, iLIZJ, 5));
        if (z) {
            clipComposerLJ2.setEndTimeInTrack(clipComposerLJ2.getDuration());
            Boolean bool = Boolean.TRUE;
            clipComposerLJ2.setEnable(bool);
            clipComposerLJ2.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
            clipComposerLJ2.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
            if (clipTransformDecoration != null) {
                clipComposerLJ2.setRenderScale(Float.valueOf(clipTransformDecoration.getScale()));
                clipComposerLJ2.setRenderTransform(new Pair<>(Float.valueOf(clipTransformDecoration.getTransX()), Float.valueOf(clipTransformDecoration.getTransY())));
                clipComposerLJ2.setRenderRotate(Float.valueOf(clipTransformDecoration.getRotation()));
                clipComposerLJ2.setRenderMirror(new Pair<>(Boolean.valueOf(clipTransformDecoration.isMirrorX()), Boolean.valueOf(clipTransformDecoration.isMirrorY())));
            }
            clipComposerLJ2.setEndTransition(null);
            clipComposerLJ.setDuration(AVExternalServiceImpl.LIZ().abTestService().getLivePhotoImageShowDuration());
            clipComposerLJ.setStartTime(0);
            clipComposerLJ.setEndTime(clipComposerLJ.getDuration());
            clipComposerLJ.setStartTimeInTrack(clipComposerLJ2.getEndTimeInTrack());
            clipComposerLJ.setEndTimeInTrack(clipComposerLJ.getStartTimeInTrack() + clipComposerLJ.getDuration());
            clipComposerLJ.setEnable(bool);
            clipComposerLJ.setEndTransition(null);
            clipComposerLJ.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
            clipComposerLJ.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
            if (clipTransformDecoration != null) {
                clipComposerLJ.setRenderScale(Float.valueOf(clipTransformDecoration.getScale()));
                clipComposerLJ.setRenderTransform(new Pair<>(Float.valueOf(clipTransformDecoration.getTransX()), Float.valueOf(clipTransformDecoration.getTransY())));
                clipComposerLJ.setRenderRotate(Float.valueOf(clipTransformDecoration.getRotation()));
                clipComposerLJ.setRenderMirror(new Pair<>(Boolean.valueOf(clipTransformDecoration.isMirrorX()), Boolean.valueOf(clipTransformDecoration.isMirrorY())));
            }
            packComposer.addClip(clipComposerLJ);
            ClipComposer clipComposerLJ3 = LJ((Activity) this.LJFF.getValue(this, kPropertyArr[1]), new AigcMedia(UGCMonitor.TYPE_VIDEO, videoPath, null, null, null, null, null));
            if (clipComposerLJ3 != null) {
                clipComposerLJ3.setStartTimeInTrack(clipComposerLJ.getEndTimeInTrack());
                clipComposerLJ3.setEndTimeInTrack(clipComposerLJ3.getStartTimeInTrack() + clipComposerLJ3.getDuration());
                clipComposerLJ3.setEnable(Boolean.FALSE);
                clipComposerLJ3.setClipCropLeftTopPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZ()), Float.valueOf(C422670Gb0.LIZIZ())));
                clipComposerLJ3.setClipCropRightBottomPoint(C422670Gb0.LJI(Float.valueOf(C422670Gb0.LIZJ()), Float.valueOf(C422670Gb0.LIZLLL())));
                clipComposerLJ3.setEndTransition(null);
                packComposer.addClip(clipComposerLJ3);
            }
        } else {
            packComposer.addClip(clipComposerLJ);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.LJI.getValue(this, kPropertyArr[2]);
        if (infiniWindowsPreviewApi != null) {
            interfaceC741680SwNR52.getEditor().LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
            ThreadUtilsKt.runOnMainThread(new ALambdaS48S0500000_9(packComposer, infiniWindowsPreviewApi, interfaceC741680SwNR52, this, clipComposerLJ2, 3));
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi2 = (InfiniWindowsPreviewApi) this.LJI.getValue(this, kPropertyArr[2]);
        if (infiniWindowsPreviewApi2 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApi2.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ.LJJJLL("aigc_sync");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLivePhotoEditorNode(ModeChangeChain chain, List<AigcMedia> resultMedias) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(resultMedias, "resultMedias");
        this.LIZLLL = resultMedias;
        this.LJ = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJFF = C680170QfM.LIZ(chain.LIZIZ, Activity.class);
        this.LJI = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
        this.LJII = C680170QfM.LIZIZ(chain.LIZIZ, C0SG4.class);
    }

    public final ClipComposer LJ(Activity activity, AigcMedia media) {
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
            clipComposer.setAigcEffectId(LJFF().getRecordPropModel().getPropId());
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
                clipComposer2.setAigcEffectId(LJFF().getRecordPropModel().getPropId());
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
}

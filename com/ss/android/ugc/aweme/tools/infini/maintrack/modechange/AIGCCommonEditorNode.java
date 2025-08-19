package com.ss.android.ugc.aweme.tools.infini.maintrack.modechange;

import X.C0GM1;
import X.C0SG4;
import X.C1776250wDM;
import X.C1G59;
import X.C2276561Dwx;
import X.C417920GKd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aigc.loading.AIGCRenderStrategy;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.UGCLoraLivePhotoImageDuration;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCCommonEditorNode extends ModeChangeNode {
    public static final /* synthetic */ KProperty<Object>[] LJIIJJI;
    public final List<AigcMedia> LIZLLL;
    public final AIGCRenderStrategy LJ;
    public final C680150QfK LJFF;
    public final C680150QfK LJI;
    public final C680150QfK LJII;
    public final C680160QfL LJIIIIZZ;
    public final C680160QfL LJIIIZ;
    public final C680160QfL LJIIJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.NodeType LIZLLL() {
        return ModeChangeNode.NodeType.EDITOR;
    }

    public final CreationData LJFF() {
        return (CreationData) this.LJFF.getValue(this, LJIIJJI[0]);
    }

    public final InfiniWindowsPreviewApi LJI() {
        return (InfiniWindowsPreviewApi) this.LJII.getValue(this, LJIIJJI[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCCommonEditorNode.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCCommonEditorNode.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCCommonEditorNode.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AIGCCommonEditorNode.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AIGCCommonEditorNode.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AIGCCommonEditorNode.class, "infiniAIGCSlidesApi", "getInfiniAIGCSlidesApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAISlidesApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        LJIIJJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode
    public final ModeChangeNode.ExecuteType LIZJ() {
        boolean z;
        boolean zIsPlaying = false;
        if (this.LJ == AIGCRenderStrategy.CLIENT_RENDER && !CreationReviewerExtKt.g(LJFF())) {
            z = true;
        } else {
            z = false;
        }
        List<AigcMedia> list = this.LIZLLL;
        ALambdaS80S0110000_9 aLambdaS80S0110000_9 = new ALambdaS80S0110000_9(z, this, 39);
        if (list != null && !list.isEmpty()) {
            AigcMedia aigcMedia = list.get(0);
            C680150QfK c680150QfK = this.LJI;
            KProperty<?>[] kPropertyArr = LJIIJJI;
            ClipComposer clipComposerLJ = LJ((Activity) c680150QfK.getValue(this, kPropertyArr[1]), aigcMedia);
            if (clipComposerLJ != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLJI = LJI();
                if (infiniWindowsPreviewApiLJI != null) {
                    PackEditorRuntime editor = infiniWindowsPreviewApiLJI.r5().getEditor();
                    editor.LJIIJ().LJJJJL(CollectionsKt__CollectionsKt.arrayListOf(ClipGenericTemplateDecoration.class));
                    ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL = editor.LJIIJ().LJJLIIIIJ().LJIILIIL();
                    if (list.size() == 1) {
                        aLambdaS80S0110000_9.invoke(CollectionsKt__CollectionsJVMKt.listOf(LJI().r5()));
                    }
                    infiniWindowsPreviewApiLJI.RC(InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE, new ALambdaS24S0500000_9(clipComposerLJ, infiniWindowsPreviewApiLJI, this, clipGenericTemplateDecorationLJIILIIL, editor, 11));
                }
                if (list.size() > 1) {
                    InfiniComposer infiniComposerInfini = CreationDslKt.infini(new ALambdaS482S0200000_9((List) list, (List<AigcMedia>) this, (AIGCCommonEditorNode) 251));
                    Pair<Integer, Integer> pairLIZIZ = C2276561Dwx.LIZIZ(LJFF());
                    InterfaceC756950Tfu interfaceC756950Tfu = (InterfaceC756950Tfu) this.LJIIIIZZ.getValue(this, kPropertyArr[3]);
                    if (interfaceC756950Tfu != null) {
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(LJI().r5());
                        List<PackComposer> packs = infiniComposerInfini.getPacks();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                        Iterator<T> it = packs.iterator();
                        while (it.hasNext()) {
                            arrayList.add(interfaceC756950Tfu.LJIILIIL((PackComposer) it.next(), pairLIZIZ));
                        }
                        listMutableListOf.addAll(arrayList);
                        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJI2 = LJI();
                        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
                        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJI3 = LJI();
                        if (infiniWindowsPreviewApiLJI3 != null) {
                            zIsPlaying = infiniWindowsPreviewApiLJI3.isPlaying();
                        }
                        infiniWindowsPreviewApiLJI2.K81(packFrom, true, zIsPlaying, new ALambdaS232S0300000_9((Function1) aLambdaS80S0110000_9, (Function1<? super List<? extends InterfaceC741680SwN>, Unit>) listMutableListOf, (List<InterfaceC741680SwN>) interfaceC756950Tfu, (InterfaceC756950Tfu) 96));
                    }
                }
            }
        } else {
            C417920GKd.LIZLLL("updatePacksByBuildComposer resultMedias is empty");
        }
        return ModeChangeNode.ExecuteType.CONTINUE;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCCommonEditorNode(ModeChangeChain chain, List<AigcMedia> resultMedias, AIGCRenderStrategy renderType) {
        super(chain);
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(resultMedias, "resultMedias");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        this.LIZLLL = resultMedias;
        this.LJ = renderType;
        this.LJFF = C680170QfM.LIZ(chain.LIZIZ, CreationData.class);
        this.LJI = C680170QfM.LIZ(chain.LIZIZ, Activity.class);
        this.LJII = C680170QfM.LIZ(chain.LIZIZ, InfiniWindowsPreviewApi.class);
        this.LJIIIIZZ = C680170QfM.LIZIZ(chain.LIZIZ, InterfaceC756950Tfu.class);
        this.LJIIIZ = C680170QfM.LIZIZ(chain.LIZIZ, C0SG4.class);
        this.LJIIJ = C680170QfM.LIZIZ(chain.LIZIZ, C0GM1.class);
    }
}

package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC722690SGi;
import X.C0SG3;
import X.C0TMS;
import X.C1766520vxf;
import X.C1G59;
import X.C2276561Dwx;
import X.C417930GKe;
import X.C418520GMl;
import X.C723090SHw;
import X.C760580Tll;
import X.C761130Tme;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762410Toi;
import X.C762440Tol;
import X.C762520Tot;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761140Tmf;
import X.InterfaceC762350Toc;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateEditor;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.experiment.EditPageImportLivePhotoFromAlbum;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.StickerCheckExpand;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.CutsameResourceHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes11.dex */
public final class InfiniProjectDelegateOld implements InterfaceC756950Tfu {
    public static final Lazy<Integer> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(555));
    public static final Lazy<Integer> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(554));
    public final CreationData LIZ;
    public final List<InterfaceC741680SwN> LIZIZ;
    public final InfiniProjectData LIZJ;
    public InfiniMultiNLEHelper LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC756950Tfu
    public final List<InterfaceC741680SwN> LJJIJLIJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC756950Tfu
    public final CreationData getCreationData() {
        return this.LIZ;
    }

    @Override // X.InterfaceC756950Tfu
    public final InfiniProjectData getData() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LIZLLL() {
        return this.LIZJ.isSlides();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJFF() {
        return this.LIZJ.isSingleImage();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJI() {
        return this.LIZJ.isSingleImageAsVideo();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIII() {
        return this.LIZJ.isSingleVideo();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIJ() {
        return this.LIZJ.isMultiImage();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LIZJ() {
        if (((ArrayList) this.LIZIZ).size() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJIIIIZZ() {
        return ((Boolean) this.LJ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC756950Tfu
    public final C723090SHw getMusicInfo() {
        return this.LIZJ.getAudioData().getMusicInfo();
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJIJ() {
        this.LIZLLL = null;
        Iterator<InterfaceC741680SwN> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIL(null);
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final long getPlayDuration() {
        Iterator<InterfaceC741680SwN> it = this.LIZIZ.iterator();
        int playDuration = 0;
        while (it.hasNext()) {
            playDuration += it.next().getPlayDuration();
        }
        return playDuration;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJIJJ() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        List<InfiniPackData> packData = this.LIZJ.getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel.isAICreationForSave()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJI() {
        if (this.LIZJ.getAudioData().getMusicFilePath().length() != 0 && this.LIZJ.getAudioData().getMusicDuration() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJJIIZI() {
        List<InterfaceC741680SwN> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<InterfaceC741680SwN> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getData());
        }
        this.LIZJ.syncPackData(TypeIntrinsics.asMutableList(arrayList));
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIJIIJIL() {
        List<InterfaceC741680SwN> list = this.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<InterfaceC741680SwN> it = list.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIJIL(it.next().getData())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LIZIZ() {
        String aigcGenerateResourceType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AICreationQueueInfo aiCreationQueueInfo;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        AICreationEditModel aiCreationEditModel2;
        List<InfiniPackData> packData = this.LIZJ.getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            for (InfiniPackData infiniPackData : packData) {
                InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData2 != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel2 = editPageSlideEffectMobModel2.getAiCreationEditModel()) != null) {
                    aigcGenerateResourceType = aiCreationEditModel2.getAigcGenerateResourceType();
                } else {
                    aigcGenerateResourceType = null;
                }
                if (!Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue())) {
                    if (AigcRefactorMultiModeEnable.LIZ() && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null && aiCreationQueueInfo.getMediaType() == AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto.getValue()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void restore() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVPerformance.a.start("performance_restore", "restore start");
        ((ArrayList) this.LIZIZ).clear();
        Iterator<InfiniPackData> it = this.LIZJ.getPackData().iterator();
        while (it.hasNext()) {
            InfiniPackDelegateOld infiniPackDelegateOldLJJJIL = LJJJIL(it.next());
            ((ArrayList) this.LIZIZ).add(infiniPackDelegateOldLJJJIL);
            AVPerformance aVPerformance = AVPerformance.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createPack ");
            sb.append(infiniPackDelegateOldLJJJIL.getMode());
            aVPerformance.step("performance_restore", StringBuilderCache.release(sb));
        }
        LJJIIZI();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AVPerformance aVPerformance2 = AVPerformance.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restore end , cost ");
        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb2.append(j);
        sb2.append("ms");
        aVPerformance2.end("performance_restore", StringBuilderCache.release(sb2));
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("restore Tot ");
        sb3.append(j);
        sb3.append(". size ");
        sb3.append(this.LIZJ.getPackData().size());
        sb3.append(". Avg ");
        sb3.append(j / this.LIZJ.getPackData().size());
        sb3.append('.');
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized boolean LJJIIJZLJL(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        pack.LJJIL(null);
        return ((ArrayList) this.LIZIZ).remove(pack);
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJJIJIL(InfiniMultiNLEHelper nleHelper) {
        Intrinsics.checkNotNullParameter(nleHelper, "nleHelper");
        this.LIZLLL = nleHelper;
        Iterator<InterfaceC741680SwN> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIL(nleHelper);
        }
    }

    public InfiniProjectDelegateOld(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = new ArrayList();
        this.LIZJ = creationData.getEditorData();
        try {
            NLE.LIZ.LIZIZ(false);
            C1766520vxf.LIZ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.InfiniProjectDelegateOld", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 446));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1386520m4l
    public final InfiniProjectData LIZ(boolean z) {
        List<InterfaceC741680SwN> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<InterfaceC741680SwN> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ(z));
        }
        List<InfiniPackData> listAsMutableList = TypeIntrinsics.asMutableList(arrayList);
        for (InfiniPackData infiniPackData : listAsMutableList) {
            if (!infiniPackData.getSyntheticData().getUseCanvasSize()) {
                infiniPackData.getSyntheticData().setUseCanvasSize(LJJJI(infiniPackData, this.LIZJ));
            }
            int i = 1;
            if (infiniPackData.getSyntheticData().getExportSizeType() != 1) {
                InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
                InfiniProjectData infiniProjectData = this.LIZJ;
                int exportSizeType = infiniPackData.getSyntheticData().getExportSizeType();
                if (!LJJJI(infiniPackData, infiniProjectData)) {
                    i = exportSizeType;
                }
                syntheticData.setExportSizeType(i);
            }
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("project store - exportSizeType: ");
            sb.append(infiniPackData.getSyntheticData().getExportSizeType());
            C1G59.LIZJ(infiniFramework, StringBuilderCache.release(sb));
        }
        this.LIZJ.syncPackData(listAsMutableList);
        return this.LIZJ;
    }

    public final InfiniPackDelegateOld LJJJIL(InfiniPackData infiniPackData) {
        NLEModel nLEModelLJIIIZ;
        NLEModel nLEModelLJIIIZ2;
        InfiniPackDelegateOld infiniPackDelegateOld = new InfiniPackDelegateOld(infiniPackData, this.LIZ);
        NLEEditor nLEEditor = new NLEEditor();
        C417930GKe.LIZ(infiniPackDelegateOld.LIZ, infiniPackDelegateOld.LIZLLL);
        NLEError nLEErrorLJIILIIL = nLEEditor.LJIILIIL(infiniPackDelegateOld.LIZLLL.getNleString());
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLEEditor restore retCode ");
        sb.append(nLEErrorLJIILIIL);
        C1G59.LJIILJJIL(infiniFramework, "restore", StringBuilderCache.release(sb));
        NLEError nLEError = NLEError.SUCCESS;
        if (nLEErrorLJIILIIL == nLEError) {
            NLEModel nLEModelLJIIIZ3 = nLEEditor.LJIIIZ();
            NLEMediaPublicJniJNI.NLERenderResourceUtil_setNLEResourceNecessary(NLEModel.LJJJJL(nLEModelLJIIIZ3), nLEModelLJIIIZ3, 2L, -1000L);
            NLEModel nLEModelLJIIIZ4 = nLEEditor.LJIIIZ();
            if (nLEModelLJIIIZ4 != null && nLEModelLJIIIZ4.LJJJLL() != null) {
                C1G59.LJIILJJIL(infiniFramework, "restore", "restore by NLEEditor SUCCESS");
                nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("NLEEditor restore mainTrack null ");
                sb2.append(nLEEditor.LJIIIZ());
                C1G59.LJII(infiniFramework, "restore", StringBuilderCache.release(sb2));
                C1G59.LJIILJJIL(infiniFramework, "restore", "nleJson: " + infiniPackDelegateOld.LIZLLL.getNleString());
                C762520Tot.LIZIZ(infiniPackDelegateOld.LIZ, nLEEditor);
                C1G59.LJII(infiniFramework, "restore", "NLEEditor/NleTemplateEditor tryRestoreByTemplate result " + nLEEditor.LJIIIZ());
                nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
            }
        } else {
            CutsameResourceHelper.LIZ();
            NLETemplateEditor nLETemplateEditor = new NLETemplateEditor();
            NLEError nLEErrorLJIILIIL2 = nLETemplateEditor.LJIILIIL(infiniPackDelegateOld.LIZLLL.getNleString());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("NLETemplateEditor restore retCode ");
            sb3.append(nLEErrorLJIILIIL2);
            C1G59.LJIILJJIL(infiniFramework, "restore", StringBuilderCache.release(sb3));
            if (nLEErrorLJIILIIL2 == nLEError && (nLEModelLJIIIZ = nLETemplateEditor.LJIIIZ()) != null && nLEModelLJIIIZ.LJJJLL() != null) {
                C1G59.LJIILJJIL(infiniFramework, "restore", "restore by NLETemplateEditor SUCCESS");
                nLEModelLJIIIZ2 = nLETemplateEditor.LJIIIZ();
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("NleTemplateEditor restore mainTrack null  ");
                sb4.append(nLETemplateEditor.LJIIIZ());
                C1G59.LJII(infiniFramework, "restore", StringBuilderCache.release(sb4));
                C1G59.LJIILJJIL(infiniFramework, "restore", "nleJson: " + infiniPackDelegateOld.LIZLLL.getNleString());
                C762520Tot.LIZIZ(infiniPackDelegateOld.LIZ, nLEEditor);
                C1G59.LJII(infiniFramework, "restore", "NLEEditor/NleTemplateEditor tryRestoreByTemplate result " + nLEEditor.LJIIIZ());
                nLEModelLJIIIZ2 = nLEEditor.LJIIIZ();
            }
        }
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "let(...)");
        infiniPackDelegateOld.LIZIZ = nLEModelLJIIIZ2;
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModelLJIIIZ2.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        infiniPackDelegateOld.LIZJ = nLEModelLJJJJ;
        return infiniPackDelegateOld;
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJIIZILJ(int i, InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        pack.LJJIL(this.LIZLLL);
        if (i == -1) {
            ((ArrayList) this.LIZIZ).add(pack);
        } else {
            ((ArrayList) this.LIZIZ).add(i, pack);
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJIIJ(AVMusic aVMusic, AbstractC722690SGi scenario) {
        long chorusStartTime;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        InfiniAudioModel audioData = this.LIZJ.getAudioData();
        if (audioData.needUpdate(aVMusic, scenario)) {
            audioData.setMusic(aVMusic, scenario, null);
            if (aVMusic != null) {
                int musicDuration = audioData.getMusicDuration();
                if (!LJFF() && !LJI() && !CreationReviewerExtKt.c(this.LIZ)) {
                    if (this.LIZJ.isImageMode() && !LJFF()) {
                        if (!audioData.getMusicModel().getUseWholeMusic()) {
                            musicDuration = Math.min(60000, musicDuration);
                        }
                    } else if (this.LIZJ.isSlides()) {
                        if (!audioData.getMusicModel().getUseWholeMusic()) {
                            musicDuration = Math.min(60000, musicDuration);
                        }
                    } else {
                        musicDuration = Math.min(musicDuration, (int) getPlayDuration());
                    }
                } else {
                    musicDuration = Math.min(Math.max(musicDuration, LJFF.getValue().intValue()), LJI.getValue().intValue());
                }
                long j = musicDuration;
                if (Intrinsics.areEqual(scenario, C0SG3.LIZ) && audioData.getMusicStartTime() > 0) {
                    chorusStartTime = audioData.getMusicStartTime();
                } else {
                    chorusStartTime = (long) audioData.getChorusStartTime(j);
                }
                audioData.updateMusicPlayInfo(new InfiniMusicPlayInfo(chorusStartTime, j, audioData.getMusicModel().getEnableMusicLoop(), audioData.getMusicModel().getUseWholeMusic(), 0));
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJIILLIIL(InfiniComposer composer, Pair<Integer, Integer> surfaceSize) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVPerformance.a.start("performance_restore_first_time", "restore start");
        ((ArrayList) this.LIZIZ).clear();
        for (PackComposer packComposer : composer.getPacks()) {
            InterfaceC741680SwN interfaceC741680SwNLJIILIIL = LJIILIIL(packComposer, surfaceSize);
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("restoreFirstTime createPack ");
            InfiniPackDelegateOld infiniPackDelegateOld = (InfiniPackDelegateOld) interfaceC741680SwNLJIILIIL;
            sb.append(infiniPackDelegateOld.getMode());
            C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb));
            packComposer.setThePack(interfaceC741680SwNLJIILIIL);
            AVPerformance aVPerformance = AVPerformance.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createPack ");
            sb2.append(infiniPackDelegateOld.getMode());
            aVPerformance.step("performance_restore_first_time", StringBuilderCache.release(sb2));
            ((ArrayList) this.LIZIZ).add(interfaceC741680SwNLJIILIIL);
        }
        LJJIIZI();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AVPerformance aVPerformance2 = AVPerformance.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("restore end , cost ");
        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
        sb3.append(j);
        sb3.append("ms");
        aVPerformance2.end("performance_restore_first_time", StringBuilderCache.release(sb3));
        ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("restoreFirstTime Tot ");
        sb4.append(j);
        sb4.append(". size ");
        sb4.append(this.LIZJ.getPackData().size());
        sb4.append(". Avg ");
        sb4.append(j / this.LIZJ.getPackData().size());
        sb4.append('.');
        C1G59.LJIILIIL(infiniFramework2, StringBuilderCache.release(sb4));
    }

    public final boolean LJJJI(InfiniPackData infiniPackData, InfiniProjectData infiniProjectData) {
        InfiniProjectStickerData projectStickerData;
        List<InteractStickerStruct> allProjectStickerStruct;
        int canvasHeightOnSurface = infiniPackData.getSyntheticData().getCanvasHeightOnSurface();
        float f = (canvasHeightOnSurface - r1) / 2.0f;
        float originalHeightOnSurface = infiniPackData.getSyntheticData().getOriginalHeightOnSurface() + f;
        if (infiniProjectData != null && (projectStickerData = infiniProjectData.getProjectStickerData()) != null && (allProjectStickerStruct = projectStickerData.getAllProjectStickerStruct()) != null) {
            for (InteractStickerStruct interactStickerStruct : allProjectStickerStruct) {
                StickerUtils stickerUtils = StickerUtils.INSTANCE;
                if (stickerUtils.isProjectSticker(interactStickerStruct.getType()) && (StickerCheckExpand.get() == 2 || (StickerCheckExpand.get() == 1 && !stickerUtils.isFlashMobSticker(interactStickerStruct.getType())))) {
                    ToolsLogUtil.i(C418520GMl.LIZIZ, "InfiniProject.kt checkUseCanvasForProject, sticker position, 命中实验，不因外挂贴纸扩容");
                } else {
                    NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
                    if (normalTrackTimeStampLJ != null) {
                        normalTrackTimeStampLJ.getY();
                        normalTrackTimeStampLJ.getHeight();
                        float f2 = 2;
                        float f3 = canvasHeightOnSurface;
                        float y = (normalTrackTimeStampLJ.getY() - (normalTrackTimeStampLJ.getHeight() / f2)) * f3;
                        float y2 = (normalTrackTimeStampLJ.getY() + (normalTrackTimeStampLJ.getHeight() / f2)) * f3;
                        if (y < f || y2 > originalHeightOnSurface) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJIIJJI(Pair<Integer, Integer> surfaceSize, RenderChangeFrom buzFrom) {
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(buzFrom, "buzFrom");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
            boolean zIs9to16 = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).is9to16();
            Pair pair = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getRotatedHeight()));
            InterfaceC761140Tmf.LIZ.getClass();
            float fLIZ = C761130Tme.LIZ(pair, surfaceSize, zIs9to16);
            InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ();
            ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090SguLJJLIIIIJ.LJIL();
            boolean z = false;
            if (clipTransformDecorationLJIL.getFitScale() != fLIZ) {
                interfaceC732090SguLJJLIIIIJ.LIZ(clipTransformDecorationLJIL.getScale() * (fLIZ / clipTransformDecorationLJIL.getFitScale()), fLIZ);
            }
            C762070ToA c762070ToA = C761400Tn5.LIZ;
            PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniProject.updateCanvasSize", buzFrom, new C762170ToK(pair, surfaceSize, 4), z, 24), new C762440Tol());
            InterfaceC762350Toc interfaceC762350TocLJJIII = interfaceC741680SwN.getEditor().LJIIJ().LJJIII();
            PreviewRenderInfo previewInfo = interfaceC762350TocLJJIII.getPreviewInfo();
            if (previewInfo.getCanvasWidthOnSurface() != previewRenderInfoLIZ.getCanvasWidthOnSurface() || previewInfo.getCanvasHeightOnSurface() != previewRenderInfoLIZ.getCanvasHeightOnSurface() || previewInfo.getOriginWidthOnSurface() != previewRenderInfoLIZ.getOriginWidthOnSurface() || previewInfo.getOriginalHeightOnSurface() != previewRenderInfoLIZ.getOriginalHeightOnSurface()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCanvasSize: surface(");
                sb.append(surfaceSize.getFirst().intValue());
                sb.append(',');
                sb.append(surfaceSize.getSecond().intValue());
                sb.append(")\nresource(");
                sb.append(((Number) pair.getFirst()).intValue());
                sb.append(',');
                sb.append(((Number) pair.getSecond()).intValue());
                sb.append(")\nmaxCanvas(");
                sb.append(previewRenderInfoLIZ.getCanvasWidthOnSurface());
                sb.append(',');
                sb.append(previewRenderInfoLIZ.getCanvasHeightOnSurface());
                sb.append(")\nrenderCanvas(");
                sb.append(previewRenderInfoLIZ.getRenderCanvasWidth());
                sb.append(',');
                sb.append(previewRenderInfoLIZ.getRenderCanvasHeight());
                sb.append(')');
                C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, StringBuilderCache.release(sb));
                interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0565  */
    @Override // X.InterfaceC756950Tfu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC741680SwN LJIILIIL(com.ss.android.ugc.aweme.services.composer.editor.PackComposer r120, kotlin.Pair<java.lang.Integer, java.lang.Integer> r121) {
        /*
            Method dump skipped, instructions count: 1592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniProjectDelegateOld.LJIILIIL(com.ss.android.ugc.aweme.services.composer.editor.PackComposer, kotlin.Pair):X.0SwN");
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJJII(List packs, Function1 added, boolean z) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        Intrinsics.checkNotNullParameter(added, "added");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!z) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
                linkedHashMap.put(interfaceC741680SwN.getData().getUuid(), interfaceC741680SwN);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = packs.iterator();
        while (it2.hasNext()) {
            InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) it2.next();
            interfaceC741680SwN2.LJJIL(this.LIZLLL);
            added.invoke(interfaceC741680SwN2);
            arrayList.add(interfaceC741680SwN2);
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(arrayList);
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((InterfaceC741680SwN) it3.next()).LJJIL(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0SwN] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld, java.lang.Object] */
    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJII(List packDatas, Function1 added, boolean z) {
        Intrinsics.checkNotNullParameter(packDatas, "packDatas");
        Intrinsics.checkNotNullParameter(added, "added");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!z) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
                linkedHashMap.put(interfaceC741680SwN.getData().getUuid(), interfaceC741680SwN);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = packDatas.iterator();
        while (it2.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it2.next();
            ?? LJJJIL = (InterfaceC741680SwN) linkedHashMap.get(infiniPackData.getUuid());
            if (LJJJIL == 0) {
                LJJJIL = LJJJIL(infiniPackData);
                LJJJIL.LJI = this.LIZLLL;
                added.invoke(LJJJIL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sort: ");
                sb.append(infiniPackData.getUuid());
                sb.append(" new create");
                StringBuilderCache.release(sb);
            } else {
                LJJJIL.getData().setCoverUrl(infiniPackData.getCoverUrl());
                linkedHashMap.remove(infiniPackData.getUuid());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sort: ");
                sb2.append(infiniPackData.getUuid());
                sb2.append(" hit cache");
                StringBuilderCache.release(sb2);
            }
            arrayList.add(LJJJIL);
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(arrayList);
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((InterfaceC741680SwN) it3.next()).LJJIL(null);
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final synchronized void LJJJ(List composers, Function1 added, boolean z, boolean z2) {
        Integer numValueOf;
        InfiniPackData data;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(composers, "composers");
        Intrinsics.checkNotNullParameter(added, "added");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
            linkedHashMap.put(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).getOriginResourcePath(), interfaceC741680SwN);
        }
        ArrayList arrayList = new ArrayList();
        Pair<Integer, Integer> pairLIZIZ = C2276561Dwx.LIZIZ(this.LIZ);
        Iterator it2 = composers.iterator();
        while (true) {
            Integer numValueOf2 = null;
            if (!it2.hasNext()) {
                break;
            }
            PackComposer packComposer = (PackComposer) it2.next();
            InterfaceC741680SwN interfaceC741680SwNLJIILIIL = (InterfaceC741680SwN) linkedHashMap.get(packComposer.getClips().get(0).getFileUri());
            if (interfaceC741680SwNLJIILIIL != null && (data = interfaceC741680SwNLJIILIIL.getData()) != null && (livePhotoData = data.getLivePhotoData()) != null) {
                numValueOf = Integer.valueOf(livePhotoData.getMode());
            } else {
                numValueOf = null;
            }
            LivePhotoComposer livePhotoComposer = packComposer.getLivePhotoComposer();
            if (livePhotoComposer != null) {
                numValueOf2 = Integer.valueOf(livePhotoComposer.getMode());
            }
            boolean zAreEqual = true ^ Intrinsics.areEqual(numValueOf, numValueOf2);
            if (interfaceC741680SwNLJIILIIL == null || !z || (zAreEqual && ((Boolean) EditPageImportLivePhotoFromAlbum.LIZ.getValue()).booleanValue())) {
                interfaceC741680SwNLJIILIIL = LJIILIIL(packComposer, pairLIZIZ);
                ((InfiniPackDelegateOld) interfaceC741680SwNLJIILIIL).LJI = this.LIZLLL;
                added.invoke(interfaceC741680SwNLJIILIIL);
            } else {
                linkedHashMap.remove(packComposer.getClips().get(0).getFileUri());
            }
            arrayList.add(interfaceC741680SwNLJIILIIL);
        }
        if (z2) {
            Iterator it3 = ((ArrayList) this.LIZIZ).iterator();
            int i = 0;
            int i2 = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InterfaceC741680SwN interfaceC741680SwN2 = (InterfaceC741680SwN) next;
                if (C760580Tll.LJII(interfaceC741680SwN2)) {
                    arrayList.add(i2, interfaceC741680SwN2);
                }
                Iterator it4 = arrayList.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next2 = it4.next();
                        if (Intrinsics.areEqual(((InterfaceC741680SwN) next2).getData().getUuid(), interfaceC741680SwN2.getData().getUuid())) {
                            if (next2 != null) {
                                i2++;
                            }
                        }
                    }
                }
                i = i3;
            }
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(arrayList);
        Iterator it5 = linkedHashMap.values().iterator();
        while (it5.hasNext()) {
            ((InterfaceC741680SwN) it5.next()).LJJIL(null);
        }
    }
}

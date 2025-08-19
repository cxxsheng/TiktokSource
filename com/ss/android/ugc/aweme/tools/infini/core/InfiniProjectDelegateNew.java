package com.ss.android.ugc.aweme.tools.infini.core;

import X.AbstractC722690SGi;
import X.C0SG3;
import X.C0SKI;
import X.C723090SHw;
import X.C760290TlI;
import X.C760470Tla;
import X.C761130Tme;
import X.C761400Tn5;
import X.C762070ToA;
import X.C762170ToK;
import X.C762410Toi;
import X.C762440Tol;
import X.C767430Two;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC761140Tmf;
import X.InterfaceC762350Toc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.experiment.EditPageImportLivePhotoFromAlbum;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.LivePhotoComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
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
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniProject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniProjectDelegateNew implements InterfaceC756950Tfu {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InfiniProject LIZ;

    static {
        Companion.LIZ();
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJJIIZI() {
        this.LIZ.LJJIIZI();
    }

    @Override // X.InterfaceC756950Tfu
    public final List<InterfaceC741680SwN> LJJIJLIJ() {
        return this.LIZ.LIZLLL;
    }

    @Override // X.InterfaceC756950Tfu
    public final CreationData getCreationData() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.InterfaceC756950Tfu
    public final InfiniProjectData getData() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC756950Tfu
    public final long getPlayDuration() {
        return C760470Tla.LIZ(this.LIZ);
    }

    public static final class Companion {
        public static void LIZ() {
            InfiniPack.LJIIIIZZ = AFLambdaS375S0000000_18.get$arr$(196);
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LIZLLL() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.isSlides();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJFF() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.isSingleImage();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJI() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.isSingleImageAsVideo();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIII() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.isSingleVideo();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIJ() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.isMultiImage();
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LIZJ() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        if (((ArrayList) infiniProject.LIZJ).size() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJIIIIZZ() {
        InfiniProject infiniProject = this.LIZ;
        return infiniProject.LIZ.LIZ.invoke(infiniProject).booleanValue();
    }

    @Override // X.InterfaceC756950Tfu
    public final C723090SHw getMusicInfo() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        return infiniProject.LJ.getAudioData().getMusicInfo();
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJIJ() {
        InfiniProject infiniProject = this.LIZ;
        infiniProject.getClass();
        ToolsLogger.LIZ.LIZJ(C767430Two.LIZIZ, "Project.releaseNLEHelper");
        infiniProject.LJFF = null;
        Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
        while (it.hasNext()) {
            ((InfiniPack) it.next()).LJI = null;
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJI() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        if (infiniProject.LJ.getAudioData().getMusicFilePath().length() != 0 && infiniProject.LJ.getAudioData().getMusicDuration() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIJIIJIL() {
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        List<InfiniPack> list = infiniProject.LIZJ;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (InfiniPackDataReviewerExtKt.LJJIJIL(((InfiniPack) it.next()).LIZIZ)) {
                return true;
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
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        List<InfiniPackData> packData = infiniProject.LJ.getPackData();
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
    public final boolean LJIJJ() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        List<InfiniPackData> packData = infiniProject.LJ.getPackData();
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
    public final void restore() {
        Function1<CreationData, Unit> function1;
        Function1<CreationData, Unit> function12;
        InfiniProject infiniProject = this.LIZ;
        C0SKI c0ski = infiniProject.LIZ.LIZJ;
        if (c0ski != null && (function12 = c0ski.LIZJ) != null) {
            function12.invoke(infiniProject.LIZIZ);
        }
        InfiniProject infiniProject2 = this.LIZ;
        synchronized (infiniProject2) {
            ToolsLogger.LIZ.LIZJ(C767430Two.LIZIZ, "Project.restore");
            long jCurrentTimeMillis = System.currentTimeMillis();
            AVPerformance.a.start("performance_restore", "restore start");
            ((ArrayList) infiniProject2.LIZLLL).clear();
            ((ArrayList) infiniProject2.LIZJ).clear();
            Iterator<InfiniPackData> it = infiniProject2.LJ.getPackData().iterator();
            while (it.hasNext()) {
                InfiniPack infiniPackLJJJJ = infiniProject2.LJJJJ(it.next());
                ((ArrayList) infiniProject2.LIZLLL).add(infiniPackLJJJJ.LIZLLL);
                ((ArrayList) infiniProject2.LIZJ).add(infiniPackLJJJJ);
                AVPerformance aVPerformance = AVPerformance.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createPack ");
                sb.append(infiniPackLJJJJ.LIZIZ.getMode());
                aVPerformance.step("performance_restore", StringBuilderCache.release(sb));
            }
            infiniProject2.LJJIIZI();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AVPerformance aVPerformance2 = AVPerformance.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("restore end , cost ");
            long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            sb2.append(j);
            sb2.append("ms");
            aVPerformance2.end("performance_restore", StringBuilderCache.release(sb2));
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Project.restore | totalTime(");
            sb3.append(j);
            sb3.append("), size(");
            sb3.append(infiniProject2.LJ.getPackData().size());
            sb3.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb3));
        }
        InfiniProject infiniProject3 = this.LIZ;
        C0SKI c0ski2 = infiniProject3.LIZ.LIZJ;
        if (c0ski2 != null && (function1 = c0ski2.LIZLLL) != null) {
            function1.invoke(infiniProject3.LIZIZ);
        }
    }

    public InfiniProjectDelegateNew(InfiniProject project) {
        Intrinsics.checkNotNullParameter(project, "project");
        this.LIZ = project;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1386520m4l
    public final InfiniProjectData LIZ(boolean z) {
        return this.LIZ.LIZ(z);
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJJIIJZLJL(InterfaceC741680SwN pack) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniProject infiniProject = this.LIZ;
        InfiniPack pack2 = ((C760290TlI) pack).LIZ;
        synchronized (infiniProject) {
            Intrinsics.checkNotNullParameter(pack2, "pack");
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.addPack(");
            sb.append(pack2.hashCode());
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            pack2.LJI = null;
            ((ArrayList) infiniProject.LIZLLL).remove(pack2.LIZLLL);
            zRemove = ((ArrayList) infiniProject.LIZJ).remove(pack2);
        }
        return zRemove;
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJJIJIL(InfiniMultiNLEHelper nleHelper) {
        Intrinsics.checkNotNullParameter(nleHelper, "nleHelper");
        InfiniProject infiniProject = this.LIZ;
        infiniProject.getClass();
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Project.initNLEHelper(");
        sb.append(nleHelper.getClass().getSimpleName());
        sb.append('-');
        sb.append(nleHelper.hashCode());
        sb.append(')');
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        infiniProject.LJFF = nleHelper;
        Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
        while (it.hasNext()) {
            ((InfiniPack) it.next()).LJI = nleHelper;
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final InterfaceC741680SwN LJIILIIL(PackComposer packComposer, Pair<Integer, Integer> surfaceSize) {
        Intrinsics.checkNotNullParameter(packComposer, "packComposer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        return this.LIZ.LJJJIL(packComposer, surfaceSize).LIZLLL;
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJIIZILJ(int i, InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniProject infiniProject = this.LIZ;
        InfiniPack pack2 = ((C760290TlI) pack).LIZ;
        synchronized (infiniProject) {
            Intrinsics.checkNotNullParameter(pack2, "pack");
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.addPack(");
            sb.append(pack2.hashCode());
            sb.append(", ");
            sb.append(i);
            sb.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            pack2.LJI = infiniProject.LJFF;
            if (i == -1) {
                ((ArrayList) infiniProject.LIZLLL).add(pack2.LIZLLL);
                ((ArrayList) infiniProject.LIZJ).add(pack2);
            } else {
                ((ArrayList) infiniProject.LIZLLL).add(i, pack2.LIZLLL);
                ((ArrayList) infiniProject.LIZJ).add(i, pack2);
            }
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final boolean LJIIJ(AVMusic aVMusic, AbstractC722690SGi scenario) {
        long chorusStartTime;
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        InfiniProject infiniProject = this.LIZ;
        Intrinsics.checkNotNullParameter(infiniProject, "<this>");
        InfiniAudioModel audioData = infiniProject.LJ.getAudioData();
        if (audioData.needUpdate(aVMusic, scenario)) {
            audioData.setMusic(aVMusic, scenario, null);
            if (aVMusic != null) {
                int musicDuration = audioData.getMusicDuration();
                if (!infiniProject.LJ.isSingleImage() && !infiniProject.LJ.isSingleImageAsVideo() && !CreationReviewerExtKt.c(infiniProject.LIZIZ)) {
                    if (infiniProject.LJ.isImageMode() && !infiniProject.LJ.isSingleImage()) {
                        if (!audioData.getMusicModel().getUseWholeMusic()) {
                            musicDuration = Math.min(60000, musicDuration);
                        }
                    } else if (infiniProject.LJ.isSlides()) {
                        if (!audioData.getMusicModel().getUseWholeMusic()) {
                            musicDuration = Math.min(60000, musicDuration);
                        }
                    } else {
                        musicDuration = Math.min(musicDuration, (int) C760470Tla.LIZ(infiniProject));
                    }
                } else {
                    musicDuration = Math.min(Math.max(musicDuration, InfiniProject.LJI.getValue().intValue()), InfiniProject.LJII.getValue().intValue());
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
    public final void LJIIJJI(Pair<Integer, Integer> surfaceSize, RenderChangeFrom buzFrom) {
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(buzFrom, "buzFrom");
        InfiniProject infiniProject = this.LIZ;
        infiniProject.getClass();
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Project.updateCanvasSize(");
        sb.append(surfaceSize);
        sb.append(") | from(");
        sb.append(buzFrom);
        sb.append(')');
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
        while (it.hasNext()) {
            InfiniPack infiniPack = (InfiniPack) it.next();
            boolean zIs9to16 = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack.LIZIZ.getOriginDataList())).is9to16();
            Pair pair = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack.LIZIZ.getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack.LIZIZ.getOriginDataList())).getRotatedHeight()));
            InterfaceC761140Tmf.LIZ.getClass();
            float fLIZ = C761130Tme.LIZ(pair, surfaceSize, zIs9to16);
            InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = infiniPack.getEditor().LJIIJ().LJJLIIIIJ();
            ClipTransformDecoration clipTransformDecorationLJIL = interfaceC732090SguLJJLIIIIJ.LJIL();
            boolean z = false;
            if (clipTransformDecorationLJIL.getFitScale() != fLIZ) {
                interfaceC732090SguLJJLIIIIJ.LIZ(clipTransformDecorationLJIL.getScale() * (fLIZ / clipTransformDecorationLJIL.getFitScale()), fLIZ);
            }
            C762070ToA c762070ToA = C761400Tn5.LIZ;
            PreviewRenderInfo previewRenderInfoLIZ = C761400Tn5.LIZ(new C762410Toi("InfiniProject.updateCanvasSize", buzFrom, new C762170ToK(pair, surfaceSize, 4), z, 24), new C762440Tol());
            InterfaceC762350Toc interfaceC762350TocLJJIII = infiniPack.getEditor().LJIIJ().LJJIII();
            PreviewRenderInfo previewInfo = interfaceC762350TocLJJIII.getPreviewInfo();
            if (previewInfo.getCanvasWidthOnSurface() != previewRenderInfoLIZ.getCanvasWidthOnSurface() || previewInfo.getCanvasHeightOnSurface() != previewRenderInfoLIZ.getCanvasHeightOnSurface() || previewInfo.getOriginWidthOnSurface() != previewRenderInfoLIZ.getOriginWidthOnSurface() || previewInfo.getOriginalHeightOnSurface() != previewRenderInfoLIZ.getOriginalHeightOnSurface()) {
                interfaceC762350TocLJJIII.LIZIZ(previewRenderInfoLIZ, false, false);
            }
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJIILLIIL(InfiniComposer composer, Pair<Integer, Integer> surfaceSize) {
        Function2<CreationData, InfiniComposer, Unit> function2;
        Function2<CreationData, InfiniComposer, Unit> function22;
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        InfiniProject infiniProject = this.LIZ;
        C0SKI c0ski = infiniProject.LIZ.LIZJ;
        if (c0ski != null && (function22 = c0ski.LIZ) != null) {
            function22.invoke(infiniProject.LIZIZ, composer);
        }
        InfiniProject infiniProject2 = this.LIZ;
        synchronized (infiniProject2) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.restoreFirstTime | composer(");
            sb.append(composer.hashCode());
            sb.append("), surfaceSize(");
            sb.append(surfaceSize);
            sb.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            AVPerformance.a.start("performance_restore_first_time", "restore start");
            ((ArrayList) infiniProject2.LIZLLL).clear();
            ((ArrayList) infiniProject2.LIZJ).clear();
            for (PackComposer packComposer : composer.getPacks()) {
                InfiniPack infiniPackLJJJIL = infiniProject2.LJJJIL(packComposer, surfaceSize);
                ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                C767430Two c767430Two2 = C767430Two.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Project.restoreFirstTime | createPack ");
                sb2.append(infiniPackLJJJIL.LIZIZ.getMode());
                toolsLogger2.LIZJ(c767430Two2, StringBuilderCache.release(sb2));
                packComposer.setThePack(infiniPackLJJJIL);
                AVPerformance aVPerformance = AVPerformance.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("createPack ");
                sb3.append(infiniPackLJJJIL.LIZIZ.getMode());
                aVPerformance.step("performance_restore_first_time", StringBuilderCache.release(sb3));
                ((ArrayList) infiniProject2.LIZLLL).add(infiniPackLJJJIL.LIZLLL);
                ((ArrayList) infiniProject2.LIZJ).add(infiniPackLJJJIL);
            }
            infiniProject2.LJJIIZI();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            AVPerformance aVPerformance2 = AVPerformance.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("restore end , cost ");
            long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            sb4.append(j);
            sb4.append("ms");
            aVPerformance2.end("performance_restore_first_time", StringBuilderCache.release(sb4));
            ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
            C767430Two c767430Two3 = C767430Two.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Project.restoreFirstTime | totalTime(");
            sb5.append(j);
            sb5.append("), size(");
            sb5.append(infiniProject2.LJ.getPackData().size());
            sb5.append(')');
            toolsLogger3.LIZJ(c767430Two3, StringBuilderCache.release(sb5));
        }
        InfiniProject infiniProject3 = this.LIZ;
        C0SKI c0ski2 = infiniProject3.LIZ.LIZJ;
        if (c0ski2 != null && (function2 = c0ski2.LIZIZ) != null) {
            function2.invoke(infiniProject3.LIZIZ, composer);
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJII(List packDatas, Function1 added, boolean z) {
        Intrinsics.checkNotNullParameter(packDatas, "packDatas");
        Intrinsics.checkNotNullParameter(added, "added");
        InfiniProject infiniProject = this.LIZ;
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(added, (Function1<? super PublishCheckModel, Unit>) 468);
        synchronized (infiniProject) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.updatePackByPackDatas | packDatas.size(");
            sb.append(packDatas.size());
            sb.append("), force(");
            sb.append(z);
            sb.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            toolsLogger.LIZ(c767430Two, "Project.updatePackByPackDatas | updatePack  ----------------- >");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!z) {
                Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
                while (it.hasNext()) {
                    InfiniPack infiniPack = (InfiniPack) it.next();
                    linkedHashMap.put(infiniPack.LIZIZ.getUuid(), infiniPack);
                    ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                    C767430Two c767430Two2 = C767430Two.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Project.updatePackByPackDatas | oldMap: ");
                    sb2.append(infiniPack.LIZIZ.getUuid());
                    toolsLogger2.LIZ(c767430Two2, StringBuilderCache.release(sb2));
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = packDatas.iterator();
            while (it2.hasNext()) {
                InfiniPackData infiniPackData = (InfiniPackData) it2.next();
                InfiniPack infiniPackLJJJJ = (InfiniPack) linkedHashMap.get(infiniPackData.getUuid());
                if (infiniPackLJJJJ == null) {
                    infiniPackLJJJJ = infiniProject.LJJJJ(infiniPackData);
                    infiniPackLJJJJ.LJI = infiniProject.LJFF;
                    aLambdaS902S0100000_18.invoke(infiniPackLJJJJ);
                    ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                    C767430Two c767430Two3 = C767430Two.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Project.updatePackByPackDatas | sort: ");
                    sb3.append(infiniPackData.getUuid());
                    sb3.append(" new create");
                    toolsLogger3.LIZ(c767430Two3, StringBuilderCache.release(sb3));
                } else {
                    infiniPackLJJJJ.LIZIZ.setCoverUrl(infiniPackData.getCoverUrl());
                    linkedHashMap.remove(infiniPackData.getUuid());
                    ToolsLogger toolsLogger4 = ToolsLogger.LIZ;
                    C767430Two c767430Two4 = C767430Two.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Project.updatePackByPackDatas | sort: ");
                    sb4.append(infiniPackData.getUuid());
                    sb4.append(" hit cache");
                    toolsLogger4.LIZ(c767430Two4, StringBuilderCache.release(sb4));
                }
                arrayList.add(infiniPackLJJJJ);
            }
            ((ArrayList) infiniProject.LIZLLL).clear();
            ((ArrayList) infiniProject.LIZJ).clear();
            List<InterfaceC741680SwN> list = infiniProject.LIZLLL;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((InfiniPack) it3.next()).LIZLLL);
            }
            ((ArrayList) list).addAll(arrayList2);
            ((ArrayList) infiniProject.LIZJ).addAll(arrayList);
            for (InfiniPack infiniPack2 : linkedHashMap.values()) {
                infiniPack2.LJI = null;
                ToolsLogger toolsLogger5 = ToolsLogger.LIZ;
                C767430Two c767430Two5 = C767430Two.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Project.updatePackByPackDatas | release: ");
                sb5.append(infiniPack2.LIZIZ.getUuid());
                toolsLogger5.LIZ(c767430Two5, StringBuilderCache.release(sb5));
            }
            ToolsLogger.LIZ.LIZ(C767430Two.LIZIZ, "Project.updatePackByPackDatas | updatePack  <-----------------");
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJJII(List packs, Function1 added, boolean z) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        Intrinsics.checkNotNullParameter(added, "added");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
        Iterator it = packs.iterator();
        while (it.hasNext()) {
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) it.next();
            Intrinsics.checkNotNull(interfaceC741680SwN, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateNew");
            arrayList.add(((C760290TlI) interfaceC741680SwN).LIZ);
        }
        InfiniProject infiniProject = this.LIZ;
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(added, (Function1<? super PublishCheckModel, Unit>) 469);
        synchronized (infiniProject) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.updatePackByPacks | packs.size(");
            sb.append(arrayList.size());
            sb.append("), force(");
            sb.append(z);
            sb.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            toolsLogger.LIZ(c767430Two, "Project.updatePackByPacks | updatePack  ----------------- >");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!z) {
                Iterator it2 = ((ArrayList) infiniProject.LIZJ).iterator();
                while (it2.hasNext()) {
                    InfiniPack infiniPack = (InfiniPack) it2.next();
                    linkedHashMap.put(infiniPack.LIZIZ.getUuid(), infiniPack);
                    ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                    C767430Two c767430Two2 = C767430Two.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Project.updatePackByPacks | oldMap: ");
                    sb2.append(infiniPack.LIZIZ.getUuid());
                    toolsLogger2.LIZ(c767430Two2, StringBuilderCache.release(sb2));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                InfiniPack infiniPack2 = (InfiniPack) it3.next();
                infiniPack2.LJI = infiniProject.LJFF;
                aLambdaS902S0100000_18.invoke(infiniPack2);
                arrayList2.add(infiniPack2);
            }
            ((ArrayList) infiniProject.LIZLLL).clear();
            ((ArrayList) infiniProject.LIZJ).clear();
            List<InterfaceC741680SwN> list = infiniProject.LIZLLL;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList3.add(((InfiniPack) it4.next()).LIZLLL);
            }
            ((ArrayList) list).addAll(arrayList3);
            ((ArrayList) infiniProject.LIZJ).addAll(arrayList2);
            for (InfiniPack infiniPack3 : linkedHashMap.values()) {
                infiniPack3.LJI = null;
                ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                C767430Two c767430Two3 = C767430Two.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Project.updatePackByPacks | release: ");
                sb3.append(infiniPack3.LIZIZ.getUuid());
                toolsLogger3.LIZ(c767430Two3, StringBuilderCache.release(sb3));
            }
            ToolsLogger.LIZ.LIZ(C767430Two.LIZIZ, "Project.updatePackByPacks | updatePack  <-----------------");
        }
    }

    @Override // X.InterfaceC756950Tfu
    public final void LJJJ(List composers, Function1 added, boolean z, boolean z2) {
        Integer numValueOf;
        InfiniPackData infiniPackData;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(composers, "composers");
        Intrinsics.checkNotNullParameter(added, "added");
        InfiniProject infiniProject = this.LIZ;
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(added, (Function1<? super PublishCheckModel, Unit>) 467);
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 445);
        synchronized (infiniProject) {
            ToolsLogger toolsLogger = ToolsLogger.LIZ;
            C767430Two c767430Two = C767430Two.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Project.updatePackByComposer | composers.size(");
            sb.append(composers.size());
            sb.append("), reusePack(");
            sb.append(z);
            sb.append("), resumeTemplatePack(");
            sb.append(z2);
            sb.append(')');
            toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
            toolsLogger.LIZ(c767430Two, "Project.updatePackByComposer | updatePack  ----------------- >");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ((ArrayList) infiniProject.LIZJ).iterator();
            while (it.hasNext()) {
                InfiniPack infiniPack = (InfiniPack) it.next();
                linkedHashMap.put(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack.LIZIZ.getOriginDataList())).getOriginResourcePath(), infiniPack);
                ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                C767430Two c767430Two2 = C767430Two.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Project.updatePackByComposer | oldMap: ");
                sb2.append(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack.LIZIZ.getOriginDataList())).getOriginResourcePath());
                toolsLogger2.LIZ(c767430Two2, StringBuilderCache.release(sb2));
            }
            ArrayList arrayList = new ArrayList();
            Pair<Integer, Integer> pair = (Pair) aLambdaS849S0100000_18.invoke();
            Iterator it2 = composers.iterator();
            while (true) {
                Integer numValueOf2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                PackComposer packComposer = (PackComposer) it2.next();
                InfiniPack infiniPackLJJJIL = (InfiniPack) linkedHashMap.get(packComposer.getClips().get(0).getFileUri());
                if (infiniPackLJJJIL != null && (infiniPackData = infiniPackLJJJIL.LIZIZ) != null && (livePhotoData = infiniPackData.getLivePhotoData()) != null) {
                    numValueOf = Integer.valueOf(livePhotoData.getMode());
                } else {
                    numValueOf = null;
                }
                LivePhotoComposer livePhotoComposer = packComposer.getLivePhotoComposer();
                if (livePhotoComposer != null) {
                    numValueOf2 = Integer.valueOf(livePhotoComposer.getMode());
                }
                boolean zAreEqual = true ^ Intrinsics.areEqual(numValueOf, numValueOf2);
                if (infiniPackLJJJIL == null || !z || (zAreEqual && ((Boolean) EditPageImportLivePhotoFromAlbum.LIZ.getValue()).booleanValue())) {
                    infiniPackLJJJIL = infiniProject.LJJJIL(packComposer, pair);
                    infiniPackLJJJIL.LJI = infiniProject.LJFF;
                    ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                    C767430Two c767430Two3 = C767430Two.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Project.updatePackByComposer | sort: ");
                    sb3.append(packComposer.getClips().get(0).getFileUri());
                    sb3.append(" new create");
                    toolsLogger3.LIZ(c767430Two3, StringBuilderCache.release(sb3));
                    aLambdaS902S0100000_18.invoke(infiniPackLJJJIL);
                } else {
                    linkedHashMap.remove(packComposer.getClips().get(0).getFileUri());
                }
                arrayList.add(infiniPackLJJJIL);
            }
            if (z2) {
                Iterator it3 = ((ArrayList) infiniProject.LIZJ).iterator();
                int i = 0;
                int i2 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InfiniPack infiniPack2 = (InfiniPack) next;
                    if (InfiniPackDataReviewerExtKt.LJJLIIIJ(infiniPack2.LIZIZ)) {
                        arrayList.add(i2, infiniPack2);
                    }
                    Iterator it4 = arrayList.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Object next2 = it4.next();
                            if (Intrinsics.areEqual(((InfiniPack) next2).LIZIZ.getUuid(), infiniPack2.LIZIZ.getUuid())) {
                                if (next2 != null) {
                                    i2++;
                                }
                            }
                        }
                    }
                    i = i3;
                }
            }
            ((ArrayList) infiniProject.LIZLLL).clear();
            ((ArrayList) infiniProject.LIZJ).clear();
            List<InterfaceC741680SwN> list = infiniProject.LIZLLL;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                arrayList2.add(((InfiniPack) it5.next()).LIZLLL);
            }
            ((ArrayList) list).addAll(arrayList2);
            ((ArrayList) infiniProject.LIZJ).addAll(arrayList);
            for (InfiniPack infiniPack3 : linkedHashMap.values()) {
                infiniPack3.LJI = null;
                ToolsLogger toolsLogger4 = ToolsLogger.LIZ;
                C767430Two c767430Two4 = C767430Two.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Project.updatePackByComposer | release: ");
                sb4.append(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPack3.LIZIZ.getOriginDataList())).getOriginResourcePath());
                toolsLogger4.LIZ(c767430Two4, StringBuilderCache.release(sb4));
            }
            ToolsLogger.LIZ.LIZ(C767430Two.LIZIZ, "Project.updatePackByComposer | updatePack  <-----------------");
        }
    }
}

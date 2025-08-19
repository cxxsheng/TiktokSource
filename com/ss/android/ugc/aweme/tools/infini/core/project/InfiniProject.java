package com.ss.android.ugc.aweme.tools.infini.core.project;

import X.C0TMS;
import X.C1766520vxf;
import X.C418520GMl;
import X.C760460TlZ;
import X.C767430Two;
import X.InterfaceC1386520m4l;
import X.InterfaceC741680SwN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.setting.StickerCheckExpand;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes11.dex */
public final class InfiniProject implements InterfaceC1386520m4l<InfiniProjectData, InfiniComposer> {
    public static final Lazy<Integer> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(561));
    public static final Lazy<Integer> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(560));
    public final C760460TlZ LIZ;
    public final CreationData LIZIZ;
    public final List<InfiniPack> LIZJ;
    public final List<InterfaceC741680SwN> LIZLLL;
    public final InfiniProjectData LJ;
    public InfiniMultiNLEHelper LJFF;

    public final synchronized void LJJIIZI() {
        ToolsLogger.LIZ.LIZJ(C767430Two.LIZIZ, "Project.syncData");
        List<InfiniPack> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<InfiniPack> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZIZ);
        }
        this.LJ.syncPackData(TypeIntrinsics.asMutableList(arrayList));
    }

    public final InfiniPack LJJJJ(InfiniPackData infiniPackData) {
        InfiniPack infiniPack = new InfiniPack(this.LIZ.LIZIZ, infiniPackData, this.LIZIZ);
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pack(");
        sb.append(infiniPack.hashCode());
        sb.append(").restore | start");
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        NLEModel nLEModelInvoke = infiniPack.LIZ.LIZIZ.invoke(infiniPack, infiniPack.LIZJ, infiniPack.LIZIZ);
        infiniPack.LJ = nLEModelInvoke;
        if (nLEModelInvoke == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModelInvoke = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModelInvoke.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        infiniPack.LJFF = nLEModelLJJJJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Pack(");
        sb2.append(infiniPack.hashCode());
        sb2.append(").restore | end");
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb2));
        return infiniPack;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC1386520m4l
    public final InfiniProjectData LIZ(boolean z) {
        ToolsLogger toolsLogger = ToolsLogger.LIZ;
        C767430Two c767430Two = C767430Two.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Project.store | withoutDone(");
        sb.append(z);
        sb.append(')');
        toolsLogger.LIZJ(c767430Two, StringBuilderCache.release(sb));
        List<InfiniPack> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<InfiniPack> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ(z));
        }
        List<InfiniPackData> listAsMutableList = TypeIntrinsics.asMutableList(arrayList);
        for (InfiniPackData infiniPackData : listAsMutableList) {
            if (!infiniPackData.getSyntheticData().getUseCanvasSize()) {
                infiniPackData.getSyntheticData().setUseCanvasSize(LJJJI(infiniPackData, this.LJ));
            }
            int i = 1;
            if (infiniPackData.getSyntheticData().getExportSizeType() != 1) {
                InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
                InfiniProjectData infiniProjectData = this.LJ;
                int exportSizeType = infiniPackData.getSyntheticData().getExportSizeType();
                if (!LJJJI(infiniPackData, infiniProjectData)) {
                    i = exportSizeType;
                }
                syntheticData.setExportSizeType(i);
            }
            ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
            C767430Two c767430Two2 = C767430Two.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Project.store | exportSizeType: ");
            sb2.append(infiniPackData.getSyntheticData().getExportSizeType());
            toolsLogger2.LIZ(c767430Two2, StringBuilderCache.release(sb2));
        }
        this.LJ.syncPackData(listAsMutableList);
        return this.LJ;
    }

    public InfiniProject(C760460TlZ config, CreationData creationData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = config;
        this.LIZIZ = creationData;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = creationData.getEditorData();
        try {
            NLE.LIZ.LIZIZ(false);
            C1766520vxf.LIZ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.co.project.inf160", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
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

    /* JADX WARN: Removed duplicated region for block: B:93:0x0557  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack LJJJIL(com.ss.android.ugc.aweme.services.composer.editor.PackComposer r120, kotlin.Pair<java.lang.Integer, java.lang.Integer> r121) {
        /*
            Method dump skipped, instructions count: 1582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.project.InfiniProject.LJJJIL(com.ss.android.ugc.aweme.services.composer.editor.PackComposer, kotlin.Pair):com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack");
    }
}

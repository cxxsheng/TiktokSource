package com.ss.android.ugc.aweme.tools.infini.core;

import X.C0TWZ;
import X.C1G59;
import X.C620802Nn;
import X.C679530QeK;
import X.C759160TjT;
import X.C760310TlK;
import X.C760520Tlf;
import X.C760680Tlv;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS40S2200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackDelegateOld implements InterfaceC741680SwN {
    public final CreationData LIZ;
    public NLEModel LIZIZ;
    public NLEModel LIZJ;
    public final InfiniPackData LIZLLL;
    public final Lazy LJ;
    public String LJFF;
    public InfiniMultiNLEHelper LJI;

    @Override // X.InterfaceC741680SwN
    public final InfiniPack LJIIL() {
        return null;
    }

    @Override // X.InterfaceC741680SwN
    public final String LJIJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniMultiNLEHelper LJIL() {
        return this.LJI;
    }

    @Override // X.InterfaceC741680SwN
    public final CreationData getCreationData() {
        return this.LIZ;
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniPackData getData() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC741680SwN
    public final InfiniPackMode getMode() {
        return this.LIZLLL.getMode();
    }

    public final String toString() {
        return this.LIZLLL.getUuid();
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJ() {
        ToolsExtKt.runInUIThread(new ALambdaS849S0100000_18(this, 444));
    }

    @Override // X.InterfaceC741680SwN
    @Deprecated(message = "use pack.editor.editor.model instead")
    public final NLEModel LJJIFFI() {
        NLEModel nLEModel = this.LIZIZ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            return null;
        }
        return nLEModel;
    }

    @Override // X.InterfaceC741680SwN
    public final PackEditorRuntime getEditor() {
        return (PackEditorRuntime) this.LJ.getValue();
    }

    @Override // X.InterfaceC741680SwN
    public final int getPlayDuration() {
        return getEditor().LJIIJ().getDuration();
    }

    @Override // X.InterfaceC741680SwN
    public final boolean LJIILJJIL() {
        NLEModel nLEModel = this.LIZIZ;
        NLEModel nLEModel2 = null;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModel3 = this.LIZJ;
        if (nLEModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initModelSnapShot");
        } else {
            nLEModel2 = nLEModel3;
        }
        return !nLEModel.unorderEquals(nLEModel2, false);
    }

    @Override // X.InterfaceC741680SwN
    public final void LJIILL() {
        NLEModel nLEModel = this.LIZIZ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        this.LIZJ = nLEModelLJJJJ;
        LJ();
    }

    @Override // X.InterfaceC741680SwN
    public final NLEEditor LJJIIJ() {
        NLEEditor nLEEditor = new NLEEditor();
        NLEModel nLEModel = this.LIZIZ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        nLEEditor.LJIILLIIL(nLEModel);
        return nLEEditor;
    }

    @Override // X.InterfaceC741680SwN
    public final NLEModel LJJIZ() {
        NLEModel nLEModel = this.LIZIZ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        NLEModel nLEModelLJJJJ = NLEModel.LJJJJ(nLEModel.deepClone());
        Intrinsics.checkNotNullExpressionValue(nLEModelLJJJJ, "dynamicCast(...)");
        return nLEModelLJJJJ;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJ() {
        InfiniPackData infiniPackData = this.LIZLLL;
        NLEEditor nLEEditor = new NLEEditor();
        NLEModel nLEModel = this.LIZIZ;
        if (nLEModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModel = null;
        }
        nLEEditor.LJIILLIIL(nLEModel);
        nLEEditor.LIZJ();
        nLEEditor.LJFF();
        infiniPackData.setNleString(nLEEditor.LJIIZILJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:0: B:33:0x00a7->B:64:?, LOOP_END, SYNTHETIC] */
    @Override // X.InterfaceC741680SwN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIIZ() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld.LJJIIZ():boolean");
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJIJL(String str) {
        this.LJFF = str;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJJIL(InfiniMultiNLEHelper infiniMultiNLEHelper) {
        this.LJI = infiniMultiNLEHelper;
    }

    @Override // X.InterfaceC741680SwN
    public final void LJIJJLI(InfiniPackMode value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.setMode(value);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020f  */
    @Override // X.InterfaceC1386520m4l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData LIZ(boolean r20) {
        /*
            Method dump skipped, instructions count: 1007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld.LIZ(boolean):com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData");
    }

    public InfiniPackDelegateOld(InfiniPackData data, CreationData creationData) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = creationData;
        this.LIZLLL = data;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 443));
    }

    public final void LJJJI(PackComposer composer, Pair<Integer, Integer> surfaceSize) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        long jCurrentTimeMillis = System.currentTimeMillis();
        NLEModel nLEModelLIZ = C760520Tlf.LIZ(composer, surfaceSize, this.LIZ, this.LIZLLL);
        this.LIZIZ = nLEModelLIZ;
        if (nLEModelLIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nleModel");
            nLEModelLIZ = null;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLEModelLIZ.LJJJLL().LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = next;
            if (this.LIZLLL.getOriginDataList().size() > i) {
                InfiniClipOriginalData infiniClipOriginalData = this.LIZLLL.getOriginDataList().get(i);
                String uuid = nLETrackSlot.getUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                infiniClipOriginalData.updateUUID(uuid);
            } else {
                ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("restoreFirstTime: slot ");
                NLEModel nLEModel = this.LIZIZ;
                if (nLEModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                    nLEModel = null;
                }
                ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = nLEModel.LJJJLL().LJJLIIJ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayListLJJLIIJ2, null, null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(208), 31, null));
                sb.append(", origin ");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZLLL.getOriginDataList(), null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(484), 31, null));
                C1G59.LJI(infiniFramework, StringBuilderCache.release(sb));
            }
            i = i2;
        }
        LJJ();
        ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("restoreFirstTime: cost ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LIZJ(infiniFramework2, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC741680SwN
    public final int LJJIJIIJI(PackEditorRuntime editor, InfiniPackData data) {
        boolean z;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String effectListString;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(editor, "editor");
        int canvasWidthOnSurface = data.getSyntheticData().getCanvasWidthOnSurface();
        int canvasHeightOnSurface = data.getSyntheticData().getCanvasHeightOnSurface();
        List<InterfaceC732090Sgu> listLLJ = editor.LJIIJ().LLJ();
        boolean z2 = false;
        if ((listLLJ instanceof Collection) && listLLJ.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLLJ.iterator();
            while (it.hasNext()) {
                if (C760310TlK.LIZ(((InterfaceC732090Sgu) it.next()).LJJJ())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        int originalHeightOnSurface = data.getSyntheticData().getOriginalHeightOnSurface();
        int originalWidthOnSurface = data.getSyntheticData().getOriginalWidthOnSurface();
        if (originalHeightOnSurface > canvasHeightOnSurface) {
            if (InfiniPackDataReviewerExtKt.LJIILJJIL(data)) {
                return 1;
            }
            return 2;
        }
        if ((originalHeightOnSurface == canvasHeightOnSurface && canvasWidthOnSurface == originalWidthOnSurface) || InfiniPackDataReviewerExtKt.LJJIJIIJI(data) || C760680Tlv.LIZIZ(editor.LJIIJ().LLII(0L).LJIL())) {
            return 1;
        }
        Boolean boolValueOf = null;
        if (C679530QeK.LIZ()) {
            InfiniEditEffectData editPageEffectData = data.getEditPageEffectData();
            if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                effectListString = editPageSlideEffectMobModel.getEffectListString();
            } else {
                effectListString = null;
            }
            if (!StringUtils.isEmpty(effectListString) && !InfiniPackDataReviewerExtKt.LJJJIL(data)) {
                return 1;
            }
        }
        InfiniEditEffectData editPageEffectData2 = data.getEditPageEffectData();
        if ((editPageEffectData2 != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate()) || !editor.LJIIJ().LLII(0L).LJIIJ().isEmpty()) {
            return 1;
        }
        CreationData creationData = this.LIZ;
        if (creationData != null) {
            boolValueOf = Boolean.valueOf(TextUtils.equals(creationData.getEditDuetModel().getDuetLayoutLogMode(), "3"));
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            return 1;
        }
        float f = (canvasHeightOnSurface - originalHeightOnSurface) / 2.0f;
        float f2 = originalHeightOnSurface;
        boolean zLJJJIL = LJJJIL(data, f, f + f2, canvasHeightOnSurface);
        InfiniPackBrushData brushData = data.getBrushData();
        if ((brushData.getBrushStickerTop() != -1.0f && Math.abs((brushData.getBrushStickerTop() * canvasHeightOnSurface) / 2) > f2 / 2.0f) || (brushData.getBrushStickerBottom() != -1.0f && Math.abs((brushData.getBrushStickerBottom() * canvasHeightOnSurface) / 2) > f2 / 2.0f)) {
            z2 = true;
        }
        if (zLJJJIL || z2) {
            return 1;
        }
        if (!z) {
            return 2;
        }
        return 3;
    }

    @Override // X.InterfaceC741680SwN
    public final boolean LJIIIZ(String clipUUID, String newFilePath, RenderBuz buz) {
        LivePhotoDraftModel livePhotoModel;
        Object next;
        String creationId;
        InfiniPackLivePhotoData livePhotoData;
        CreationData creationData;
        LivePhotoDraftModel livePhotoModel2;
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
        Intrinsics.checkNotNullParameter(buz, "buz");
        File file = new File(newFilePath);
        if (file.isFile() && file.exists()) {
            Iterator<T> it = this.LIZLLL.getOriginDataList().iterator();
            while (true) {
                livePhotoModel = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((InfiniClipOriginalData) next).getClipUUID(), clipUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
            if (infiniClipOriginalData == null) {
                ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
                StringBuilder sb = new StringBuilder("replaceResource fail, ");
                sb.append(clipUUID);
                sb.append(" not exist , current clipList ");
                List<InfiniClipOriginalData> originDataList = this.LIZLLL.getOriginDataList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                Iterator<T> it2 = originDataList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InfiniClipOriginalData) it2.next()).getClipUUID());
                }
                sb.append(arrayList);
                ToolsLogUtil.e(infiniFramework, sb.toString());
                return false;
            }
            ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("replaceResource success, replace ");
            sb2.append(infiniClipOriginalData.getDraftDirFilePath());
            sb2.append(" to ");
            sb2.append(newFilePath);
            ToolsLogUtil.i(infiniFramework2, StringBuilderCache.release(sb2));
            CreationData creationData2 = this.LIZ;
            if (creationData2 == null || (editContextModel = creationData2.getEditContextModel()) == null || (creationId = editContextModel.getCreationId()) == null) {
                creationId = "unknown";
            }
            infiniClipOriginalData.updateFilePath(creationId, newFilePath);
            CreationData creationData3 = this.LIZ;
            if (creationData3 != null) {
                livePhotoModel = creationData3.getLivePhotoModel();
            }
            if (C0TWZ.LIZJ(livePhotoModel) && (creationData = this.LIZ) != null && (livePhotoModel2 = creationData.getLivePhotoModel()) != null) {
                livePhotoModel2.setVideoSource(newFilePath);
            }
            if (InfiniPackDataReviewerExtKt.LJJJJLL(this.LIZLLL)) {
                InfiniResourceMode type = infiniClipOriginalData.getType();
                if (type == InfiniResourceMode.VIDEO) {
                    InfiniPackLivePhotoData livePhotoData2 = this.LIZLLL.getLivePhotoData();
                    if (livePhotoData2 != null) {
                        this.LIZLLL.setLivePhotoData(livePhotoData2.copy(newFilePath, livePhotoData2.videoWidth, livePhotoData2.videoHeight, livePhotoData2.videoDuration, livePhotoData2.videoRotation, livePhotoData2.imageSource, livePhotoData2.imageWidth, livePhotoData2.imageHeight, livePhotoData2.imageRotation, livePhotoData2.coverPresentTimestampUS, livePhotoData2.effectId, livePhotoData2.effectPath, livePhotoData2.mode, livePhotoData2.originPath, livePhotoData2.version));
                    }
                } else if (type == InfiniResourceMode.IMAGE && (livePhotoData = this.LIZLLL.getLivePhotoData()) != null) {
                    this.LIZLLL.setLivePhotoData(livePhotoData.copy(livePhotoData.videoSource, livePhotoData.videoWidth, livePhotoData.videoHeight, livePhotoData.videoDuration, livePhotoData.videoRotation, newFilePath, livePhotoData.imageWidth, livePhotoData.imageHeight, livePhotoData.imageRotation, livePhotoData.coverPresentTimestampUS, livePhotoData.effectId, livePhotoData.effectPath, livePhotoData.mode, livePhotoData.originPath, livePhotoData.version));
                }
            }
            C620802Nn.LIZ(new ALambdaS40S2200000_18(this, clipUUID, newFilePath, buz, 0));
            return true;
        }
        ToolsLogBusiness.InfiniFramework infiniFramework3 = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("replaceResource fail, is newFilePath ");
        sb3.append(newFilePath);
        sb3.append(" exist? ");
        sb3.append(file.exists());
        sb3.append(' ');
        ToolsLogUtil.e(infiniFramework3, StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJJIL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r9, float r10, float r11, int r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld.LJJJIL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, float, float, int):boolean");
    }
}

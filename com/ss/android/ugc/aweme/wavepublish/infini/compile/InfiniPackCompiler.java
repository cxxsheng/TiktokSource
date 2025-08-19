package com.ss.android.ugc.aweme.wavepublish.infini.compile;

import X.C02D8;
import X.C0GHI;
import X.C0T85;
import X.C0TRK;
import X.C1114520f03;
import X.C1766520vxf;
import X.C1G59;
import X.C1IAF;
import X.C2268221DjV;
import X.C545560LLb;
import X.C713950Rsk;
import X.C749420TLd;
import X.C749440TLf;
import X.C749540TLp;
import X.C756300Ter;
import X.C756310Tes;
import X.C772280UBb;
import X.InterfaceC749450TLg;
import X.InterfaceC753170TZo;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.importpipeline.TrimVideoVerify;
import com.ss.android.ugc.aweme.infini.FixLivePhotoSaveSwitch;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.fetcher.InfoStickerFetcher;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt;
import com.ss.android.ugc.aweme.videoquality.processor.PublishStageAllSceneVideoConfigProcessor;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniSlidesCompileOpt;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.InfiniPublishImageQualityExperiment;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishImageOutputSizeProcessor;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishVideoOutputSizeProcessor;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.CompileType;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class InfiniPackCompiler extends InfiniBaseNLECompiler {
    public final C0T85<InfiniPackData, InfiniPackSyntheticData> LJIILIIL;
    public final CreationData LJIILJJIL;
    public final C749440TLf LJIILL;

    /* JADX WARN: Removed duplicated region for block: B:42:0x0118  */
    @kotlin.Deprecated(message = "Use InfiniPackRemuxHelper#shouldRecode Instead")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL() {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler.LJIILJJIL():boolean");
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final void LJI(C756310Tes nleEditor) {
        NLETrack nLETrackLJJJLL;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLEResType nLEResTypeLJIIIIZZ;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        InfiniPackData infiniPackData = this.LJIILIIL.LIZIZ;
        boolean z3 = false;
        if (InfiniPackDataReviewerExtKt.LJJJLL(infiniPackData) && (nLETrackLJJJLL = nleEditor.LJIIIZ().LJJJLL()) != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ()) != null && arrayListLJJLIIIJLLLLLLLZ.size() >= 3 && (FixLivePhotoSaveSwitch.LIZ() & 4) != 0) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            NLETrack nLETrackLJJJLL2 = nleEditor.LJIIIZ().LJJJLL();
            if (nLETrackLJJJLL2 != null) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrackLJJJLL2.LJJLIIIJLLLLLLLZ();
                if (arrayListLJJLIIIJLLLLLLLZ2 != null) {
                    Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                    z3 = false;
                    int i = 0;
                    int i2 = 0;
                    while (it.hasNext()) {
                        NLETrackSlot next = it.next();
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        NLETrackSlot nLETrackSlot = next;
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast != null) {
                            NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                            if (aVFile != null) {
                                nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                            } else {
                                nLEResTypeLJIIIIZZ = null;
                            }
                            if (nLEResTypeLJIIIIZZ == NLEResType.VIDEO) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (nLEResTypeLJIIIIZZ == NLEResType.IMAGE) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z && (i2 = i2 + 1) > 1 && !InfiniPackDataReviewerExtKt.LJJJJZ(infiniPackData)) {
                                Intrinsics.checkNotNull(nLETrackSlot);
                                linkedHashSet.add(nLETrackSlot);
                            }
                            if (this.LJIILIIL.LIZ == CompileType.IMAGE) {
                                nLETrackSlot.setEnable(z2);
                            }
                            if (this.LJIILIIL.LIZ == CompileType.VIDEO) {
                                nLETrackSlot.setEnable(z);
                            }
                            if (!nLETrackSlot.getEnable()) {
                                Intrinsics.checkNotNull(nLETrackSlot);
                                linkedHashSet.add(nLETrackSlot);
                            }
                            if (InfiniEditLiveUtilsKt.LIZIZ(infiniPackData)) {
                                nLETrackSlot.LJLIIIL(NLELivePhotoType.LIVE_UNKOWN);
                            }
                            z3 = true;
                        }
                        i = i3;
                    }
                }
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    nLETrackLJJJLL2.LJL((NLETrackSlot) it2.next());
                }
                nLETrackLJJJLL2.LJLJJI();
                if (z3) {
                    nleEditor.LIZJ();
                    nleEditor.LJFF();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final void LJFF(C756310Tes nleEditor) {
        boolean z;
        boolean z2;
        boolean z3;
        NLETrack nLETrackLJJJLL;
        NLEResType nLEResTypeLJIIIIZZ;
        boolean z4;
        long duration;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        InfiniPackSyntheticData syntheticData = this.LJIILIIL.LIZIZ.getSyntheticData();
        if (syntheticData.getExportSizeType() == 0 && !syntheticData.getUseCanvasSize()) {
            z = true;
        } else {
            z = false;
        }
        if (syntheticData.getExportSizeType() != 0 && syntheticData.getExportSizeType() != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            float canvasHeightOnSurface = syntheticData.getCanvasHeightOnSurface() / syntheticData.getOriginalHeightOnSurface();
            Iterator<BaseStickerParams> it = new InfoStickerFetcher().LIZJ(LJIIJ()).iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                BaseStickerParams next = it.next();
                NLETrackSlot slot = next.getSlot();
                if (slot != null) {
                    slot.LJJIZ(C713950Rsk.LIZIZ(((next.getY() - 0.5f) * canvasHeightOnSurface) + 0.5f));
                    slot.LJJIJIIJI(slot.LJII() * canvasHeightOnSurface);
                    z5 = true;
                }
            }
            if (z5) {
                nleEditor.LIZJ();
                nleEditor.LJFF();
            }
        }
        boolean zJ = CreationReviewerExtKt.j(this.LJIILJJIL);
        if (this.LJIILIIL.LIZIZ.getMode() == InfiniPackMode.SINGLE_VIDEO) {
            z3 = true;
        } else {
            z3 = false;
        }
        NLEModel nLEModelLJIIJ = LJIIJ();
        if (zJ && z3 && TrimVideoVerify.LIZ().LIZ()) {
            if ((nLEModelLJIIJ.LJJJLL().LJJLIIIJLLLLLLLZ().size() == 1 || TrimVideoVerify.LIZ().LIZIZ()) && (nLETrackLJJJLL = nLEModelLJIIJ.LJJJLL()) != null) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                boolean z6 = false;
                int i = 0;
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    NLETrackSlot nLETrackSlot = next2;
                    NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                    if (nLESegmentVideoDynamicCast != null) {
                        NLEResourceAV aVFile = nLESegmentVideoDynamicCast.getAVFile();
                        if (aVFile != null) {
                            nLEResTypeLJIIIIZZ = aVFile.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ = null;
                        }
                        if (nLEResTypeLJIIIIZZ == NLEResType.VIDEO) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        long timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart();
                        long timeClipEnd = nLESegmentVideoDynamicCast.getTimeClipEnd();
                        if (z4 && timeClipEnd - timeClipStart < TrimVideoVerify.LIZ().LIZJ()) {
                            NLEResourceAV aVFile2 = nLESegmentVideoDynamicCast.getAVFile();
                            if (aVFile2 != null) {
                                duration = aVFile2.getDuration();
                            } else {
                                duration = 0;
                            }
                            long jMin = Math.min(duration - timeClipStart, TrimVideoVerify.LIZ().LIZJ() - 0);
                            if (jMin > 0) {
                                long j = timeClipStart + jMin;
                                if (j >= TrimVideoVerify.LIZ().LIZJ()) {
                                    nLESegmentVideoDynamicCast.setTimeClipEnd(j);
                                    nLETrackSlot.LJJIII(nLETrackSlot.LJIIJJI() + jMin);
                                    z6 = true;
                                }
                            }
                        }
                    }
                    i = i2;
                }
                if (z6) {
                    nleEditor.LIZJ();
                    nleEditor.LJFF();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public NLEVideoEncodeSettings LJIIIZ(String outPutPath) {
        NLEVideoEncodeSettings nLEVideoEncodeSettingsLJIIIIZZ;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorEffect effect;
        Integer effectHookFps;
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        if (this.LJIILIIL.LIZIZ.getMode() != InfiniPackMode.SINGLE_IMAGE && this.LJIILIIL.LIZ != CompileType.IMAGE) {
            C1G59.LIZJ(C749540TLp.LIZIZ, "InfiniPackCompiler#generateSettingForVideo");
            SynthetiseResult synthetiseResult = new SynthetiseResult();
            synthetiseResult.setSyntheticStartMs(System.currentTimeMillis());
            synthetiseResult.draftHardEncode = this.LJIILL.LIZ.getShootModel().getHardEncode();
            synthetiseResult.outputFile = outPutPath;
            synthetiseResult.needRecode = LJIILJJIL();
            synthetiseResult.flags |= 1;
            synthetiseResult.isEnableFpsSet = C0TRK.LIZ();
            synthetiseResult.editPreviewTimeCount = InfiniPackDataReviewerExtKt.LIZLLL(this.LJIILIIL.LIZIZ);
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SynthetiseTask.initResult outputFile=");
            sb.append(synthetiseResult.outputFile);
            sb.append(" videoFile.size=");
            sb.append(new File(synthetiseResult.outputFile).length());
            c545560LLb.LJIIJ(StringBuilderCache.release(sb));
            synthetiseResult.setTabName(CreationReviewerExtKt.LJLJJL(this.LJIILL.LIZ));
            synthetiseResult.segmentCount = this.LJIILL.LIZIZ.getOriginDataList().size();
            synthetiseResult.isFastImport = InfiniPackDataReviewerExtKt.LJJJJIZL(this.LJIILIIL.LIZIZ);
            synthetiseResult.fastImportResolution = C02D8.LIZ();
            synthetiseResult.hasSubtitle = InfiniPackDataReviewerExtKt.LJJIII(this.LJIILL.LIZIZ);
            String draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LJIILIIL.LIZIZ.getOriginDataList())).getDraftDirFilePath();
            if (!new File(draftDirFilePath).exists()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("synthetiseResult file exists=false");
                sb2.append(draftDirFilePath);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("synthetiseResult=");
            sb3.append(synthetiseResult);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb3));
            ((C1114520f03) this.LJFF.LJI()).LJJIII();
            boolean zLJIILJJIL = LJIILJJIL();
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VECompiler.shouldRecode isForbidSkipReEncode:");
            sb4.append(zLJIILJJIL);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb4));
            VEWatermarkParam vEWatermarkParamLIZ = C749420TLd.LIZ(this.LJIILJJIL, this.LJIILIIL.LIZIZ, this.LJIILL);
            C749440TLf c749440TLf = this.LJIILL;
            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
            String creationId = this.LJIILJJIL.getEditContextModel().getCreationId();
            Intrinsics.checkNotNull(creationId);
            VEVideoEncodeSettings vEVideoEncodeSettingsLIZ = new PublishStageAllSceneVideoConfigProcessor(new C1IAF(c749440TLf, interfaceC753170TZoLJJIIJ.LJJIZ(creationId), zLJIILJJIL, null, vEWatermarkParamLIZ, synthetiseResult, null, this.LJIIJ, this.LJIIJJI)).LIZ();
            FeatureConfig featureConfig = this.LJIILJJIL.getFeatureConfig();
            if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (effect = feature.getEffect()) != null && (effectHookFps = effect.getEffectHookFps()) != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("InfiniPackCompiler.generateSettingForVideo effectHookFps:");
                sb5.append(effectHookFps);
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb5));
                vEVideoEncodeSettingsLIZ.setFps(effectHookFps.intValue());
            }
            nLEVideoEncodeSettingsLJIIIIZZ = C756300Ter.LIZIZ.LIZ(vEVideoEncodeSettingsLIZ);
        } else {
            C1G59.LIZJ(C749540TLp.LIZIZ, "InfiniPackCompiler#getDefaultSettingForImage");
            InfiniPackData pack = this.LJIILIIL.LIZIZ;
            Intrinsics.checkNotNullParameter(pack, "pack");
            nLEVideoEncodeSettingsLJIIIIZZ = LJIIIIZZ(pack, true);
        }
        C749540TLp c749540TLp = C749540TLp.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("compile ==> path[");
        sb6.append(outPutPath);
        sb6.append("] optimizedCompile  width:height[");
        sb6.append(nLEVideoEncodeSettingsLJIIIIZZ.LJJIJIIJI().getFirst());
        sb6.append(" x ");
        sb6.append(nLEVideoEncodeSettingsLJIIIIZZ.LJJIJIIJI().getSecond());
        sb6.append("}]");
        C1G59.LIZJ(c749540TLp, StringBuilderCache.release(sb6));
        return nLEVideoEncodeSettingsLJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final NLEVideoEncodeSettings LJIIIIZZ(InfiniPackData pack, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (!InfiniPackDataReviewerExtKt.LJJJLIIL(pack)) {
            return super.LJIIIIZZ(pack, true);
        }
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        builder.setCompileType(VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_JPEG);
        InfiniBaseNLECompiler.LJIILIIL(builder, pack, AFLambdaS375S0000000_18.get$arr$(341));
        builder.setResizeMode(2);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        vEVideoEncodeSettingsBuild.setImageCompileQuality(InfiniPublishImageQualityExperiment.LIZ());
        C756300Ter c756300Ter = C756300Ter.LIZIZ;
        Intrinsics.checkNotNull(vEVideoEncodeSettingsBuild);
        return c756300Ter.LIZ(vEVideoEncodeSettingsBuild);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler, X.C0TXW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r20, com.bytedance.ies.nle.editor_jni.INLEListenerCompile r21) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniPackCompiler.LIZ(java.lang.String, com.bytedance.ies.nle.editor_jni.INLEListenerCompile):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniPackCompiler(String creationId, C0T85 materialData, CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(materialData, "materialData");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String uuid = ((InfiniPackData) materialData.LIZIZ).getUuid();
        String nleString = ((InfiniPackData) materialData.LIZIZ).getNleString();
        Intrinsics.checkNotNull(nleString);
        super(creationId, uuid, nleString, false, (List) creationData.getEditorData().getPackData(), creationData);
        this.LJIILIIL = materialData;
        this.LJIILJJIL = creationData;
        if (InfiniPackDataReviewerExtKt.LJIJJ((InfiniPackData) materialData.LIZIZ)) {
            C1766520vxf.LIZ.LIZ();
            NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
        }
        this.LJIILL = new C749440TLf(creationData, (InfiniPackData) materialData.LIZIZ, new InterfaceC749450TLg() { // from class: X.0TLh
            @Override // X.InterfaceC749450TLg
            public final int[] LIZIZ() {
                InfiniPackData infiniPackData = this.LIZ.LJIILIIL.LIZIZ;
                if (((Boolean) InfiniSlidesCompileOpt.LIZ.getValue()).booleanValue()) {
                    if (infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO && !InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                        return new InfiniPublishVideoOutputSizeProcessor(this.LIZ.LJIILJJIL, infiniPackData).LIZ();
                    }
                    return new InfiniPublishImageOutputSizeProcessor(this.LIZ.LJIILJJIL, infiniPackData).LIZ();
                }
                return new InfiniPublishImageOutputSizeProcessor(this.LIZ.LJIILJJIL, infiniPackData).LIZ();
            }
        });
    }
}

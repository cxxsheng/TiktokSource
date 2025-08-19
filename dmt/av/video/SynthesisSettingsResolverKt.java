package dmt.av.video;

import X.C0GHI;
import X.C0S1H;
import X.C0SFV;
import X.C0TEP;
import X.C0TEQ;
import X.C1G59;
import X.C1IAC;
import X.C1IAF;
import X.C289190BFa;
import X.C705060ReP;
import X.C719710S4w;
import X.InterfaceC744940T3x;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.photo.publish.Publish;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModel;
import com.ss.android.ugc.aweme.shortvideo.publish.SmartCompileModelSetting;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.videoquality.processor.PublishStageAllSceneVideoConfigProcessor;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.android.vesdk.settings.VEVideoCompileEncodeSettings;
import com.ss.android.vesdk.settings.VideoInvisibleWatermarkSettings;
import com.ss.ugc.aweme.creative.AspectRatioData;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS100S1200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class SynthesisSettingsResolverKt {
    public static final int LJFF(InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (dataProvider.Ri() == null) {
            return 0;
        }
        C0SFV c0sfvBk = dataProvider.bk();
        if (Math.min(c0sfvBk.getSourceVideoHeight(false), c0sfvBk.getSourceVideoWidth(false)) < 1080) {
            return 0;
        }
        return 1;
    }

    public static final boolean LIZJ(InterfaceC744940T3x dataProvider) {
        String str;
        List<String> enable;
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        String contentSource = dataProvider.getContentSource();
        if (contentSource == null) {
            contentSource = "";
        }
        if (dataProvider.LJFF()) {
            str = "CanvasPhoto";
        } else if (dataProvider.getEditContextModel().isPhotoMvMode()) {
            str = "PhotoMv";
        } else if (dataProvider.getEditContextModel().isClassicMvMode()) {
            str = "ClassicMv";
        } else if (dataProvider.kf()) {
            str = "CutSame";
        } else if (LJFF(dataProvider) == 1) {
            str = "hd_video";
        } else {
            str = "sd_video";
        }
        SmartCompileModel smartCompileModelLIZ = SmartCompileModelSetting.LIZ();
        if (smartCompileModelLIZ != null) {
            enable = smartCompileModelLIZ.getEnable();
        } else {
            enable = null;
        }
        if (enable != null) {
            Iterator<String> it = enable.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) listSplit$default.get(0));
                    sb.append('_');
                    sb.append((String) listSplit$default.get(1));
                    Pair pair = new Pair(StringBuilderCache.release(sb), listSplit$default.get(2));
                    if (Intrinsics.areEqual(pair.getFirst(), str) && Intrinsics.areEqual(pair.getSecond(), contentSource)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final void LIZ(EventMapBuilder builder, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(builder, "builder");
        CompileProbeResult compileProbeResultLJJII = dataProvider.LJJII();
        if (compileProbeResultLJJII != null) {
            builder.appendParam("pre_code", compileProbeResultLJJII.getStatus().getVeCode());
            builder.appendParam("pre_tools_code", compileProbeResultLJJII.getStatus().getToolsCode());
            CompileProbeResult.ResultData data = compileProbeResultLJJII.getData();
            if (data != null) {
                builder.appendParam("pre_duration", data.getDurationMs());
                builder.appendParam("pre_bitrate", Float.valueOf(data.getOptBitrate()));
                builder.appendParam("pre_psnr", Float.valueOf(data.getPsnr()));
                builder.appendParam("pre_encoder_type", data.getEncoderType());
                builder.appendParam("pre_encode_width", data.getEncodeWidth());
                builder.appendParam("pre_encode_height", data.getEncodeHeight());
                builder.appendParam("pre_max_bitrate", data.getMaxBitrate());
                builder.appendParam("pre_preset", data.getPreset());
                builder.appendParam("pre_crf", data.getSettingCrf());
                builder.appendParam("pre_gop", data.getGop());
                builder.appendParam("pre_qpoffset", Double.valueOf(data.getQpOffset()));
                builder.appendParam("pre_result_bitrate", Float.valueOf(data.getResultBitrate()));
                builder.appendParam("pre_optimize_crf", data.getOptimizeCrf());
                builder.appendParam("hw_opt_bitrate_set_result", Float.valueOf(data.getSetHWOptBitrateResult()));
                builder.appendParam("pre_bitrate_status", Float.valueOf(data.getPreBitrateStatus()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r12, java.lang.Integer[] r13) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dmt.av.video.SynthesisSettingsResolverKt.LIZIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, java.lang.Integer[]):void");
    }

    public static final VEVideoEncodeSettings LIZLLL(VideoPublishEditModel source, SynthetiseResult result, VEWatermarkParam vEWatermarkParam, C0S1H vEEditor, String str, VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(vEEditor, "vEEditor");
        boolean zLJJIII = vEEditor.LJJIII();
        VEVideoEncodeSettings vEVideoEncodeSettingsLJI = LJI(source, result, vEWatermarkParam, vEEditor.getWorkspace(), zLJJIII, z, videoInvisibleWatermarkSettings, z2);
        List<C289190BFa> list = result.smartCompileSettings;
        if (list != null && !list.isEmpty()) {
            list.get(0).getClass();
            if (Intrinsics.areEqual((Object) null, FreeSpaceBox.TYPE) && !vEEditor.LJJLL(vEVideoEncodeSettingsLJI) && list.size() >= 2) {
                List<C289190BFa> list2 = result.smartCompileSettings;
                if (list2 != null) {
                    list2.remove(0);
                }
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SynthesisSettingsResolver");
                sb.append(' ');
                sb.append("resetExternalSettings");
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                vEVideoEncodeSettingsLJI = LJI(source, result, vEWatermarkParam, vEEditor.getWorkspace(), zLJJIII, z, videoInvisibleWatermarkSettings, z2);
            }
        }
        List<C289190BFa> list3 = result.smartCompileSettings;
        if (list3 != null && !list3.isEmpty() && str != null) {
            CreativeMonitorExperiment.LJII("smart_compile_result", new ALambdaS100S1200000_18(source, str, result, 10));
        }
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEQ(source).LIZ();
        C705060ReP.LIZ();
        VideoQualityWatchDog.LJJIFFI(interfaceC744940T3xLIZ, vEVideoEncodeSettingsLJI);
        return vEVideoEncodeSettingsLJI;
    }

    public static final VEVideoEncodeSettings LJI(final VideoPublishEditModel videoPublishEditModel, SynthetiseResult synthetiseResult, VEWatermarkParam vEWatermarkParam, String str, boolean z, boolean z2, VideoInvisibleWatermarkSettings videoInvisibleWatermarkSettings, boolean z3) {
        Float fValueOf;
        boolean z4;
        CompileProbeResult.ResultData data;
        CompileProbeResult compileProbeResult = videoPublishEditModel.compileProbeResult;
        CreationData creationData = null;
        if (compileProbeResult != null && compileProbeResult.getStatus().getState() == CompileProbeResult.State.SUCCESS && (data = compileProbeResult.getData()) != null) {
            fValueOf = Float.valueOf(data.getResultBitrate());
        } else {
            fValueOf = null;
        }
        if (C719710S4w.LJIIIZ(new C0TEQ(videoPublishEditModel).LIZ()) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECompiler.shouldRecode isForbidSkipReEncode:");
        sb.append(z4);
        String strRelease = StringBuilderCache.release(sb);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SynthesisSettingsResolver");
        sb2.append(' ');
        sb2.append(strRelease);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        InterfaceC744940T3x dataProvider = new C0TEP(videoPublishEditModel, creationData, 2).LIZ();
        videoPublishEditModel.uploadSpeedInfo = UploadSpeedProbe.LIZIZ();
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        C1G59.LJIILIIL(c0ghi, "SmartCompile_new enable_smart_compile_new ab close");
        VEVideoEncodeSettings vEVideoEncodeSettingsLIZ = new PublishStageAllSceneVideoConfigProcessor(new C1IAF(new C1IAC(videoPublishEditModel) { // from class: X.0TLj
            public final VideoPublishEditModel LIZ;

            @Override // X.C1IAC
            public final boolean LJJIJ() {
                return false;
            }

            @Override // X.C1IAC
            public final boolean sf() {
                return false;
            }

            @Override // X.C1IAC
            public final BaseShortVideoContext LIZ() {
                return this.LIZ;
            }

            @Override // X.C1IAC
            public final int LIZJ() {
                return this.LIZ.mEncodeBitrate;
            }

            @Override // X.C1IAC
            public final int LJFF() {
                return this.LIZ.veColorSpace;
            }

            @Override // X.C1IAC
            public final boolean LJII() {
                return this.LIZ.isCommerceEncode;
            }

            @Override // X.C1IAC
            public final int LJIIIZ() {
                return this.LIZ.mWatermarkVideoHeight;
            }

            @Override // X.C1IAC
            public final boolean LJIIJ() {
                return this.LIZ.isSmartVideoType();
            }

            @Override // X.C1IAC
            public final int LJIIL() {
                return this.LIZ.sourceVideoHeight();
            }

            @Override // X.C1IAC
            public final int LJIILLIIL() {
                return this.LIZ.sourceVideoWidth();
            }

            @Override // X.C1IAC
            public final int LJIIZILJ() {
                return this.LIZ.videoFps(false);
            }

            @Override // X.C1IAC
            public final AspectRatioData LJIJI() {
                return this.LIZ.aspectRatioContext;
            }

            @Override // X.C1IAC
            public final boolean LJIJJ() {
                return C0TA7.LIZLLL(this.LIZ);
            }

            @Override // X.C1IAC
            public final boolean LJIJJLI() {
                return this.LIZ.isUseMultiEdit();
            }

            @Override // X.C1IAC
            public final boolean LJIL() {
                return this.LIZ.hasInfoStickers();
            }

            @Override // X.C1IAC
            public final CompileProbeResult LJJII() {
                return this.LIZ.compileProbeResult;
            }

            @Override // X.C1IAC
            public final boolean kf() {
                return this.LIZ.isCutSameVideoType();
            }

            @Override // X.C1IAC
            public final int lf() {
                return this.LIZ.mWatermarkVideoWidth;
            }

            @Override // X.C1IAC
            public final int[] LIZIZ() {
                int[] iArrLJII = C719710S4w.LJII(this.LIZ);
                Intrinsics.checkNotNullExpressionValue(iArrLJII, "getOutVideoSize(...)");
                return iArrLJII;
            }

            @Override // X.C1IAC
            public final boolean LIZLLL() {
                if (this.LIZ.getEditContextModel().getOriginal() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C1IAC
            public final void LJ() {
                Intrinsics.checkNotNullParameter(null, "string");
                this.LIZ.getEditImportModel();
                this.LIZ.smartCompileResult = null;
            }

            @Override // X.C1IAC
            public final boolean LJIILL() {
                return Publish.LIZJ(this.LIZ.getEditContextModel().getVideoType());
            }

            @Override // X.C1IAC
            public final boolean LJIJ() {
                SlideGenericTemplateModel slideGenericTemplateModel;
                VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
                if (videoPublishEditModel2 == null || (slideGenericTemplateModel = videoPublishEditModel2.getSlideGenericTemplateModel()) == null) {
                    return false;
                }
                return slideGenericTemplateModel.getUseGenericTemplate();
            }

            @Override // X.C1IAC
            public final boolean LJJI() {
                return this.LIZ.getPublishModel().isEditPageSaveLocal();
            }

            @Override // X.C1IAC
            public final boolean LJI() {
                return SynthesisSettingsResolverKt.LIZJ(new C0TEP(this.LIZ, null, 2).LIZ());
            }

            @Override // X.C1IAC
            public final boolean LJIIIIZZ() {
                if (Lists.isEmpty(this.LIZ.mEffectList) && !this.LIZ.hasAddEditPageEffect() && !this.LIZ.hasAddEditPageEffect()) {
                    return false;
                }
                return true;
            }

            @Override // X.C1IAC
            public final boolean LJJ() {
                List<StickerItemModel> list;
                VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
                List<String> list2 = VideoPublishEditModelExtKt.LIZ;
                Intrinsics.checkNotNullParameter(videoPublishEditModel2, "<this>");
                InfoStickerModel infoStickerModel = videoPublishEditModel2.infoStickerModel;
                if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return true;
                    }
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!((StickerItemModel) it.next()).isTextSticker()) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "source");
                this.LIZ = videoPublishEditModel;
            }

            @Override // X.C1IAC
            public final void LJIILIIL(Integer[] outVideoSize) {
                Intrinsics.checkNotNullParameter(outVideoSize, "outVideoSize");
                SynthesisSettingsResolverKt.LIZIZ(this.LIZ, outVideoSize);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c3  */
            @Override // X.C1IAC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIILJJIL(com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "baseParams"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    boolean r0 = X.C0RD4.LIZ()
                    r4 = 3
                    r3 = 0
                    if (r0 == 0) goto L3b
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r8.LIZ
                    com.ss.ugc.aweme.creative.AspectRatioData r0 = r1.aspectRatioContext
                    if (r0 == 0) goto L3b
                    com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r0 = r1.getCoverPublishModel()
                    boolean r0 = r0.getNeedExpandCompiledSize()
                    if (r0 == 0) goto L3b
                    r9.setResizeMode(r4)
                    r9.setResizeX(r3)
                    r9.setResizeY(r3)
                L26:
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    boolean r0 = r0.isCanvas()
                    if (r0 != 0) goto L36
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    boolean r0 = r0.isSmartMovieType()
                    if (r0 == 0) goto L3a
                L36:
                    r0 = 4
                    r9.setResizeMode(r0)
                L3a:
                    return
                L3b:
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r8.LIZ
                    java.lang.String r0 = "model"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    int r7 = r1.mVideoCanvasWidth
                    int r6 = r1.mVideoCanvasHeight
                    int r5 = r1.videoWidth()
                    int r2 = r1.videoHeight()
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "[editInVideoExpandMode] canvasWidth: "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = ", canvasHeight: "
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = ", videoWith: "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", videoHeight: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C756600TfL.LIZLLL(r0)
                    r1 = 1
                    if (r7 <= 0) goto La2
                    if (r6 <= 0) goto La2
                    if (r7 >= r5) goto L82
                    if (r6 < r2) goto La2
                L82:
                    com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution r0 = r9.getOutputSize()
                    int r2 = r0.getWidth()
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    int r0 = r0.videoWidth()
                    if (r2 > r0) goto Lc3
                    com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution r0 = r9.getOutputSize()
                    int r2 = r0.getHeight()
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    int r0 = r0.videoHeight()
                    if (r2 > r0) goto Lc3
                La2:
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = r8.LIZ
                    java.lang.String r0 = "source"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r2.multiEditVideoRecordData
                    if (r0 == 0) goto Lce
                    com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r0 = r0.curMultiEditVideoRecordData
                    if (r0 == 0) goto Lce
                    java.util.List<com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData> r0 = r0.segmentDataList
                    boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
                    if (r0 != 0) goto Lce
                    com.ss.ugc.aweme.creative.AspectRatioData r0 = r2.aspectRatioContext
                    if (r0 == 0) goto Lce
                    boolean r0 = X.C0RD4.LIZ()
                    if (r0 != 0) goto Lce
                Lc3:
                    r9.setResizeMode(r4)
                    r9.setResizeX(r3)
                    r9.setResizeY(r3)
                    goto L26
                Lce:
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    boolean r0 = r0.isFastImport()
                    if (r0 != 0) goto Le4
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    boolean r0 = r0.isDuet()
                    if (r0 != 0) goto Le4
                    com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r8.LIZ
                    com.ss.ugc.aweme.creative.AspectRatioData r0 = r0.aspectRatioContext
                    if (r0 == 0) goto L26
                Le4:
                    r9.setResizeMode(r1)
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C749480TLj.LJIILJJIL(com.ss.android.ugc.aweme.videoquality.model.VEVideoEncodeConfigParams):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
            @Override // X.C1IAC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJIIJJI(int r13) {
                /*
                    Method dump skipped, instructions count: 473
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C749480TLj.LJIIJJI(int):java.lang.String");
            }
        }, str, z4, fValueOf, vEWatermarkParam, synthetiseResult, videoInvisibleWatermarkSettings, z3, false)).LIZ();
        VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettingsLIZ.getVideoCompileEncodeSetting();
        if (videoCompileEncodeSetting != null) {
            videoPublishEditModel.isSyntheticHardEncode = videoCompileEncodeSetting.useHWEncoder;
        }
        return vEVideoEncodeSettingsLIZ;
    }
}

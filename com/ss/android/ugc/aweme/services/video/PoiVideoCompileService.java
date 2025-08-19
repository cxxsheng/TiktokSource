package com.ss.android.ugc.aweme.services.video;

import X.C1114520f03;
import X.C1766520vxf;
import X.C756850Tfk;
import X.C765500Tth;
import android.os.CancellationSignal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.INLEListenerEncoder;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PoiVideoCompileService {
    public static final Companion Companion = new Companion();
    public static final Lazy<PoiVideoCompileService> instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(346));
    public boolean hasInit;

    public static final PoiVideoCompileService getInstance() {
        return Companion.getInstance();
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final PoiVideoCompileService getInstance() {
            return PoiVideoCompileService.instance$delegate.getValue();
        }

        public final IAVProcessService.VideoInfo transformVideoInfo(VEUtils.VEVideoFileInfo videoInfo) {
            Intrinsics.checkNotNullParameter(videoInfo, "videoInfo");
            int i = videoInfo.bitrate;
            int i2 = videoInfo.duration;
            String formatName = videoInfo.formatName;
            Intrinsics.checkNotNullExpressionValue(formatName, "formatName");
            return new IAVProcessService.VideoInfo(i, i2, formatName);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> generateTargetWidthHeight(com.ss.android.vesdk.VEUtils.VEVideoFileInfo r6, int r7) {
        /*
            r5 = this;
            int r0 = r6.rotation
            int r0 = r0 % 180
            if (r0 == 0) goto L33
            int r4 = r6.height
            int r0 = r6.width
        La:
            if (r4 <= r0) goto L22
            if (r4 <= r7) goto L22
            float r2 = (float) r0
            float r1 = (float) r7
            float r0 = (float) r4
            float r1 = r1 / r0
            float r2 = r2 * r1
            int r0 = (int) r2
        L14:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        L22:
            if (r4 >= r0) goto L31
            float r3 = (float) r0
            float r2 = (float) r7
            int r1 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r1 <= 0) goto L31
            float r0 = (float) r4
            float r2 = r2 / r3
            float r0 = r0 * r2
            int r1 = (int) r0
            r0 = r7
            r7 = r1
            goto L14
        L31:
            r7 = r4
            goto L14
        L33:
            int r4 = r6.width
            int r0 = r6.height
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.video.PoiVideoCompileService.generateTargetWidthHeight(com.ss.android.vesdk.VEUtils$VEVideoFileInfo, int):kotlin.Pair");
    }

    private final NLEVideoEncodeSettings generateCompileSetting(VEUtils.VEVideoFileInfo vEVideoFileInfo, IAVProcessService.CompileEncodeSettings compileEncodeSettings) {
        int resolution;
        int frameRate;
        int crf;
        NLEVideoEncodeSettings nLEVideoEncodeSettings = new NLEVideoEncodeSettings();
        if (compileEncodeSettings != null) {
            resolution = compileEncodeSettings.getResolution();
        } else {
            resolution = 960;
        }
        Pair<Integer, Integer> pairGenerateTargetWidthHeight = generateTargetWidthHeight(vEVideoFileInfo, resolution);
        nLEVideoEncodeSettings.LJLJLJ(new Pair<>(pairGenerateTargetWidthHeight.getFirst(), pairGenerateTargetWidthHeight.getSecond()));
        nLEVideoEncodeSettings.LJLLLL(true);
        if (compileEncodeSettings != null) {
            frameRate = compileEncodeSettings.getFrameRate();
        } else {
            frameRate = 30;
        }
        nLEVideoEncodeSettings.LJJLIIIJLLLLLLLZ(Math.min(frameRate, vEVideoFileInfo.fps));
        if (compileEncodeSettings != null) {
            crf = compileEncodeSettings.getCrf();
        } else {
            crf = 28;
        }
        nLEVideoEncodeSettings.LJLZ(crf);
        return nLEVideoEncodeSettings;
    }

    private final INLEExporter prepareNLEExport(VEUtils.VEVideoFileInfo vEVideoFileInfo, String str, String str2, final IAVProcessService.ICompileListenerEncoder iCompileListenerEncoder) {
        NLEEditor nLEEditor = new NLEEditor();
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJLIL(true);
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(vEVideoFileInfo.duration * 1000);
        NLESegmentVideo nLESegmentVideo = new NLESegmentVideo();
        NLEResourceAV nLEResourceAV = new NLEResourceAV();
        nLEResourceAV.LJIILJJIL(str);
        nLEResourceAV.LJIJ(NLEResType.VIDEO);
        nLEResourceAV.LJIIJJI(vEVideoFileInfo.duration * 1000);
        nLESegmentVideo.setAVFile(nLEResourceAV);
        nLESegmentVideo.setTimeClipStart(0L);
        nLETrackSlot.LJLIIL(nLESegmentVideo);
        nLETrack.LJJJJ(nLETrackSlot);
        nLEEditor.LJIIIZ().LJJJI(nLETrack);
        nLEEditor.LIZJ();
        NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
        nLEMediaConfig.LJIIZILJ(str2);
        final NLEMediaSessionPublic nLEMediaSessionPublicLIZ = C756850Tfk.LIZ(nLEMediaConfig, null, nLEEditor);
        nLEMediaSessionPublicLIZ.LJIIIZ(nLEEditor.LJIIIZ());
        ((C1114520f03) nLEMediaSessionPublicLIZ.LJI()).LLFZ(new INLEListenerEncoder() { // from class: com.ss.android.ugc.aweme.services.video.PoiVideoCompileService.prepareNLEExport.2
            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerEncoder
            public final int onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                IAVProcessService.ICompileListenerEncoder iCompileListenerEncoder2 = iCompileListenerEncoder;
                if (iCompileListenerEncoder2 != null) {
                    iCompileListenerEncoder2.onEncoderDataAvailable(nLEMediaSessionPublicLIZ.LJIIJ(), bArr, j, i, z);
                    return 0;
                }
                return 0;
            }
        });
        return nLEMediaSessionPublicLIZ.LJIIJ();
    }

    public final boolean compileVideo(String videoFilePath, final String outPutPath, String workSpace, IAVProcessService.CompileEncodeSettings compileEncodeSettings, CancellationSignal cancellationSignal, final IAVProcessService.ICompileListenerEncoder iCompileListenerEncoder, final IAVProcessService.ICommentCompileListener compileListener) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        Intrinsics.checkNotNullParameter(compileListener, "compileListener");
        if (!this.hasInit) {
            this.hasInit = true;
            try {
                VESDK.init(C765500Tth.LIZIZ(), workSpace);
                C1766520vxf.LIZ.LIZ();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.vi.poi63", "com4vi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                return false;
            }
        }
        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(videoFilePath);
        if (videoFileInfo == null) {
            IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, -102, "video file missing", null, 0, 0.0f, 56, null);
            return false;
        }
        compileListener.onGetFileInfo(Companion.transformVideoInfo(videoFileInfo));
        final INLEExporter iNLEExporterPrepareNLEExport = prepareNLEExport(videoFileInfo, videoFilePath, workSpace, iCompileListenerEncoder);
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.ss.android.ugc.aweme.services.video.PoiVideoCompileService.compileVideo.2
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    IAVProcessService.ICompileListenerEncoder iCompileListenerEncoder2 = iCompileListenerEncoder;
                    if (iCompileListenerEncoder2 != null) {
                        iCompileListenerEncoder2.onCannel();
                    }
                    iNLEExporterPrepareNLEExport.LJLLJ();
                    IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, -999, "compile cancle", null, 0, 0.0f, 56, null);
                }
            });
        }
        try {
            if (iNLEExporterPrepareNLEExport.LJJLIIIJLJLI(outPutPath, generateCompileSetting(videoFileInfo, compileEncodeSettings), new INLEListenerCompile() { // from class: com.ss.android.ugc.aweme.services.video.PoiVideoCompileService.compileVideo.3
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public void onCompileDone() {
                    IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, true, 0, "compile done", outPutPath, 0, 0.0f, 48, null);
                    iNLEExporterPrepareNLEExport.LJJZZIII();
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public void onCompileProgress(float f) {
                    compileListener.onCompileProgress(f);
                }

                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCompile
                public void onCompileError(int i, int i2, float f, String str) {
                    IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, i2, str, null, 0, 0.0f, 56, null);
                    iNLEExporterPrepareNLEExport.LJJZZIII();
                }
            })) {
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.vi.poi63", "com4vi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLE inner compile crash. ");
            sb.append(e.getMessage());
            IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, -104, StringBuilderCache.release(sb), null, 0, 0.0f, 56, null);
            iNLEExporterPrepareNLEExport.LJJZZIII();
        }
        IAVProcessService.ICommentCompileListener.DefaultImpls.onCompileResult$default(compileListener, false, -103, "NLE inner compile failed", null, 0, 0.0f, 56, null);
        return false;
    }
}

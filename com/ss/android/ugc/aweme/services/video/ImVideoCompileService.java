package com.ss.android.ugc.aweme.services.video;

import X.C0HJ8;
import X.C0T4P;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C3068010t;
import X.C704590Rde;
import X.C720260S6z;
import X.C757900ThR;
import X.InterfaceC1114790f0U;
import X.InterfaceC1760420vnp;
import android.graphics.Bitmap;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileData;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class ImVideoCompileService {
    public static final Lazy<ImVideoCompileService> instance$delegate;
    public static final String sCheckDir;
    public static final String sDir;
    public static final String sThumbnailDir;
    public static final String sVideoDir;
    public boolean isHardCodeFallback;
    public static final Companion Companion = new Companion();
    public static final int DEFAULT_OUTPUT_WIDTH = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public static final int DEFAULT_OUTPUT_HEIGHT = OpenOptimizeTakePhotoMaxH.OPTION_H;

    public static final ImVideoCompileService getInstance() {
        return Companion.getInstance();
    }

    private final int toVESDKVideoBitrateFromSyntheticVideoBitrate(float f) {
        float f2 = 1000;
        return (int) (f * 4 * f2 * f2);
    }

    private final int toVESDKVideoBitrateFromSyntheticVideoQuality(int i) {
        return i;
    }

    public final boolean isHwEncodeFail(int i) {
        return i == -214 || i == -211;
    }

    /* loaded from: classes5.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final ImVideoCompileService getInstance() {
            return ImVideoCompileService.instance$delegate.getValue();
        }
    }

    private final Pair<Integer, Integer> getDefaultOutputVideoSize() {
        return TuplesKt.to(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
    }

    private final VEVideoEncodeSettings.ENCODE_PROFILE getEncodeProfile() {
        VEVideoEncodeSettings.ENCODE_PROFILE encode_profile;
        int iLJFF = C704590Rde.LJFF();
        if (iLJFF != 1) {
            if (iLJFF != 2) {
                if (iLJFF != 8) {
                    encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
                } else {
                    encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH;
                }
            } else {
                encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN;
            }
        } else {
            encode_profile = VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        }
        Intrinsics.checkNotNullExpressionValue(encode_profile, "getMappedHardwareProfile(...)");
        return encode_profile;
    }

    private final Pair<VEVideoEncodeSettings.ENCODE_BITRATE_MODE, Integer> getHardEncodeBitrateConfig() {
        C2317371Fga.LJJIIZ.getClass();
        return new Pair<>(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR, Integer.valueOf(toVESDKVideoBitrateFromSyntheticVideoBitrate(C0T4P.LIZ())));
    }

    private final Pair<VEVideoEncodeSettings.ENCODE_BITRATE_MODE, Integer> getSoftEncodeBitrateConfig() {
        VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode = VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF;
        int iLIZ = C3068010t.LIZ();
        toVESDKVideoBitrateFromSyntheticVideoQuality(iLIZ);
        return new Pair<>(encode_bitrate_mode, Integer.valueOf(iLIZ));
    }

    private final boolean getUseHardwareEncode() {
        if (C704590Rde.LIZJ() && !C704590Rde.LIZ && !this.isHardCodeFallback) {
            return true;
        }
        return false;
    }

    public final VEEditor createVEEditor() {
        VEEditor vEEditor = new VEEditor(getCompileWorkSpace());
        vEEditor.setDestroyVersion(false);
        vEEditor.setPageMode(12);
        vEEditor.setLoopPlay(true);
        return vEEditor;
    }

    public final String getOutputVideoCheckPath() {
        String str = sCheckDir;
        FileUtils.LJII(str, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public final String getOutputVideoFilePath() {
        String str = sVideoDir;
        FileUtils.LJII(str, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public final String getOutputVideoThumbnailPath() {
        String str = sThumbnailDir;
        FileUtils.LJII(str, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    private final String getCompileWorkSpace() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sDir);
        sb.append("compile/");
        String absolutePath = FileUtils.LJII(StringBuilderCache.release(sb), false).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileUtils.LJIIJJI(C2268221DjV.LIZIZ()));
        sb.append("/im/video/");
        String strRelease = StringBuilderCache.release(sb);
        sDir = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("check/");
        sCheckDir = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("thumbnail/");
        sThumbnailDir = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append("video/");
        sVideoDir = StringBuilderCache.release(sb4);
        instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(237));
    }

    private final int getFps(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        int i;
        if (vEVideoFileInfo == null || (i = vEVideoFileInfo.fps) >= 30) {
            return 30;
        }
        return i;
    }

    private final Observable<VEUtils.VEVideoFileInfo> getVideoWidthHeight(final IAVProcessService.CompileParam compileParam) {
        Observable<VEUtils.VEVideoFileInfo> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getVideoWidthHeight.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<VEUtils.VEVideoFileInfo> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                VEUtils.VEVideoFileInfo videoFileInfo = ImVideoCompileService.this.getVideoFileInfo(compileParam.getRawVideoPath(), compileParam);
                if (compileParam.getVideoWidth() > 0 && compileParam.getVideoHeight() > 0) {
                    ImVideoCompileService.this.safeOnSingleNext(emitter, videoFileInfo);
                    return;
                }
                if (videoFileInfo != null) {
                    compileParam.setVideoWidth(videoFileInfo.width);
                    compileParam.setVideoHeight(videoFileInfo.height);
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ImVideoCompile-im-media resize compileParam success: ");
                    sb.append(compileParam.getVideoWidth());
                    sb.append(", ");
                    sb.append(compileParam.getVideoHeight());
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    ImVideoCompileService.this.safeOnSingleNext(emitter, videoFileInfo);
                    return;
                }
                Pair<Integer, Integer> pairOutputVideoSize = ImVideoCompileService.this.outputVideoSize(compileParam);
                IAVProcessService.CompileParam compileParam2 = compileParam;
                compileParam2.setVideoWidth(pairOutputVideoSize.getFirst().intValue());
                compileParam2.setVideoHeight(pairOutputVideoSize.getSecond().intValue());
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ImVideoCompile-im-media resize compileParam failed: ");
                sb2.append(compileParam.getVideoWidth());
                sb2.append(", ");
                sb2.append(compileParam.getVideoHeight());
                C1G59.LIZJ(c1339120kqJ2, StringBuilderCache.release(sb2));
                ImVideoCompileService.this.safeOnSingleNext(emitter, videoFileInfo);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    private final <T> void safeOnComplete(ObservableEmitter<T> observableEmitter) {
        if (!observableEmitter.isDisposed()) {
            observableEmitter.onComplete();
        }
    }

    public final void destroyVEEditor(final VEEditor vEEditor) {
        if (ImDestroyVEEditorInSubThread.INSTANCE.isEnabled()) {
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.destroyVEEditor.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    vEEditor.destroy();
                }
            });
        } else {
            vEEditor.destroy();
        }
    }

    public final String getVideoFileMD5(String str) {
        File file = new File(str);
        if (file.length() > 524288) {
            return C0HJ8.LIZJ(C757900ThR.LIZLLL(C757900ThR.LIZJ(new File(str))));
        }
        return C0HJ8.LIZ(file, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getVideoFirstFrameImagePath(String videoFilePath) throws JSONException {
        Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        VEUtils.getVideoFrames(videoFilePath, new int[]{0}, new InterfaceC1760420vnp() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getVideoFirstFrameImagePath.1
            /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                ImVideoCompileService.this.scaleBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, -1, -1);
                Ref.ObjectRef<String> objectRef2 = objectRef;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(ImVideoCompileService.this.getOutputVideoThumbnailPath());
                sb.append(".png");
                objectRef2.element = StringBuilderCache.release(sb);
                ImVideoCompileService.this.saveBitmapToLocal(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, objectRef.element);
                return false;
            }
        });
        return (String) objectRef.element;
    }

    private final int getBps(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        int iCoerceAtMost = 4194304;
        if (vEVideoFileInfo != null) {
            int i = ((((vEVideoFileInfo.width * vEVideoFileInfo.height) * vEVideoFileInfo.fps) * 3) * 8) / 120;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImVideoCompile-im-media, getBps bps ");
            sb.append(4194304);
            sb.append("  videoBps ");
            sb.append(i);
            sb.append(" videoFileInfo.bitrate ");
            sb.append(vEVideoFileInfo.bitrate * 1024);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
            if (i > 0) {
                int i2 = vEVideoFileInfo.bitrate;
                iCoerceAtMost = i2 > 0 ? RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(i, i2 * 1024), 4194304) : RangesKt___RangesKt.coerceAtMost(i, 4194304);
            } else {
                int i3 = vEVideoFileInfo.bitrate;
                if (i3 > 0) {
                    iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3 * 1024, 4194304);
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImVideoCompile-im-media, getBps bps ");
        sb2.append(iCoerceAtMost);
        sb2.append(' ');
        IMLog.i(StringBuilderCache.release(sb2));
        return iCoerceAtMost;
    }

    public final Pair<Integer, Integer> outputVideoSize(IAVProcessService.CompileParam compileParam) {
        if (compileParam.getVideoWidth() >= 0 && compileParam.getVideoHeight() >= 0) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImVideoCompile-im-media outputVideoSize compressOpt ");
            sb.append(compileParam.getCompressOpt());
            sb.append(' ');
            sb.append(compileParam.getMaxVideoWidth());
            sb.append(' ');
            sb.append(compileParam.getMaxVideoHeight());
            C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
            int videoWidth = compileParam.getVideoWidth();
            int videoHeight = compileParam.getVideoHeight();
            int maxVideoWidth = compileParam.getMaxVideoWidth();
            int maxVideoHeight = compileParam.getMaxVideoHeight();
            if (compileParam.getVideoWidth() > maxVideoWidth) {
                videoHeight = (int) ((maxVideoWidth * compileParam.getVideoHeight()) / compileParam.getVideoWidth());
                videoWidth = maxVideoWidth;
            } else if (compileParam.getVideoHeight() > maxVideoHeight) {
                videoWidth = (int) ((maxVideoHeight * compileParam.getVideoWidth()) / compileParam.getVideoHeight());
                videoHeight = maxVideoHeight;
            }
            return TuplesKt.to(Integer.valueOf(videoWidth), Integer.valueOf(videoHeight));
        }
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "ImVideoCompile-im-media outputVideoSize use default");
        return getDefaultOutputVideoSize();
    }

    public final <T> void safeOnSingleNext(ObservableEmitter<T> observableEmitter, T t2) {
        safeOnNext(observableEmitter, t2);
        safeOnComplete(observableEmitter);
    }

    private final Observable<Pair<String, String>> getVideoCoverWithCheckInner(String str, IAVProcessService.CompileParam compileParam) {
        return getVideoCoverWithCheckV2(compileParam.getRawVideoPath(), compileParam, (C2433531) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getVideoCoverWithCheckInner.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                final Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cost", String.valueOf(l.longValue())));
                CreativeMonitorExperiment.LJII("im_video_get_cover_cost", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getVideoCoverWithCheckInner.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam(mapMapOf);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public final <T> void safeOnError(ObservableEmitter<T> observableEmitter, Throwable th) {
        if (!observableEmitter.isDisposed()) {
            observableEmitter.onError(th);
        }
    }

    public final <T> void safeOnNext(ObservableEmitter<T> observableEmitter, T t2) {
        if (!observableEmitter.isDisposed()) {
            Intrinsics.checkNotNull(t2);
            observableEmitter.onNext(t2);
        }
    }

    private final int getFpsNew(IAVProcessService.CompileParam compileParam, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        if (vEVideoFileInfo != null) {
            return RangesKt___RangesKt.coerceAtMost(vEVideoFileInfo.fps, compileParam.getMaxFps());
        }
        return compileParam.getMaxFps();
    }

    public final VEUtils.VEVideoFileInfo getVideoFileInfo(String str, IAVProcessService.CompileParam compileParam) {
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(str);
        if (vEVideoFileInfoLIZIZ == null) {
            C1G59.LJI(C1339120kqJ.LIZIZ, "ImVideoCompile-im-media getVideoFileInfo fail");
            VEUtils.VEVideoFileInfo vEVideoFileInfo = new VEUtils.VEVideoFileInfo();
            vEVideoFileInfo.width = compileParam.getVideoWidth();
            vEVideoFileInfo.height = compileParam.getVideoHeight();
            vEVideoFileInfo.fps = 30;
            return vEVideoFileInfo;
        }
        return vEVideoFileInfoLIZIZ;
    }

    public final int initVEEditor(VEEditor vEEditor, String str) {
        VEEditor.setEnableEffectTransition(false);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishOpt ImVideoCompileService.initVEEditor editor init path=");
        sb.append(str);
        C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
        return vEEditor.init(new String[]{str}, null, null, VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
    }

    public final void saveBitmapToLocal(Bitmap bitmap, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                if (fileOutputStream2 != null) {
                }
                throw th;
            }
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.vi.imv", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C1339120kqJ.LIZIZ, e);
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser.vi.imv", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    throw th;
                }
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ser.vi.imv", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }

    private final int getBpsNew(IAVProcessService.CompileParam compileParam, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        long maxBps = compileParam.getMaxBps();
        if (vEVideoFileInfo != null) {
            long compressRate = (((vEVideoFileInfo.width * 24) * vEVideoFileInfo.height) * vEVideoFileInfo.fps) / compileParam.getCompressRate();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImVideoCompile-im-media, getBpsNew bps ");
            sb.append(maxBps);
            sb.append("  videoBps ");
            sb.append(compressRate);
            sb.append(" videoFileInfo.bitrate ");
            sb.append(vEVideoFileInfo.bitrate * 1024);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
            if (compressRate > 0) {
                int i = vEVideoFileInfo.bitrate;
                maxBps = i > 0 ? RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(compressRate, i * 1024), maxBps) : RangesKt___RangesKt.coerceAtMost(compressRate, maxBps);
            } else {
                int i2 = vEVideoFileInfo.bitrate;
                if (i2 > 0) {
                    maxBps = RangesKt___RangesKt.coerceAtMost(i2 * 1024, maxBps);
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ImVideoCompile-im-media, getBpsNew bps ");
        int i3 = (int) maxBps;
        sb2.append(i3);
        sb2.append(' ');
        IMLog.i(StringBuilderCache.release(sb2));
        return i3;
    }

    public final VEVideoEncodeSettings createEncodeSettings(IAVProcessService.CompileParam compileParam, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        if (compileParam.getNeedSoftEncode()) {
            builder.setSupportHwEnc(false);
            Pair<VEVideoEncodeSettings.ENCODE_BITRATE_MODE, Integer> softEncodeBitrateConfig = getSoftEncodeBitrateConfig();
            builder.setVideoBitrate(softEncodeBitrateConfig.getFirst(), softEncodeBitrateConfig.getSecond().intValue());
        } else {
            boolean useHardwareEncode = getUseHardwareEncode();
            builder.setSupportHwEnc(useHardwareEncode);
            if (useHardwareEncode) {
                builder.setEncodeProfile(getEncodeProfile());
                Pair<VEVideoEncodeSettings.ENCODE_BITRATE_MODE, Integer> hardEncodeBitrateConfig = getHardEncodeBitrateConfig();
                builder.setVideoBitrate(hardEncodeBitrateConfig.getFirst(), hardEncodeBitrateConfig.getSecond().intValue());
            } else {
                Pair<VEVideoEncodeSettings.ENCODE_BITRATE_MODE, Integer> softEncodeBitrateConfig2 = getSoftEncodeBitrateConfig();
                builder.setVideoBitrate(softEncodeBitrateConfig2.getFirst(), softEncodeBitrateConfig2.getSecond().intValue());
            }
        }
        Pair<Integer, Integer> pairOutputVideoSize = outputVideoSize(compileParam);
        builder.setVideoRes(pairOutputVideoSize.getFirst().intValue(), pairOutputVideoSize.getSecond().intValue());
        IMLog.i("ImVideoCompile-im-media, outputVideoSize " + compileParam.getVideoWidth() + "  " + compileParam.getVideoHeight() + ' ' + pairOutputVideoSize.getFirst().intValue() + ' ' + pairOutputVideoSize.getSecond().intValue());
        builder.setEnableRemuxVideo(false);
        if (compileParam.getNeedCompress()) {
            builder.setVideoBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR);
            builder.setBps(getBps(vEVideoFileInfo));
            builder.setFps(getFps(vEVideoFileInfo));
        }
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        return vEVideoEncodeSettingsBuild;
    }

    public final VEVideoEncodeSettings createEncodeSettingsNew(IAVProcessService.CompileParam compileParam, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        if (compileParam.getNeedSoftEncode()) {
            builder.setSupportHwEnc(false);
        } else {
            boolean useHardwareEncode = getUseHardwareEncode();
            builder.setSupportHwEnc(useHardwareEncode);
            if (useHardwareEncode) {
                builder.setEncodeProfile(getEncodeProfile());
            }
        }
        Pair<Integer, Integer> pairOutputVideoSize = outputVideoSize(compileParam);
        builder.setVideoRes(pairOutputVideoSize.getFirst().intValue(), pairOutputVideoSize.getSecond().intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImVideoCompile-im-media, outputVideoSizeNew ");
        sb.append(compileParam.getVideoWidth());
        sb.append("  ");
        sb.append(compileParam.getVideoHeight());
        sb.append(' ');
        sb.append(pairOutputVideoSize.getFirst().intValue());
        sb.append(' ');
        sb.append(pairOutputVideoSize.getSecond().intValue());
        IMLog.i(StringBuilderCache.release(sb));
        builder.setEnableRemuxVideo(false);
        builder.setVideoBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR);
        builder.setBps(getBpsNew(compileParam, vEVideoFileInfo));
        builder.setFps(getFpsNew(compileParam, vEVideoFileInfo));
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        return vEVideoEncodeSettingsBuild;
    }

    private final Observable<Pair<String, String>> getVideoCoverWithCheckV2(final String str, final IAVProcessService.CompileParam compileParam, final Function1<? super Long, Unit> function1) {
        Observable<Pair<String, String>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getVideoCoverWithCheckV2.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Pair<String, String>> emitter) throws Throwable {
                int maxCheckPicWidth;
                int maxCheckPicHeight;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Bitmap videoFrame = VEUtils.getVideoFrame(str, 0, 1080, 0, false);
                Function1<Long, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                }
                if (videoFrame != null) {
                    String outputVideoThumbnailPath = this.getOutputVideoThumbnailPath();
                    this.saveBitmapToLocal(videoFrame, outputVideoThumbnailPath);
                    String outputVideoCheckPath = this.getOutputVideoCheckPath();
                    if (compileParam.getMaxCheckPicWidth() > 0 && compileParam.getMaxCheckPicHeight() > 0) {
                        maxCheckPicWidth = compileParam.getMaxCheckPicWidth();
                        maxCheckPicHeight = compileParam.getMaxCheckPicHeight();
                    } else {
                        maxCheckPicWidth = 480;
                        maxCheckPicHeight = 480;
                    }
                    Bitmap bitmapScaleBitmap = this.scaleBitmap(videoFrame, maxCheckPicWidth, maxCheckPicHeight);
                    this.saveBitmapToLocal(bitmapScaleBitmap, outputVideoCheckPath);
                    if (!bitmapScaleBitmap.isRecycled()) {
                        bitmapScaleBitmap.recycle();
                    }
                    if (!videoFrame.isRecycled()) {
                        videoFrame.recycle();
                    }
                    this.safeOnSingleNext(emitter, new Pair(outputVideoThumbnailPath, outputVideoCheckPath));
                    return;
                }
                ImVideoCompileService imVideoCompileService = this;
                imVideoCompileService.safeOnSingleNext(emitter, new Pair(imVideoCompileService.getOutputVideoThumbnailPath(), this.getOutputVideoCheckPath()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final Bitmap scaleBitmap(Bitmap bitmap, int i, int i2) {
        float width;
        float height;
        if (i > 0 && i2 > 0 && bitmap.getWidth() >= i && bitmap.getHeight() >= i2) {
            if (bitmap.getWidth() < bitmap.getHeight()) {
                height = i;
                width = (height / bitmap.getWidth()) * bitmap.getHeight();
            } else {
                width = i2;
                height = (width / bitmap.getHeight()) * bitmap.getWidth();
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) height, (int) width, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        }
        return bitmap;
    }

    public final Observable<IAVProcessService.CompileResult> compileVideo(IAVProcessService.CompileParam compileParam, Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4, IAVProcessService.CompiledCallBack compiledCallBack) {
        Intrinsics.checkNotNullParameter(compileParam, "compileParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImVideoCompile-im-media compileVideo originvideoWidth ");
        sb.append(compileParam.getVideoWidth());
        sb.append(" originvideoHeight ");
        sb.append(compileParam.getVideoHeight());
        sb.append(' ');
        sb.append(compileParam.getRawVideoPath());
        IMLog.i(StringBuilderCache.release(sb));
        IAVProcessService.CompileResult compileResult = new IAVProcessService.CompileResult();
        Observable<VEUtils.VEVideoFileInfo> videoWidthHeight = getVideoWidthHeight(compileParam);
        final ALambdaS25S0500000_12 aLambdaS25S0500000_12 = new ALambdaS25S0500000_12(compileResult, (IAVProcessService.CompileResult) compileParam, (IAVProcessService.CompileParam) this, (ImVideoCompileService) function4, (Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit>) compiledCallBack, (IAVProcessService.CompiledCallBack) 9);
        ObservableSource observableSourceFlatMap = videoWidthHeight.flatMap(new Function(aLambdaS25S0500000_12) { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS25S0500000_12, "function");
                this.function = aLambdaS25S0500000_12;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.function.invoke(obj);
            }
        });
        Observable<Pair<String, String>> videoCoverWithCheckInner = getVideoCoverWithCheckInner(compileParam.getRawVideoPath(), compileParam);
        final ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(compileResult, compiledCallBack, this, 65);
        ObservableSource observableSourceFlatMap2 = videoCoverWithCheckInner.flatMap(new Function(aLambdaS235S0300000_12) { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS235S0300000_12, "function");
                this.function = aLambdaS235S0300000_12;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.function.invoke(obj);
            }
        });
        final AFLambdaS417S0000000_4 aFLambdaS417S0000000_4 = AFLambdaS417S0000000_4.get$arr$(106);
        Observable observableZip = Observable.zip(observableSourceFlatMap, observableSourceFlatMap2, new BiFunction(aFLambdaS417S0000000_4) { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$sam$io_reactivex_functions_BiFunction$0
            public final /* synthetic */ Function2 function;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS417S0000000_4, "function");
                this.function = aFLambdaS417S0000000_4;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.function.invoke(obj, obj2);
            }
        });
        final ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(compileResult, this, 30);
        Observable<IAVProcessService.CompileResult> observableFlatMap = observableZip.flatMap(new Function(aLambdaS508S0200000_35) { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$sam$io_reactivex_functions_Function$0
            public final /* synthetic */ Function1 function;

            {
                Intrinsics.checkNotNullParameter(aLambdaS508S0200000_35, "function");
                this.function = aLambdaS508S0200000_35;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.function.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public final Observable<Boolean> compileImVideo(final IAVProcessService.CompileResult compileResult, final IAVProcessService.CompileParam compileParam, final VEUtils.VEVideoFileInfo vEVideoFileInfo, final Function4<? super byte[], ? super Long, ? super Integer, ? super Boolean, Unit> function4, final IAVProcessService.CompiledCallBack compiledCallBack) {
        Observable<Boolean> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.compileImVideo.1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Boolean> it) {
                final VEVideoEncodeSettings vEVideoEncodeSettingsCreateEncodeSettings;
                Intrinsics.checkNotNullParameter(it, "it");
                final VEEditor vEEditorCreateVEEditor = ImVideoCompileService.this.createVEEditor();
                final ImVideoCompileData imVideoCompileData = new ImVideoCompileData();
                try {
                    int iInitVEEditor = ImVideoCompileService.this.initVEEditor(vEEditorCreateVEEditor, compileParam.getRawVideoPath());
                    if (iInitVEEditor != 0) {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ImVideoCompile-im-media VEEditor init error: ");
                        sb.append(iInitVEEditor);
                        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                        IAVProcessService.CompiledCallBack compiledCallBack2 = compiledCallBack;
                        if (compiledCallBack2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("veInitRet = ");
                            sb2.append(iInitVEEditor);
                            compiledCallBack2.onCompiledVideoFailed(-1112, 0, 0.0f, StringBuilderCache.release(sb2));
                        }
                        ImVideoCompileService imVideoCompileService = ImVideoCompileService.this;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("VEEditor init error: ");
                        sb3.append(iInitVEEditor);
                        imVideoCompileService.safeOnError(it, new IllegalStateException(StringBuilderCache.release(sb3)));
                        return;
                    }
                    final IAVProcessService.CompileParam compileParam2 = compileParam;
                    final ImVideoCompileService imVideoCompileService2 = ImVideoCompileService.this;
                    VEUtils.VEVideoFileInfo vEVideoFileInfo2 = vEVideoFileInfo;
                    final IAVProcessService.CompileResult compileResult2 = compileResult;
                    final Function4<byte[], Long, Integer, Boolean, Unit> function42 = function4;
                    final IAVProcessService.CompiledCallBack compiledCallBack3 = compiledCallBack;
                    vEEditorCreateVEEditor.setVEEncoderListener(new InterfaceC1114790f0U() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$compileImVideo$1$1$1
                        @Override // X.InterfaceC1114790f0U
                        public final void onEncoderDataAvailable(byte[] bArr, long j, int i, boolean z) {
                            try {
                                Function4<byte[], Long, Integer, Boolean, Unit> function43 = function42;
                                if (function43 != null) {
                                    Intrinsics.checkNotNull(bArr);
                                    function43.invoke(bArr, Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.vi.ImVideoCompileService$compileImVideo$1$1$1", "onEncoderDataAvailable", "java/lang/Exception", ProfileManager.VERSION);
                                IAVProcessService.CompiledCallBack compiledCallBack4 = compiledCallBack3;
                                if (compiledCallBack4 != null) {
                                    compiledCallBack4.onCompiledVideoFailed(-1112, 0, 0.0f, e.getMessage());
                                }
                                ImVideoCompileService imVideoCompileService3 = imVideoCompileService2;
                                ObservableEmitter<Boolean> observableEmitter = it;
                                Intrinsics.checkNotNull(observableEmitter);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("compile error: ");
                                sb4.append(e);
                                imVideoCompileService3.safeOnError(observableEmitter, new IllegalStateException(StringBuilderCache.release(sb4)));
                            }
                        }
                    });
                    vEEditorCreateVEEditor.setOnInfoListener(new VECommonCallback() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$compileImVideo$1$1$2
                        @Override // com.ss.android.vesdk.VECommonCallback
                        public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                            VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                        }

                        @Override // com.ss.android.vesdk.VECommonCallback
                        public final void onCallback(int i, int i2, float f, String str) {
                            if (i != 4118) {
                                if (i == 4130) {
                                    imVideoCompileData.setRemuxInfo(new ImVideoCompileData.VECallInfo(i, i2, f, str));
                                    return;
                                }
                                return;
                            }
                            imVideoCompileData.setHwFailedInfo(new ImVideoCompileData.VECallInfo(i, i2, f, str));
                        }
                    });
                    if (compileParam2.getCompressOpt()) {
                        vEVideoEncodeSettingsCreateEncodeSettings = imVideoCompileService2.createEncodeSettingsNew(compileParam2, vEVideoFileInfo2);
                    } else {
                        vEVideoEncodeSettingsCreateEncodeSettings = imVideoCompileService2.createEncodeSettings(compileParam2, vEVideoFileInfo2);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ImVideoCompile-im-media compileParam=");
                    sb4.append(compileParam2);
                    sb4.append(", compileSettings=");
                    sb4.append(vEVideoEncodeSettingsCreateEncodeSettings);
                    IMLog.i(StringBuilderCache.release(sb4));
                    imVideoCompileData.setOriginFileInfo(vEVideoFileInfo2);
                    compileResult2.setVideoPath(imVideoCompileService2.getOutputVideoFilePath());
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ImVideoCompile-im-media compileSettings outFilePath = ");
                    sb5.append(imVideoCompileService2.getOutputVideoFilePath());
                    IMLog.i(StringBuilderCache.release(sb5));
                    vEEditorCreateVEEditor.compile(compileResult2.getVideoPath(), null, vEVideoEncodeSettingsCreateEncodeSettings, new VEListener.VEEditorCompileListener() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$compileImVideo$1$1$3
                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public void onCompileDone() {
                            IAVProcessService.CompiledCallBack compiledCallBack4 = compiledCallBack3;
                            if (compiledCallBack4 != null) {
                                compiledCallBack4.onCompiledVideoSuccess(compileResult2.getVideoPath());
                            }
                            imVideoCompileService2.destroyVEEditor(vEEditorCreateVEEditor);
                            ImVideoCompileData imVideoCompileData2 = imVideoCompileData;
                            ImVideoCompileService imVideoCompileService3 = imVideoCompileService2;
                            String videoPath = compileResult2.getVideoPath();
                            Intrinsics.checkNotNull(videoPath);
                            imVideoCompileData2.setOutputFileInfo(imVideoCompileService3.getVideoFileInfo(videoPath, compileParam2));
                            ImVideoCompileMob.INSTANCE.loggerVideoCompileInfo(imVideoCompileData, vEVideoEncodeSettingsCreateEncodeSettings.getBps(), vEVideoEncodeSettingsCreateEncodeSettings.isSupportHwEnc(), compileParam2.getNeedCompress());
                            ImVideoCompileService imVideoCompileService4 = imVideoCompileService2;
                            ObservableEmitter<Boolean> observableEmitter = it;
                            Intrinsics.checkNotNull(observableEmitter);
                            imVideoCompileService4.safeOnNext(observableEmitter, Boolean.TRUE);
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public void onCompileProgress(float f) {
                            IAVProcessService.CompiledCallBack compiledCallBack4 = compiledCallBack3;
                            if (compiledCallBack4 != null) {
                                compiledCallBack4.onCompiledProgress(f);
                            }
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public void onCompileError(int i, int i2, float f, String str) {
                            IAVProcessService.CompiledCallBack compiledCallBack4 = compiledCallBack3;
                            if (compiledCallBack4 != null) {
                                compiledCallBack4.onCompiledVideoFailed(i, i2, f, str);
                            }
                            if (i2 == -214) {
                                C1G59.LIZJ(C1339120kqJ.LIZIZ, "ImVideoCompile-im-media compile error fallback to soft encode");
                                imVideoCompileService2.isHardCodeFallback = true;
                            }
                            imVideoCompileService2.destroyVEEditor(vEEditorCreateVEEditor);
                            imVideoCompileData.setErrorInfo(new ImVideoCompileData.VECallInfo(i, i2, f, str));
                            ImVideoCompileMob.INSTANCE.loggerVideoCompileInfo(imVideoCompileData, vEVideoEncodeSettingsCreateEncodeSettings.getBps(), vEVideoEncodeSettingsCreateEncodeSettings.isSupportHwEnc(), compileParam2.getNeedCompress());
                            if (imVideoCompileService2.isHwEncodeFail(i2)) {
                                ImVideoCompileService imVideoCompileService3 = imVideoCompileService2;
                                ObservableEmitter<Boolean> observableEmitter = it;
                                Intrinsics.checkNotNull(observableEmitter);
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("compile_retry error: ");
                                sb6.append(str);
                                imVideoCompileService3.safeOnError(observableEmitter, new IllegalStateException(StringBuilderCache.release(sb6)));
                                return;
                            }
                            ImVideoCompileService imVideoCompileService4 = imVideoCompileService2;
                            ObservableEmitter<Boolean> observableEmitter2 = it;
                            Intrinsics.checkNotNull(observableEmitter2);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("compile error: ");
                            sb7.append(str);
                            imVideoCompileService4.safeOnError(observableEmitter2, new IllegalStateException(StringBuilderCache.release(sb7)));
                        }
                    });
                } catch (VEException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.vi.ImVideoCompileService$compileImVideo$1", "sub1", "com/ss/android/vesdk/VEException", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C1339120kqJ.LIZIZ, e);
                    IAVProcessService.CompiledCallBack compiledCallBack4 = compiledCallBack;
                    if (compiledCallBack4 != null) {
                        compiledCallBack4.onCompiledVideoFailed(-1112, 0, 0.0f, e.getMessage());
                    }
                    ImVideoCompileService.this.safeOnError(it, new IllegalStateException("VEEditor init error", e));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void getImVideoFirstFramePath(String videoPath, final String outCoverPath, int i, int i2, final Function1<? super Boolean, Unit> callBack) throws JSONException {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outCoverPath, "outCoverPath");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        VEUtils.getVideoFrames(videoPath, new int[]{0}, new InterfaceC1760420vnp() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService.getImVideoFirstFramePath.1
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i3, int i4, int i5) throws Throwable {
                Intrinsics.checkNotNullParameter(byteBuffer, "byteBuffer");
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                ImVideoCompileService.this.saveBitmapToLocal(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, outCoverPath);
                if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                callBack.invoke(Boolean.TRUE);
                return false;
            }
        });
    }
}

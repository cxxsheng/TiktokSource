package com.bytedance.codecx.video;

import O.O;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.codecx.CodecXVideoSurfaceController;
import com.bytedance.codecx.base.CodecXDeviceInfoAndroid;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.base.ThreadUtils;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.codecx.video.EglBase14;
import com.bytedance.codecx.video.VideoEncoder;
import com.bytedance.codecx.video.memory.CodecXVideoFrameInterface;
import com.bytedance.codecx.video.memory.CodecXVideoMemoryInterface;
import com.bytedance.codecx.video.memory.CodecXVideoOpenGLMemoryInterface;
import com.bytedance.codecx.video.memory.NativeCodecXByteMemory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes48.dex */
public class HardwareVideoEncoder extends MediaCodec.Callback implements VideoEncoder {
    public static boolean isQcomChecked;
    public static boolean isQcomResult;
    public int actualHeight;
    public int actualWidth;
    public int adjustedBitrate;
    public Handler asyncHandler;
    public HandlerThread asyncOutputThread;
    public boolean automaticResizeOn;
    public VideoEncoder.BitrateMode bitrateMode;
    public VideoEncoder.Callback callback;
    public final Object callbackLock;
    public MediaCodecInfo.CodecCapabilities capabilities;
    public boolean checkSVCLayer;
    public boolean closeBlur;
    public MediaCodecWrapper codec;
    public final CodecXVideoCodecDesc codecDesc;
    public int codecHeightAlign;
    public final String codecName;
    public int codecWidthAlign;
    public ByteBuffer configBuffer;
    public boolean enableGlClear;
    public boolean enableMakeCurrent;
    public boolean enableNativeRender;
    public final ThreadUtils.ThreadChecker encodeThreadChecker;
    public boolean encodedFirstFrame;
    public long firstFrameDiffUs;
    public Boolean forceSurfaceInput;
    public final long forcedKeyFrameNs;
    public int height;
    public LinkedList<Integer> inputBuffers;
    public boolean isError;
    public boolean isNeedSurfaceInputWorkaround;
    public boolean isStatisticsEnabled;
    public Boolean isTextureBuffer;
    public final int keyFrameIntervalSec;
    public long lastKeyFrameNs;
    public final MediaCodecWrapperFactory mediaCodecWrapperFactory;
    public Thread outputThread;
    public final ThreadUtils.ThreadChecker outputThreadChecker;
    public HashMap<String, String> privateParams;
    public int queriedGLESVersion = 2;
    public boolean releaseAsync;
    public volatile boolean running;
    public VideoEncoder.ScaleMode scaleMode;
    public VideoEncoder.Settings settings;
    public EglBase14.Context sharedContext;
    public volatile Exception shutdownException;
    public final Integer surfaceColorFormat;
    public int svcRealLayerNum;
    public GlRectDrawer textureDrawer;
    public EglBase14 textureEglBase;
    public Surface textureInputSurface;
    public int updateBitrate;
    public long updateBitrateTimestamp;
    public boolean useAsyncMode;
    public boolean useSurfaceMode;
    public VideoFrameDrawer videoFrameDrawer;
    public long videoFrameDrawerHandler;
    public HashMap<String, String> vpassPrivateParams;
    public int width;
    public final Integer yuvColorFormat;
    public final YuvFormat yuvFormat;

    public static native long nativeCreateDrawer();

    public static native void nativeDestroyDrawer(long j);

    public static native int nativeDrawFrame(long j, long j2, int i, int i2, int i3, int i4);

    private boolean canUseSurface() {
        if (this.surfaceColorFormat != null) {
            return true;
        }
        return false;
    }

    private Thread createOutputThread() {
        return new TransmitThread("video_encoded_thread") { // from class: com.bytedance.codecx.video.HardwareVideoEncoder.1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_bytedance_codecx_video_HardwareVideoEncoder$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_bytedance_codecx_video_HardwareVideoEncoder$1_fork_by_async_run() {
                while (HardwareVideoEncoder.this.running) {
                    HardwareVideoEncoder.this.deliverEncodedImage();
                }
                HardwareVideoEncoder.this.releaseCodecOnOutputThread();
            }
        };
    }

    private boolean isBFrameEnabled() {
        if (Build.VERSION.SDK_INT >= 29 && this.settings.bFrameNum > 0) {
            return true;
        }
        return false;
    }

    private boolean isSvcEnabled() {
        if (this.settings.temporalLayerNum > 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.codecx.video.VideoEncoder
    public CodecXVideoCodecStatus requestKeyFrame() {
        requestKeyFrame(System.currentTimeMillis());
        return CodecXVideoCodecStatus.OK;
    }

    private int queryCurerentRunningGlesVersion() {
        int[] iArr = new int[1];
        EGL14.eglQueryContext(EGL14.eglGetCurrentDisplay(), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
        return iArr[0];
    }

    private boolean isEncodingStatisticsSupported() {
        MediaCodecInfo codecInfo;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        if (this.codecDesc.standard == CodecXVideoCodecStandard.VP8 || (codecInfo = this.codec.getCodecInfo()) == null || (capabilitiesForType = codecInfo.getCapabilitiesForType(this.codecDesc.standard.mimeType())) == null || Build.VERSION.SDK_INT < 33) {
            return false;
        }
        return capabilitiesForType.isFeatureSupported("encoding-statistics");
    }

    public VideoEncoder.ScalingSettings getScalingSettings() {
        this.encodeThreadChecker.checkIsOnValidThread();
        if (this.automaticResizeOn) {
            CodecXVideoCodecStandard standard = this.codecDesc.getStandard();
            CodecXVideoCodecStandard codecXVideoCodecStandard = CodecXVideoCodecStandard.VP8;
            if (standard == codecXVideoCodecStandard) {
                return new VideoEncoder.ScalingSettings(29, 95);
            }
            if (this.codecDesc.getStandard() == codecXVideoCodecStandard) {
                return new VideoEncoder.ScalingSettings(24, 37);
            }
        }
        return VideoEncoder.ScalingSettings.OFF;
    }

    private void initFrameDrawer() {
        this.queriedGLESVersion = queryCurerentRunningGlesVersion();
        if (this.enableNativeRender) {
            this.videoFrameDrawerHandler = nativeCreateDrawer();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("created native frame drawer 0x");
            sb.append(Long.toHexString(this.videoFrameDrawerHandler));
            CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb));
            return;
        }
        this.textureDrawer = new GlRectDrawer();
        this.videoFrameDrawer = new VideoFrameDrawer();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("created java frame drawer ");
        sb2.append(this.videoFrameDrawer);
        CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb2));
    }

    private boolean isQcom() {
        if (!isQcomChecked) {
            if (!this.codecName.toLowerCase().contains("qti") && !this.codecName.toLowerCase().contains("qcom")) {
                isQcomResult = false;
            } else {
                isQcomResult = true;
            }
            isQcomChecked = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isQcomResult:");
            sb.append(isQcomResult);
            CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        }
        return isQcomResult;
    }

    private void releaseFrameDrawer() {
        long j = this.videoFrameDrawerHandler;
        if (j != 0) {
            nativeDestroyDrawer(j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("released native frame drawer 0x");
            sb.append(Long.toHexString(this.videoFrameDrawerHandler));
            CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb));
            this.videoFrameDrawerHandler = 0L;
        }
        GlRectDrawer glRectDrawer = this.textureDrawer;
        if (glRectDrawer != null) {
            glRectDrawer.release();
            this.textureDrawer = null;
        }
        VideoFrameDrawer videoFrameDrawer = this.videoFrameDrawer;
        if (videoFrameDrawer != null) {
            videoFrameDrawer.release();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("released java frame drawer ");
            sb2.append(this.videoFrameDrawer);
            CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb2));
            this.videoFrameDrawer = null;
        }
    }

    public void deliverEncodedImage() {
        long j;
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            if (this.releaseAsync) {
                j = 40000;
            } else {
                j = 100000;
            }
            int iDequeueOutputBuffer = this.codec.dequeueOutputBuffer(bufferInfo, j);
            if (iDequeueOutputBuffer == -2) {
                CodecXLogging.i("HardwareVideoEncoder", "output format changed: " + this.codec.getOutputFormat().toString());
                return;
            }
            if (iDequeueOutputBuffer == -1) {
                return;
            }
            if (iDequeueOutputBuffer != -3 && iDequeueOutputBuffer < 0) {
                CodecXLogging.e("HardwareVideoEncoder", "should not be here: index:" + iDequeueOutputBuffer);
                return;
            }
            drainOutputData(iDequeueOutputBuffer, bufferInfo, this.codec.getOutputBuffers()[iDequeueOutputBuffer]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "del3enc3im", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "deliverOutput failed", e);
        }
    }

    public void releaseCodecOnOutputThread() {
        try {
            this.outputThreadChecker.checkIsOnValidThread();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "relcod1ooutth", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "check thread error.");
        }
        CodecXLogging.i("HardwareVideoEncoder", "Releasing MediaCodec on output thread");
        final MediaCodecWrapper mediaCodecWrapper = this.codec;
        this.codec = null;
        if (this.releaseAsync) {
            try {
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1HVe
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$releaseCodecOnOutputThread$1(mediaCodecWrapper);
                    }
                }));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "relcod1ooutth", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "thread err when release codec", e2);
            }
        } else if (mediaCodecWrapper != null) {
            try {
                mediaCodecWrapper.stop();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.har", "relcod1ooutth", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "Media encoder stop failed", e3);
            }
            try {
                mediaCodecWrapper.release();
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.har", "relcod1ooutth", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "Media encoder release failed", e4);
                this.shutdownException = e4;
            }
        }
        this.configBuffer = null;
        CodecXLogging.i("HardwareVideoEncoder", "Release on output thread done");
    }

    /* renamed from: com.bytedance.codecx.video.HardwareVideoEncoder$2, reason: invalid class name */
    /* loaded from: classes43.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile;

        static {
            int[] iArr = new int[CodecXVideoCodecProfile.values().length];
            $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile = iArr;
            try {
                iArr[CodecXVideoCodecProfile.ProfileHigh.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ProfileConstrainedHigh.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ProfileBaseline.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ProfileConstrainedBaseline.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ProfileMain.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ByteVC1ProfileMain.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ByteVC1ProfileMain10.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[CodecXVideoCodecProfile.ByteVC1ProfileMain10HDR10.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.codecx.vi.HardwareVideoEncoder$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void alignResolutionIfNeeded() {
        if (this.settings.enableAlignment) {
            if (this.codecWidthAlign == 0) {
                MediaCodecInfo.VideoCapabilities videoCapabilities = this.capabilities.getVideoCapabilities();
                int widthAlignment = videoCapabilities.getWidthAlignment();
                int heightAlignment = videoCapabilities.getHeightAlignment();
                int i = 16;
                if (widthAlignment > 16) {
                    i = widthAlignment;
                }
                this.codecWidthAlign = i;
                int i2 = 4;
                if (heightAlignment > 4) {
                    i2 = heightAlignment;
                }
                this.codecHeightAlign = i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("alignResolutionIfNeeded, capabilities align is: ");
                sb.append(widthAlignment);
                sb.append("x");
                sb.append(heightAlignment);
                sb.append(", final codec align is: ");
                sb.append(this.codecWidthAlign);
                sb.append("x");
                sb.append(this.codecHeightAlign);
                CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb));
            }
            int i3 = this.actualWidth;
            this.width = ((i3 + r0) - 1) & (~(this.codecWidthAlign - 1));
            int i4 = this.actualHeight;
            this.height = ((i4 + r0) - 1) & (~(this.codecHeightAlign - 1));
        } else {
            this.width = this.actualWidth;
            this.height = this.actualHeight;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("alignResolutionIfNeeded, actual: ");
        sb2.append(this.actualWidth);
        sb2.append("x");
        sb2.append(this.actualHeight);
        sb2.append(", align to: ");
        sb2.append(this.width);
        sb2.append("x");
        sb2.append(this.height);
        CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.codecx.video.VideoEncoder
    public CodecXVideoCodecStatus release() {
        this.encodeThreadChecker.checkIsOnValidThread();
        CodecXLogging.w("HardwareVideoEncoder", "hardware video encoder release start.");
        CodecXVideoCodecStatus codecXVideoCodecStatus = CodecXVideoCodecStatus.OK;
        if (this.useAsyncMode) {
            this.running = false;
            final HandlerThread handlerThread = this.asyncOutputThread;
            if (handlerThread != null) {
                this.asyncHandler.post(new Runnable() { // from class: X.1HVd
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$release$0(handlerThread);
                    }
                });
                if (!ThreadUtils.joinUninterruptibly(this.asyncOutputThread, 5000L)) {
                    CodecXLogging.e("HardwareVideoEncoder", "Media encoder release timeout");
                    codecXVideoCodecStatus = CodecXVideoCodecStatus.TIMEOUT;
                }
                this.asyncOutputThread = null;
                this.asyncHandler = null;
            }
        } else if (this.outputThread != null) {
            this.running = false;
            if (!ThreadUtils.joinUninterruptibly(this.outputThread, 5000L)) {
                CodecXLogging.e("HardwareVideoEncoder", "Media encoder release timeout");
                codecXVideoCodecStatus = CodecXVideoCodecStatus.TIMEOUT;
            } else if (this.shutdownException != null) {
                CodecXLogging.e("HardwareVideoEncoder", "Media encoder release exception", this.shutdownException);
                codecXVideoCodecStatus = CodecXVideoCodecStatus.ERROR;
            }
        }
        CodecXLogging.w("HardwareVideoEncoder", "Media encoder release ok.");
        releaseFrameDrawer();
        EglBase14 eglBase14 = this.textureEglBase;
        if (eglBase14 != null) {
            eglBase14.release();
            this.textureEglBase = null;
        }
        CodecXLogging.w("HardwareVideoEncoder", "textureEglBase release ok.");
        Surface surface = this.textureInputSurface;
        if (surface != null) {
            surface.release();
            this.textureInputSurface = null;
        }
        CodecXLogging.w("HardwareVideoEncoder", "textureInputSurface release ok.");
        this.codec = null;
        this.outputThread = null;
        this.encodeThreadChecker.detachThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hardware video encoder release end.");
        sb.append(codecXVideoCodecStatus);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        return codecXVideoCodecStatus;
    }

    private CodecXVideoCodecStatus initEncodeInternal() {
        MediaFormat outputFormat;
        this.encodeThreadChecker.checkIsOnValidThread();
        this.lastKeyFrameNs = -1L;
        this.privateParams.clear();
        this.privateParams.putAll(this.vpassPrivateParams);
        this.isStatisticsEnabled = false;
        synchronized (this.callbackLock) {
            this.inputBuffers.clear();
            this.isError = false;
        }
        try {
            this.codec = this.mediaCodecWrapperFactory.createByCodecName(this.codecName);
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecDesc.getStandard().mimeType(), this.width, this.height);
                initMediaFormat(mediaFormatCreateVideoFormat);
                enableEncodingStatistics(mediaFormatCreateVideoFormat);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Format: ");
                sb.append(mediaFormatCreateVideoFormat);
                CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
                if (this.useAsyncMode) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("asyncOutput");
                    this.asyncOutputThread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(this.asyncOutputThread.getLooper());
                    QmiHandler.setName2(transmitHandler, "HardwareVideoEncoder_initEncodeInternal_asyncHandler");
                    this.asyncHandler = transmitHandler;
                    this.outputThreadChecker.detachThread();
                    this.running = true;
                    this.codec.setCallback(this, this.asyncHandler);
                }
                this.codec.configure(mediaFormatCreateVideoFormat, null, null, 1);
                if (isSvcEnabled() && (outputFormat = this.codec.getOutputFormat()) != null) {
                    this.svcRealLayerNum = parseRealLayerNum(outputFormat);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(this.svcRealLayerNum);
                    sb2.append("，output format after configure: ");
                    sb2.append(outputFormat.toString());
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                }
                if (CodecXVideoSurfaceController.getInstance().usePassSurfaceMode()) {
                    this.textureInputSurface = this.codec.createInputSurface();
                    CodecXVideoSurfaceController.getInstance().setSurface(this.textureInputSurface);
                } else if (this.useSurfaceMode) {
                    this.textureInputSurface = this.codec.createInputSurface();
                    EglBase14 eglBase14 = new EglBase14(this.sharedContext, EglBase.CC.getEGLConfig(EglBase.EglVersion.getPreferredEglVersion(), EglBase.Config.CONFIG_RECORDABLE));
                    this.textureEglBase = eglBase14;
                    eglBase14.createSurface(this.textureInputSurface);
                    this.textureEglBase.makeCurrent();
                    initFrameDrawer();
                }
                this.codec.start();
                VideoEncoder.Settings settings = this.settings;
                setExtCodecForHisi(settings.maxQp, settings.minQp);
                VideoEncoder.Settings settings2 = this.settings;
                if (settings2.encodeMode == VideoEncoder.EncodeMode.LIVE) {
                    updateBitrate(settings2.targetBps);
                }
                if (!this.useAsyncMode) {
                    this.running = true;
                    try {
                        this.outputThreadChecker.detachThread();
                        Thread threadCreateOutputThread = createOutputThread();
                        this.outputThread = threadCreateOutputThread;
                        ThreadMethodProxy.start(threadCreateOutputThread);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "initEncodeInternal", "java/lang/Exception", ProfileManager.VERSION);
                        CodecXLogging.e("HardwareVideoEncoder", "output thread err", e);
                        release();
                        return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
                    }
                }
                return CodecXVideoCodecStatus.OK;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "initEncodeInternal", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "initEncodeInternal failed", e2);
                release();
                return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.har", "initEncodeInternal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Cannot create media encoder ");
            sb3.append(this.codecName);
            CodecXLogging.e("HardwareVideoEncoder", StringBuilderCache.release(sb3), e3);
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private boolean isNumeric(String str) {
        if (str != null && str.matches("[0-9]+")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$0(HandlerThread handlerThread) {
        releaseCodecOnOutputThread();
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    private void enableEncodingStatistics(MediaFormat mediaFormat) {
        if (isEncodingStatisticsSupported() && this.settings.isStatisticsEnabled) {
            mediaFormat.setInteger("video-encoding-statistics-level", 1);
            this.isStatisticsEnabled = true;
        }
    }

    private void setBlurInfo(MediaFormat mediaFormat) {
        if (isQcom() && this.closeBlur) {
            setIntegerParam(mediaFormat, "vendor.qti-ext-enc-blurinfo.info", 2);
        }
    }

    private boolean shouldForceKeyFrame(long j) {
        this.encodeThreadChecker.checkIsOnValidThread();
        long j2 = this.forcedKeyFrameNs;
        if (j2 > 0 && j > this.lastKeyFrameNs + j2) {
            return true;
        }
        return false;
    }

    /* loaded from: classes43.dex */
    public enum YuvFormat {
        I420 { // from class: com.bytedance.codecx.video.HardwareVideoEncoder.YuvFormat.1
            @Override // com.bytedance.codecx.video.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, CodecXVideoFrameInterface codecXVideoFrameInterface, int i, int i2) {
                CodecXVideoMemoryInterface andRetainVideoFrameMemory;
                if (codecXVideoFrameInterface == null || (andRetainVideoFrameMemory = codecXVideoFrameInterface.getAndRetainVideoFrameMemory()) == null) {
                    return;
                }
                if (andRetainVideoFrameMemory.getPixelFormat() == CodecXPixelFormat.kI420 && (andRetainVideoFrameMemory instanceof NativeCodecXByteMemory)) {
                    NativeCodecXByteMemory nativeCodecXByteMemory = (NativeCodecXByteMemory) andRetainVideoFrameMemory;
                    CodecXYuvHelper.I420Copy(nativeCodecXByteMemory.getPlaneData(0), nativeCodecXByteMemory.getPlaneLineSize(0), nativeCodecXByteMemory.getPlaneData(1), nativeCodecXByteMemory.getPlaneLineSize(1), nativeCodecXByteMemory.getPlaneData(2), nativeCodecXByteMemory.getPlaneLineSize(2), byteBuffer, codecXVideoFrameInterface.getWidth(), codecXVideoFrameInterface.getHeight(), i, i2);
                } else {
                    CodecXVideoFrameInterface i420 = codecXVideoFrameInterface.toI420();
                    if (i420 == null) {
                        andRetainVideoFrameMemory.release();
                        return;
                    }
                    CodecXVideoMemoryInterface andRetainVideoFrameMemory2 = i420.getAndRetainVideoFrameMemory();
                    if (andRetainVideoFrameMemory2 == null) {
                        i420.release();
                        andRetainVideoFrameMemory.release();
                        return;
                    } else if (!(andRetainVideoFrameMemory2 instanceof NativeCodecXByteMemory)) {
                        andRetainVideoFrameMemory2.release();
                        i420.release();
                        andRetainVideoFrameMemory.release();
                        return;
                    } else {
                        NativeCodecXByteMemory nativeCodecXByteMemory2 = (NativeCodecXByteMemory) andRetainVideoFrameMemory2;
                        CodecXYuvHelper.I420Copy(nativeCodecXByteMemory2.getPlaneData(0), nativeCodecXByteMemory2.getPlaneLineSize(0), nativeCodecXByteMemory2.getPlaneData(1), nativeCodecXByteMemory2.getPlaneLineSize(1), nativeCodecXByteMemory2.getPlaneData(2), nativeCodecXByteMemory2.getPlaneLineSize(2), byteBuffer, i420.getWidth(), i420.getHeight(), i, i2);
                        andRetainVideoFrameMemory2.release();
                        i420.release();
                    }
                }
                andRetainVideoFrameMemory.release();
            }
        },
        NV12 { // from class: com.bytedance.codecx.video.HardwareVideoEncoder.YuvFormat.2
            @Override // com.bytedance.codecx.video.HardwareVideoEncoder.YuvFormat
            public void fillBuffer(ByteBuffer byteBuffer, CodecXVideoFrameInterface codecXVideoFrameInterface, int i, int i2) {
                CodecXVideoMemoryInterface andRetainVideoFrameMemory;
                if (codecXVideoFrameInterface == null || (andRetainVideoFrameMemory = codecXVideoFrameInterface.getAndRetainVideoFrameMemory()) == null) {
                    return;
                }
                if (andRetainVideoFrameMemory.getPixelFormat() == CodecXPixelFormat.kNv12 && (andRetainVideoFrameMemory instanceof NativeCodecXByteMemory)) {
                    NativeCodecXByteMemory nativeCodecXByteMemory = (NativeCodecXByteMemory) andRetainVideoFrameMemory;
                    CodecXYuvHelper.NV12Copy(nativeCodecXByteMemory.getPlaneData(0), nativeCodecXByteMemory.getPlaneLineSize(0), nativeCodecXByteMemory.getPlaneData(1), nativeCodecXByteMemory.getPlaneLineSize(1), byteBuffer, codecXVideoFrameInterface.getWidth(), codecXVideoFrameInterface.getHeight(), i, i2);
                } else {
                    CodecXVideoFrameInterface i420 = codecXVideoFrameInterface.toI420();
                    if (i420 == null) {
                        andRetainVideoFrameMemory.release();
                        return;
                    }
                    CodecXVideoMemoryInterface andRetainVideoFrameMemory2 = i420.getAndRetainVideoFrameMemory();
                    if (andRetainVideoFrameMemory2 == null) {
                        i420.release();
                        andRetainVideoFrameMemory.release();
                        return;
                    } else if (!(andRetainVideoFrameMemory2 instanceof NativeCodecXByteMemory)) {
                        andRetainVideoFrameMemory2.release();
                        i420.release();
                        andRetainVideoFrameMemory.release();
                        return;
                    } else {
                        NativeCodecXByteMemory nativeCodecXByteMemory2 = (NativeCodecXByteMemory) andRetainVideoFrameMemory2;
                        CodecXYuvHelper.I420ToNV12(nativeCodecXByteMemory2.getPlaneData(0), nativeCodecXByteMemory2.getPlaneLineSize(0), nativeCodecXByteMemory2.getPlaneData(1), nativeCodecXByteMemory2.getPlaneLineSize(1), nativeCodecXByteMemory2.getPlaneData(2), nativeCodecXByteMemory2.getPlaneLineSize(2), byteBuffer, i420.getWidth(), i420.getHeight(), i, i2);
                        andRetainVideoFrameMemory2.release();
                        i420.release();
                    }
                }
                andRetainVideoFrameMemory.release();
            }
        };

        public abstract void fillBuffer(ByteBuffer byteBuffer, CodecXVideoFrameInterface codecXVideoFrameInterface, int i, int i2);

        public static YuvFormat valueOf(int i) {
            if (i != 19) {
                if (i != 21 && i != 2141391872 && i != 2141391876) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unsupported colorFormat: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return NV12;
            }
            return I420;
        }
    }

    private boolean isForceUseSurfaceInput(int i) {
        if (isQcom() && isBFrameEnabled()) {
            return true;
        }
        Boolean bool = this.forceSurfaceInput;
        if (bool != null && bool.booleanValue() && !this.isNeedSurfaceInputWorkaround) {
            return true;
        }
        if (this.isNeedSurfaceInputWorkaround && i % 16 != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseCodecOnOutputThread$1(MediaCodecWrapper mediaCodecWrapper) {
        if (mediaCodecWrapper == null) {
            return;
        }
        CodecXLogging.e("HardwareVideoEncoder", "mediacodec release start!");
        try {
            mediaCodecWrapper.stop();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "lambda$releaseCodecOnOutputThread$1", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "Media encoder stop failed", e);
        }
        try {
            mediaCodecWrapper.release();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "lambda$releaseCodecOnOutputThread$1", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "Media encoder release failed", e2);
            this.shutdownException = e2;
        }
        CodecXLogging.e("HardwareVideoEncoder", "mediacodec release end!");
    }

    private void requestKeyFrame(long j) {
        this.encodeThreadChecker.checkIsOnValidThread();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.codec.setParameters(bundle);
            this.lastKeyFrameNs = j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "rekfra", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "requestKeyFrame failed", e);
        }
    }

    private void setBitrateMode(MediaFormat mediaFormat) {
        this.codec.getCodecInfo();
        VideoEncoder.BitrateMode bitrateMode = VideoEncoder.BitrateMode.CBR;
        VideoEncoder.BitrateMode bitrateMode2 = this.settings.bitrateMode;
        if (bitrateMode != bitrateMode2 && VideoEncoder.BitrateMode.AUTO != bitrateMode2) {
            setIntegerParam(mediaFormat, "bitrate-mode", 1);
        } else {
            setIntegerParam(mediaFormat, "bitrate-mode", 2);
        }
    }

    private void setSVCNumber(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 25 && isSvcEnabled()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("android.generic.");
            sb.append(this.settings.temporalLayerNum);
            setStringParam(mediaFormat, "ts-schema", StringBuilderCache.release(sb));
        }
    }

    private CodecXVideoCodecStatus updateBitrate(int i) {
        this.encodeThreadChecker.checkIsOnValidThread();
        CodecXLogging.e("HardwareVideoEncoder", "updateBitrate " + i);
        this.updateBitrate = i;
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", i);
            this.codec.setParameters(bundle);
            return CodecXVideoCodecStatus.OK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "updateBitrate", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "updateBitrate failed", e);
            return CodecXVideoCodecStatus.ERROR;
        }
    }

    private int parseRealLayerNum(MediaFormat mediaFormat) throws NumberFormatException {
        String string = mediaFormat.getString("ts-schema");
        if (!TextUtils.isEmpty(string) && string.length() >= 17) {
            String strSubstring = string.substring(16, 17);
            if (isNumeric(strSubstring)) {
                try {
                    int i = Integer.parseInt(strSubstring);
                    if (i <= this.settings.temporalLayerNum && i > 0) {
                        return i;
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "parseRealLayerNum", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    CodecXLogging.e("HardwareVideoEncoder", e.toString());
                }
            }
            CodecXLogging.e("HardwareVideoEncoder", "temporal layer invalid: ".concat(string));
            return 1;
        }
        CodecXLogging.w("HardwareVideoEncoder", O.C("output temporal str is: ", string));
        return 1;
    }

    private CodecXVideoCodecStatus resetCodec(boolean z) {
        this.encodeThreadChecker.checkIsOnValidThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetCodec: ");
        sb.append(this.width);
        sb.append(" ");
        sb.append(this.height);
        sb.append(" ");
        sb.append(z);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        CodecXVideoCodecStatus codecXVideoCodecStatusRelease = release();
        if (codecXVideoCodecStatusRelease != CodecXVideoCodecStatus.OK) {
            return codecXVideoCodecStatusRelease;
        }
        this.useSurfaceMode = z;
        this.settings.targetBps = this.updateBitrate;
        this.updateBitrateTimestamp = SystemClock.elapsedRealtime();
        this.callback.onEncodedEvent(VideoEncoder.EncodeEvent.RESET);
        return initEncodeInternal();
    }

    private void setBFrameMinMaxQP(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 31) {
            setIntegerParam(mediaFormat, "video-qp-b-max", Integer.valueOf(this.settings.maxQp));
            setIntegerParam(mediaFormat, "video-qp-b-min", Integer.valueOf(this.settings.minQp));
        }
        if (this.codecName.toLowerCase().contains("qti")) {
            setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-b-min", Integer.valueOf(this.settings.minQp));
            setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-b-max", Integer.valueOf(this.settings.maxQp));
        }
    }

    private void setBFrameNumber(MediaFormat mediaFormat) {
        CodecXVideoCodecProfile profile;
        if (isBFrameEnabled()) {
            if (this.codecDesc.getStandard() == CodecXVideoCodecStandard.H264 && (profile = this.codecDesc.getProfile()) != CodecXVideoCodecProfile.ProfileHigh && profile != CodecXVideoCodecProfile.ProfileConstrainedHigh) {
                CodecXLogging.w("HardwareVideoEncoder", "enabel b frame, set high profile explicitly");
                setIntegerParam(mediaFormat, "profile", 8);
                setIntegerParam(mediaFormat, "level", 256);
            }
            setIntegerParam(mediaFormat, "max-bframes", 1);
            return;
        }
        setIntegerParam(mediaFormat, "max-bframes", 0);
    }

    public void setColorSpace(MediaFormat mediaFormat) {
        if (!this.useSurfaceMode && this.codecName.contains("OMX.hisi.") && this.settings.rangeId == 0 && (this.yuvColorFormat.intValue() == 19 || this.yuvColorFormat.intValue() == 21)) {
            CodecXLogging.w("HardwareVideoEncoder", "kirin chips skip setting MediaFormat COLOR_RANGE");
        } else if (this.settings.rangeId == 1) {
            CodecXLogging.w("HardwareVideoEncoder", "setting MediaFormat COLOR_RANGE_FULL");
            setIntegerParam(mediaFormat, "color-range", 1);
        } else {
            CodecXLogging.w("HardwareVideoEncoder", "setting MediaFormat COLOR_RANGE_LIMITED");
            setIntegerParam(mediaFormat, "color-range", 2);
        }
        setIntegerParam(mediaFormat, "color-standard", 4);
        setIntegerParam(mediaFormat, "color-transfer", 3);
    }

    private CodecXVideoCodecStatus encodeByteBuffer(CodecXVideoFrameInterface codecXVideoFrameInterface) {
        int iDequeueInputBuffer;
        ByteBuffer inputBuffer;
        this.encodeThreadChecker.checkIsOnValidThread();
        if (this.useAsyncMode) {
            synchronized (this.callbackLock) {
                if (this.inputBuffers.size() <= 0) {
                    iDequeueInputBuffer = -1;
                } else {
                    iDequeueInputBuffer = this.inputBuffers.removeFirst().intValue();
                }
            }
            if (iDequeueInputBuffer == -1) {
                CodecXLogging.i("HardwareVideoEncoder", "Dropped frame, no input buffers available");
                return CodecXVideoCodecStatus.NO_OUTPUT;
            }
            try {
                inputBuffer = this.codec.getInputBuffer(iDequeueInputBuffer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "encbytbuf", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "getInputBuffer failed", e);
                return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } else {
            try {
                iDequeueInputBuffer = this.codec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer == -1) {
                    CodecXLogging.i("HardwareVideoEncoder", "Dropped frame, no input buffers available");
                    return CodecXVideoCodecStatus.NO_OUTPUT;
                }
                try {
                    inputBuffer = this.codec.getInputBuffers()[iDequeueInputBuffer];
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "encbytbuf", "java/lang/Exception", ProfileManager.VERSION);
                    CodecXLogging.e("HardwareVideoEncoder", "getInputBuffers failed", e2);
                    return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.har", "encbytbuf", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "dequeueInputBuffer failed", e3);
                return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
            }
        }
        return drainInputData(iDequeueInputBuffer, inputBuffer, codecXVideoFrameInterface);
    }

    private CodecXVideoCodecStatus encodeTextureBuffer(CodecXVideoFrameInterface codecXVideoFrameInterface) {
        this.encodeThreadChecker.checkIsOnValidThread();
        try {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("got egl err:");
                sb.append(iGlGetError);
                CodecXLogging.e("HardwareVideoEncoder", StringBuilderCache.release(sb));
            }
            if (this.enableGlClear) {
                GLES20.glClear(16384);
            }
            if (this.queriedGLESVersion == 3) {
                CodecXVideoMemoryInterface andRetainVideoFrameMemory = codecXVideoFrameInterface.getAndRetainVideoFrameMemory();
                if (andRetainVideoFrameMemory == null) {
                    CodecXLogging.e("HardwareVideoEncoder", "encodeTexture got empty frame, skip this frame");
                    return CodecXVideoCodecStatus.OK;
                }
                if (andRetainVideoFrameMemory.getMemoryType() == CodecXVideoMemoryType.kOPENGL_TEXTURE) {
                    long gLSync = ((CodecXVideoOpenGLMemoryInterface) andRetainVideoFrameMemory).getGLSync();
                    if (gLSync != 0) {
                        GLES30.glWaitSync(gLSync, 0, -1L);
                    }
                }
                andRetainVideoFrameMemory.release();
            }
            if (this.enableNativeRender) {
                nativeDrawFrame(this.videoFrameDrawerHandler, codecXVideoFrameInterface.getNativeHandle(), this.width, this.height, codecXVideoFrameInterface.getWidth(), codecXVideoFrameInterface.getHeight());
            } else {
                codecXVideoFrameInterface.setRotation(CodecXVideoRotation.VIDEO_ROTATION_0);
                VideoFrameDrawer videoFrameDrawer = this.videoFrameDrawer;
                GlRectDrawer glRectDrawer = this.textureDrawer;
                int i = this.width;
                int i2 = this.height;
                videoFrameDrawer.drawFrame(codecXVideoFrameInterface, glRectDrawer, null, 0, 0, i, i2, i, i2);
            }
            this.textureEglBase.swapBuffers(codecXVideoFrameInterface.getTimestampNs());
            return CodecXVideoCodecStatus.OK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "enctexbuf", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "encodeTexture failed", e);
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private void setProfileForLive(MediaFormat mediaFormat) {
        CodecXVideoCodecStandard standard = this.codecDesc.getStandard();
        MediaCodecInfo codecInfo = this.codec.getCodecInfo();
        CodecXVideoCodecProfile profile = this.codecDesc.getProfile();
        int systemProfile = 1;
        if (standard == CodecXVideoCodecStandard.H264) {
            try {
                systemProfile = profile.toSystemProfile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "setProfileForLive", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.w("HardwareVideoEncoder", "" + e);
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecInfo.getCapabilitiesForType(standard.mimeType()).profileLevels) {
                if (systemProfile == codecProfileLevel.profile) {
                    mediaFormat.setInteger("profile", codecProfileLevel.profile);
                    mediaFormat.setInteger("level", codecProfileLevel.level);
                    return;
                }
            }
            CodecXLogging.w("HardwareVideoEncoder", "not set profile");
            return;
        }
        if (standard == CodecXVideoCodecStandard.ByteVC1) {
            try {
                systemProfile = profile.toSystemProfile();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "setProfileForLive", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.w("HardwareVideoEncoder", "" + e2);
            }
            mediaFormat.setInteger("profile", systemProfile);
            mediaFormat.setInteger("level", 256);
        }
    }

    private void initMediaFormat(MediaFormat mediaFormat) {
        Integer num;
        if (this.useSurfaceMode) {
            num = this.surfaceColorFormat;
        } else {
            num = this.yuvColorFormat;
        }
        int iIntValue = num.intValue();
        CodecXVideoCodecStandard standard = this.codecDesc.getStandard();
        setIntegerParam(mediaFormat, "bitrate", Integer.valueOf(this.settings.targetBps));
        setIntegerParam(mediaFormat, "color-format", Integer.valueOf(iIntValue));
        setIntegerParam(mediaFormat, "frame-rate", Integer.valueOf(this.settings.targetFps));
        int i = this.settings.targetKeyFrameIntervalMs;
        if (i <= 0) {
            setIntegerParam(mediaFormat, "i-frame-interval", Integer.valueOf(this.keyFrameIntervalSec));
        } else {
            int i2 = i / 1000;
            if (i2 <= 1) {
                i2 = 1;
            }
            setIntegerParam(mediaFormat, "i-frame-interval", Integer.valueOf(i2));
        }
        setBitrateMode(mediaFormat);
        if (this.settings.encodeMode == VideoEncoder.EncodeMode.LIVE) {
            setProfileForLive(mediaFormat);
        } else {
            setProfileForRTC(mediaFormat);
        }
        if (this.settings.enableColorSpaceSetting) {
            setColorSpace(mediaFormat);
        }
        setBFrameNumber(mediaFormat);
        setSVCNumber(mediaFormat);
        setBlurInfo(mediaFormat);
        if (standard != CodecXVideoCodecStandard.VP8 && this.settings.enableQpSetting) {
            if (this.codecName.contains("OMX.hisi.")) {
                setIntegerParam(mediaFormat, "vendor.hisi.hisi-ext-codec-vendor-configure", 1);
            }
            setIPFrameMinMaxQP(mediaFormat);
            if (isBFrameEnabled()) {
                setBFrameMinMaxQP(mediaFormat);
            }
        }
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set android hardware encoder private param with Key:");
            sb.append(entry.getKey());
            sb.append(" Value:");
            sb.append(entry.getValue());
            CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
            if (isNumeric(entry.getValue())) {
                mediaFormat.setInteger(entry.getKey(), Integer.parseInt(entry.getValue()));
            } else if (entry.getValue().length() > 0) {
                mediaFormat.setString(entry.getKey(), entry.getValue());
            }
        }
    }

    private void setIPFrameMinMaxQP(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 31) {
            setIntegerParam(mediaFormat, "video-qp-i-min", Integer.valueOf(this.settings.minIQp));
            setIntegerParam(mediaFormat, "video-qp-i-max", Integer.valueOf(this.settings.maxIQp));
            setIntegerParam(mediaFormat, "video-qp-p-min", Integer.valueOf(this.settings.minQp));
            setIntegerParam(mediaFormat, "video-qp-p-max", Integer.valueOf(this.settings.maxQp));
        }
        setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-i-min", Integer.valueOf(this.settings.minIQp));
        setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-i-max", Integer.valueOf(this.settings.maxIQp));
        setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-p-min", Integer.valueOf(this.settings.minQp));
        setIntegerParam(mediaFormat, "vendor.qti-ext-enc-qp-range.qp-p-max", Integer.valueOf(this.settings.maxQp));
        setIntegerParam(mediaFormat, "vendor.rtc-ext-enc-qp-range.qp-i-min", Integer.valueOf(this.settings.minIQp));
        setIntegerParam(mediaFormat, "vendor.rtc-ext-enc-qp-range.qp-i-max", Integer.valueOf(this.settings.maxIQp));
        setIntegerParam(mediaFormat, "vendor.rtc-ext-enc-qp-range.qp-p-min", Integer.valueOf(this.settings.minQp));
        setIntegerParam(mediaFormat, "vendor.rtc-ext-enc-qp-range.qp-p-max", Integer.valueOf(this.settings.maxQp));
        setIntegerParam(mediaFormat, "vendor.rtc-ext-enc-low-latency.enable", 1);
        if (this.codecName.toLowerCase().contains("exynos")) {
            setIntegerParam(mediaFormat, "vendor.sec-ext-enc-qp-range.I-minQP", Integer.valueOf(this.settings.minIQp));
            setIntegerParam(mediaFormat, "vendor.sec-ext-enc-qp-range.I-maxQP", Integer.valueOf(this.settings.maxIQp));
            setIntegerParam(mediaFormat, "vendor.sec-ext-enc-qp-range.P-maxQP", Integer.valueOf(this.settings.maxQp));
            setIntegerParam(mediaFormat, "vendor.sec-ext-enc-qp-range.P-minQP", Integer.valueOf(this.settings.minQp));
        }
        if (this.codecName.toLowerCase().contains("mtk")) {
            setIntegerParam(mediaFormat, "vendor.mtk.venc.dynamic.qpbound.min", Integer.valueOf(this.settings.minQp));
            setIntegerParam(mediaFormat, "vendor.mtk.venc.dynamic.qpbound.max", Integer.valueOf(this.settings.maxQp));
        }
    }

    private void setProfileForRTC(MediaFormat mediaFormat) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close setting profile:");
        sb.append(this.settings.closeSetProfile);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        CodecXVideoCodecStandard standard = this.codecDesc.getStandard();
        if (!this.settings.closeSetProfile) {
            if (standard == CodecXVideoCodecStandard.H264) {
                CodecXVideoCodecProfile profile = this.codecDesc.getProfile();
                int i = AnonymousClass2.$SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[profile.ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3 && i != 4 && i != 5) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Unknown profile level id: ");
                        sb2.append(profile);
                        sb2.append("default to baseline profile");
                        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                        setIntegerParam(mediaFormat, "profile", 1);
                        setIntegerParam(mediaFormat, "level", 256);
                        return;
                    }
                    CodecXLogging.w("HardwareVideoEncoder", "setting baseline profile ");
                    setIntegerParam(mediaFormat, "profile", 1);
                    setIntegerParam(mediaFormat, "level", 256);
                    return;
                }
                CodecXLogging.w("HardwareVideoEncoder", "setting high profile ");
                setIntegerParam(mediaFormat, "profile", 8);
                setIntegerParam(mediaFormat, "level", 256);
                return;
            }
            if (standard == CodecXVideoCodecStandard.ByteVC1) {
                CodecXVideoCodecProfile profile2 = this.codecDesc.getProfile();
                int i2 = AnonymousClass2.$SwitchMap$com$bytedance$codecx$video$CodecXVideoCodecProfile[profile2.ordinal()];
                if (i2 != 6) {
                    if (i2 != 7) {
                        if (i2 != 8) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Unknown profile level id: ");
                            sb3.append(profile2);
                            sb3.append("default to Main profile");
                            CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb3));
                            setIntegerParam(mediaFormat, "profile", 1);
                            setIntegerParam(mediaFormat, "level", 8);
                            return;
                        }
                        setIntegerParam(mediaFormat, "profile", 4096);
                        setIntegerParam(mediaFormat, "level", 8);
                        return;
                    }
                    setIntegerParam(mediaFormat, "profile", 2);
                    setIntegerParam(mediaFormat, "level", 8);
                    return;
                }
                setIntegerParam(mediaFormat, "profile", 1);
                setIntegerParam(mediaFormat, "level", 8);
                return;
            }
            if (standard != CodecXVideoCodecStandard.VP8) {
                return;
            }
            setIntegerParam(mediaFormat, "profile", 1);
        }
    }

    public void fillInputBuffer(ByteBuffer byteBuffer, CodecXVideoFrameInterface codecXVideoFrameInterface) {
        this.yuvFormat.fillBuffer(byteBuffer, codecXVideoFrameInterface, this.width, this.height);
    }

    @Override // com.bytedance.codecx.video.VideoEncoder
    public CodecXVideoCodecStatus setRateAllocation(int i, int i2) {
        this.encodeThreadChecker.checkIsOnValidThread();
        updateBitrate(i);
        return CodecXVideoCodecStatus.OK;
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        MediaCodecWrapper mediaCodecWrapper;
        if (this.running && (mediaCodecWrapper = this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
            synchronized (this.callbackLock) {
                this.inputBuffers.addLast(Integer.valueOf(i));
            }
        } else {
            CodecXLogging.e("HardwareVideoEncoder", "onInputBufferAvailable not same codec");
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        MediaCodecWrapper mediaCodecWrapper;
        if (this.running && (mediaCodecWrapper = this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("output format changed: ");
            sb.append(mediaFormat.toString());
            CodecXLogging.i("HardwareVideoEncoder", StringBuilderCache.release(sb));
            return;
        }
        CodecXLogging.e("HardwareVideoEncoder", "onOutputFormatChanged not same codec");
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        MediaCodecWrapper mediaCodecWrapper;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mediacodec error: ");
        sb.append(codecException.getDiagnosticInfo());
        sb.append(" ");
        sb.append(codecException);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        if (this.running && (mediaCodecWrapper = this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
            synchronized (this.callbackLock) {
                this.isError = true;
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onError not same codec ");
            sb2.append(codecException);
            CodecXLogging.e("HardwareVideoEncoder", StringBuilderCache.release(sb2));
        }
    }

    private void setExtCodecForHisi(int i, int i2) {
        MediaCodecWrapper mediaCodecWrapper;
        boolean z;
        if (this.codecName.contains("OMX.hisi.") && (mediaCodecWrapper = this.codec) != null) {
            try {
                MediaFormat outputFormat = mediaCodecWrapper.getOutputFormat();
                if (outputFormat != null) {
                    CodecXLogging.i("HardwareVideoEncoder", O.C("output format before start: ", outputFormat.toString()));
                    boolean z2 = false;
                    if (outputFormat.containsKey("vendor.hisi.hisi-ext-codec-qp-regulation-supported") && outputFormat.getInteger("vendor.hisi.hisi-ext-codec-qp-regulation-supported") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (outputFormat.containsKey("vendor.hisi.hisi-ext-codec-non-ref-p-frames-supported") && outputFormat.getInteger("vendor.hisi.hisi-ext-codec-non-ref-p-frames-supported") == 1) {
                        z2 = true;
                    }
                    Bundle bundle = new Bundle();
                    if (z2 && isSvcEnabled() && this.svcRealLayerNum <= 1) {
                        bundle.putInt("vendor.hisi.hisi-ext-codec-non-ref-p-frames", 1);
                        this.svcRealLayerNum = 2;
                        CodecXLogging.w("HardwareVideoEncoder", "support Non Ref PFrame.");
                    }
                    if (z) {
                        bundle.putInt("vendor.hisi.hisi-ext-codec-max-qp", i);
                        bundle.putInt("vendor.hisi.hisi-ext-codec-min-qp", i2);
                    }
                    if (z2 || z) {
                        try {
                            this.codec.setParameters(bundle);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "setExtCodecForHisi", "java/lang/Exception", ProfileManager.VERSION);
                            CodecXLogging.e("HardwareVideoEncoder", "setExtCodecForHisi failed", e);
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "setExtCodecForHisi", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "getOutputFormat failed", e2);
            }
        }
    }

    @Override // com.bytedance.codecx.video.VideoEncoder
    public CodecXVideoCodecStatus setPrivateParam(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got android hardware encoder setPrivateParam with key:");
        sb.append(str);
        sb.append(" value:");
        sb.append(str2);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        str.getClass();
        switch (str) {
            case "realx.makecurrent":
                this.enableMakeCurrent = "true".equalsIgnoreCase(str2);
                break;
            case "realx.force.surface.input":
                this.forceSurfaceInput = Boolean.valueOf("true".equalsIgnoreCase(str2));
                break;
            case "realx.glclear":
                this.enableGlClear = "true".equalsIgnoreCase(str2);
                break;
            case "realx.close.blur":
                this.closeBlur = "true".equalsIgnoreCase(str2);
                break;
            case "realx.release.async":
                this.releaseAsync = "true".equalsIgnoreCase(str2);
                break;
            case "realx.check.svc.layer":
                this.checkSVCLayer = "true".equalsIgnoreCase(str2);
                break;
            case "realx.native.render":
                this.enableNativeRender = "true".equalsIgnoreCase(str2);
                break;
            default:
                this.vpassPrivateParams.put(str, str2);
                break;
        }
        return CodecXVideoCodecStatus.OK;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0148  */
    @Override // com.bytedance.codecx.video.VideoEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.codecx.video.CodecXVideoCodecStatus encode(com.bytedance.codecx.video.memory.CodecXVideoFrameInterface r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.codecx.video.HardwareVideoEncoder.encode(com.bytedance.codecx.video.memory.CodecXVideoFrameInterface, boolean):com.bytedance.codecx.video.CodecXVideoCodecStatus");
    }

    @Override // com.bytedance.codecx.video.VideoEncoder
    public CodecXVideoCodecStatus initEncode(VideoEncoder.Settings settings, VideoEncoder.Callback callback) {
        boolean z;
        this.encodeThreadChecker.checkIsOnValidThread();
        this.sharedContext = settings.sharedContext;
        this.callback = callback;
        this.automaticResizeOn = true;
        this.actualWidth = settings.width;
        this.actualHeight = settings.height;
        this.scaleMode = settings.scaleMode;
        this.bitrateMode = settings.bitrateMode;
        this.updateBitrate = settings.targetBps;
        this.updateBitrateTimestamp = SystemClock.elapsedRealtime();
        this.settings = settings;
        boolean z2 = false;
        if (settings.enableAsyncMode) {
            z = true;
        } else {
            z = false;
        }
        this.useAsyncMode = z;
        alignResolutionIfNeeded();
        if (CodecXVideoSurfaceController.getInstance().usePassSurfaceMode()) {
            CodecXLogging.e("HardwareVideoEncoder", "using pass surface mode");
            this.useSurfaceMode = true;
        } else {
            if (canUseSurface() && settings.useSurfaceMode && this.sharedContext != null) {
                z2 = true;
            }
            this.useSurfaceMode = z2;
            if (isForceUseSurfaceInput(this.width)) {
                this.useSurfaceMode = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initEncode, codec name:");
        sb.append(this.codecName);
        sb.append(", with resolution:");
        sb.append(this.width);
        sb.append(" x ");
        sb.append(this.height);
        sb.append(". @ ");
        sb.append(settings.targetBps);
        sb.append("bps. Fps: ");
        sb.append(settings.targetFps);
        sb.append(" Use surface mode: ");
        sb.append(this.useSurfaceMode);
        sb.append(" initUseSurfaceMode: ");
        sb.append(settings.useSurfaceMode);
        sb.append(" enableAlignment:");
        sb.append(settings.enableAlignment);
        sb.append(" settings.bitrateMode:");
        sb.append(settings.bitrateMode);
        sb.append(" qp_min:");
        sb.append(settings.minQp);
        sb.append(" qp_max:");
        sb.append(settings.maxQp);
        sb.append(" qp_i_min:");
        sb.append(settings.minIQp);
        sb.append(" qp_i_max:");
        sb.append(settings.maxIQp);
        sb.append(" enableColorSpaceSetting:");
        sb.append(settings.enableColorSpaceSetting);
        sb.append(" useAsyncMode:");
        sb.append(this.useAsyncMode);
        sb.append(" surfaceColorFormat: ");
        sb.append(this.surfaceColorFormat);
        sb.append(" yuvColorFormat: ");
        sb.append(this.yuvColorFormat);
        sb.append(" cpuMode: ");
        sb.append(CodecXDeviceInfoAndroid.GetCpuModel());
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
        return initEncodeInternal();
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        MediaCodecWrapper mediaCodecWrapper;
        if (this.running && (mediaCodecWrapper = this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
            try {
                drainOutputData(i, bufferInfo, mediaCodec.getOutputBuffer(i));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "ooutbufava", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "onOutputBufferAvailable failed", e);
                return;
            }
        }
        CodecXLogging.e("HardwareVideoEncoder", "onOutputBufferAvailable not same codec");
    }

    private CodecXVideoCodecStatus drainInputData(int i, ByteBuffer byteBuffer, CodecXVideoFrameInterface codecXVideoFrameInterface) {
        int i2 = ((this.width * this.height) * 3) / 2;
        long timestampNs = codecXVideoFrameInterface.getTimestampNs() / 1000;
        try {
            fillInputBuffer(byteBuffer, codecXVideoFrameInterface);
            try {
                this.codec.queueInputBuffer(i, 0, i2, timestampNs, 0);
                return CodecXVideoCodecStatus.OK;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.har", "drainInputData", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("HardwareVideoEncoder", "queueInputBuffer failed", e);
                return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.har", "drainInputData", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("HardwareVideoEncoder", "fillInputBuffer failed", e2);
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private void setIntegerParam(MediaFormat mediaFormat, String str, Integer num) {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals(str)) {
                if (isNumeric(entry.getValue())) {
                    mediaFormat.setInteger(entry.getKey(), Integer.parseInt(entry.getValue()));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the encoder params ");
                    sb.append(entry.getKey());
                    sb.append(" is coverd by vpaas with value:");
                    sb.append(entry.getValue());
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
                    this.privateParams.remove(str);
                    return;
                }
                this.privateParams.remove(str);
                if (entry.getValue().length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the encoder params ");
                    sb2.append(entry.getKey());
                    sb2.append(" set by vpaas is invalid with value:");
                    sb2.append(entry.getValue());
                    sb2.append(",skip it");
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("the encoder params ");
                    sb3.append(entry.getKey());
                    sb3.append(" is disabled by vpaas,skip it");
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb3));
                    return;
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("encoder int params has been set with Key:");
        sb4.append(str);
        sb4.append(" Value:");
        sb4.append(num);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb4));
        mediaFormat.setInteger(str, num.intValue());
    }

    private void setStringParam(MediaFormat mediaFormat, String str, String str2) {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals(str)) {
                if (entry.getValue().length() > 0) {
                    mediaFormat.setString(entry.getKey(), entry.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the encoder params ");
                    sb.append(entry.getKey());
                    sb.append(" is coverd by vpaas with value:");
                    sb.append(entry.getValue());
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the encoder params ");
                    sb2.append(entry.getKey());
                    sb2.append(" is disabled by vpaas,skip it");
                    CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb2));
                }
                this.privateParams.remove(str);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("encoder string params has been set with Key:");
        sb3.append(str);
        sb3.append(" Value:");
        sb3.append(str2);
        CodecXLogging.w("HardwareVideoEncoder", StringBuilderCache.release(sb3));
        mediaFormat.setString(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void drainOutputData(int r10, android.media.MediaCodec.BufferInfo r11, java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.codecx.video.HardwareVideoEncoder.drainOutputData(int, android.media.MediaCodec$BufferInfo, java.nio.ByteBuffer):void");
    }

    public HardwareVideoEncoder(MediaCodecWrapperFactory mediaCodecWrapperFactory, String str, CodecXVideoCodecDesc codecXVideoCodecDesc, Integer num, Integer num2, int i, int i2, MediaCodecInfo.CodecCapabilities codecCapabilities) throws Throwable {
        ThreadUtils.ThreadChecker threadChecker = new ThreadUtils.ThreadChecker();
        this.encodeThreadChecker = threadChecker;
        this.outputThreadChecker = new ThreadUtils.ThreadChecker();
        this.privateParams = new HashMap<>();
        this.vpassPrivateParams = new HashMap<>();
        this.forceSurfaceInput = null;
        this.isNeedSurfaceInputWorkaround = false;
        boolean z = true;
        this.svcRealLayerNum = 1;
        this.checkSVCLayer = false;
        this.closeBlur = true;
        this.encodedFirstFrame = false;
        this.firstFrameDiffUs = 0L;
        this.releaseAsync = true;
        this.enableGlClear = false;
        this.enableMakeCurrent = false;
        this.useAsyncMode = false;
        this.inputBuffers = new LinkedList<>();
        this.isError = false;
        this.callbackLock = new Object();
        this.enableNativeRender = false;
        this.isStatisticsEnabled = false;
        this.mediaCodecWrapperFactory = mediaCodecWrapperFactory;
        this.codecName = str;
        this.codecDesc = codecXVideoCodecDesc;
        this.surfaceColorFormat = num;
        this.yuvColorFormat = num2;
        this.yuvFormat = YuvFormat.valueOf(num2.intValue());
        this.keyFrameIntervalSec = i;
        this.forcedKeyFrameNs = TimeUnit.MILLISECONDS.toNanos(i2);
        String strGetCpuModel = CodecXDeviceInfoAndroid.GetCpuModel();
        String strGetDeviceModel = CodecXDeviceInfoAndroid.GetDeviceModel();
        if (strGetCpuModel != null) {
            if (!strGetCpuModel.contains("MT6785V/CC") && ((!strGetCpuModel.contains("MT6833V/ZA") || "RMX3610".equalsIgnoreCase(strGetDeviceModel)) && !strGetCpuModel.contains("MT6833V/PNZA") && !strGetCpuModel.contains("MT6853V/ZA") && !strGetCpuModel.contains("MT6893Z_C/CZA"))) {
                z = false;
            }
            this.isNeedSurfaceInputWorkaround = z;
        }
        this.capabilities = codecCapabilities;
        this.codecWidthAlign = 0;
        this.codecHeightAlign = 0;
        isQcomChecked = false;
        threadChecker.detachThread();
    }
}

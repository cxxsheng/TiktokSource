package com.bytedance.codecx.video;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Range;
import android.view.Choreographer;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.base.ThreadUtils;
import com.bytedance.codecx.video.CodecXMediaCodecTextureBufferHelper;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.codecx.video.EncodedImage;
import com.bytedance.codecx.video.VideoDecoder;
import com.bytedance.codecx.video.memory.CodecXVideoFrameInterface;
import com.bytedance.codecx.video.memory.NativeCodecXByteMemory;
import com.bytedance.codecx.video.memory.NativeCodecXVideoFrame;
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
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public class AndroidVideoDecoder implements VideoDecoder, VideoSink {
    public static int curEglContextNum = 0;
    public static boolean enableSuperResolution = false;
    public static boolean isDecoderConfigSR = false;
    public static boolean isQtiHwDecoder = false;
    public static int maxDirectRenderCacheSize = 5;
    public static int maxEglContextNum = 16;
    public static int superResolutionHeight;
    public static int superResolutionWidth;
    public Handler asyncHandler;
    public HandlerThread asyncOutputThread;
    public VideoDecoder.Callback callback;
    public MediaCodecWrapper codec;
    public final String codecName;
    public final CodecXVideoCodecStandard codecType;
    public int colorFormat;
    public Thread directRenderThread;
    public boolean enableCheckSysResolutionSupport;
    public boolean enableScaleToSrDstSize;
    public boolean enableTextureMemoryReuse;
    public Surface exSurface;
    public boolean hasDecodedFirstFrame;
    public int height;
    public boolean keyFrameRequired;
    public int maxExSurfaceRecreateDecoderCount;
    public final MediaCodecWrapperFactory mediaCodecWrapperFactory;
    public SurfaceTextureHelper outSideSurfaceTextureHelper;
    public Thread outputThread;
    public boolean privateSrParamSet;
    public DecodedTextureMetadata renderedTextureMetadata;
    public volatile boolean running;
    public VideoDecoder.Settings settings;
    public EglBase.Context sharedContext;
    public volatile Exception shutdownException;
    public int sliceHeight;
    public int stride;
    public Surface surface;
    public SurfaceTextureHelper surfaceTextureHelper;
    public int width;
    public boolean enableHisiEndCode = true;
    public boolean enableTextureSizeCheck = true;
    public final Object outputBufferQueueLock = new Object();
    public LinkedBlockingQueue<OutputBufferInfo> outputBufferQueue = new LinkedBlockingQueue<>();
    public ThreadUtils.ThreadChecker outputThreadChecker = new ThreadUtils.ThreadChecker();
    public final Object dimensionLock = new Object();
    public int encoded_width = 0;
    public int encoded_height = 0;
    public final Object surfaceTextureHelperLock = new Object();
    public long lastOutputTime = 0;
    public long currentOutputTime = 0;
    public long lastInputTime = 0;
    public long currentInputTimeDelta = 0;
    public long packetCount2s = 0;
    public long timeForAvg = 0;
    public long avgInputTimeDelta = 0;
    public long inputFrameCount = 0;
    public long outputFrameCount = 0;
    public long dropDecodedFrameCount = 0;
    public long callbackDecodedFrameCount = 0;
    public long minFrameCache = -1;
    public long currentFrameCache = -1;
    public final Object smoothOutputLock = new Object();
    public boolean usingInternalSurfaceLast = true;
    public HashMap<String, String> privateParams = new HashMap<>();
    public HashMap<String, String> vpassPrivateParams = new HashMap<>();
    public boolean mustUseYUVoutput = false;
    public boolean useNewInputBufferAPI = true;
    public boolean useNewOutputBufferAPI = true;
    public boolean enable_adaptive_playback = false;
    public int adaptive_playback_max_width = 0;
    public int adaptive_playback_max_height = 0;
    public boolean enableRetryDeliver = false;
    public int maxTryCount = 16;
    public float minAccelerateRatio = 0.0f;
    public float maxDeaccelerateRatio = 1.0f;
    public int frameCacheThreshold = 2;
    public int directRenderMode = 2;
    public int texturePlayoutMode = 0;
    public final Object renderedTextureMetadataLock = new Object();
    public boolean useAsyncMode = false;
    public LinkedList<Integer> inputBuffers = new LinkedList<>();
    public final Object callbackLock = new Object();
    public AtomicBoolean isError = new AtomicBoolean(false);

    /* loaded from: classes42.dex */
    public enum VendorSupportStatus {
        VENDOR_SUPPORT_NO,
        VENDOR_SUPPORT_YES,
        VENDOR_SUPPORT_UNKNOWN
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public final /* synthetic */ long createNativeVideoDecoder() {
        return VideoDecoder.CC.$default$createNativeVideoDecoder(this);
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public boolean getPrefersLateDecoding() {
        return true;
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public String getImplementationName() {
        return this.codecName;
    }

    private Thread createOutputThread() {
        return new TransmitThread("AndroidVideoDecoder.outputThread") { // from class: com.bytedance.codecx.video.AndroidVideoDecoder.4
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_bytedance_codecx_video_AndroidVideoDecoder$4_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_bytedance_codecx_video_AndroidVideoDecoder$4_fork_by_async_run() {
                while (AndroidVideoDecoder.this.running) {
                    AndroidVideoDecoder.this.deliverDecodedFrame();
                }
                AndroidVideoDecoder.this.releaseCodecOnOutputThread();
            }
        };
    }

    private void createDirectRenderVSyncThread() {
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.codecx.video.AndroidVideoDecoder.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AndroidVideoDecoder.this.directRenderByVSync();
            }
        });
        this.directRenderThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public void disableExternalSurface() {
        CodecXLogging.w("AndroidVideoDecoder", "disable external surface.");
        this.exSurface = null;
    }

    public SurfaceTextureHelper createSurfaceTextureHelper() {
        if (this.settings.enableAGFXSurfaceTextureHelper) {
            return SurfaceTextureHelper.createWithAGFX("decoder-texture-thread");
        }
        return SurfaceTextureHelper.create("decoder-texture-thread", this.sharedContext);
    }

    public void directRenderByVSync() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.bytedance.codecx.video.AndroidVideoDecoder.3
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j) {
                    OutputBufferInfo outputBufferInfoPoll;
                    synchronized (AndroidVideoDecoder.this.outputBufferQueueLock) {
                        if (AndroidVideoDecoder.this.outputBufferQueue.size() > 0) {
                            outputBufferInfoPoll = AndroidVideoDecoder.this.outputBufferQueue.poll();
                        } else {
                            outputBufferInfoPoll = null;
                        }
                    }
                    if (outputBufferInfoPoll != null) {
                        try {
                            AndroidVideoDecoder.this.codec.releaseOutputBuffer(outputBufferInfoPoll.bufferIndex, outputBufferInfoPoll.presentationTimestampUs * 1000);
                            AndroidVideoDecoder.this.callbackDirectRenderFrame(outputBufferInfoPoll.presentationTimestampUs);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.AndroidVideoDecoder$3", "doFrame", "java/lang/Exception", ProfileManager.VERSION);
                            CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer err:", e);
                            VideoDecoder.Callback callback = AndroidVideoDecoder.this.callback;
                            if (callback != null) {
                                callback.onMediaCodecStatus(CodecXVideoCodecStatus.MEDIACODEC_EXCEPTION, "releaseOutputBuffer err");
                                callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "releaseOutputBuffer err");
                            }
                            AndroidVideoDecoder.this.dropDecodedFrameCount++;
                        }
                    }
                    if (AndroidVideoDecoder.this.running) {
                        Choreographer.getInstance().postFrameCallback(this);
                    }
                }
            });
            Looper.loop();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "dir1renbvsy", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "direct render by vsync is error", e);
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus release() {
        CodecXLogging.w("AndroidVideoDecoder", "mediacodec release start");
        CodecXVideoCodecStatus codecXVideoCodecStatusReleaseInternal = releaseInternal();
        releaseSurface();
        releaseSurfaceTextureHelper();
        synchronized (this.renderedTextureMetadataLock) {
            this.renderedTextureMetadata = null;
        }
        this.callback = null;
        this.encoded_width = 0;
        this.encoded_height = 0;
        return codecXVideoCodecStatusReleaseInternal;
    }

    public void releaseSurfaceTextureHelper() {
        synchronized (this.surfaceTextureHelperLock) {
            if (this.surfaceTextureHelper != null) {
                CodecXLogging.w("AndroidVideoDecoder", "release surfaceTextureHelper");
                this.surfaceTextureHelper.dispose();
                this.surfaceTextureHelper = null;
                curEglContextNum--;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release surfaceTextureHelper done, curEglContextNum:");
                sb.append(curEglContextNum);
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
            }
        }
    }

    public void updateSuperResolutionConfig() {
        if (this.codec == null) {
            CodecXLogging.w("AndroidVideoDecoder", "codec is null when call updateSuperResolutionConfig");
        } else if (isDecoderConfigSR && isQtiHwDecoder) {
            Bundle bundle = new Bundle();
            bundle.putString("vendor.qti-ext-vpp-ais.mode", "AIS_AUTO");
            this.codec.setParameters(bundle);
        }
    }

    private CodecXVideoCodecStatus initSurfaceTextureHelper() {
        try {
            if ((this.sharedContext != null || this.settings.enableAGFXSurfaceTextureHelper) && this.exSurface == null) {
                VideoDecoder.Settings settings = this.settings;
                if (!settings.enableYUVOutput && curEglContextNum < maxEglContextNum && (this.surfaceTextureHelper == null || !settings.enableSurfaceTextureReuse)) {
                    SurfaceTextureHelper surfaceTextureHelperCreateSurfaceTextureHelper = createSurfaceTextureHelper();
                    this.surfaceTextureHelper = surfaceTextureHelperCreateSurfaceTextureHelper;
                    initSurfaceTextureHelper(surfaceTextureHelperCreateSurfaceTextureHelper, false);
                }
            }
            return CodecXVideoCodecStatus.OK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "insurtexhel", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "err when create surface:" + e);
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private void updateCheckSysResolutionStatus() {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals("bytertc.check.sys.resolution.support.enable")) {
                if (entry.getValue() == "0") {
                    this.enableCheckSysResolutionSupport = false;
                    CodecXLogging.w("AndroidVideoDecoder", "set android hardware decoder close check sys resolution support");
                } else if (entry.getValue() == ProfileManager.VERSION) {
                    this.enableCheckSysResolutionSupport = true;
                    CodecXLogging.w("AndroidVideoDecoder", "set android hardware decoder open check sys resolution support");
                }
            }
        }
    }

    public void deliverDecodedFrame() {
        long j;
        try {
            this.outputThreadChecker.checkIsOnValidThread();
            if (this.codec == null) {
                CodecXLogging.w("AndroidVideoDecoder", "codec is null when call deliverDecodedFrame");
                return;
            }
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            MediaCodecWrapper mediaCodecWrapper = this.codec;
            if (this.settings.latencyInsensitiveMode) {
                j = 25000;
            } else {
                j = 100000;
            }
            int iDequeueOutputBuffer = mediaCodecWrapper.dequeueOutputBuffer(bufferInfo, j);
            if (iDequeueOutputBuffer == -2) {
                reformat(this.codec.getOutputFormat());
                if (isDecoderConfigSR) {
                    updateSuperResolutionConfig();
                    return;
                }
                return;
            }
            if (iDequeueOutputBuffer < 0) {
                CodecXLogging.w("AndroidVideoDecoder", "dequeueOutputBuffer err, returned " + iDequeueOutputBuffer);
                return;
            }
            drainOutputFrame(bufferInfo, iDequeueOutputBuffer);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "del3dec5fra", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "deliverDecodedFrame failed");
        }
    }

    public void releaseCodecOnOutputThread() {
        try {
            this.outputThreadChecker.checkIsOnValidThread();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "relcod1ooutth", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "thread check err");
        }
        CodecXLogging.i("AndroidVideoDecoder", "Releasing MediaCodec on output thread");
        try {
            this.codec.stop();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "relcod1ooutth", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "Media decoder stop failed", e2);
        }
        try {
            this.codec.release();
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "relcod1ooutth", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "Media decoder release failed", e3);
            this.shutdownException = e3;
        }
        if (!this.settings.enableSurfaceTextureReuse) {
            releaseSurface();
        }
        CodecXLogging.i("AndroidVideoDecoder", "Release on output thread done");
    }

    public void releaseSurface() {
        CodecXLogging.w("AndroidVideoDecoder", "releaseSurface start");
        try {
            if (this.surface != null) {
                CodecXLogging.w("AndroidVideoDecoder", "release surface");
                this.surface.release();
                this.surface = null;
            }
            synchronized (this.surfaceTextureHelperLock) {
                if (this.surfaceTextureHelper != null) {
                    CodecXLogging.w("AndroidVideoDecoder", "surfaceTextureHelper.stopListening()");
                    this.surfaceTextureHelper.stopListening();
                }
            }
            if (!this.settings.enableSurfaceTextureReuse) {
                releaseSurfaceTextureHelper();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "relsur", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "releaseSurface:" + e);
        }
        CodecXLogging.w("AndroidVideoDecoder", "releaseSurface end");
    }

    private void checkSrParam() {
        int i;
        VideoDecoder.Settings settings = this.settings;
        int i2 = settings.superResolutionMode;
        if (i2 > 0 && i2 <= 3) {
            enableSuperResolution = true;
            if (i2 == 1) {
                float f = settings.superResolutionRatio;
                if (f <= 1.0f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("superResolutionRatio is err:");
                    sb.append(this.settings.superResolutionRatio);
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
                    enableSuperResolution = false;
                } else {
                    if (!this.privateSrParamSet) {
                        this.enableScaleToSrDstSize = true;
                    }
                    superResolutionWidth = (int) (this.width * f);
                    superResolutionHeight = (int) (this.height * f);
                }
            }
            VideoDecoder.Settings settings2 = this.settings;
            if (settings2.superResolutionMode == 2) {
                int i3 = settings2.superResolutionWidth;
                if (i3 >= this.width && (i = settings2.superResolutionHeight) >= this.height) {
                    if (!this.privateSrParamSet) {
                        this.enableScaleToSrDstSize = true;
                    }
                    superResolutionWidth = i3;
                    superResolutionHeight = i;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("superResolution is err:");
                    sb2.append(this.settings.superResolutionWidth);
                    sb2.append("x");
                    sb2.append(this.settings.superResolutionHeight);
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                    enableSuperResolution = false;
                }
            }
            if (this.settings.superResolutionMode == 3 && !this.privateSrParamSet) {
                this.enableScaleToSrDstSize = false;
                return;
            }
            return;
        }
        enableSuperResolution = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CodecXVideoCodecStatus releaseInternal() {
        if (!this.running) {
            CodecXLogging.d("AndroidVideoDecoder", "release: Decoder is not running.");
            return CodecXVideoCodecStatus.OK;
        }
        try {
            Thread thread = this.directRenderThread;
            if (thread != null) {
                ThreadMethodProxy.join(thread, 6000L);
                this.directRenderThread = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "relint1", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "directRenderThread join error", e);
        }
        if (this.useAsyncMode) {
            CodecXVideoCodecStatus codecXVideoCodecStatus = CodecXVideoCodecStatus.OK;
            this.running = false;
            final HandlerThread handlerThread = this.asyncOutputThread;
            if (handlerThread != null) {
                this.asyncHandler.post(new Runnable() { // from class: X.1HVc
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$releaseInternal$0(handlerThread);
                    }
                });
                if (!ThreadUtils.joinUninterruptibly(this.asyncOutputThread, 6000L)) {
                    CodecXLogging.e("AndroidVideoDecoder", "Media decoder release timeout", new RuntimeException());
                    codecXVideoCodecStatus = CodecXVideoCodecStatus.TIMEOUT;
                }
                this.asyncOutputThread = null;
                this.asyncHandler = null;
            }
            return codecXVideoCodecStatus;
        }
        try {
            this.running = false;
            if (!ThreadUtils.joinUninterruptibly(this.outputThread, 6000L)) {
                CodecXLogging.e("AndroidVideoDecoder", "Media decoder release timeout", new RuntimeException());
                return CodecXVideoCodecStatus.TIMEOUT;
            }
            this.codec = null;
            this.outputThread = null;
            if (this.shutdownException != null) {
                CodecXLogging.e("AndroidVideoDecoder", "Media decoder release error", new RuntimeException(this.shutdownException));
                this.shutdownException = null;
                return CodecXVideoCodecStatus.ERROR;
            }
            return CodecXVideoCodecStatus.OK;
        } finally {
            this.codec = null;
            this.outputThread = null;
        }
    }

    private void smoothOutputFrame() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.currentOutputTime = jElapsedRealtime;
        long j = this.outputFrameCount;
        long j2 = this.inputFrameCount;
        if (j > j2) {
            this.outputFrameCount = j2;
        }
        long j3 = this.minFrameCache;
        if (j3 < 0) {
            this.minFrameCache = this.currentFrameCache;
        } else {
            long j4 = this.currentFrameCache;
            if (j3 > j4 && j4 >= 0) {
                j3 = j4;
            }
            this.minFrameCache = j3;
        }
        long j5 = this.lastOutputTime;
        long j6 = jElapsedRealtime - j5;
        long j7 = this.avgInputTimeDelta;
        if (j7 <= 0) {
            j7 = this.currentInputTimeDelta;
            if (j7 <= 0) {
                j7 = 16;
            }
        } else {
            long j8 = this.currentInputTimeDelta;
            if (j8 < j7) {
                j7 = 10;
                if (j8 > 10) {
                    j7 = j8;
                }
            }
        }
        if (j5 > 0 && j6 < j7) {
            long j9 = j7 - j6;
            if (this.currentFrameCache > this.minFrameCache) {
                j9 /= 2;
            }
            if (j9 > 1300) {
                j9 = 1300;
            } else if (j9 > 0) {
            }
            try {
                synchronized (this.smoothOutputLock) {
                    this.smoothOutputLock.wait(j9);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "smooutfra", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.lastOutputTime = SystemClock.elapsedRealtime();
    }

    public static class DecodedTextureMetadata {
        public final long presentationTimestampUs;

        public DecodedTextureMetadata(long j) {
            this.presentationTimestampUs = j;
        }
    }

    private void checkCodecName(String str) {
        isQtiHwDecoder = false;
        if (str.contains("qti")) {
            isQtiHwDecoder = true;
        }
    }

    private boolean isNumeric(String str) {
        if (str != null && str.matches("[0-9]+")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseInternal$0(HandlerThread handlerThread) {
        releaseCodecOnOutputThread();
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    private boolean isSupportedColorFormat(int i) {
        for (int i2 : MediaCodecUtils.DECODER_COLOR_FORMATS) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    private void stopOnOutputThread(Exception exc) {
        this.outputThreadChecker.checkIsOnValidThread();
        if (this.useAsyncMode) {
            this.isError.set(true);
        } else {
            this.running = false;
            this.shutdownException = exc;
        }
    }

    public void callbackDirectRenderFrame(long j) {
        VideoDecoder.Callback callback = this.callback;
        if (callback == null) {
            return;
        }
        if (!this.hasDecodedFirstFrame) {
            this.hasDecodedFirstFrame = true;
        }
        NativeCodecXByteMemory nativeCodecXByteMemory = new NativeCodecXByteMemory(this.width, this.height, 0L, null, null, CodecXPixelFormat.kUnknown);
        NativeCodecXVideoFrame nativeCodecXVideoFrameCreateCodecXVideoFrame = NativeCodecXVideoFrame.createCodecXVideoFrame(nativeCodecXByteMemory, j * 1000, (ByteBuffer) null, CodecXColorSpace.kUnknown, CodecXVideoRotation.VIDEO_ROTATION_0);
        callback.onDecodedFrame(nativeCodecXVideoFrameCreateCodecXVideoFrame);
        this.callbackDecodedFrameCount++;
        nativeCodecXByteMemory.release();
        nativeCodecXVideoFrameCreateCodecXVideoFrame.release();
    }

    private VendorSupportStatus getVendorSupportedStatus(String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                if (this.codec.getSupportedVendorParameters().contains(str)) {
                    return VendorSupportStatus.VENDOR_SUPPORT_YES;
                }
                CodecXLogging.w("AndroidVideoDecoder", str + " is not supported, supported is:" + this.codec.getSupportedVendorParameters().toString());
                return VendorSupportStatus.VENDOR_SUPPORT_NO;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "getVendorSupportedStatus", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("AndroidVideoDecoder", "getSupportedVendorParameters err:" + e);
                return VendorSupportStatus.VENDOR_SUPPORT_UNKNOWN;
            }
        }
        return VendorSupportStatus.VENDOR_SUPPORT_UNKNOWN;
    }

    @Override // com.bytedance.codecx.video.VideoDecoder, com.bytedance.codecx.video.VideoSink
    public void onFrame(CodecXVideoFrameInterface codecXVideoFrameInterface) {
        VideoDecoder.Callback callback = this.callback;
        if (callback == null) {
            this.dropDecodedFrameCount++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callback is null, dropDecodedFrameCount:");
            sb.append(this.dropDecodedFrameCount);
            CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb));
            return;
        }
        synchronized (this.renderedTextureMetadataLock) {
            DecodedTextureMetadata decodedTextureMetadata = this.renderedTextureMetadata;
            if (decodedTextureMetadata == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("renderedTextureMetadata is null drop current decoded frame,running:");
                sb2.append(this.running);
                CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "renderedTextureMetadata is null");
                this.dropDecodedFrameCount++;
                return;
            }
            long j = decodedTextureMetadata.presentationTimestampUs * 1000;
            this.renderedTextureMetadata = null;
            codecXVideoFrameInterface.setTimestampNs(j);
            callback.onDecodedFrame(codecXVideoFrameInterface);
            this.callbackDecodedFrameCount++;
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public void setExternalSurface(Surface surface) {
        MediaCodecWrapper mediaCodecWrapper;
        CodecXLogging.w("AndroidVideoDecoder", "set external surface:" + surface);
        if (surface != this.exSurface && (mediaCodecWrapper = this.codec) != null) {
            try {
                mediaCodecWrapper.setOutputSurface(surface);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "seext2sur", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("AndroidVideoDecoder", "setOutputSurface error:" + e);
            }
        }
        this.exSurface = surface;
        this.surface = null;
    }

    private CodecXVideoCodecStatus feedInputBufferAsync(EncodedImage encodedImage) throws InterruptedException {
        int i;
        int iIntValue;
        int iRemaining = encodedImage.buffer.remaining();
        if (this.settings.latencyInsensitiveMode) {
            i = 5000000;
        } else {
            i = 500000;
        }
        int i2 = i / 5000;
        while (true) {
            synchronized (this.callbackLock) {
                if (this.inputBuffers.size() <= 0) {
                    iIntValue = -1;
                } else {
                    iIntValue = this.inputBuffers.removeFirst().intValue();
                }
            }
            if (iIntValue == -1) {
                i2--;
                try {
                    Thread.sleep(5L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "feinpbufas", "java/lang/InterruptedException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(e);
                    CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb));
                }
            } else if (iIntValue != -1) {
                if (iIntValue != -1) {
                    try {
                        ByteBuffer inputBuffer = this.codec.getInputBuffer(iIntValue);
                        if (inputBuffer.capacity() < iRemaining) {
                            CodecXLogging.e("AndroidVideoDecoder", "decode() - HW buffer too small");
                            return CodecXVideoCodecStatus.OVERLOAD;
                        }
                        inputBuffer.put(encodedImage.buffer);
                        try {
                            this.codec.queueInputBuffer(iIntValue, 0, appendHisiEndCode(inputBuffer, iRemaining), TimeUnit.NANOSECONDS.toMicros(encodedImage.captureTimeNs), 0);
                            return CodecXVideoCodecStatus.OK;
                        } catch (IllegalStateException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "feinpbufas", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            CodecXLogging.e("AndroidVideoDecoder", "queueInputBuffer failed", e2);
                            return CodecXVideoCodecStatus.ERROR;
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "feinpbufas", "java/lang/Exception", ProfileManager.VERSION);
                        CodecXLogging.e("AndroidVideoDecoder", "getInputBuffer failed", e3);
                        return CodecXVideoCodecStatus.ERROR;
                    }
                }
            }
            if (i2 <= 0) {
                break;
            }
        }
        CodecXLogging.w("AndroidVideoDecoder", "decode() - no HW buffers available; decoder falling behind");
        return CodecXVideoCodecStatus.OVERLOAD;
    }

    private CodecXVideoCodecStatus feedInputBufferSync(EncodedImage encodedImage) {
        long j;
        ByteBuffer inputBuffer;
        int iRemaining = encodedImage.buffer.remaining();
        try {
            MediaCodecWrapper mediaCodecWrapper = this.codec;
            if (this.settings.latencyInsensitiveMode) {
                j = 5000000;
            } else {
                j = 500000;
            }
            int iDequeueInputBuffer = mediaCodecWrapper.dequeueInputBuffer(j);
            if (iDequeueInputBuffer < 0) {
                CodecXLogging.e("AndroidVideoDecoder", "decode() - no HW buffers available; decoder falling behind");
                return CodecXVideoCodecStatus.OVERLOAD;
            }
            try {
                if (this.useNewInputBufferAPI) {
                    inputBuffer = this.codec.getInputBuffer(iDequeueInputBuffer);
                } else {
                    inputBuffer = this.codec.getInputBuffers()[iDequeueInputBuffer];
                }
                if (inputBuffer == null) {
                    CodecXLogging.e("AndroidVideoDecoder", "decode() - HW buffer is null");
                    return CodecXVideoCodecStatus.OVERLOAD;
                }
                if (inputBuffer.remaining() < iRemaining) {
                    CodecXLogging.e("AndroidVideoDecoder", "decode() - HW buffer too small");
                    return CodecXVideoCodecStatus.OVERLOAD;
                }
                inputBuffer.put(encodedImage.buffer);
                try {
                    this.codec.queueInputBuffer(iDequeueInputBuffer, 0, appendHisiEndCode(inputBuffer, iRemaining), TimeUnit.NANOSECONDS.toMicros(encodedImage.captureTimeNs), 0);
                    return CodecXVideoCodecStatus.OK;
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "feinpbufsy", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    CodecXLogging.e("AndroidVideoDecoder", "queueInputBuffer failed", e);
                    return CodecXVideoCodecStatus.ERROR;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "feinpbufsy", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getInputBuffers failed,useNewInputBufferAPI");
                sb.append(this.useNewInputBufferAPI);
                sb.append("exception:");
                sb.append(e2);
                CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb));
                return CodecXVideoCodecStatus.ERROR;
            }
        } catch (IllegalStateException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "feinpbufsy", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "dequeueInputBuffer failed", e3);
            return CodecXVideoCodecStatus.ERROR;
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus updateSettings(VideoDecoder.Settings settings) {
        this.settings = settings;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSettings outputByDts:");
        sb.append(this.settings.outputByDts);
        sb.append(", smoothOutput:");
        sb.append(this.settings.enableSmoothOutput);
        sb.append(", yuv mode:");
        sb.append(this.settings.enableYUVOutput);
        sb.append(", latencyInsensitiveMode:");
        sb.append(this.settings.latencyInsensitiveMode);
        sb.append(", enableRecreateByResolution:");
        sb.append(this.settings.enableRecreateByResolution);
        sb.append(", enableBFrameDecode:");
        sb.append(this.settings.enableBFrameDecode);
        sb.append(", context: ");
        sb.append(this.settings.sharedContext);
        sb.append(", enableAsyncMode:");
        sb.append(settings.enableAsyncMode);
        sb.append(", directRenderMode:");
        sb.append(settings.directRenderMode);
        sb.append(", texturePlayoutMode:");
        sb.append(settings.texturePlayoutMode);
        sb.append(", superResolutionMode:");
        sb.append(settings.superResolutionMode);
        sb.append(", superResolutionRatio:");
        sb.append(settings.superResolutionRatio);
        sb.append(", superResolutionWidth:");
        sb.append(settings.superResolutionWidth);
        sb.append(", superResolutionHeight:");
        sb.append(settings.superResolutionHeight);
        sb.append(", enableAdaptivePlayback:");
        sb.append(this.settings.enableAdaptivePlayback);
        sb.append(", adaptivePlaybackMaxWidth:");
        sb.append(this.settings.adaptivePlaybackMaxWidth);
        sb.append(", adaptivePlaybackMaxHeight:");
        sb.append(this.settings.adaptivePlaybackMaxHeight);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
        return CodecXVideoCodecStatus.OK;
    }

    public void reformat(MediaFormat mediaFormat) {
        int integer;
        int integer2;
        this.outputThreadChecker.checkIsOnValidThread();
        if (mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
            integer = (mediaFormat.getInteger("crop-right") + 1) - mediaFormat.getInteger("crop-left");
            integer2 = (mediaFormat.getInteger("crop-bottom") + 1) - mediaFormat.getInteger("crop-top");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream have crop info newWidth:");
            sb.append(integer);
            sb.append(" newHeight:");
            sb.append(integer2);
            CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb));
        } else {
            integer = mediaFormat.getInteger("width");
            integer2 = mediaFormat.getInteger("height");
        }
        if (isDecoderConfigSR) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stream resolution:");
            sb2.append(this.encoded_width);
            sb2.append("*");
            sb2.append(this.encoded_height);
            sb2.append(" decoder output resolution:");
            sb2.append(integer);
            sb2.append("*");
            sb2.append(integer2);
            CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb2));
        }
        synchronized (this.dimensionLock) {
            if (!isDecoderConfigSR && this.hasDecodedFirstFrame && (this.width != integer || this.height != integer2)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Unexpected size change. Configured ");
                sb3.append(this.width);
                sb3.append("*");
                sb3.append(this.height);
                sb3.append(". New ");
                sb3.append(integer);
                sb3.append("*");
                sb3.append(integer2);
                stopOnOutputThread(new RuntimeException(StringBuilderCache.release(sb3)));
                return;
            }
            this.width = integer;
            this.height = integer2;
            if (((this.surfaceTextureHelper == null && this.outSideSurfaceTextureHelper == null && this.exSurface == null) || this.settings.enableYUVOutput) && mediaFormat.containsKey("color-format")) {
                this.colorFormat = mediaFormat.getInteger("color-format");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Color: 0x");
                sb4.append(Integer.toHexString(this.colorFormat));
                CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb4));
                if (!isSupportedColorFormat(this.colorFormat)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Unsupported color format: ");
                    sb5.append(this.colorFormat);
                    stopOnOutputThread(new IllegalStateException(StringBuilderCache.release(sb5)));
                    return;
                }
            }
            synchronized (this.dimensionLock) {
                if (mediaFormat.containsKey("stride")) {
                    this.stride = mediaFormat.getInteger("stride");
                }
                if (mediaFormat.containsKey("slice-height")) {
                    this.sliceHeight = mediaFormat.getInteger("slice-height");
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Frame stride and slice height: ");
                sb6.append(this.stride);
                sb6.append(" x ");
                sb6.append(this.sliceHeight);
                CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb6));
                this.stride = Math.max(this.width, this.stride);
                this.sliceHeight = Math.max(this.height, this.sliceHeight);
            }
        }
    }

    private void initMediaFormat(MediaFormat mediaFormat) {
        boolean z;
        int i;
        int i2;
        if ((this.sharedContext == null || this.settings.enableYUVOutput) && this.exSurface == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init colorFormat is(I420:19):");
            sb.append(this.colorFormat);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
            setIntegerParam(mediaFormat, "color-format", Integer.valueOf(this.colorFormat));
        }
        MediaCodecWrapper mediaCodecWrapper = this.codec;
        if (mediaCodecWrapper != null && mediaCodecWrapper.getCodecInfo().getCapabilitiesForType(this.codecType.mimeType()).isFeatureSupported("adaptive-playback")) {
            if (setAdaptivePlaybackParam(mediaFormat, "max-width", Integer.valueOf(mediaFormat.getInteger("width"))) && setAdaptivePlaybackParam(mediaFormat, "max-height", Integer.valueOf(mediaFormat.getInteger("height")))) {
                z = true;
            } else {
                z = false;
            }
            this.enable_adaptive_playback = z;
            if (z) {
                CodecXLogging.w("AndroidVideoDecoder", "adaptive playback is open by private params");
            }
            VideoDecoder.Settings settings = this.settings;
            if (settings.enableAdaptivePlayback && (i = settings.adaptivePlaybackMaxWidth) <= 9000 && i > 0 && (i2 = settings.adaptivePlaybackMaxHeight) <= 9000 && i2 > 0) {
                mediaFormat.setInteger("max-width", i);
                mediaFormat.setInteger("max-height", this.settings.adaptivePlaybackMaxHeight);
                this.enable_adaptive_playback = true;
                CodecXLogging.w("AndroidVideoDecoder", "adaptive playback is reset by normal params");
            }
            if (this.enable_adaptive_playback) {
                this.adaptive_playback_max_width = mediaFormat.getInteger("max-width");
                this.adaptive_playback_max_height = mediaFormat.getInteger("max-height");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enable adaptive playback max_width: ");
                sb2.append(this.adaptive_playback_max_width);
                sb2.append(", max_height: ");
                sb2.append(this.adaptive_playback_max_height);
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
            }
        }
        isDecoderConfigSR = false;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("initMediaFormat enableSuperResolution:");
        sb3.append(enableSuperResolution);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb3));
        if (this.codec != null && enableSuperResolution && isQtiHwDecoder && getVendorSupportedStatus("vendor.qti-ext-vpp-ais.mode") != VendorSupportStatus.VENDOR_SUPPORT_NO) {
            setStringParam(mediaFormat, "vendor.qti-ext-vpp.mode", "HQV_MODE_MANUAL");
            setStringParam(mediaFormat, "vendor.qti-ext-vpp-ais.mode", "AIS_AUTO");
            setIntegerParam(mediaFormat, "vendor.qti-ext-vpp-ais.bypass", 0);
            setIntegerParam(mediaFormat, "vendor.qti-ext-vpp-ais.width", Integer.valueOf(superResolutionWidth));
            setIntegerParam(mediaFormat, "vendor.qti-ext-vpp-ais.height", Integer.valueOf(superResolutionHeight));
            isDecoderConfigSR = true;
            CodecXLogging.w("AndroidVideoDecoder", "qti hw decoder super resolution is opened!");
        }
        VideoDecoder.Settings settings2 = this.settings;
        if (settings2.outputByDts && !settings2.latencyInsensitiveMode) {
            setIntegerParam(mediaFormat, "low-latency", 1);
            setIntegerParam(mediaFormat, "vendor.qti-ext-dec-picture-order.enable", 1);
            setIntegerParam(mediaFormat, "vendor.qti-ext-dec-low-latency.enable", 1);
            setIntegerParam(mediaFormat, "vendor.rtc-ext-dec-low-latency.enable", 1);
            if (this.width < this.height) {
                setIntegerParam(mediaFormat, "vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
            }
            setIntegerParam(mediaFormat, "vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
            setIntegerParam(mediaFormat, "fast-output-mode", 1);
            setStringParam(mediaFormat, "vendor.vdec.example-ext-dec-low-latency.enable", "true");
        }
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (!entry.getKey().equals("max-width") && !entry.getKey().equals("max-height")) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("set android hardware decoder private param with Key:");
                sb4.append(entry.getKey());
                sb4.append(" Value:");
                sb4.append(entry.getValue());
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb4));
                if (entry.getKey().equals("bytertc.hisi.decoder.endcode.enable") && "0".equals(entry.getValue())) {
                    this.enableHisiEndCode = false;
                    CodecXLogging.w("AndroidVideoDecoder", "set android hardware decoder close hisi hw decoder endcode");
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("set android hardware decoder private param with Key:");
                    sb5.append(entry.getKey());
                    sb5.append(" Value:");
                    sb5.append(entry.getValue());
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb5));
                    if (isNumeric(entry.getValue())) {
                        mediaFormat.setInteger(entry.getKey(), Integer.parseInt(entry.getValue()));
                    } else if (entry.getValue().length() > 0) {
                        mediaFormat.setString(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus decode(EncodedImage encodedImage) {
        boolean z;
        CodecXVideoCodecStatus codecXVideoCodecStatusReinitDecode;
        CodecXVideoCodecStatus codecXVideoCodecStatusFeedInputBufferSync;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.lastInputTime;
        if (j > 0) {
            this.currentInputTimeDelta = jElapsedRealtime - j;
        }
        this.lastInputTime = jElapsedRealtime;
        long j2 = this.packetCount2s + 1;
        this.packetCount2s = j2;
        if (0 == this.timeForAvg) {
            this.timeForAvg = jElapsedRealtime;
        }
        long j3 = this.timeForAvg;
        if (jElapsedRealtime - j3 >= 2000 && j2 > 0) {
            this.avgInputTimeDelta = (jElapsedRealtime - j3) / j2;
            this.packetCount2s = 0L;
            this.timeForAvg = jElapsedRealtime;
        }
        if (this.isError.get()) {
            CodecXLogging.e("AndroidVideoDecoder", "mediacodec error.");
            return CodecXVideoCodecStatus.ERROR;
        }
        try {
            int i = encodedImage.encodedWidth;
            boolean z2 = true;
            if (i != this.encoded_width || encodedImage.encodedHeight != this.encoded_height) {
                if (this.codec != null && this.enable_adaptive_playback && (i > this.adaptive_playback_max_width || encodedImage.encodedHeight > this.adaptive_playback_max_height)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("frame resolution(");
                    sb.append(encodedImage.encodedWidth);
                    sb.append("*");
                    sb.append(encodedImage.encodedHeight);
                    sb.append(" exceeded maximum limit of adaptive playback max_width: ");
                    sb.append(this.adaptive_playback_max_width);
                    sb.append(", max_height: ");
                    sb.append(this.adaptive_playback_max_height);
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
                    this.enable_adaptive_playback = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resolution changed, try to reinit decoder. enable_adaptive_playback: ");
                sb2.append(this.enable_adaptive_playback);
                sb2.append(", is first init: ");
                if (this.encoded_width == 0) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                sb2.append(", new width: ");
                sb2.append(encodedImage.encodedWidth);
                sb2.append(", new height: ");
                sb2.append(encodedImage.encodedHeight);
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                if ((this.encoded_width == 0 || !this.enable_adaptive_playback) && (codecXVideoCodecStatusReinitDecode = reinitDecode(encodedImage.encodedWidth, encodedImage.encodedHeight)) != CodecXVideoCodecStatus.OK) {
                    return codecXVideoCodecStatusReinitDecode;
                }
                synchronized (this.dimensionLock) {
                    int i2 = encodedImage.encodedWidth;
                    this.encoded_width = i2;
                    int i3 = encodedImage.encodedHeight;
                    this.encoded_height = i3;
                    this.width = i2;
                    this.height = i3;
                }
            }
            if (this.codec != null && this.callback != null) {
                ByteBuffer byteBuffer = encodedImage.buffer;
                if (byteBuffer == null) {
                    CodecXLogging.e("AndroidVideoDecoder", "decode() - no input data");
                    return CodecXVideoCodecStatus.ERR_PARAMETER;
                }
                if (byteBuffer.remaining() == 0) {
                    CodecXLogging.e("AndroidVideoDecoder", "decode() - input buffer empty");
                    return CodecXVideoCodecStatus.ERR_PARAMETER;
                }
                if (this.keyFrameRequired) {
                    if (encodedImage.frameType != EncodedImage.FrameType.kIntra) {
                        CodecXLogging.e("AndroidVideoDecoder", "decode() - key frame required first");
                        return CodecXVideoCodecStatus.NO_OUTPUT;
                    }
                    if (!encodedImage.completeFrame) {
                        CodecXLogging.e("AndroidVideoDecoder", "decode() - complete frame required first");
                        return CodecXVideoCodecStatus.NO_OUTPUT;
                    }
                }
                if (this.useAsyncMode) {
                    codecXVideoCodecStatusFeedInputBufferSync = feedInputBufferAsync(encodedImage);
                } else {
                    codecXVideoCodecStatusFeedInputBufferSync = feedInputBufferSync(encodedImage);
                }
                if (codecXVideoCodecStatusFeedInputBufferSync != CodecXVideoCodecStatus.OK) {
                    return codecXVideoCodecStatusFeedInputBufferSync;
                }
                if (this.keyFrameRequired) {
                    this.keyFrameRequired = false;
                }
                VideoDecoder.Settings settings = this.settings;
                if (settings.enableSmoothOutput && !settings.latencyInsensitiveMode && !settings.enableBFrameDecode) {
                    long j4 = this.inputFrameCount - this.outputFrameCount;
                    if (j4 <= 0) {
                        j4 = this.currentFrameCache;
                    }
                    this.currentFrameCache = j4;
                    long j5 = this.minFrameCache;
                    if (j5 >= 0 && j4 > j5) {
                        try {
                            synchronized (this.smoothOutputLock) {
                                this.smoothOutputLock.notify();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "dec", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("currentFrameCache:");
                            sb3.append(this.currentFrameCache);
                            sb3.append(" minFrameCache:");
                            sb3.append(this.minFrameCache);
                            CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb3));
                        }
                    }
                }
                this.inputFrameCount++;
                return CodecXVideoCodecStatus.OK;
            }
            StringBuilder sb4 = new StringBuilder("decode uninitalized, codec: ");
            if (this.codec == null) {
                z2 = false;
            }
            sb4.append(z2);
            sb4.append(", callback: ");
            sb4.append(this.callback);
            CodecXLogging.d("AndroidVideoDecoder", sb4.toString());
            return CodecXVideoCodecStatus.UNINITIALIZED;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "dec", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "android decode err", e2);
            return CodecXVideoCodecStatus.ERROR;
        }
    }

    public static class OutputBufferInfo {
        public final int bufferIndex;
        public final long presentationTimestampUs;

        public OutputBufferInfo(long j, int i) {
            this.presentationTimestampUs = j;
            this.bufferIndex = i;
        }
    }

    public NativeCodecXByteMemory allocateI420Buffer(int i, int i2) {
        return NativeCodecXByteMemory.createCodecXByteMemory(i, i2, CodecXPixelFormat.kI420, 0L);
    }

    private int appendHisiEndCode(ByteBuffer byteBuffer, int i) {
        if (this.enableHisiEndCode && this.codecName.startsWith("OMX.hisi")) {
            byte[] bArr = {0, 0, 0, 1, 30, 72, 83, 80, 73, 67, 69, 78, 68, 0, 0, 0, 1, 0};
            int i2 = i + 18;
            if (byteBuffer.capacity() >= i2) {
                byteBuffer.put(bArr);
                return i2;
            }
        }
        return i;
    }

    private CodecXVideoCodecStatus initOutSideSurfaceTextureHelper(int i, int i2) {
        try {
            if (!this.settings.enableYUVOutput && curEglContextNum < maxEglContextNum && this.outSideSurfaceTextureHelper == null) {
                SurfaceTextureHelper surfaceTextureHelperCreateSurfaceTextureHelper = createSurfaceTextureHelper();
                this.outSideSurfaceTextureHelper = surfaceTextureHelperCreateSurfaceTextureHelper;
                initSurfaceTextureHelper(surfaceTextureHelperCreateSurfaceTextureHelper, true);
            }
            return CodecXVideoCodecStatus.OK;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "inousidsurtexhel", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "err when create surface:" + e);
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    private CodecXVideoCodecStatus reinitDecode(int i, int i2) {
        CodecXVideoCodecStatus codecXVideoCodecStatusInitDecodeInternal;
        CodecXVideoCodecStatus codecXVideoCodecStatusReleaseInternal = releaseInternal();
        if (!this.settings.enableSurfaceTextureReuse) {
            releaseSurface();
        }
        if (codecXVideoCodecStatusReleaseInternal != CodecXVideoCodecStatus.OK) {
            CodecXLogging.e("AndroidVideoDecoder", "releaseInternal err");
            return codecXVideoCodecStatusReleaseInternal;
        }
        int i3 = 0;
        do {
            codecXVideoCodecStatusInitDecodeInternal = initDecodeInternal(i, i2);
            if (CodecXVideoCodecStatus.OK == codecXVideoCodecStatusInitDecodeInternal) {
                break;
            }
            releaseSurface();
            i3++;
        } while (i3 < 2);
        return codecXVideoCodecStatusInitDecodeInternal;
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus initDecode(VideoDecoder.Settings settings, VideoDecoder.Callback callback) {
        boolean z;
        this.callback = callback;
        this.settings = settings;
        EglBase.Context context = settings.sharedContext;
        if (context != null) {
            this.sharedContext = context;
        }
        if (settings.enableAsyncMode) {
            z = true;
        } else {
            z = false;
        }
        this.useAsyncMode = z;
        int i = settings.directRenderMode;
        this.directRenderMode = i;
        if (i == 2) {
            this.texturePlayoutMode = 0;
        } else {
            this.texturePlayoutMode = settings.texturePlayoutMode;
        }
        return CodecXVideoCodecStatus.OK;
    }

    public void initSurfaceTextureHelper(SurfaceTextureHelper surfaceTextureHelper, boolean z) {
        if (surfaceTextureHelper == null) {
            CodecXLogging.w("AndroidVideoDecoder", "surfaceTextureHelper create fail,egl context maybe is full, the hw decoder should use yuvoutput mode");
            this.mustUseYUVoutput = true;
            return;
        }
        CodecXLogging.w("AndroidVideoDecoder", "surfaceTextureHelper create successful.");
        if (!this.settings.enableAGFXSurfaceTextureHelper) {
            curEglContextNum++;
        }
        surfaceTextureHelper.setTextureMemoryReuse(this.enableTextureMemoryReuse);
        surfaceTextureHelper.setEnableOutsideControlTextureMemory(z);
        this.surface = new Surface(surfaceTextureHelper.getSurfaceTexture());
        surfaceTextureHelper.startListening(this);
    }

    private void deliverTextureFrameOutSide(final int i, final MediaCodec.BufferInfo bufferInfo) {
        int i2;
        int i3;
        this.renderedTextureMetadata = new DecodedTextureMetadata(bufferInfo.presentationTimeUs);
        synchronized (this.surfaceTextureHelperLock) {
            SurfaceTextureHelper surfaceTextureHelper = this.outSideSurfaceTextureHelper;
            if (surfaceTextureHelper != null) {
                surfaceTextureHelper.setTextureSize(this.width, this.height);
                if (isDecoderConfigSR && (i2 = superResolutionWidth) != this.width && (i3 = superResolutionHeight) != this.height && this.enableScaleToSrDstSize) {
                    this.outSideSurfaceTextureHelper.setScaleTextureSize(true, i2, i3);
                }
                this.outSideSurfaceTextureHelper.onFrame(new CodecXMediaCodecTextureBufferHelper(new CodecXMediaCodecTextureBufferHelper.ReleaseOutPutBuffer() { // from class: X.1HVf
                    @Override // com.bytedance.codecx.video.CodecXMediaCodecTextureBufferHelper.ReleaseOutPutBuffer
                    public final int release(boolean z) {
                        return this.LIZ.lambda$deliverTextureFrameOutSide$1(i, bufferInfo, z);
                    }
                }));
                return;
            }
            this.dropDecodedFrameCount++;
            this.callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "outSideSurfaceTextureHelper is null");
            CodecXLogging.e("AndroidVideoDecoder", "outSideSurfaceTextureHelper is null, drop current decoded frame.");
            MediaCodecWrapper mediaCodecWrapper = this.codec;
            if (mediaCodecWrapper != null) {
                try {
                    mediaCodecWrapper.releaseOutputBuffer(i, false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "del3texfraousid", "java/lang/Exception", ProfileManager.VERSION);
                    CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer failed", e);
                }
            }
        }
    }

    public void drainOutputFrame(MediaCodec.BufferInfo bufferInfo, int i) throws InterruptedException {
        OutputBufferInfo outputBufferInfoPoll;
        this.outputFrameCount++;
        if (this.isError.get()) {
            CodecXLogging.w("AndroidVideoDecoder", "codec is error when call drainOutputFrame");
            return;
        }
        VideoDecoder.Callback callback = this.callback;
        if (callback == null) {
            CodecXLogging.e("AndroidVideoDecoder", "callback is null, return");
            return;
        }
        if (this.exSurface != null) {
            int i2 = this.texturePlayoutMode;
            if (i2 == 0) {
                try {
                    int i3 = this.directRenderMode;
                    if (1 == i3) {
                        this.codec.releaseOutputBuffer(i, bufferInfo.presentationTimeUs * 1000);
                    } else {
                        if (2 == i3) {
                            synchronized (this.outputBufferQueueLock) {
                                this.outputBufferQueue.put(new OutputBufferInfo(bufferInfo.presentationTimeUs, i));
                                if (this.outputBufferQueue.size() > maxDirectRenderCacheSize && (outputBufferInfoPoll = this.outputBufferQueue.poll()) != null) {
                                    this.codec.releaseOutputBuffer(outputBufferInfoPoll.bufferIndex, false);
                                    callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "direct render drop frame");
                                    this.dropDecodedFrameCount++;
                                }
                            }
                            return;
                        }
                        this.codec.releaseOutputBuffer(i, true);
                    }
                    callbackDirectRenderFrame(bufferInfo.presentationTimeUs);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "dra4outfra", "java/lang/Exception", ProfileManager.VERSION);
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    callback.onMediaCodecStatus(CodecXVideoCodecStatus.MEDIACODEC_EXCEPTION, stringWriter.toString());
                    callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "releaseOutputBuffer err");
                    this.dropDecodedFrameCount++;
                    return;
                }
            }
            if (1 == i2) {
                deliverTextureFrameOutSide(i, bufferInfo);
                return;
            }
            return;
        }
        if (!this.hasDecodedFirstFrame) {
            this.hasDecodedFirstFrame = true;
        }
        if (this.surfaceTextureHelper != null && this.texturePlayoutMode == 0) {
            deliverTextureFrame(i, bufferInfo);
        } else if (this.outSideSurfaceTextureHelper != null && 1 == this.texturePlayoutMode) {
            deliverTextureFrameOutSide(i, bufferInfo);
        } else {
            deliverByteFrame(i, bufferInfo);
        }
    }

    private void deliverByteFrame(int i, MediaCodec.BufferInfo bufferInfo) {
        int i2;
        int i3;
        int i4;
        int i5;
        ByteBuffer outputBuffer;
        NativeCodecXByteMemory nativeCodecXByteMemoryCopyNV12Buffer;
        synchronized (this.dimensionLock) {
            i2 = this.width;
            i3 = this.height;
            i4 = this.stride;
            i5 = this.sliceHeight;
        }
        VideoDecoder.Callback callback = this.callback;
        int i6 = bufferInfo.size;
        if (i6 < ((i2 * i3) * 3) / 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Insufficient output buffer size: ");
            sb.append(bufferInfo.size);
            CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb));
            return;
        }
        if (i6 < ((i4 * i3) * 3) / 2 && i5 == i3 && i4 > i2) {
            i4 = (i6 * 2) / (i3 * 3);
        }
        try {
            if (this.useAsyncMode || this.useNewOutputBufferAPI) {
                outputBuffer = this.codec.getOutputBuffer(i);
            } else {
                outputBuffer = this.codec.getOutputBuffers()[i];
            }
            outputBuffer.position(bufferInfo.offset);
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            ByteBuffer byteBufferSlice = outputBuffer.slice();
            try {
                if (this.colorFormat == 19) {
                    nativeCodecXByteMemoryCopyNV12Buffer = copyI420Buffer(byteBufferSlice, i4, i5, i2, i3);
                } else {
                    nativeCodecXByteMemoryCopyNV12Buffer = copyNV12Buffer(byteBufferSlice, i4, i5, i2, i3);
                }
                if (nativeCodecXByteMemoryCopyNV12Buffer == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("byteMemory is null, colorFormat:");
                    sb2.append(this.colorFormat);
                    CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                    this.dropDecodedFrameCount++;
                    return;
                }
                try {
                    this.codec.releaseOutputBuffer(i, false);
                    NativeCodecXVideoFrame nativeCodecXVideoFrameCreateCodecXVideoFrame = NativeCodecXVideoFrame.createCodecXVideoFrame(nativeCodecXByteMemoryCopyNV12Buffer, bufferInfo.presentationTimeUs * 1000, (ByteBuffer) null, CodecXColorSpace.kUnknown, CodecXVideoRotation.VIDEO_ROTATION_0);
                    if (callback == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("callback is null, dropDecodedFrameCount:");
                        sb3.append(this.dropDecodedFrameCount);
                        CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb3));
                        this.dropDecodedFrameCount++;
                        nativeCodecXByteMemoryCopyNV12Buffer.release();
                        nativeCodecXVideoFrameCreateCodecXVideoFrame.release();
                        return;
                    }
                    callback.onDecodedFrame(nativeCodecXVideoFrameCreateCodecXVideoFrame);
                    this.callbackDecodedFrameCount++;
                    nativeCodecXByteMemoryCopyNV12Buffer.release();
                    nativeCodecXVideoFrameCreateCodecXVideoFrame.release();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "del3bytfra", "java/lang/Exception", ProfileManager.VERSION);
                    CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer failed!", e);
                    nativeCodecXByteMemoryCopyNV12Buffer.release();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "del3bytfra", "java/lang/Exception", ProfileManager.VERSION);
                CodecXLogging.e("AndroidVideoDecoder", "buffer err!", e2);
                this.dropDecodedFrameCount++;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "del3bytfra", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "getOutputBuffer failed!", e3);
        }
    }

    private void deliverTextureFrame(int i, MediaCodec.BufferInfo bufferInfo) throws InterruptedException {
        int i2;
        int i3;
        int i4;
        int i5;
        MediaCodecWrapper mediaCodecWrapper;
        float f;
        float f2;
        boolean z;
        boolean z2;
        synchronized (this.dimensionLock) {
            i2 = this.width;
            i3 = this.height;
        }
        VideoDecoder.Settings settings = this.settings;
        if (settings.enableSmoothOutput && !settings.latencyInsensitiveMode) {
            smoothOutputFrame();
        }
        if (this.settings.latencyInsensitiveMode && this.running) {
            int i6 = 0;
            do {
                i6++;
                synchronized (this.renderedTextureMetadataLock) {
                    if (this.renderedTextureMetadata == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                if (!z2) {
                    break;
                }
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "del3texfra", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } while (i6 < 200);
        }
        if (this.enableRetryDeliver && this.running) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.inputFrameCount - this.outputFrameCount;
            if (j < 0) {
                j = this.frameCacheThreshold + 1;
            }
            this.currentFrameCache = j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentFrameCache:");
            sb.append(this.currentFrameCache);
            CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb));
            if (this.currentFrameCache <= this.frameCacheThreshold) {
                f = this.maxTryCount;
                f2 = this.maxDeaccelerateRatio;
            } else {
                f = this.maxTryCount;
                f2 = this.minAccelerateRatio;
            }
            int i7 = (int) (f * f2);
            while (SystemClock.elapsedRealtime() - jElapsedRealtime < i7) {
                synchronized (this.renderedTextureMetadataLock) {
                    if (this.renderedTextureMetadata == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (!z) {
                    break;
                }
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "del3texfra", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("retry delivering frame take ms: ");
            sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            CodecXLogging.i("AndroidVideoDecoder", StringBuilderCache.release(sb2));
        }
        VideoDecoder.Callback callback = this.callback;
        synchronized (this.renderedTextureMetadataLock) {
            if (this.renderedTextureMetadata != null && (mediaCodecWrapper = this.codec) != null) {
                try {
                    mediaCodecWrapper.releaseOutputBuffer(i, false);
                } catch (IllegalStateException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "del3texfra", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer failed", e3);
                }
                this.dropDecodedFrameCount++;
                if (callback != null) {
                    callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "waiting for texture for the previous frame");
                }
                return;
            }
            synchronized (this.surfaceTextureHelperLock) {
                SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
                if (surfaceTextureHelper != null) {
                    surfaceTextureHelper.setTextureSize(i2, i3, this.enableTextureSizeCheck);
                    if (isDecoderConfigSR && (i4 = superResolutionWidth) != i2 && (i5 = superResolutionHeight) != i3 && this.enableScaleToSrDstSize) {
                        this.surfaceTextureHelper.setScaleTextureSize(true, i4, i5);
                    }
                    this.renderedTextureMetadata = new DecodedTextureMetadata(bufferInfo.presentationTimeUs);
                    MediaCodecWrapper mediaCodecWrapper2 = this.codec;
                    if (mediaCodecWrapper2 != null) {
                        try {
                            mediaCodecWrapper2.releaseOutputBuffer(i, true);
                        } catch (IllegalStateException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.and", "del3texfra", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer failed!", e4);
                        }
                    }
                    return;
                }
                this.dropDecodedFrameCount++;
                if (callback != null) {
                    callback.onMediaCodecStatus(CodecXVideoCodecStatus.DROP_DECODED_FRAME, "surfaceTextureHelper is null");
                }
                CodecXLogging.e("AndroidVideoDecoder", "surfaceTextureHelper is null, drop current decoded frame.");
                MediaCodecWrapper mediaCodecWrapper3 = this.codec;
                if (mediaCodecWrapper3 != null) {
                    try {
                        mediaCodecWrapper3.releaseOutputBuffer(i, false);
                    } catch (IllegalStateException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.codecx.vi.and", "del3texfra", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        CodecXLogging.e("AndroidVideoDecoder", "releaseOutputBuffer failed", e5);
                    }
                }
                return;
            }
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus setPrivateParam(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got android hardware decoder setPrivateParam key:");
        sb.append(str);
        sb.append(" value:");
        sb.append(str2);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
        if (str.equals("bytertc.hw.decoder.dr.vsync.cache.size")) {
            if (isNumeric(str2)) {
                maxDirectRenderCacheSize = Integer.parseInt(str2);
            }
            return CodecXVideoCodecStatus.OK;
        }
        if (str.equals("bytertc.hw.decoder.maxeglnum")) {
            if (isNumeric(str2)) {
                maxEglContextNum = Integer.parseInt(str2);
            }
            CodecXLogging.w("AndroidVideoDecoder", "this is not a param set to HW Decoder, only for control.");
            return CodecXVideoCodecStatus.OK;
        }
        if (str.equals("bytertc.hw.decoder.check.texture.size")) {
            this.enableTextureSizeCheck = "true".equalsIgnoreCase(str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set FLAG_CHECK_TEXTURE_SIZE to ");
            sb2.append(this.enableTextureSizeCheck);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
            return CodecXVideoCodecStatus.OK;
        }
        if (str.equals("bytertc.hw.decoder.texture.memory.reuse")) {
            this.enableTextureMemoryReuse = "true".equalsIgnoreCase(str2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("set FLAG_TEXTURE_MEMORY_REUSE to ");
            sb3.append(this.enableTextureMemoryReuse);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb3));
            return CodecXVideoCodecStatus.OK;
        }
        boolean z = true;
        if (str.equals("bytertc.hw.decoder.sr.scale.to.dst.size")) {
            this.enableScaleToSrDstSize = "true".equalsIgnoreCase(str2);
            this.privateSrParamSet = true;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("set FLAG_SR_SCALE_TO_DST_SIZE to ");
            sb4.append(this.enableScaleToSrDstSize);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb4));
            return CodecXVideoCodecStatus.OK;
        }
        if (str.equals("bytertc.hw.decoder.newinputbuffer")) {
            if (isNumeric(str2)) {
                if (Integer.parseInt(str2) < 1) {
                    z = false;
                }
                this.useNewInputBufferAPI = z;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("this is not a param set to HW Decoder, only for control. useNewInputBufferAPI:");
            sb5.append(this.useNewInputBufferAPI);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb5));
            return CodecXVideoCodecStatus.OK;
        }
        if (str.equals("bytertc.hw.decoder.newoutputbuffer")) {
            if (isNumeric(str2)) {
                if (Integer.parseInt(str2) < 1) {
                    z = false;
                }
                this.useNewOutputBufferAPI = z;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("this is not a param set to HW Decoder, only for control. useNewOutputBufferAPI:");
            sb6.append(this.useNewOutputBufferAPI);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb6));
            return CodecXVideoCodecStatus.OK;
        }
        this.vpassPrivateParams.put(str, str2);
        return CodecXVideoCodecStatus.OK;
    }

    private CodecXVideoCodecStatus initDecodeInternal(int i, int i2) {
        CodecXVideoCodecStatus codecXVideoCodecStatusInitSurfaceTextureHelper;
        Surface surface;
        if (this.callback == null) {
            CodecXLogging.d("AndroidVideoDecoder", "callback uninitalized");
            return CodecXVideoCodecStatus.UNINITIALIZED;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (1 == this.texturePlayoutMode) {
            codecXVideoCodecStatusInitSurfaceTextureHelper = initOutSideSurfaceTextureHelper(i, i2);
        } else {
            codecXVideoCodecStatusInitSurfaceTextureHelper = initSurfaceTextureHelper();
        }
        if (codecXVideoCodecStatusInitSurfaceTextureHelper != CodecXVideoCodecStatus.OK) {
            return codecXVideoCodecStatusInitSurfaceTextureHelper;
        }
        checkCodecName(this.codecName);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDecodeInternal name: ");
        sb.append(this.codecName);
        sb.append(" type: ");
        sb.append(this.codecType);
        sb.append(" width: ");
        sb.append(i);
        sb.append(" height: ");
        sb.append(i2);
        sb.append(" sharedContext:");
        sb.append(this.sharedContext);
        sb.append(" outputByDts:");
        sb.append(this.settings.outputByDts);
        sb.append(", external surface:");
        sb.append(this.exSurface);
        sb.append(", internal surface:");
        sb.append(this.surface);
        sb.append(" smoothOutput:");
        sb.append(this.settings.enableSmoothOutput);
        sb.append(" yuv mode:");
        sb.append(this.settings.enableYUVOutput);
        sb.append(" mustUseYUVoutput:");
        sb.append(this.mustUseYUVoutput);
        sb.append(", latencyInsensitiveMode:");
        sb.append(this.settings.latencyInsensitiveMode);
        sb.append(", enableRecreateByResolution:");
        sb.append(this.settings.enableRecreateByResolution);
        sb.append(", enableBFrameDecode:");
        sb.append(this.settings.enableBFrameDecode);
        sb.append(", useAsyncMode:");
        sb.append(this.useAsyncMode);
        sb.append(", texturePlayoutMode:");
        sb.append(this.texturePlayoutMode);
        sb.append(", directRenderMode:");
        sb.append(this.directRenderMode);
        sb.append(", enableSuperResolution:");
        sb.append(enableSuperResolution);
        sb.append(", superResolutionWidth:");
        sb.append(superResolutionWidth);
        sb.append(", superResolutionHeight:");
        sb.append(superResolutionHeight);
        sb.append(", enableAdaptivePlayback:");
        sb.append(this.settings.enableAdaptivePlayback);
        sb.append(", adaptivePlaybackMaxWidth:");
        sb.append(this.settings.adaptivePlaybackMaxWidth);
        sb.append(", adaptivePlaybackMaxHeight:");
        sb.append(this.settings.adaptivePlaybackMaxHeight);
        sb.append(", curEglContextNum:");
        sb.append(curEglContextNum);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
        if (this.outputThread != null) {
            CodecXLogging.e("AndroidVideoDecoder", "initDecodeInternal called while the codec is already running");
            releaseSurface();
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
        this.width = i;
        this.height = i2;
        this.stride = i;
        this.sliceHeight = i2;
        this.hasDecodedFirstFrame = false;
        this.keyFrameRequired = true;
        this.inputFrameCount = 0L;
        this.outputFrameCount = 0L;
        this.dropDecodedFrameCount = 0L;
        this.callbackDecodedFrameCount = 0L;
        this.minFrameCache = -1L;
        this.currentFrameCache = -1L;
        checkSrParam();
        this.privateParams.clear();
        this.privateParams.putAll(this.vpassPrivateParams);
        this.isError.set(false);
        synchronized (this.callbackLock) {
            this.inputBuffers.clear();
        }
        try {
            this.codec = this.mediaCodecWrapperFactory.createByCodecName(this.codecName);
            updateCheckSysResolutionStatus();
            if (this.enableCheckSysResolutionSupport && !this.codec.getCodecInfo().getCapabilitiesForType(this.codecType.mimeType()).getVideoCapabilities().isSizeSupported(i, i2)) {
                this.codec.release();
                releaseSurface();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isSizeSupported return false with the resolution:");
                sb2.append(i);
                sb2.append("xheight, fallback software");
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                VideoDecoder.Callback callback = this.callback;
                CodecXVideoCodecStatus codecXVideoCodecStatus = CodecXVideoCodecStatus.MEDIACODEC_OUT_OF_RESOLUTION;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isSizeSupported return false with the resolution:");
                sb3.append(i);
                sb3.append("x");
                sb3.append(i2);
                callback.onMediaCodecStatus(codecXVideoCodecStatus, StringBuilderCache.release(sb3));
                return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
            }
            try {
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.codecType.mimeType(), i, i2);
                initMediaFormat(mediaFormatCreateVideoFormat);
                if (this.useAsyncMode) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("asyncOutput");
                    this.asyncOutputThread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(this.asyncOutputThread.getLooper());
                    QmiHandler.setName2(transmitHandler, "AndroidVideoDecoder_initDecodeInternal_asyncHandler");
                    this.asyncHandler = transmitHandler;
                    this.running = true;
                    this.outputThreadChecker.detachThread();
                    this.codec.setCallback(new MediaCodec.Callback() { // from class: com.bytedance.codecx.video.AndroidVideoDecoder.1
                        @Override // android.media.MediaCodec.Callback
                        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
                            MediaCodecWrapper mediaCodecWrapper;
                            if (AndroidVideoDecoder.this.running && (mediaCodecWrapper = AndroidVideoDecoder.this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
                                AndroidVideoDecoder.this.isError.set(true);
                            }
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
                            MediaCodecWrapper mediaCodecWrapper;
                            CodecXLogging.e("AndroidVideoDecoder", "onOutputFormatChanged ");
                            if (AndroidVideoDecoder.this.running && (mediaCodecWrapper = AndroidVideoDecoder.this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
                                AndroidVideoDecoder.this.reformat(mediaFormat);
                            }
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onInputBufferAvailable(MediaCodec mediaCodec, int i3) {
                            MediaCodecWrapper mediaCodecWrapper;
                            if (AndroidVideoDecoder.this.running && (mediaCodecWrapper = AndroidVideoDecoder.this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
                                synchronized (AndroidVideoDecoder.this.callbackLock) {
                                    AndroidVideoDecoder.this.inputBuffers.addLast(Integer.valueOf(i3));
                                }
                            }
                        }

                        @Override // android.media.MediaCodec.Callback
                        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i3, MediaCodec.BufferInfo bufferInfo) {
                            MediaCodecWrapper mediaCodecWrapper;
                            if (AndroidVideoDecoder.this.running && (mediaCodecWrapper = AndroidVideoDecoder.this.codec) != null && mediaCodecWrapper.getRealCodec() == mediaCodec) {
                                try {
                                    AndroidVideoDecoder.this.drainOutputFrame(bufferInfo, i3);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.AndroidVideoDecoder$1", "ooutbufava", "java/lang/Exception", ProfileManager.VERSION);
                                    CodecXLogging.e("AndroidVideoDecoder", "" + e);
                                }
                            }
                        }
                    }, this.asyncHandler);
                }
                int i3 = this.maxExSurfaceRecreateDecoderCount;
                if (i3 >= -1) {
                    this.exSurface = null;
                }
                if (this.outSideSurfaceTextureHelper != null && (surface = this.surface) != null) {
                    this.codec.configure(mediaFormatCreateVideoFormat, surface, null, 0);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("init codec done control by outside with internal surface:");
                    sb4.append(this.surface);
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb4));
                } else {
                    Surface surface2 = this.exSurface;
                    if (surface2 != null) {
                        this.maxExSurfaceRecreateDecoderCount = i3 + 1;
                        this.codec.configure(mediaFormatCreateVideoFormat, surface2, null, 0);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("init codec done with external surface:");
                        sb5.append(this.exSurface);
                        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb5));
                    } else {
                        this.codec.configure(mediaFormatCreateVideoFormat, this.surface, null, 0);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("init codec done with internal surface:");
                        sb6.append(this.surface);
                        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb6));
                    }
                }
                this.codec.start();
            } catch (IllegalArgumentException | IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "indecint1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                MediaCodecInfo.CodecCapabilities capabilitiesForType = this.codec.getCodecInfo().getCapabilitiesForType(this.codecType.mimeType());
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("current decoder SupportedHeights:");
                sb7.append(capabilitiesForType.getVideoCapabilities().getSupportedHeights());
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("current decoder SupportedWidths:");
                sb8.append(capabilitiesForType.getVideoCapabilities().getSupportedWidths());
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("current decoder SupportedFrameRates:");
                sb9.append(capabilitiesForType.getVideoCapabilities().getSupportedFrameRates());
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb9));
                if (capabilitiesForType.getVideoCapabilities().getSupportedHeights().contains((Range<Integer>) Integer.valueOf(i2)) && capabilitiesForType.getVideoCapabilities().getSupportedWidths().contains((Range<Integer>) Integer.valueOf(i))) {
                    CodecXLogging.e("AndroidVideoDecoder", "initDecode Argument err, try reset Argument and reconfig");
                    this.callback.onMediaCodecStatus(CodecXVideoCodecStatus.MEDIACODEC_EXCEPTION, "initDecode Argument err, try reset Argument and reconfig");
                    MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(this.codecType.mimeType(), i, i2);
                    if (this.sharedContext == null || this.settings.enableYUVOutput) {
                        mediaFormatCreateVideoFormat2.setInteger("color-format", this.colorFormat);
                    }
                    try {
                        this.codec.configure(mediaFormatCreateVideoFormat2, this.surface, null, 0);
                        this.codec.start();
                    } catch (IllegalArgumentException | IllegalStateException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.codecx.vi.and", "indecint1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("initDecode failed when retry config:");
                        sb10.append(e2);
                        CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb10));
                        StringWriter stringWriter = new StringWriter();
                        e2.printStackTrace(new PrintWriter(stringWriter));
                        this.callback.onMediaCodecStatus(CodecXVideoCodecStatus.MEDIACODEC_EXCEPTION, stringWriter.toString());
                        this.codec.release();
                        releaseSurface();
                        return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
                    }
                } else {
                    VideoDecoder.Callback callback2 = this.callback;
                    CodecXVideoCodecStatus codecXVideoCodecStatus2 = CodecXVideoCodecStatus.MEDIACODEC_OUT_OF_RESOLUTION;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("hardware decoder not support the resolution:");
                    sb11.append(i);
                    sb11.append("x");
                    sb11.append(i2);
                    callback2.onMediaCodecStatus(codecXVideoCodecStatus2, StringBuilderCache.release(sb11));
                    this.codec.release();
                    releaseSurface();
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("initDecodeInternal err,decoder not support the resolution:");
                    sb12.append(i);
                    sb12.append("xheight, fallback software");
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb12));
                    return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
                }
            }
            this.maxExSurfaceRecreateDecoderCount = 0;
            if (!this.useAsyncMode) {
                this.running = true;
                try {
                    this.outputThreadChecker.detachThread();
                    Thread threadCreateOutputThread = createOutputThread();
                    this.outputThread = threadCreateOutputThread;
                    ThreadMethodProxy.start(threadCreateOutputThread);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.codecx.vi.and", "indecint1", "java/lang/Exception", ProfileManager.VERSION);
                    this.codec.release();
                    releaseSurface();
                    CodecXLogging.e("AndroidVideoDecoder", "outputThread create err, fallback software:", e3);
                    return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
                }
            }
            if (this.directRenderMode == 2) {
                createDirectRenderVSyncThread();
            }
            CodecXLogging.w("AndroidVideoDecoder", "initDecodeInternal done,init video decoder cost time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            if (this.exSurface != null) {
                if (this.surface == null) {
                    this.usingInternalSurfaceLast = false;
                }
            } else if (this.surface != null && !this.usingInternalSurfaceLast) {
                this.usingInternalSurfaceLast = true;
                this.callback.onMediaCodecStatus(CodecXVideoCodecStatus.USING_INTERNAL_SURFACE, "using internal surface");
            }
            return CodecXVideoCodecStatus.OK;
        } catch (IOException | IllegalArgumentException | IllegalStateException | NullPointerException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.codecx.vi.and", "indecint1", "java/io/IOException", ProfileManager.VERSION);
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("Cannot create media decoder ");
            sb13.append(this.codecName);
            CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb13));
            releaseSurface();
            return CodecXVideoCodecStatus.FALLBACK_SOFTWARE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int lambda$deliverTextureFrameOutSide$1(int i, MediaCodec.BufferInfo bufferInfo, boolean z) {
        try {
            if (z) {
                this.codec.releaseOutputBuffer(i, bufferInfo.presentationTimeUs * 1000);
            } else {
                this.codec.releaseOutputBuffer(i, z);
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "lam100texfraousid3", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.w("AndroidVideoDecoder", "releaseOutputBuffer failed", e);
            return 0;
        }
    }

    private boolean setAdaptivePlaybackParam(MediaFormat mediaFormat, String str, Integer num) {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals(str) && isNumeric(entry.getValue())) {
                int iMax = Math.max(Integer.parseInt(entry.getValue()), num.intValue());
                if (iMax <= 9000 && iMax > 0) {
                    mediaFormat.setInteger(entry.getKey(), iMax);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setAdaptivePlaybackParam params key: ");
                    sb.append(entry.getKey());
                    sb.append(", value:");
                    sb.append(Math.max(Integer.parseInt(entry.getValue()), num.intValue()));
                    sb.append(" {privateConfig: ");
                    sb.append(Integer.parseInt(entry.getValue()));
                    sb.append(", resoluion: ");
                    sb.append(num);
                    sb.append("}");
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
                    return true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setAdaptivePlaybackParam failed! exceeding the valid range(0, 10000], key: ");
                sb2.append(entry.getKey());
                sb2.append(", value: ");
                sb2.append(iMax);
                sb2.append(" {privateConfig: ");
                sb2.append(Integer.parseInt(entry.getValue()));
                sb2.append(", resoluion: ");
                sb2.append(num);
                sb2.append("}");
                CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                return false;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setAdaptivePlaybackParam, but private key isn't setted, params: ");
        sb3.append(str);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb3));
        return false;
    }

    private void setIntegerParam(MediaFormat mediaFormat, String str, Integer num) {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals(str)) {
                if (isNumeric(entry.getValue())) {
                    mediaFormat.setInteger(entry.getKey(), Integer.parseInt(entry.getValue()));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the decoder params ");
                    sb.append(entry.getKey());
                    sb.append(" is coverd by vpaas with value:");
                    sb.append(entry.getValue());
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
                    this.privateParams.remove(str);
                    return;
                }
                this.privateParams.remove(str);
                if (entry.getValue().length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the decoder params ");
                    sb2.append(entry.getKey());
                    sb2.append(" set by vpaas is invalid with value:");
                    sb2.append(entry.getValue());
                    sb2.append(",skip it");
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("the decoder params ");
                    sb3.append(entry.getKey());
                    sb3.append(" is disabled by vpaas,skip it");
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb3));
                    return;
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("decoder int params has been set with Key:");
        sb4.append(str);
        sb4.append(" Value:");
        sb4.append(num);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb4));
        mediaFormat.setInteger(str, num.intValue());
    }

    private void setStringParam(MediaFormat mediaFormat, String str, String str2) {
        for (Map.Entry<String, String> entry : this.privateParams.entrySet()) {
            if (entry.getKey().equals(str)) {
                if (entry.getValue().length() > 0) {
                    mediaFormat.setString(entry.getKey(), entry.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("the decoder params ");
                    sb.append(entry.getKey());
                    sb.append(" is coverd by vpaas with value:");
                    sb.append(entry.getValue());
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the decoder params ");
                    sb2.append(entry.getKey());
                    sb2.append(" is disabled by vpaas,skip it");
                    CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb2));
                }
                this.privateParams.remove(str);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("decoder string params has been set with Key:");
        sb3.append(str);
        sb3.append(" Value:");
        sb3.append(str2);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb3));
        mediaFormat.setString(str, str2);
    }

    public AndroidVideoDecoder(MediaCodecWrapperFactory mediaCodecWrapperFactory, String str, CodecXVideoCodecStandard codecXVideoCodecStandard, int i) {
        if (isSupportedColorFormat(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ctor name: ");
            sb.append(str);
            sb.append(" type: ");
            sb.append(codecXVideoCodecStandard);
            sb.append(" color format(19:I420 21:NV12): ");
            sb.append(i);
            CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
            this.mediaCodecWrapperFactory = mediaCodecWrapperFactory;
            this.codecName = str;
            this.codecType = codecXVideoCodecStandard;
            this.colorFormat = i;
            this.width = 0;
            this.height = 0;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unsupported color format: ");
        sb2.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    private NativeCodecXByteMemory copyNV12Buffer(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        int i5 = (i4 + 1) / 2;
        int i6 = i * i4;
        int i7 = i * i2;
        int i8 = i7 + (i * i5);
        NativeCodecXByteMemory nativeCodecXByteMemoryCreateCodecXByteMemory = NativeCodecXByteMemory.createCodecXByteMemory(i3, i4, CodecXPixelFormat.kNv12, 0L);
        if (nativeCodecXByteMemoryCreateCodecXByteMemory == null) {
            return null;
        }
        if (nativeCodecXByteMemoryCreateCodecXByteMemory.getNumberOfPlanes() != 2) {
            nativeCodecXByteMemoryCreateCodecXByteMemory.release();
            return null;
        }
        try {
            byteBuffer.limit(i6);
            byteBuffer.position(0);
            copyPlane(byteBuffer.slice(), i, nativeCodecXByteMemoryCreateCodecXByteMemory.getPlaneData(0), nativeCodecXByteMemoryCreateCodecXByteMemory.getPlaneLineSize(0), i3, i4);
            byteBuffer.limit(i8);
            byteBuffer.position(i7);
            copyPlane(byteBuffer.slice(), i, nativeCodecXByteMemoryCreateCodecXByteMemory.getPlaneData(1), nativeCodecXByteMemoryCreateCodecXByteMemory.getPlaneLineSize(1), i3, i5);
            return nativeCodecXByteMemoryCreateCodecXByteMemory;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "copnv12buf", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "copyNV12Buffer err:", e);
            nativeCodecXByteMemoryCreateCodecXByteMemory.release();
            return null;
        }
    }

    @Override // com.bytedance.codecx.video.VideoDecoder
    public CodecXVideoCodecStatus setDeliverParams(boolean z, int i, float f, float f2, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("got android hardware decoder setDeliverParams enable:");
        sb.append(z);
        sb.append(", maxTryCount:");
        sb.append(i);
        sb.append(", minAccelerateRatio:");
        sb.append(f);
        sb.append(", maxDeaccelerateRatio:");
        sb.append(f2);
        sb.append(", frameCacheThreshold:");
        sb.append(i2);
        CodecXLogging.w("AndroidVideoDecoder", StringBuilderCache.release(sb));
        this.enableRetryDeliver = z;
        this.maxTryCount = i;
        this.minAccelerateRatio = f;
        this.maxDeaccelerateRatio = f2;
        this.frameCacheThreshold = i2;
        return CodecXVideoCodecStatus.OK;
    }

    private NativeCodecXByteMemory copyI420Buffer(ByteBuffer byteBuffer, int i, int i2, int i3, int i4) {
        int i5;
        if (i % 2 != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stride is not divisible by two: ");
            sb.append(i);
            CodecXLogging.e("AndroidVideoDecoder", StringBuilderCache.release(sb));
            return null;
        }
        int i6 = (i3 + 1) / 2;
        if (i2 % 2 == 0) {
            i5 = (i4 + 1) / 2;
        } else {
            i5 = i4 / 2;
        }
        int i7 = i / 2;
        int i8 = i * i4;
        int i9 = i * i2;
        int i10 = i7 * i5;
        int i11 = i9 + i10;
        int i12 = i9 + ((i7 * i2) / 2);
        int i13 = i12 + i10;
        NativeCodecXByteMemory nativeCodecXByteMemoryAllocateI420Buffer = allocateI420Buffer(i3, i4);
        if (nativeCodecXByteMemoryAllocateI420Buffer == null) {
            return null;
        }
        if (nativeCodecXByteMemoryAllocateI420Buffer.getNumberOfPlanes() != 3) {
            nativeCodecXByteMemoryAllocateI420Buffer.release();
            return null;
        }
        try {
            byteBuffer.limit(i8);
            byteBuffer.position(0);
        } catch (Exception e) {
            e = e;
        }
        try {
            copyPlane(byteBuffer.slice(), i, nativeCodecXByteMemoryAllocateI420Buffer.getPlaneData(0), nativeCodecXByteMemoryAllocateI420Buffer.getPlaneLineSize(0), i3, i4);
            byteBuffer.limit(i11);
            byteBuffer.position(i9);
            copyPlane(byteBuffer.slice(), i7, nativeCodecXByteMemoryAllocateI420Buffer.getPlaneData(1), nativeCodecXByteMemoryAllocateI420Buffer.getPlaneLineSize(1), i6, i5);
            if (i2 % 2 == 1) {
                byteBuffer.position(i9 + ((i5 - 1) * i7));
                ByteBuffer planeData = nativeCodecXByteMemoryAllocateI420Buffer.getPlaneData(1);
                planeData.position(nativeCodecXByteMemoryAllocateI420Buffer.getPlaneLineSize(1) * i5);
                planeData.put(byteBuffer);
            }
            byteBuffer.limit(i13);
            byteBuffer.position(i12);
            copyPlane(byteBuffer.slice(), i7, nativeCodecXByteMemoryAllocateI420Buffer.getPlaneData(2), nativeCodecXByteMemoryAllocateI420Buffer.getPlaneLineSize(2), i6, i5);
            if (i2 % 2 == 1) {
                byteBuffer.position(i12 + (i7 * (i5 - 1)));
                ByteBuffer planeData2 = nativeCodecXByteMemoryAllocateI420Buffer.getPlaneData(2);
                planeData2.position(nativeCodecXByteMemoryAllocateI420Buffer.getPlaneLineSize(2) * i5);
                planeData2.put(byteBuffer);
            }
            return nativeCodecXByteMemoryAllocateI420Buffer;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.codecx.vi.and", "copi4buf", "java/lang/Exception", ProfileManager.VERSION);
            CodecXLogging.e("AndroidVideoDecoder", "buffer err:", e);
            nativeCodecXByteMemoryAllocateI420Buffer.release();
            return null;
        }
    }

    public void copyPlane(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, int i3, int i4) {
        CodecXYuvHelper.copyPlane(byteBuffer, i, byteBuffer2, i2, i3, i4);
    }
}

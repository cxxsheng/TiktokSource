package com.bytedance.realx.video;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.GlClearWorkaround;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.memory.RXVideoFrameInterface;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes48.dex */
public class EglRenderer implements VideoSink {
    public static GlClearWorkaround.WORKAROUND_STATUS enableGLWorkaround = GlClearWorkaround.WORKAROUND_STATUS.kStatusUnknown;
    public RendererCommon.GlDrawer drawer;
    public EglBase eglBase;
    public int framesDropped;
    public int framesReceived;
    public int framesRendered;
    public float layoutAspectRatio;
    public long minRenderPeriodNs;
    public boolean mirrorHorizontally;
    public boolean mirrorVertically;
    public final String name;
    public long nextFrameTimeNs;
    public RXVideoFrameInterface pendingFrame;
    public long renderSwapBufferTimeNs;
    public Handler renderThreadHandler;
    public long renderTimeNs;
    public long statisticsStartTimeNs;
    public boolean usePresentationTimeStamp;
    public final GlClearWorkaround glClearWorkaround = new GlClearWorkaround();
    public final Object handlerLock = new Object();
    public final ArrayList<FrameListenerAndParams> frameListeners = new ArrayList<>();
    public final ArrayList<FirstVideoFrameRenderListener> firstVideoFrameListeners = new ArrayList<>();
    public final Object fpsReductionLock = new Object();
    public final VideoFrameDrawer frameDrawer = new VideoFrameDrawer();
    public final Matrix drawMatrix = new Matrix();
    public final Object frameLock = new Object();
    public final Object firstRenderLock = new Object();
    public final Object layoutLock = new Object();
    public final Object statisticsLock = new Object();
    public final GlTextureFrameBuffer bitmapTextureFramebuffer = new GlTextureFrameBuffer(6408);
    public volatile RendererCommon.ScalingType renderModel = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
    public final Runnable logStatisticsRunnable = new Runnable() { // from class: com.bytedance.realx.video.EglRenderer.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            EglRenderer.this.logStatistics();
            synchronized (EglRenderer.this.handlerLock) {
                EglRenderer eglRenderer = EglRenderer.this;
                Handler handler = eglRenderer.renderThreadHandler;
                if (handler != null) {
                    QmiHandler.removeCallbacks2(handler, eglRenderer.logStatisticsRunnable);
                    EglRenderer eglRenderer2 = EglRenderer.this;
                    eglRenderer2.renderThreadHandler.postDelayed(eglRenderer2.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4L));
                }
            }
        }
    };
    public final EglSurfaceCreation eglSurfaceCreationRunnable = new EglSurfaceCreation();
    public boolean haveRenderFirstVideoFrame = false;

    public interface FirstVideoFrameRenderListener {
        void onFirstVideoFrameRender();
    }

    public interface FrameListener {
        void onFrame(Bitmap bitmap);
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    private void notifyFristRenderCallback() {
        synchronized (this.firstRenderLock) {
            Iterator<FirstVideoFrameRenderListener> it = this.firstVideoFrameListeners.iterator();
            while (it.hasNext()) {
                it.next().onFirstVideoFrameRender();
            }
        }
    }

    /* renamed from: com.bytedance.realx.video.EglRenderer$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$realx$video$RendererCommon$ScalingType;

        static {
            int[] iArr = new int[RendererCommon.ScalingType.values().length];
            $SwitchMap$com$bytedance$realx$video$RendererCommon$ScalingType = iArr;
            try {
                iArr[RendererCommon.ScalingType.SCALE_ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.rea.vi.EglRenderer$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$video$RendererCommon$ScalingType[RendererCommon.ScalingType.SCALE_ASPECT_BALANCED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.rea.vi.EglRenderer$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$realx$video$RendererCommon$ScalingType[RendererCommon.ScalingType.SCALE_ASPECT_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.rea.vi.EglRenderer$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public void printStackTrace() {
        Thread looperThread;
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null && (looperThread = ThreadMethodProxy.getLooperThread(handler.getLooper())) != null) {
                StackTraceElement[] stackTrace = looperThread.getStackTrace();
                if (stackTrace.length > 0) {
                    logW("EglRenderer stack trace:");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        logW(stackTraceElement.toString());
                    }
                }
            }
        }
    }

    public class EglSurfaceCreation implements Runnable {
        public CallbackRunnable _d_p;
        public Object surface;

        @Override // java.lang.Runnable
        public synchronized void run() {
            com_bytedance_realx_video_EglRenderer$EglSurfaceCreation_com_ss_android_ugc_aweme_xrtc_RTCEglHooker_run(this);
        }

        public synchronized void com_bytedance_realx_video_EglRenderer$EglSurfaceCreation__run$___twin___() {
            EglBase eglBase;
            if (this.surface != null && (eglBase = EglRenderer.this.eglBase) != null && !eglBase.hasSurface()) {
                Object obj = this.surface;
                if (obj instanceof Surface) {
                    EglRenderer.this.eglBase.createSurface((Surface) obj);
                } else if (obj instanceof SurfaceTexture) {
                    EglRenderer.this.eglBase.createSurface((SurfaceTexture) obj);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid surface: ");
                    sb.append(this.surface);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                EglRenderer.this.eglBase.makeCurrent();
                GLES20.glPixelStorei(3317, 1);
            }
        }

        public EglSurfaceCreation() {
        }

        public synchronized void setSurface(Object obj) {
            this.surface = obj;
        }

        public static void com_bytedance_realx_video_EglRenderer$EglSurfaceCreation_com_ss_android_ugc_aweme_xrtc_RTCEglHooker_run(EglSurfaceCreation eglSurfaceCreation) {
            try {
                eglSurfaceCreation.com_bytedance_realx_video_EglRenderer$EglSurfaceCreation__run$___twin___();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.rea.vi.EglRenderer$EglSurfaceCreation", "com_bytedance_realx_video_EglRenderer$EglSurfaceCreation_com_ss_android_ugc_aweme_xrtc_RTCEglHooker_run", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    public void release() {
        logD("Releasing.");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                logD("Already released");
                return;
            }
            QmiHandler.removeCallbacks2(handler, this.logStatisticsRunnable);
            AsyncStackHandler.postAtFrontOfQueue(this.renderThreadHandler, new Runnable() { // from class: X.1HUS
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$release$1(countDownLatch);
                }
            });
            final Looper looper = this.renderThreadHandler.getLooper();
            this.renderThreadHandler.post(new Runnable() { // from class: X.1HUT
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$release$2(looper);
                }
            });
            this.renderThreadHandler = null;
            ThreadUtils.awaitUninterruptibly(countDownLatch);
            synchronized (this.frameLock) {
                RXVideoFrameInterface rXVideoFrameInterface = this.pendingFrame;
                if (rXVideoFrameInterface != null) {
                    rXVideoFrameInterface.release();
                    this.pendingFrame = null;
                }
            }
            logD("Releasing done.");
        }
    }

    public void logStatistics() {
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        long jNanoTime = System.nanoTime();
        synchronized (this.statisticsLock) {
            long j = jNanoTime - this.statisticsStartTimeNs;
            if (j <= 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Duration: ");
            sb.append(TimeUnit.NANOSECONDS.toMillis(j));
            sb.append(" ms. Frames received: ");
            sb.append(this.framesReceived);
            sb.append(". Dropped: ");
            sb.append(this.framesDropped);
            sb.append(". Rendered: ");
            sb.append(this.framesRendered);
            sb.append(". Render fps: ");
            sb.append(decimalFormat.format((this.framesRendered * TimeUnit.SECONDS.toNanos(1L)) / j));
            sb.append(". Average render time: ");
            sb.append(averageTimeAsString(this.renderTimeNs, this.framesRendered));
            sb.append(". Average swapBuffer time: ");
            sb.append(averageTimeAsString(this.renderSwapBufferTimeNs, this.framesRendered));
            sb.append(".");
            logD(StringBuilderCache.release(sb));
            resetStatistics(jNanoTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void renderFrameOnRenderThread() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.realx.video.EglRenderer.renderFrameOnRenderThread():void");
    }

    public void createEglSurface(Surface surface) {
        createEglSurfaceInternal(surface);
    }

    public void setRenderModel(RendererCommon.ScalingType scalingType) {
        this.renderModel = scalingType;
    }

    public void createEglSurface(SurfaceTexture surfaceTexture) {
        createEglSurfaceInternal(surfaceTexture);
    }

    private void createEglSurfaceInternal(Object obj) {
        this.eglSurfaceCreationRunnable.setSurface(obj);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2(Looper looper) {
        logD("Quitting render thread.");
        ThreadMethodProxy.quit(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseEglSurface$5(Runnable runnable) {
        EglBase eglBase = this.eglBase;
        if (eglBase != null) {
            eglBase.detachCurrent();
            this.eglBase.releaseSurface();
        }
        runnable.run();
    }

    private void postToRenderThread(Runnable runnable) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null) {
                handler.post(runnable);
            }
        }
    }

    public void addFristFrameListener(FirstVideoFrameRenderListener firstVideoFrameRenderListener) {
        synchronized (this.firstRenderLock) {
            this.firstVideoFrameListeners.add(firstVideoFrameRenderListener);
        }
    }

    /* loaded from: classes43.dex */
    public static class HandlerWithExceptionCallback extends TransmitHandler {
        public final Runnable exceptionCallback;

        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
        public void dispatchMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_bytedance_realx_video_EglRenderer$HandlerWithExceptionCallback_fork_by_async_dispatchMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_bytedance_realx_video_EglRenderer$HandlerWithExceptionCallback_fork_by_async_dispatchMessage(Message message) throws Exception {
            try {
                super.dispatchMessage(message);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.rea.vi.EglRenderer$HandlerWithExceptionCallback", "com_bytedance_realx_video_EglRenderer$HandlerWithExceptionCallback_fork_by_async_dispatchMessage", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("EglRenderer", "Exception on EglRenderer thread", e);
                this.exceptionCallback.run();
                throw e;
            }
        }

        public HandlerWithExceptionCallback(Looper looper, Runnable runnable) {
            super(looper);
            this.exceptionCallback = runnable;
        }
    }

    private void logD(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(str);
        RXLogging.i("EglRenderer", StringBuilderCache.release(sb));
    }

    private void logW(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(str);
        RXLogging.w("EglRenderer", StringBuilderCache.release(sb));
    }

    private void resetStatistics(long j) {
        synchronized (this.statisticsLock) {
            this.statisticsStartTimeNs = j;
            this.framesReceived = 0;
            this.framesDropped = 0;
            this.framesRendered = 0;
            this.renderTimeNs = 0L;
            this.renderSwapBufferTimeNs = 0L;
        }
    }

    public void setLayoutAspectRatio(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLayoutAspectRatio: ");
        sb.append(f);
        logD(StringBuilderCache.release(sb));
        synchronized (this.layoutLock) {
            this.layoutAspectRatio = f;
        }
    }

    public void setMirror(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMirrorHorizontally: ");
        sb.append(z);
        logD(StringBuilderCache.release(sb));
        synchronized (this.layoutLock) {
            this.mirrorHorizontally = z;
        }
    }

    public void setMirrorVertically(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMirrorVertically: ");
        sb.append(z);
        logD(StringBuilderCache.release(sb));
        synchronized (this.layoutLock) {
            this.mirrorVertically = z;
        }
    }

    public void releaseEglSurface(final Runnable runnable) {
        this.eglSurfaceCreationRunnable.setSurface(null);
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, this.eglSurfaceCreationRunnable);
                AsyncStackHandler.postAtFrontOfQueue(this.renderThreadHandler, new Runnable() { // from class: X.1HUh
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$releaseEglSurface$5(runnable);
                    }
                });
            } else {
                runnable.run();
            }
        }
    }

    public void removeFrameListener(final FrameListener frameListener) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                return;
            }
            if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.renderThreadHandler.getLooper())) {
                postToRenderThread(new Runnable() { // from class: X.1HUM
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$removeFrameListener$4(countDownLatch, frameListener);
                    }
                });
                ThreadUtils.awaitUninterruptibly(countDownLatch);
                return;
            }
            throw new RuntimeException("removeFrameListener must not be called on the render thread.");
        }
    }

    public EglRenderer(String str) {
        this.name = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1(CountDownLatch countDownLatch) {
        this.glClearWorkaround.release();
        GLES20.glUseProgram(0);
        RendererCommon.GlDrawer glDrawer = this.drawer;
        if (glDrawer != null) {
            glDrawer.release();
            this.drawer = null;
        }
        this.frameDrawer.release();
        this.bitmapTextureFramebuffer.release();
        if (this.eglBase != null) {
            logD("eglBase detach and release.");
            this.eglBase.detachCurrent();
            this.eglBase.release();
            this.eglBase = null;
        }
        this.frameListeners.clear();
        synchronized (this.firstRenderLock) {
            this.firstVideoFrameListeners.clear();
        }
        countDownLatch.countDown();
    }

    @Override // com.bytedance.realx.video.VideoSink
    public void onFrame(RXVideoFrameInterface rXVideoFrameInterface) {
        boolean z;
        synchronized (this.statisticsLock) {
            this.framesReceived++;
        }
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                logD("Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.frameLock) {
                RXVideoFrameInterface rXVideoFrameInterface2 = this.pendingFrame;
                if (rXVideoFrameInterface2 != null) {
                    z = true;
                    rXVideoFrameInterface2.release();
                } else {
                    z = false;
                }
                this.pendingFrame = rXVideoFrameInterface;
                rXVideoFrameInterface.retain();
                this.renderThreadHandler.post(new Runnable() { // from class: X.1HUg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.renderFrameOnRenderThread();
                    }
                });
            }
            if (z) {
                synchronized (this.statisticsLock) {
                    this.framesDropped++;
                }
            }
        }
    }

    public void setFpsReduction(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFpsReduction: ");
        sb.append(f);
        logD(StringBuilderCache.release(sb));
        synchronized (this.fpsReductionLock) {
            long j = this.minRenderPeriodNs;
            if (f <= 0.0f) {
                this.minRenderPeriodNs = Long.MAX_VALUE;
            } else {
                this.minRenderPeriodNs = (long) (TimeUnit.SECONDS.toNanos(1L) / f);
            }
            if (this.minRenderPeriodNs != j) {
                this.nextFrameTimeNs = System.nanoTime();
            }
        }
    }

    public void addFrameListener(FrameListener frameListener, float f) {
        addFrameListener(frameListener, f, null, false);
    }

    private String averageTimeAsString(long j, int i) {
        if (i <= 0) {
            return "NA";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TimeUnit.NANOSECONDS.toMicros(j / i));
        sb.append(" us");
        return StringBuilderCache.release(sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(EglBase.Context context, int[] iArr) {
        if (context == null) {
            logD("EglBase10.create context");
            this.eglBase = EglBase.CC.createEgl10(iArr);
        } else {
            logD("EglBase.create shared context");
            this.eglBase = EglBase.CC.create(context, iArr);
        }
        this.glClearWorkaround.init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeFrameListener$4(CountDownLatch countDownLatch, FrameListener frameListener) {
        countDownLatch.countDown();
        Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
        while (it.hasNext()) {
            if (it.next().listener == frameListener) {
                it.remove();
            }
        }
    }

    private void notifyCallbacks(RXVideoFrameInterface rXVideoFrameInterface, boolean z) {
        float f;
        float f2;
        if (this.frameListeners.isEmpty()) {
            return;
        }
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        Matrix matrix = this.drawMatrix;
        if (this.mirrorHorizontally) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        if (this.mirrorVertically) {
            f2 = -1.0f;
        } else {
            f2 = 1.0f;
        }
        matrix.preScale(f, f2);
        this.drawMatrix.preScale(1.0f, -1.0f);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        Iterator<FrameListenerAndParams> it = this.frameListeners.iterator();
        while (it.hasNext()) {
            FrameListenerAndParams next = it.next();
            if (z || !next.applyFpsReduction) {
                it.remove();
                int rotatedWidth = (int) (next.scale * rXVideoFrameInterface.getRotatedWidth());
                int rotatedHeight = (int) (next.scale * rXVideoFrameInterface.getRotatedHeight());
                if (rotatedWidth != 0 && rotatedHeight != 0) {
                    this.bitmapTextureFramebuffer.setSize(rotatedWidth, rotatedHeight);
                    GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer.getFrameBufferId());
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer.getTextureId(), 0);
                    glClear(rotatedWidth, rotatedHeight, 16384, 0.0f, 0.0f, 0.0f, 0.0f);
                    this.frameDrawer.drawFrame(rXVideoFrameInterface, next.drawer, this.drawMatrix, 0, 0, rotatedWidth, rotatedHeight);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(rotatedWidth * rotatedHeight * 4);
                    GLES20.glViewport(0, 0, rotatedWidth, rotatedHeight);
                    GLES20.glReadPixels(0, 0, rotatedWidth, rotatedHeight, 6408, 5121, byteBufferAllocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    GlUtil.checkNoGLES2Error("EglRenderer.notifyCallbacks");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rotatedWidth, rotatedHeight, Bitmap.Config.ARGB_8888);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
                    next.listener.onFrame(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                } else {
                    next.listener.onFrame(null);
                }
            }
        }
    }

    public void addFrameListener(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer) {
        addFrameListener(frameListener, f, glDrawer, false);
    }

    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, iArr, glDrawer, false);
    }

    public static class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final RendererCommon.GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener frameListener, float f, RendererCommon.GlDrawer glDrawer, boolean z) {
            this.listener = frameListener;
            this.scale = f;
            this.drawer = glDrawer;
            this.applyFpsReduction = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addFrameListener$3(RendererCommon.GlDrawer glDrawer, FrameListener frameListener, float f, boolean z) {
        if (glDrawer == null) {
            glDrawer = this.drawer;
        }
        this.frameListeners.add(new FrameListenerAndParams(frameListener, f, glDrawer, z));
    }

    public void addFrameListener(final FrameListener frameListener, final float f, final RendererCommon.GlDrawer glDrawer, final boolean z) {
        postToRenderThread(new Runnable() { // from class: X.1HUH
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addFrameListener$3(glDrawer, frameListener, f, z);
            }
        });
    }

    public void clearImage(final float f, final float f2, final float f3, final float f4) {
        synchronized (this.handlerLock) {
            Handler handler = this.renderThreadHandler;
            if (handler == null) {
                return;
            }
            AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: X.1HUU
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$clearImage$6(f, f2, f3, f4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: clearSurfaceOnRenderThread, reason: merged with bridge method [inline-methods] */
    public void lambda$clearImage$6(float f, float f2, float f3, float f4) {
        EglBase eglBase = this.eglBase;
        if (eglBase != null && eglBase.hasSurface()) {
            logD("clearSurface");
            glClear(this.eglBase.surfaceWidth(), this.eglBase.surfaceHeight(), 16384, f, f2, f3, f4);
            this.eglBase.swapBuffers();
        }
    }

    public void init(final EglBase.Context context, final int[] iArr, RendererCommon.GlDrawer glDrawer, boolean z) {
        synchronized (this.handlerLock) {
            if (this.renderThreadHandler == null) {
                logD("Initializing EglRenderer");
                this.drawer = glDrawer;
                this.usePresentationTimeStamp = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.name);
                sb.append("EglRenderer");
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                HandlerWithExceptionCallback handlerWithExceptionCallback = new HandlerWithExceptionCallback(pthreadHandlerThreadV2.getLooper(), new Runnable() { // from class: com.bytedance.realx.video.EglRenderer.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (EglRenderer.this.handlerLock) {
                            EglRenderer.this.renderThreadHandler = null;
                        }
                    }
                });
                QmiHandler.setName2(handlerWithExceptionCallback, "EglRenderer_init_renderThreadHandler");
                HandlerWithExceptionCallback handlerWithExceptionCallback2 = handlerWithExceptionCallback;
                this.renderThreadHandler = handlerWithExceptionCallback2;
                ThreadUtils.invokeAtFrontUninterruptibly(handlerWithExceptionCallback2, new Runnable() { // from class: X.1HUL
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$init$0(context, iArr);
                    }
                });
                this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);
                resetStatistics(System.nanoTime());
                this.renderThreadHandler.postDelayed(this.logStatisticsRunnable, TimeUnit.SECONDS.toMillis(4L));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.name);
                sb2.append("Already initialized");
                throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
        }
    }

    private void glClear(int i, int i2, int i3, float f, float f2, float f3, float f4) {
        if (enableGLWorkaround == GlClearWorkaround.WORKAROUND_STATUS.kStatusUnknown) {
            enableGLWorkaround = GlClearWorkaround.isNeedWorkaround();
        }
        if (enableGLWorkaround == GlClearWorkaround.WORKAROUND_STATUS.kStatusEnable) {
            this.glClearWorkaround.clear(i, i2, i3, f, f2, f3, f4, 1.0f, 8);
        } else {
            GLES20.glClearColor(f, f2, f3, f4);
            GLES20.glClear(16384);
        }
    }
}

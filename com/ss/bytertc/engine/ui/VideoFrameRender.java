package com.ss.bytertc.engine.ui;

import android.graphics.Matrix;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.GlRectDrawer;
import com.bytedance.realx.video.JavaI420Buffer;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.VideoFrame;
import com.bytedance.realx.video.YuvConverter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bytertc.base.media.EglRenderer;
import com.ss.bytertc.engine.adapter.VideoFrameConverter;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.mediaio.CountDownLatchI420Buffer;
import com.ss.bytertc.engine.mediaio.SurfaceEglRender;
import com.ss.bytertc.engine.mediaio.TextureEglRenderer;
import com.ss.bytertc.engine.ui.VideoFrameRender;
import com.ss.bytertc.engine.utils.ByteBufferUtils;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.converter.WebRTCConverter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes48.dex */
public class VideoFrameRender implements View.OnLayoutChangeListener, RendererCommon.RendererEvents, EglRenderer.FirstVideoFrameRenderListener {
    public boolean enableFixedSize;
    public volatile EglRenderer mEglRenderer;
    public boolean mHasReceivedFirstFrame;
    public long mReceiveFirstTimeStampMs;
    public final String mRenderName;
    public volatile Surface mSurface;
    public volatile SurfaceView mSurfaceView;
    public Looper mTextureProcessLooper;
    public volatile TextureView mTextureView;
    public int rotatedFrameHeight;
    public int rotatedFrameWidth;
    public int surfaceHeight;
    public int surfaceWidth;
    public final AtomicBoolean mHasInitAtomic = new AtomicBoolean(false);
    public final AtomicBoolean mHasRenderViewAtomic = new AtomicBoolean(false);
    public final AtomicBoolean mEglSurfaceCreatedAtomic = new AtomicBoolean(false);
    public final Object mRenderLock = new Object();
    public final Object mTextureProcessLock = new Object();
    public final Object mFirstFrameListenerLock = new Object();
    public final ArrayList<FirstVideoFrameRenderListener> mFirstVideoFrameListeners = new ArrayList<>();
    public final VideoFrameConverter frameConverter = new VideoFrameConverter(true);
    public final SurfaceLifecycleCallback mSurfaceLifecycleCallbackCallback = new SurfaceLifecycleCallback() { // from class: com.ss.bytertc.engine.ui.VideoFrameRender.1
        @Override // com.ss.bytertc.engine.ui.VideoFrameRender.SurfaceLifecycleCallback
        public void onCreated() {
            if (!VideoFrameRender.this.mEglSurfaceCreatedAtomic.compareAndSet(false, true)) {
                LogUtil.e("VideoFrameRender", "Already has an another surface created.");
            }
        }

        @Override // com.ss.bytertc.engine.ui.VideoFrameRender.SurfaceLifecycleCallback
        public void onDestroy() {
            if (!VideoFrameRender.this.mHasInitAtomic.get()) {
                VideoFrameRender.this.mEglSurfaceCreatedAtomic.set(false);
            } else {
                if (VideoFrameRender.this.mEglSurfaceCreatedAtomic.compareAndSet(true, false)) {
                    return;
                }
                LogUtil.e("VideoFrameRender", "Already has an another surface destroyed.");
            }
        }
    };

    public interface FirstVideoFrameRenderListener {
        void onFirstVideoFrameRender(int i);
    }

    public interface SurfaceLifecycleCallback {
        void onCreated();

        void onDestroy();
    }

    public static /* synthetic */ void lambda$renderTextureFrame$2() {
    }

    @Override // com.bytedance.realx.video.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
    }

    @Override // com.ss.bytertc.base.media.EglRenderer.FirstVideoFrameRenderListener
    public void onFirstVideoFrameRender() {
        notifyFristRenderCallback();
    }

    public void release() {
        onDispose();
    }

    public void disableFpsReduction() {
        synchronized (this.mRenderLock) {
            if (this.mEglRenderer != null) {
                this.mEglRenderer.disableFpsReduction();
            }
        }
    }

    public void onStart() {
        if (this.mHasRenderViewAtomic.get() && this.mHasInitAtomic.get()) {
            if (this.mTextureView != null) {
                initTextureView();
            } else {
                if (this.mSurfaceView == null) {
                    return;
                }
                initSurfaceView();
            }
        }
    }

    private void initSurfaceView() {
        if (this.mSurfaceView != null && this.mHasInitAtomic.get()) {
            synchronized (this.mRenderLock) {
                if (this.mEglRenderer instanceof SurfaceEglRender) {
                    ((SurfaceEglRender) this.mEglRenderer).bind(this.mSurfaceView);
                    this.mSurfaceView.addOnLayoutChangeListener(this);
                }
            }
        }
    }

    private void notifyFristRenderCallback() {
        synchronized (this.mFirstFrameListenerLock) {
            if (this.mFirstVideoFrameListeners.isEmpty()) {
                return;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.mReceiveFirstTimeStampMs);
            Iterator<FirstVideoFrameRenderListener> it = this.mFirstVideoFrameListeners.iterator();
            while (it.hasNext()) {
                it.next().onFirstVideoFrameRender(iCurrentTimeMillis);
            }
        }
    }

    private void initTextureView() {
        if (this.mTextureView != null && this.mEglRenderer != null && this.mHasInitAtomic.get()) {
            synchronized (this.mRenderLock) {
                if (this.mEglRenderer instanceof TextureEglRenderer) {
                    TextureEglRenderer textureEglRenderer = (TextureEglRenderer) this.mEglRenderer;
                    textureEglRenderer.bind(this.mTextureView, this.mSurfaceLifecycleCallbackCallback);
                    if (this.mTextureView.isShown()) {
                        textureEglRenderer.setLayoutAspectRatio(this.mTextureView.getMeasuredWidth() / this.mTextureView.getMeasuredHeight());
                    }
                    this.mTextureView.addOnLayoutChangeListener(this);
                }
            }
        }
    }

    public void onDispose() {
        if (this.mHasInitAtomic.compareAndSet(true, false)) {
            synchronized (this.mRenderLock) {
                if (this.mEglRenderer != null) {
                    this.mEglRenderer.release();
                    this.mEglRenderer.createEglSurface((Surface) null);
                }
                if (this.mSurfaceView != null) {
                    this.mSurfaceView.removeOnLayoutChangeListener(this);
                } else if (this.mTextureView != null) {
                    this.mTextureView.setSurfaceTextureListener(null);
                    this.mTextureView.removeOnLayoutChangeListener(this);
                }
                this.mEglSurfaceCreatedAtomic.set(false);
            }
            synchronized (this.mFirstFrameListenerLock) {
                this.mFirstVideoFrameListeners.clear();
            }
            return;
        }
        throw new IllegalStateException("Try to dispose an not initialized VideoFrameRender");
    }

    private void updateSurfaceSize() {
        ThreadUtils.checkIsOnMainThread();
        if (this.enableFixedSize && this.rotatedFrameWidth != 0 && this.rotatedFrameHeight != 0 && this.mSurfaceView.getWidth() != 0 && this.mSurfaceView.getHeight() != 0) {
            float width = this.mSurfaceView.getWidth() / this.mSurfaceView.getHeight();
            int i = this.rotatedFrameWidth;
            int i2 = this.rotatedFrameHeight;
            if (i / i2 > width) {
                i = (int) (i2 * width);
            } else {
                i2 = (int) (i / width);
            }
            int iMin = Math.min(this.mSurfaceView.getWidth(), i);
            int iMin2 = Math.min(this.mSurfaceView.getHeight(), i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSurfaceSize. Layout size: ");
            sb.append(this.mSurfaceView.getWidth());
            sb.append("x");
            sb.append(this.mSurfaceView.getHeight());
            sb.append(", frame size: ");
            sb.append(this.rotatedFrameWidth);
            sb.append("x");
            sb.append(this.rotatedFrameHeight);
            sb.append(", requested surface size: ");
            sb.append(iMin);
            sb.append("x");
            sb.append(iMin2);
            sb.append(", old surface size: ");
            sb.append(this.surfaceWidth);
            sb.append("x");
            sb.append(this.surfaceHeight);
            LogUtil.d("VideoFrameRender", StringBuilderCache.release(sb));
            if (iMin != this.surfaceWidth || iMin2 != this.surfaceHeight) {
                this.surfaceWidth = iMin;
                this.surfaceHeight = iMin2;
                this.mSurfaceView.getHolder().setFixedSize(iMin, iMin2);
                return;
            }
            return;
        }
        this.surfaceHeight = 0;
        this.surfaceWidth = 0;
        this.mSurfaceView.getHolder().setSizeFromLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(EglBase.Context context) {
        this.mEglRenderer.init(context, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    public void setEnableHardwareScaler(boolean z) {
        ThreadUtils.checkIsOnMainThread();
        this.enableFixedSize = z;
        if (this.mSurfaceView != null) {
            updateSurfaceSize();
        }
    }

    public void setFristVideoFrameRenderListener(FirstVideoFrameRenderListener firstVideoFrameRenderListener) {
        synchronized (this.mFirstFrameListenerLock) {
            this.mFirstVideoFrameListeners.add(firstVideoFrameRenderListener);
        }
    }

    public void setProcessTextureLopper(Looper looper) {
        synchronized (this.mTextureProcessLock) {
            this.mTextureProcessLooper = looper;
        }
    }

    private void postOrRun(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        }
    }

    public void setFpsReduction(float f) {
        synchronized (this.mRenderLock) {
            if (this.mEglRenderer != null) {
                this.mEglRenderer.setFpsReduction(f);
            }
        }
    }

    public void setMirror(boolean z) {
        synchronized (this.mRenderLock) {
            if (this.mEglRenderer != null) {
                this.mEglRenderer.setMirror(z);
            }
        }
    }

    public void setScalingType(RendererCommon.ScalingType scalingType) {
        synchronized (this.mRenderLock) {
            if (this.mEglRenderer != null) {
                this.mEglRenderer.setRenderModel(scalingType);
            }
        }
    }

    private void onVideoFrame(VideoFrame videoFrame) {
        synchronized (this.mRenderLock) {
            if (this.mEglSurfaceCreatedAtomic.get() && this.mEglRenderer != null) {
                if (!this.mHasReceivedFirstFrame) {
                    this.mReceiveFirstTimeStampMs = System.currentTimeMillis();
                    this.mHasReceivedFirstFrame = true;
                }
                this.mEglRenderer.onFrame(videoFrame);
            }
        }
    }

    private void runOnUIThread(Runnable runnable) {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoFrameRender_runOnUIThread");
        transmitHandler.post(runnable);
    }

    public void consumeVideoFrame(IVideoFrame iVideoFrame) {
        VideoFrame videoFrameConvertByteRGBAFrame2WebrtcI420Frame;
        if (iVideoFrame.bufferType() == VideoBufferType.GL_TEXTURE) {
            videoFrameConvertByteRGBAFrame2WebrtcI420Frame = WebRTCConverter.convertByteTexFrame2WebrtcTexFrame(iVideoFrame, this.mTextureProcessLooper);
        } else if (iVideoFrame.pixelFormat() == VideoPixelFormat.I420) {
            videoFrameConvertByteRGBAFrame2WebrtcI420Frame = WebRTCConverter.convertByteI420Frame2WebrtcI420Frame(iVideoFrame);
        } else if (iVideoFrame.pixelFormat() != VideoPixelFormat.RGBA) {
            return;
        } else {
            videoFrameConvertByteRGBAFrame2WebrtcI420Frame = WebRTCConverter.convertByteRGBAFrame2WebrtcI420Frame(iVideoFrame);
        }
        if (videoFrameConvertByteRGBAFrame2WebrtcI420Frame != null) {
            onVideoFrame(videoFrameConvertByteRGBAFrame2WebrtcI420Frame);
            videoFrameConvertByteRGBAFrame2WebrtcI420Frame.release();
        }
    }

    public VideoFrameRender(String str) {
        this.mRenderName = str;
    }

    public void init(final EglBase.Context context) {
        if (this.mHasInitAtomic.compareAndSet(false, true)) {
            synchronized (this.mRenderLock) {
                if (this.mSurfaceView == null && this.mSurface == null && this.mTextureView == null && this.mEglRenderer == null) {
                    return;
                }
                this.rotatedFrameWidth = 0;
                this.rotatedFrameHeight = 0;
                if (this.mEglRenderer instanceof SurfaceEglRender) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "VideoFrameRender_init");
                    ThreadUtils.invokeAtFrontUninterruptibly(transmitHandler, new Runnable() { // from class: X.1HUo
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$init$0(context);
                        }
                    });
                } else {
                    this.mEglRenderer.init(context, EglBase.CONFIG_PLAIN, new GlRectDrawer());
                }
                return;
            }
        }
        throw new IllegalStateException("Already initialized");
    }

    public void setRenderView(Surface surface) {
        if (!this.mEglSurfaceCreatedAtomic.get() && surface != null && this.mHasRenderViewAtomic.compareAndSet(false, true)) {
            synchronized (this.mRenderLock) {
                this.mSurface = surface;
                new EglRenderer(this.mRenderName).createEglSurface(surface);
            }
            this.mEglSurfaceCreatedAtomic.compareAndSet(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFrameResolutionChanged$1(int i, int i2) {
        this.rotatedFrameWidth = i;
        this.rotatedFrameHeight = i2;
    }

    public void setRenderView(SurfaceView surfaceView, SurfaceHolder.Callback callback) {
        if (!this.mEglSurfaceCreatedAtomic.get() && surfaceView != null && this.mHasRenderViewAtomic.compareAndSet(false, true)) {
            this.mSurfaceView = surfaceView;
            synchronized (this.mRenderLock) {
                SurfaceEglRender surfaceEglRender = new SurfaceEglRender(this.mRenderName);
                surfaceEglRender.setSurfaceHolderCallback(callback);
                surfaceEglRender.setSurfaceLifecycleLisenter(this.mSurfaceLifecycleCallbackCallback);
                this.mEglRenderer = surfaceEglRender;
                this.mEglRenderer.addFristFrameListener(this);
            }
        }
    }

    public void setRenderView(TextureView textureView, TextureView.SurfaceTextureListener surfaceTextureListener) {
        if (!this.mEglSurfaceCreatedAtomic.get() && textureView != null && this.mHasRenderViewAtomic.compareAndSet(false, true)) {
            synchronized (this.mRenderLock) {
                this.mTextureView = textureView;
                TextureEglRenderer textureEglRenderer = new TextureEglRenderer(this.mRenderName);
                textureEglRenderer.setSurfaceTextureListener(surfaceTextureListener);
                this.mEglRenderer = textureEglRenderer;
                this.mEglRenderer.addFristFrameListener(this);
            }
        }
    }

    public static /* synthetic */ void lambda$createYUV$3(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3) {
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer);
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer2);
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer3);
    }

    public static /* synthetic */ void lambda$createYUV$4(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3) {
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer);
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer2);
        ByteBufferUtils.nativeReleaseBuffer(byteBuffer3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0009 A[PHI: r1
      0x0009: PHI (r1v2 int) = (r1v0 int), (r1v3 int) binds: [B:11:0x0014, B:6:0x0007] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.realx.video.RendererCommon.RendererEvents
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFrameResolutionChanged(final int r3, int r4, int r5) {
        /*
            r2 = this;
            r0 = 180(0xb4, float:2.52E-43)
            if (r5 == 0) goto L13
            if (r5 == r0) goto L13
            r1 = r4
        L7:
            if (r5 != r0) goto La
        L9:
            r3 = r4
        La:
            X.1HUq r0 = new X.1HUq
            r0.<init>()
            r2.postOrRun(r0)
            return
        L13:
            r1 = r3
            if (r5 == 0) goto L9
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.ui.VideoFrameRender.onFrameResolutionChanged(int, int, int):void");
    }

    private VideoFrame.Buffer createYUV(byte[] bArr, int i, int i2) {
        if (bArr != null && bArr.length != 0) {
            int i3 = (i + 1) / 2;
            int i4 = i * i2;
            int i5 = ((i2 + 1) / 2) * i3;
            final ByteBuffer byteBufferNativeAllocateBuffer = ByteBufferUtils.nativeAllocateBuffer(i4);
            final ByteBuffer byteBufferNativeAllocateBuffer2 = ByteBufferUtils.nativeAllocateBuffer(i5);
            final ByteBuffer byteBufferNativeAllocateBuffer3 = ByteBufferUtils.nativeAllocateBuffer(i5);
            if (byteBufferNativeAllocateBuffer != null) {
                if (byteBufferNativeAllocateBuffer2 != null && byteBufferNativeAllocateBuffer3 != null) {
                    byteBufferNativeAllocateBuffer.put(bArr, 0, i4);
                    byteBufferNativeAllocateBuffer2.put(bArr, i4, i5);
                    byteBufferNativeAllocateBuffer3.put(bArr, i4 + i5, i5);
                    byteBufferNativeAllocateBuffer.position(0);
                    byteBufferNativeAllocateBuffer2.position(0);
                    byteBufferNativeAllocateBuffer3.position(0);
                    if (this.mEglRenderer instanceof TextureEglRenderer) {
                        return CountDownLatchI420Buffer.wrap(i, i2, byteBufferNativeAllocateBuffer, i, byteBufferNativeAllocateBuffer2, i3, byteBufferNativeAllocateBuffer3, i3, new Runnable() { // from class: X.1HUm
                            @Override // java.lang.Runnable
                            public final void run() {
                                VideoFrameRender.lambda$createYUV$3(byteBufferNativeAllocateBuffer, byteBufferNativeAllocateBuffer2, byteBufferNativeAllocateBuffer3);
                            }
                        });
                    }
                    return JavaI420Buffer.wrap(i, i2, byteBufferNativeAllocateBuffer, i, byteBufferNativeAllocateBuffer2, i3, byteBufferNativeAllocateBuffer3, i3, new Runnable() { // from class: X.1HUn
                        @Override // java.lang.Runnable
                        public final void run() {
                            VideoFrameRender.lambda$createYUV$4(byteBufferNativeAllocateBuffer, byteBufferNativeAllocateBuffer2, byteBufferNativeAllocateBuffer3);
                        }
                    });
                }
                ByteBufferUtils.nativeReleaseBuffer(byteBufferNativeAllocateBuffer);
            }
            if (byteBufferNativeAllocateBuffer2 != null) {
                ByteBufferUtils.nativeReleaseBuffer(byteBufferNativeAllocateBuffer2);
            }
            if (byteBufferNativeAllocateBuffer3 != null) {
                ByteBufferUtils.nativeReleaseBuffer(byteBufferNativeAllocateBuffer3);
            }
        }
        return null;
    }

    private void renderI420Frame(byte[] bArr, int i, int i2, int i3, long j) {
        VideoFrameConverter videoFrameConverter;
        VideoFrame.I420Buffer i420BufferConvertToJavaI420Buffer;
        if (bArr != null && bArr.length > 0 && (videoFrameConverter = this.frameConverter) != null) {
            if (this.mEglRenderer instanceof TextureEglRenderer) {
                i420BufferConvertToJavaI420Buffer = videoFrameConverter.convertToJavaI420Buffer(bArr, i, i2, true);
            } else {
                i420BufferConvertToJavaI420Buffer = videoFrameConverter.convertToJavaI420Buffer(bArr, i, i2, false);
            }
            if (i420BufferConvertToJavaI420Buffer != null) {
                VideoFrame videoFrame = new VideoFrame(i420BufferConvertToJavaI420Buffer, i3, j);
                onVideoFrame(videoFrame);
                videoFrame.release();
            }
        }
    }

    private void renderI420Frame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        VideoFrameConverter videoFrameConverter;
        VideoFrame.I420Buffer i420BufferConvertToJavaI420Buffer;
        if (byteBuffer != null && (videoFrameConverter = this.frameConverter) != null) {
            if (this.mEglRenderer instanceof TextureEglRenderer) {
                i420BufferConvertToJavaI420Buffer = videoFrameConverter.convertToJavaI420Buffer(byteBuffer, i, i2, true);
            } else {
                i420BufferConvertToJavaI420Buffer = videoFrameConverter.convertToJavaI420Buffer(byteBuffer, i, i2, false);
            }
            if (i420BufferConvertToJavaI420Buffer != null) {
                VideoFrame videoFrame = new VideoFrame(i420BufferConvertToJavaI420Buffer, i3, j);
                onVideoFrame(videoFrame);
                videoFrame.release();
            }
        }
    }

    public void consumeByteArrayFrame(byte[] bArr, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (i != VideoPixelFormat.I420.value()) {
            return;
        }
        renderI420Frame(bArr, i2, i3, i4, j);
    }

    public void consumeByteBufferFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, int i2, int i3, int i4, long j) {
        if (i != VideoPixelFormat.I420.value()) {
            return;
        }
        renderI420Frame(byteBuffer, i2, i3, i4, j);
    }

    private void renderTextureFrame(int i, VideoFrame.TextureBuffer.Type type, int i2, int i3, int i4, long j, float[] fArr, Looper looper) {
        Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "VideoFrameRender_renderTextureFrame");
        VideoFrame videoFrame = new VideoFrame(new TextureBufferImpl(i2, i3, type, i, matrixConvertMatrixToAndroidGraphicsMatrix, transmitHandler, new YuvConverter(), new Runnable() { // from class: X.1HUp
            @Override // java.lang.Runnable
            public final void run() {
                VideoFrameRender.lambda$renderTextureFrame$2();
            }
        }), i4, j);
        onVideoFrame(videoFrame);
        videoFrame.release();
    }

    public void consumeTextureFrame(int i, ByteBuffer byteBuffer, int i2, int i3, int i4, int i5, long j, float[] fArr) {
        if (i2 != VideoPixelFormat.I420.value()) {
            return;
        }
        synchronized (this.mTextureProcessLock) {
            if (this.mTextureProcessLooper == null) {
                this.mTextureProcessLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }
            renderTextureFrame(i, VideoFrame.TextureBuffer.Type.RGB, i3, i4, i5, j, fArr, this.mTextureProcessLooper);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ThreadUtils.checkIsOnMainThread();
        synchronized (this.mRenderLock) {
            if (this.mEglRenderer != null) {
                this.mEglRenderer.setLayoutAspectRatio((i3 - i) / (i4 - i2));
            }
            if (this.mSurfaceView != null) {
                updateSurfaceSize();
            }
        }
    }

    public void consumeYUVByteArrayFrame(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, int i3, int i4, int i5, int i6, long j, ByteBuffer byteBuffer) {
        renderI420Frame(this.frameConverter.convertRawYUV2ByteArray(bArr, bArr2, bArr3, i, i2, i3, i4, i5), i4, i5, i6, j);
    }
}

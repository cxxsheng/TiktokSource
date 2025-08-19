package com.ss.bytertc.base.media;

import O.O;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.GlRectDrawer;
import com.bytedance.realx.video.GlUtil;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.TimestampAligner;
import com.bytedance.realx.video.VideoFrame;
import com.bytedance.realx.video.YuvConverter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.Callable;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class SurfaceTextureHelper {
    public static float[] TEX_MATRIX = new float[16];
    public boolean capture2DTexture;
    public final EglBase eglBase;
    public final int frameBufferId;
    public int frameRotation;
    public final GlRectDrawer glRectDrawer;
    public final Handler handler;
    public boolean hasPendingTexture;
    public boolean isQuitting;
    public volatile boolean isTextureInUse;
    public long lastDeliverTime;
    public VideoSink listener;
    public boolean mUsedByCamera;
    public int maxDeliverTimerInternal;
    public final int oesTextureId;
    public VideoSink pendingListener;
    public final Runnable setListenerRunnable;
    public final SurfaceTexture surfaceTexture;
    public int textureHeight;
    public int textureWidth;
    public final Runnable timedDeliverRunnable;
    public final TimestampAligner timestampAligner;
    public final int twoDTextureId;
    public final YuvConverter yuvConverter;

    public Handler getHandler() {
        return this.handler;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public boolean isTextureInUse() {
        return this.isTextureInUse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopListening$1() {
        this.listener = null;
        this.pendingListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispose$5() {
        this.isQuitting = true;
        if (!this.isTextureInUse) {
            release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$returnTextureFrame$4() {
        this.isTextureInUse = false;
        if (this.isQuitting) {
            release();
        } else {
            tryDeliverTextureFrame();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: X.0wcc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$returnTextureFrame$4();
            }
        });
    }

    public void dispose() {
        RXLogging.i("SurfaceTextureHelper", "dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0wcb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dispose$5();
            }
        });
    }

    public void stopListening() {
        RXLogging.i("SurfaceTextureHelper", "stopListening()");
        QmiHandler.removeCallbacks2(this.handler, this.setListenerRunnable);
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0wca
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopListening$1();
            }
        });
    }

    public void updateTexImage() {
        synchronized (EglBase.lock) {
            try {
                this.surfaceTexture.updateTexImage();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.sur10", "utex2im", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.w("SurfaceTextureHelper", O.C("updateTexImage failed, exception: ", e.toString()));
            }
        }
    }

    private void release() {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isTextureInUse && this.isQuitting) {
                this.yuvConverter.release();
                GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
                if (this.capture2DTexture) {
                    GLES20.glDeleteTextures(1, new int[]{this.twoDTextureId}, 0);
                    GLES20.glDeleteFramebuffers(1, new int[]{this.frameBufferId}, 0);
                    this.glRectDrawer.release();
                }
                this.surfaceTexture.release();
                this.eglBase.release();
                ThreadMethodProxy.quit(this.handler.getLooper());
                TimestampAligner timestampAligner = this.timestampAligner;
                if (timestampAligner != null) {
                    timestampAligner.dispose();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Unexpected release.");
        }
        throw new IllegalStateException("Wrong thread.");
    }

    public void tryDeliverTextureFrame() {
        TextureBufferImpl textureBufferImpl;
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isQuitting && this.hasPendingTexture && !this.isTextureInUse && this.listener != null) {
                if (this.textureWidth != 0 && this.textureHeight != 0) {
                    this.isTextureInUse = true;
                    this.hasPendingTexture = false;
                    updateTexImage();
                    float[] fArr = new float[16];
                    if (this.mUsedByCamera) {
                        fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
                    } else {
                        this.surfaceTexture.getTransformMatrix(fArr);
                    }
                    long timestamp = this.surfaceTexture.getTimestamp();
                    TimestampAligner timestampAligner = this.timestampAligner;
                    if (timestampAligner != null) {
                        timestamp = timestampAligner.translateTimestamp(timestamp);
                    }
                    this.lastDeliverTime = System.currentTimeMillis();
                    if (this.capture2DTexture) {
                        GLES20.glBindFramebuffer(36160, this.frameBufferId);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.twoDTextureId, 0);
                        GlRectDrawer glRectDrawer = this.glRectDrawer;
                        int i = this.oesTextureId;
                        float[] fArr2 = TEX_MATRIX;
                        int i2 = this.textureWidth;
                        int i3 = this.textureHeight;
                        glRectDrawer.drawOes(i, fArr2, i2, i3, 0, 0, i2, i3);
                        GLES20.glBindFramebuffer(36160, 0);
                        textureBufferImpl = new TextureBufferImpl(this.textureWidth, this.textureHeight, VideoFrame.TextureBuffer.Type.RGB, this.twoDTextureId, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this.handler, this.yuvConverter, new Runnable() { // from class: X.0wcY
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.returnTextureFrame();
                            }
                        });
                    } else {
                        textureBufferImpl = new TextureBufferImpl(this.textureWidth, this.textureHeight, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this.handler, this.yuvConverter, new Runnable() { // from class: X.0wcY
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.returnTextureFrame();
                            }
                        });
                    }
                    VideoFrame videoFrame = new VideoFrame(textureBufferImpl, this.frameRotation, timestamp);
                    this.listener.onFrame(videoFrame);
                    videoFrame.release();
                    return;
                }
                RXLogging.w("SurfaceTextureHelper", "Texture size has not been set.");
                return;
            }
            return;
        }
        throw new IllegalStateException("Wrong thread.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRotation$3(int i) {
        this.frameRotation = i;
    }

    public void setUsedByCamera(boolean z) {
        this.mUsedByCamera = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(SurfaceTexture surfaceTexture) {
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    public VideoFrame.I420Buffer textureToYuv(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.toI420();
    }

    public void setFrameRotation(final int i) {
        this.handler.post(new Runnable() { // from class: X.0wcX
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setFrameRotation$3(i);
            }
        });
    }

    public void setMinFps(int i) {
        if (i > 0) {
            this.maxDeliverTimerInternal = (int) (1000.0f / i);
        } else {
            this.maxDeliverTimerInternal = 0;
        }
    }

    public void startListening(VideoSink videoSink) {
        if (this.listener == null && this.pendingListener == null) {
            this.pendingListener = videoSink;
            this.handler.post(this.setListenerRunnable);
            this.handler.post(this.timedDeliverRunnable);
            return;
        }
        throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context) {
        return create(str, context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTextureSize$2(int i, int i2) {
        this.textureWidth = i;
        this.textureHeight = i2;
        if (this.capture2DTexture) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.twoDTextureId);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
        }
    }

    public void setTextureSize(final int i, final int i2) {
        if (i > 0) {
            if (i2 > 0) {
                this.surfaceTexture.setDefaultBufferSize(i, i2);
                this.handler.post(new Runnable() { // from class: X.0wcZ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$setTextureSize$2(i, i2);
                    }
                });
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Texture height must be positive, but was ");
                sb.append(i2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Texture width must be positive, but was ");
        sb2.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, onFrameAvailableListener, handler);
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context, boolean z) {
        return create(str, context, z, false);
    }

    public static SurfaceTextureHelper create(final String str, final EglBase.Context context, final boolean z, final boolean z2) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(str);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "SurfaceTextureHelper_create_handler");
        return (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(transmitHandler, new Callable<SurfaceTextureHelper>() { // from class: com.ss.bytertc.base.media.SurfaceTextureHelper.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SurfaceTextureHelper call() {
                try {
                    return new SurfaceTextureHelper(context, transmitHandler, z, z2);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.SurfaceTextureHelper$1", "cal", "java/lang/RuntimeException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" create failure");
                    RXLogging.e("SurfaceTextureHelper", StringBuilderCache.release(sb), e);
                    return null;
                }
            }
        });
    }

    public SurfaceTextureHelper(EglBase.Context context, Handler handler, boolean z, boolean z2) {
        TimestampAligner timestampAligner;
        this.yuvConverter = new YuvConverter();
        this.capture2DTexture = false;
        this.mUsedByCamera = false;
        this.setListenerRunnable = new Runnable() { // from class: com.ss.bytertc.base.media.SurfaceTextureHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Setting listener to ");
                sb.append(SurfaceTextureHelper.this.pendingListener);
                RXLogging.i("SurfaceTextureHelper", StringBuilderCache.release(sb));
                SurfaceTextureHelper surfaceTextureHelper = SurfaceTextureHelper.this;
                surfaceTextureHelper.listener = surfaceTextureHelper.pendingListener;
                surfaceTextureHelper.pendingListener = null;
                if (surfaceTextureHelper.hasPendingTexture) {
                    surfaceTextureHelper.updateTexImage();
                    SurfaceTextureHelper.this.hasPendingTexture = false;
                }
            }
        };
        this.lastDeliverTime = 0L;
        this.maxDeliverTimerInternal = -1;
        this.timedDeliverRunnable = new Runnable() { // from class: com.ss.bytertc.base.media.SurfaceTextureHelper.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SurfaceTextureHelper surfaceTextureHelper = SurfaceTextureHelper.this;
                if (surfaceTextureHelper.maxDeliverTimerInternal > 0 && surfaceTextureHelper.handler != null && surfaceTextureHelper.listener != null) {
                    if (!surfaceTextureHelper.hasPendingTexture) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SurfaceTextureHelper surfaceTextureHelper2 = SurfaceTextureHelper.this;
                        if (jCurrentTimeMillis - surfaceTextureHelper2.lastDeliverTime >= surfaceTextureHelper2.maxDeliverTimerInternal) {
                            surfaceTextureHelper2.hasPendingTexture = true;
                            surfaceTextureHelper2.tryDeliverTextureFrame();
                        }
                    }
                    long j = SurfaceTextureHelper.this.maxDeliverTimerInternal;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    SurfaceTextureHelper surfaceTextureHelper3 = SurfaceTextureHelper.this;
                    long j2 = j - (jCurrentTimeMillis2 - surfaceTextureHelper3.lastDeliverTime);
                    Handler handler2 = surfaceTextureHelper3.handler;
                    if (j2 < 0) {
                        j2 = surfaceTextureHelper3.maxDeliverTimerInternal;
                    }
                    handler2.postDelayed(this, j2);
                }
            }
        };
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            this.handler = handler;
            if (z) {
                timestampAligner = new TimestampAligner();
            } else {
                timestampAligner = null;
            }
            this.timestampAligner = timestampAligner;
            this.capture2DTexture = z2;
            EglBase eglBaseCreate = EglBase.CC.create(context, EglBase.CONFIG_PIXEL_BUFFER);
            this.eglBase = eglBaseCreate;
            try {
                eglBaseCreate.createDummyPbufferSurface();
                eglBaseCreate.makeCurrent();
                if (z2) {
                    this.glRectDrawer = new GlRectDrawer();
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    this.frameBufferId = iArr[0];
                    Matrix.setIdentityM(TEX_MATRIX, 0);
                    this.twoDTextureId = GlUtil.generateTexture(3553);
                } else {
                    this.glRectDrawer = null;
                    this.frameBufferId = 0;
                    this.twoDTextureId = 0;
                }
                int iGenerateTexture = GlUtil.generateTexture(36197);
                this.oesTextureId = iGenerateTexture;
                SurfaceTexture surfaceTexture = new SurfaceTexture(iGenerateTexture);
                this.surfaceTexture = surfaceTexture;
                setOnFrameAvailableListener(surfaceTexture, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0wcW
                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                        this.a.lambda$new$0(surfaceTexture2);
                    }
                }, handler);
                return;
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.sur10", "<i", "java/lang/RuntimeException", ProfileManager.VERSION);
                this.eglBase.release();
                ThreadMethodProxy.quit(handler.getLooper());
                throw e;
            }
        }
        throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
    }
}

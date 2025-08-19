package com.bytedance.codecx.video;

import O.O;
import X.C1HVF;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.base.ThreadUtils;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.codecx.video.memory.NativeCodecXOpenGLMemory;
import com.bytedance.codecx.video.memory.NativeCodecXVideoFrame;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class SurfaceTextureHelper {
    public static float[] TEX_MATRIX = new float[16];
    public boolean capture2DTexture;
    public final EglBase eglBase;
    public boolean enableOutsideControlTextureMemory;
    public boolean enableTextureMemoryReuse;
    public final int frameBufferId;
    public int frameRotation;
    public Object frameSyncObject;
    public final GlRectDrawer glRectDrawer;
    public final Handler handler;
    public boolean hasPendingTexture;
    public boolean isAvaliable;
    public boolean isQuitting;
    public volatile boolean isTextureInUse;
    public long lastBindTimestamp;
    public long lastDeliverTime;
    public VideoSink listener;
    public int maxDeliverTimerInternal;
    public NativeCodecXOpenGLMemory memory;
    public boolean needTextureScale;
    public int oesTextureId;
    public VideoSink pendingListener;
    public int prevOesTextureId;
    public int prevTextureHeight;
    public int prevTextureWidth;
    public int scaleTextureHeight;
    public int scaleTextureWidth;
    public final Runnable setListenerRunnable;
    public final SurfaceTexture surfaceTexture;
    public int textureHeight;
    public int textureWidth;
    public final Runnable timedDeliverRunnable;
    public final CodecXTimestampAligner timestampAligner;
    public final int twoDTextureId;
    public boolean useAgfx;
    public CodecXVideoFrameHelperInterface videoFrameHelperOpenGL;

    public static SurfaceTextureHelper createWithAGFX(String str, boolean z) {
        return null;
    }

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
    public void returnTextureFrame() {
        this.handler.post(new Runnable() { // from class: X.1HVG
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$returnTextureFrame$4();
            }
        });
    }

    public float[] getTexMatrix() {
        float[] fArr = new float[16];
        this.surfaceTexture.getTransformMatrix(fArr);
        return fArr;
    }

    public boolean isAvaliable() {
        boolean z;
        synchronized (this.frameSyncObject) {
            z = this.isAvaliable;
        }
        return z;
    }

    private void bind() {
        if (this.useAgfx) {
            CodecXGPUCacheCtrl.getInstance().bind();
            this.lastBindTimestamp = System.currentTimeMillis();
        }
    }

    public void dispose() {
        CodecXLogging.i("SurfaceTextureHelper", "dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.1HVB
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dispose$5();
            }
        });
    }

    public void stopListening() {
        CodecXLogging.i("SurfaceTextureHelper", "stopListening()");
        QmiHandler.removeCallbacks2(this.handler, this.setListenerRunnable);
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.1HVE
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stopListening$1();
            }
        });
    }

    public void updateTexImage() {
        synchronized (EglBase.lock) {
            this.surfaceTexture.updateTexImage();
        }
        synchronized (this.frameSyncObject) {
            this.isAvaliable = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dispose$5() {
        this.isQuitting = true;
        if (!this.isTextureInUse) {
            if (this.enableTextureMemoryReuse && !this.capture2DTexture && !this.useAgfx && this.memory != null) {
                CodecXLogging.i("SurfaceTextureHelper", "memory.release() in dispose()");
                this.memory.release();
            } else {
                release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$returnTextureFrame$4() {
        if (this.useAgfx) {
            this.surfaceTexture.detachFromGLContext();
            this.oesTextureId = 0;
            unbind();
        }
        this.isTextureInUse = false;
        if (this.isQuitting) {
            release();
        } else {
            if (this.enableOutsideControlTextureMemory) {
                return;
            }
            tryDeliverTextureFrame();
        }
    }

    private void unbind() {
        if (this.useAgfx) {
            CodecXGPUCacheCtrl.getInstance().unbind();
            if (this.lastBindTimestamp == 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastBindTimestamp > 1000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AGFX bind time: ");
                sb.append(jCurrentTimeMillis - this.lastBindTimestamp);
                CodecXLogging.w("SurfaceTextureHelper", StringBuilderCache.release(sb));
            }
            this.lastBindTimestamp = 0L;
        }
    }

    private void release() {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isTextureInUse && this.isQuitting) {
                bind();
                int i = this.oesTextureId;
                if (i != 0) {
                    GLES20.glDeleteTextures(1, new int[]{i}, 0);
                    this.oesTextureId = 0;
                }
                if (this.capture2DTexture) {
                    GLES20.glDeleteTextures(1, new int[]{this.twoDTextureId}, 0);
                    GLES20.glDeleteFramebuffers(1, new int[]{this.frameBufferId}, 0);
                    this.glRectDrawer.release();
                }
                this.surfaceTexture.release();
                EglBase eglBase = this.eglBase;
                if (eglBase != null) {
                    eglBase.release();
                }
                unbind();
                CodecXVideoFrameHelperInterface codecXVideoFrameHelperInterface = this.videoFrameHelperOpenGL;
                if (codecXVideoFrameHelperInterface != null) {
                    codecXVideoFrameHelperInterface.release();
                    this.videoFrameHelperOpenGL = null;
                }
                ThreadMethodProxy.quit(this.handler.getLooper());
                CodecXTimestampAligner codecXTimestampAligner = this.timestampAligner;
                if (codecXTimestampAligner != null) {
                    codecXTimestampAligner.dispose();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Unexpected release.");
        }
        throw new IllegalStateException("Wrong thread.");
    }

    public void tryDeliverTextureFrame() {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isQuitting && this.hasPendingTexture && !this.isTextureInUse && this.listener != null) {
                if (this.textureWidth != 0 && this.textureHeight != 0) {
                    if (this.useAgfx) {
                        bind();
                        int iGenerateTexture = GlUtil.generateTexture(36197);
                        this.oesTextureId = iGenerateTexture;
                        this.surfaceTexture.attachToGLContext(iGenerateTexture);
                    }
                    this.isTextureInUse = true;
                    int i = 0;
                    this.hasPendingTexture = false;
                    try {
                        updateTexImage();
                        float[] fArr = new float[16];
                        this.surfaceTexture.getTransformMatrix(fArr);
                        long timestamp = this.surfaceTexture.getTimestamp();
                        CodecXTimestampAligner codecXTimestampAligner = this.timestampAligner;
                        if (codecXTimestampAligner != null) {
                            timestamp = codecXTimestampAligner.translateTimestamp(timestamp);
                        }
                        this.lastDeliverTime = System.currentTimeMillis();
                        CodecXVideoScaleFilter codecXVideoScaleFilter = CodecXVideoScaleFilter.kOpenGLOrigin;
                        if (!this.needTextureScale) {
                            this.scaleTextureWidth = this.textureWidth;
                            this.scaleTextureHeight = this.textureHeight;
                        } else {
                            codecXVideoScaleFilter = CodecXVideoScaleFilter.kOpenGLBicubic;
                        }
                        if (this.capture2DTexture) {
                            GLES20.glBindFramebuffer(36160, this.frameBufferId);
                            GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.twoDTextureId, 0);
                            if (this.needTextureScale) {
                                GlRectDrawer glRectDrawer = this.glRectDrawer;
                                int i2 = this.oesTextureId;
                                float[] fArr2 = TEX_MATRIX;
                                int i3 = this.textureWidth;
                                int i4 = this.textureHeight;
                                glRectDrawer.drawOes(i2, fArr2, i3, i4, 0, 0, i3, i4, FilterType.Bicubic, this.scaleTextureWidth, this.scaleTextureHeight);
                            } else {
                                GlRectDrawer glRectDrawer2 = this.glRectDrawer;
                                int i5 = this.oesTextureId;
                                float[] fArr3 = TEX_MATRIX;
                                int i6 = this.textureWidth;
                                int i7 = this.textureHeight;
                                i = 0;
                                glRectDrawer2.drawOes(i5, fArr3, i6, i7, 0, 0, i6, i7);
                            }
                            GLES20.glBindFramebuffer(36160, i);
                            this.memory = NativeCodecXOpenGLMemory.createCodecXOpenGLMemory(this.scaleTextureWidth, this.scaleTextureHeight, this.textureWidth, this.textureHeight, this.twoDTextureId, CodecXPixelFormat.kTexture2D, fArr, EGL14.eglGetCurrentContext(), codecXVideoScaleFilter, CodecXVideoRotation.fromId(this.frameRotation), new C1HVF(this));
                        } else if (this.enableTextureMemoryReuse && !this.useAgfx) {
                            NativeCodecXOpenGLMemory nativeCodecXOpenGLMemory = this.memory;
                            if (nativeCodecXOpenGLMemory == null || this.oesTextureId != this.prevOesTextureId || this.textureWidth != this.prevTextureWidth || this.textureHeight != this.prevTextureHeight) {
                                this.prevOesTextureId = this.oesTextureId;
                                this.prevTextureWidth = this.textureWidth;
                                this.prevTextureHeight = this.textureHeight;
                                if (nativeCodecXOpenGLMemory != null) {
                                    CodecXLogging.i("SurfaceTextureHelper", "memory.release() in tryDeliverTextureFrame");
                                    this.memory.release();
                                }
                                this.memory = NativeCodecXOpenGLMemory.createCodecXOpenGLMemory(this.scaleTextureWidth, this.scaleTextureHeight, this.textureWidth, this.textureHeight, this.oesTextureId, CodecXPixelFormat.kTextureOES, fArr, EGL14.eglGetCurrentContext(), codecXVideoScaleFilter, CodecXVideoRotation.fromId(this.frameRotation), new C1HVF(this));
                            }
                        } else {
                            this.memory = NativeCodecXOpenGLMemory.createCodecXOpenGLMemory(this.scaleTextureWidth, this.scaleTextureHeight, this.textureWidth, this.textureHeight, this.oesTextureId, CodecXPixelFormat.kTextureOES, fArr, EGL14.eglGetCurrentContext(), codecXVideoScaleFilter, CodecXVideoRotation.fromId(this.frameRotation), new C1HVF(this));
                        }
                        NativeCodecXVideoFrame nativeCodecXVideoFrameCreateCodecXVideoFrame = NativeCodecXVideoFrame.createCodecXVideoFrame(this.memory, this.videoFrameHelperOpenGL, timestamp, (ByteBuffer) null, CodecXColorSpace.kYCbCrBT601LimitedRange);
                        this.listener.onFrame(nativeCodecXVideoFrameCreateCodecXVideoFrame);
                        if (this.enableTextureMemoryReuse && !this.capture2DTexture && !this.useAgfx) {
                            returnTextureFrame();
                        } else {
                            this.memory.release();
                        }
                        nativeCodecXVideoFrameCreateCodecXVideoFrame.release();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.codecx.vi.sur10", "tryDeliverTextureFrame", "java/lang/Exception", ProfileManager.VERSION);
                        CodecXLogging.e("SurfaceTextureHelper", " updateTexImage failure", e);
                        this.isTextureInUse = false;
                        this.hasPendingTexture = true;
                        return;
                    }
                }
                CodecXLogging.w("SurfaceTextureHelper", "Texture size has not been set.");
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

    public void setEnableOutsideControlTextureMemory(boolean z) {
        this.enableOutsideControlTextureMemory = z;
    }

    public static SurfaceTextureHelper createWithAGFX(String str) {
        return createWithAGFX(str, false);
    }

    public void setFrameRotation(final int i) {
        this.handler.post(new Runnable() { // from class: X.1HVD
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(SurfaceTexture surfaceTexture) {
        if (this.enableOutsideControlTextureMemory) {
            synchronized (this.frameSyncObject) {
                this.isAvaliable = true;
                this.frameSyncObject.notifyAll();
            }
            return;
        }
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    public void setTextureMemoryReuse(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableTextureMemReuse is: ");
        sb.append(z);
        CodecXLogging.i("SurfaceTextureHelper", StringBuilderCache.release(sb));
        this.enableTextureMemoryReuse = z;
    }

    public void startListening(VideoSink videoSink) {
        if (this.listener == null && this.pendingListener == null) {
            this.pendingListener = videoSink;
            this.handler.post(this.setListenerRunnable);
            if (!this.enableOutsideControlTextureMemory) {
                this.handler.post(this.timedDeliverRunnable);
                return;
            }
            return;
        }
        throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
    }

    public boolean updateTexImageAndWait(int i) {
        synchronized (this.frameSyncObject) {
            while (!this.isAvaliable) {
                try {
                    this.frameSyncObject.wait(i);
                    if (!this.isAvaliable) {
                        return false;
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.sur10", "updateTexImageAndWait", "java/lang/InterruptedException", ProfileManager.VERSION);
                    new StringBuilder();
                    CodecXLogging.e("SurfaceTextureHelper", O.C("updateTexImage exception: ", e.getMessage()));
                    return false;
                }
            }
            synchronized (EglBase.lock) {
                this.surfaceTexture.updateTexImage();
            }
            this.isAvaliable = false;
            return true;
        }
    }

    public void onFrame(CodecXMediaCodecTextureBufferHelper codecXMediaCodecTextureBufferHelper) {
        NativeCodecXOpenGLMemory nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory;
        if (this.textureHeight > 0 && this.textureWidth > 0) {
            long timestamp = this.surfaceTexture.getTimestamp();
            float[] fArr = new float[16];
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
                int i4 = this.textureWidth;
                int i5 = this.textureHeight;
                nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory = NativeCodecXOpenGLMemory.createCodecXOpenGLMemory(i4, i5, i4, i5, this.twoDTextureId, CodecXPixelFormat.kTexture2D, fArr, this.eglBase.getEglBaseContext().getEgl14Context(), CodecXVideoScaleFilter.kOpenGLOrigin, CodecXVideoRotation.fromId(this.frameRotation), new C1HVF(this));
            } else {
                int i6 = this.textureWidth;
                int i7 = this.textureHeight;
                nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory = NativeCodecXOpenGLMemory.createCodecXOpenGLMemory(i6, i7, i6, i7, this.oesTextureId, CodecXPixelFormat.kTextureOES, fArr, this.eglBase.getEglBaseContext().getEgl14Context(), CodecXVideoScaleFilter.kOpenGLOrigin, CodecXVideoRotation.fromId(this.frameRotation), new C1HVF(this));
            }
            codecXMediaCodecTextureBufferHelper.setSurfaceTextureHelper(this);
            nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory.setRenderHelper(codecXMediaCodecTextureBufferHelper);
            NativeCodecXVideoFrame nativeCodecXVideoFrameCreateCodecXVideoFrame = NativeCodecXVideoFrame.createCodecXVideoFrame(nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory, this.videoFrameHelperOpenGL, timestamp, (ByteBuffer) null, CodecXColorSpace.kYCbCrBT601LimitedRange);
            this.listener.onFrame(nativeCodecXVideoFrameCreateCodecXVideoFrame);
            nativeCodecXOpenGLMemoryCreateCodecXOpenGLMemory.release();
            nativeCodecXVideoFrameCreateCodecXVideoFrame.release();
            return;
        }
        codecXMediaCodecTextureBufferHelper.runTask(false);
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context) {
        return create(str, context, false, false, false);
    }

    public void setTextureSize(int i, int i2) {
        setTextureSize(i, i2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTextureSize$2(int i, int i2) {
        this.textureWidth = i;
        this.textureHeight = i2;
        if (this.capture2DTexture) {
            bind();
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.twoDTextureId);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
            unbind();
        }
    }

    public static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, onFrameAvailableListener, handler);
    }

    public void setScaleTextureSize(boolean z, int i, int i2) {
        this.needTextureScale = z;
        this.scaleTextureWidth = i;
        this.scaleTextureHeight = i2;
    }

    public static SurfaceTextureHelper create(String str, EglBase.Context context, boolean z) {
        return create(str, context, z, false, false);
    }

    public void setTextureSize(final int i, final int i2, boolean z) {
        if (z && i == this.textureWidth && i2 == this.textureHeight) {
            return;
        }
        if (i > 0) {
            if (i2 > 0) {
                this.surfaceTexture.setDefaultBufferSize(i, i2);
                this.handler.post(new Runnable() { // from class: X.1HVC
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

    public static SurfaceTextureHelper create(final String str, final EglBase.Context context, final boolean z, final boolean z2, final boolean z3) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(str);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "SurfaceTextureHelper_create_handler");
        return (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(transmitHandler, new Callable<SurfaceTextureHelper>() { // from class: com.bytedance.codecx.video.SurfaceTextureHelper.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SurfaceTextureHelper call() {
                try {
                    return new SurfaceTextureHelper(context, transmitHandler, z, z2, z3);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.SurfaceTextureHelper$1", "cal", "java/lang/RuntimeException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" create failure");
                    CodecXLogging.e("SurfaceTextureHelper", StringBuilderCache.release(sb), e);
                    return null;
                }
            }
        });
    }

    public SurfaceTextureHelper(EglBase.Context context, Handler handler, boolean z, boolean z2, boolean z3) {
        CodecXTimestampAligner codecXTimestampAligner;
        this.frameSyncObject = new Object();
        this.isAvaliable = false;
        this.setListenerRunnable = new Runnable() { // from class: com.bytedance.codecx.video.SurfaceTextureHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Setting listener to ");
                sb.append(SurfaceTextureHelper.this.pendingListener);
                CodecXLogging.i("SurfaceTextureHelper", StringBuilderCache.release(sb));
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
        this.timedDeliverRunnable = new Runnable() { // from class: com.bytedance.codecx.video.SurfaceTextureHelper.3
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
                            if (!surfaceTextureHelper2.enableOutsideControlTextureMemory) {
                                surfaceTextureHelper2.tryDeliverTextureFrame();
                            }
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
            if (!z3) {
                this.handler = handler;
                if (z) {
                    codecXTimestampAligner = new CodecXTimestampAligner();
                } else {
                    codecXTimestampAligner = null;
                }
                this.timestampAligner = codecXTimestampAligner;
                this.capture2DTexture = z2;
                this.useAgfx = z3;
                EglBase eglBaseCreate = EglBase.CC.create(context, EglBase.CC.getEGLConfig(EglBase.EglVersion.getPreferredEglVersion(), EglBase.Config.CONFIG_PIXEL_BUFFER));
                this.eglBase = eglBaseCreate;
                this.videoFrameHelperOpenGL = CodecXVideoFrameHelper.createCodecXVideoFrameHelperOpenGL(eglBaseCreate.getEglBaseContext().getEgl14Context());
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
                    this.oesTextureId = GlUtil.generateTexture(36197);
                    SurfaceTexture surfaceTexture = new SurfaceTexture(this.oesTextureId);
                    this.surfaceTexture = surfaceTexture;
                    setOnFrameAvailableListener(surfaceTexture, new SurfaceTexture.OnFrameAvailableListener() { // from class: X.1HV6
                        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                        public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                            this.a.lambda$new$0(surfaceTexture2);
                        }
                    }, handler);
                    return;
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.codecx.vi.sur10", "<i", "java/lang/RuntimeException", ProfileManager.VERSION);
                    this.eglBase.release();
                    ThreadMethodProxy.quit(handler.getLooper());
                    throw e;
                }
            }
            throw new IllegalStateException("non agfx package not support SurfaceTextureHelper with AGFX");
        }
        throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
    }
}

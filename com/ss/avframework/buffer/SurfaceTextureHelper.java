package com.ss.avframework.buffer;

import X.InterfaceC627850OdA;
import Y.ACallableS402S0100000_15;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import java.nio.ByteBuffer;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class SurfaceTextureHelper {
    public static boolean syncBooleanOptimized;
    public final Handler handler;
    public boolean hasPendingTexture;
    public boolean isQuitting;
    public volatile boolean isTextureInUse;
    public InterfaceC627850OdA listener;
    public final int oesTextureId;
    public SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener;
    public InterfaceC627850OdA pendingListener;
    public final Runnable setListenerRunnable;
    public final SurfaceTexture surfaceTexture;
    public YuvConverter yuvConverter;

    public void handlerExit() {
    }

    public Handler getHandler() {
        return this.handler;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public int getTextureId() {
        return this.oesTextureId;
    }

    public boolean isTextureInUse() {
        return this.isTextureInUse;
    }

    public void returnTextureFrame() {
        returnTextureFrame(false);
    }

    public void updateTexImage() {
        this.surfaceTexture.updateTexImage();
    }

    public void dispose() {
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0OdH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceTextureHelper surfaceTextureHelper = this.a;
                surfaceTextureHelper.isQuitting = true;
                if (!surfaceTextureHelper.isTextureInUse) {
                    this.a.release();
                }
            }
        });
    }

    public void stopListening() {
        QmiHandler.removeCallbacks2(this.handler, this.setListenerRunnable);
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0OdG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceTextureHelper surfaceTextureHelper = this.a;
                surfaceTextureHelper.listener = null;
                surfaceTextureHelper.pendingListener = null;
            }
        });
    }

    public void insertTextureFrameIfNeed() {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isQuitting && !this.isTextureInUse && this.listener != null) {
                this.isTextureInUse = true;
                this.hasPendingTexture = false;
                long jCurrentTimeMillis = System.currentTimeMillis() * 1000 * 1000;
                float[] fArr = new float[16];
                this.surfaceTexture.getTransformMatrix(fArr);
                this.listener.onTextureFrameAvailable(this.oesTextureId, fArr, jCurrentTimeMillis);
                return;
            }
            return;
        }
        throw new IllegalStateException("Wrong thread.");
    }

    public void release() {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isTextureInUse && this.isQuitting) {
                YuvConverter yuvConverter = this.yuvConverter;
                if (yuvConverter != null) {
                    yuvConverter.release();
                }
                GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
                this.surfaceTexture.release();
                handlerExit();
                return;
            }
            throw new IllegalStateException("Unexpected release.");
        }
        throw new IllegalStateException("Wrong thread.");
    }

    public static void setSyncBooleanOptimized(boolean z) {
        syncBooleanOptimized = z;
    }

    public SurfaceTextureHelper(Handler handler) {
        this(handler, false);
    }

    public void returnTextureFrame(final boolean z) {
        this.handler.post(new Runnable() { // from class: X.0OdE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.isTextureInUse = false;
                SurfaceTextureHelper surfaceTextureHelper = this.b;
                if (surfaceTextureHelper.isQuitting) {
                    surfaceTextureHelper.release();
                } else {
                    surfaceTextureHelper.tryDeliverTextureFrame(z);
                }
            }
        });
    }

    public void startListening(InterfaceC627850OdA interfaceC627850OdA) {
        if (this.listener == null && this.pendingListener == null) {
            this.pendingListener = interfaceC627850OdA;
            this.handler.post(this.setListenerRunnable);
            return;
        }
        throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
    }

    public VideoFrame.I420Buffer textureToYuv(final VideoFrame.TextureBuffer textureBuffer) {
        final VideoFrame.I420Buffer[] i420BufferArr = new VideoFrame.I420Buffer[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0OaJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceTextureHelper surfaceTextureHelper = this.c;
                if (surfaceTextureHelper.yuvConverter == null) {
                    surfaceTextureHelper.yuvConverter = new YuvConverter();
                }
                i420BufferArr[0] = this.c.yuvConverter.convert(textureBuffer);
            }
        });
        return i420BufferArr[0];
    }

    public static SurfaceTextureHelper create(String str) {
        GLThread gLThread = new GLThread(str);
        ThreadMethodProxy.start(gLThread);
        TransmitHandler transmitHandler = new TransmitHandler(gLThread.getLooper());
        QmiHandler.setName2(transmitHandler, "SurfaceTextureHelper_create_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        return (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(transmitHandler2, new ACallableS402S0100000_15(transmitHandler2, 2));
    }

    public void tryDeliverTextureFrame(boolean z) {
        if (ThreadMethodProxy.getLooperThread(this.handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            if (!this.isQuitting && this.hasPendingTexture && !this.isTextureInUse && this.listener != null) {
                this.isTextureInUse = !z;
                this.hasPendingTexture = false;
                updateTexImage();
                if (!z) {
                    long jCurrentTimeMillis = System.currentTimeMillis() * 1000 * 1000;
                    float[] fArr = new float[16];
                    this.surfaceTexture.getTransformMatrix(fArr);
                    this.listener.onTextureFrameAvailable(this.oesTextureId, fArr, jCurrentTimeMillis);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Wrong thread.");
    }

    public SurfaceTextureHelper(Handler handler, boolean z) {
        this.setListenerRunnable = new Runnable() { // from class: X.0OdD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SurfaceTextureHelper surfaceTextureHelper = this.a;
                surfaceTextureHelper.listener = surfaceTextureHelper.pendingListener;
                surfaceTextureHelper.pendingListener = null;
                if (surfaceTextureHelper.hasPendingTexture) {
                    surfaceTextureHelper.updateTexImage();
                    this.a.hasPendingTexture = false;
                }
            }
        };
        this.onFrameAvailableListener = new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0OdF
            public DelegateOnFrameAvailableListener _d_p;

            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                SurfaceTextureHelper surfaceTextureHelper = this.a;
                surfaceTextureHelper.hasPendingTexture = true;
                surfaceTextureHelper.tryDeliverTextureFrame(false);
            }
        };
        if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
            this.handler = handler;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Using finalizeCheck ");
            sb.append(z);
            AVLog.iow("SurfaceTextureHelper", StringBuilderCache.release(sb));
            final int iGenerateTexture = GlUtil.generateTexture(36197);
            this.oesTextureId = iGenerateTexture;
            if (z) {
                this.surfaceTexture = new SurfaceTexture(iGenerateTexture) { // from class: X.0OdC
                    public Boolean LIZ = Boolean.FALSE;
                    public final Object LIZIZ = new Object();

                    @Override // android.graphics.SurfaceTexture
                    public final void finalize() {
                        if (this.LIZ.booleanValue()) {
                            return;
                        }
                        if (SurfaceTextureHelper.syncBooleanOptimized) {
                            synchronized (this.LIZIZ) {
                                if (this.LIZ.booleanValue()) {
                                    return;
                                }
                                this.LIZ = Boolean.TRUE;
                                super.finalize();
                                return;
                            }
                        }
                        synchronized (this.LIZ) {
                            if (this.LIZ.booleanValue()) {
                                return;
                            }
                            this.LIZ = Boolean.TRUE;
                            super.finalize();
                        }
                    }

                    @Override // android.graphics.SurfaceTexture
                    public final void release() {
                        if (this.LIZ.booleanValue()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("BUG, texture already finalized.");
                            sb2.append(this);
                            AVLog.ioe("SurfaceTextureHelper", StringBuilderCache.release(sb2));
                            return;
                        }
                        if (SurfaceTextureHelper.syncBooleanOptimized) {
                            synchronized (this.LIZIZ) {
                                if (this.LIZ.booleanValue()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("BUG, texture already finalized.");
                                    sb3.append(this);
                                    AVLog.ioe("SurfaceTextureHelper", StringBuilderCache.release(sb3));
                                    return;
                                }
                                super.release();
                                return;
                            }
                        }
                        synchronized (this.LIZ) {
                            if (this.LIZ.booleanValue()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("BUG, texture already finalized.");
                                sb4.append(this);
                                AVLog.ioe("SurfaceTextureHelper", StringBuilderCache.release(sb4));
                                return;
                            }
                            super.release();
                        }
                    }
                };
            } else {
                this.surfaceTexture = new SurfaceTexture(iGenerateTexture);
            }
            setOnFrameAvailableListener(this.surfaceTexture, this.onFrameAvailableListener, handler);
            return;
        }
        throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
    }

    public static void setOnFrameAvailableListener(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, Handler handler) {
        TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, onFrameAvailableListener, handler);
    }

    public VideoFrame.TextureBuffer createTextureBuffer(int i, int i2, Matrix matrix) {
        return new TextureBufferImpl(i, i2, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, matrix, this, new Runnable() { // from class: X.0OdI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.returnTextureFrame();
            }
        });
    }

    public void textureToYUV(final ByteBuffer byteBuffer, final int i, final int i2, final int i3, final int i4, final float[] fArr) {
        if (i4 == this.oesTextureId) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Runnable() { // from class: X.0OaK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceTextureHelper surfaceTextureHelper = this.g;
                    if (surfaceTextureHelper.yuvConverter == null) {
                        surfaceTextureHelper.yuvConverter = new YuvConverter();
                    }
                    this.g.yuvConverter.convert(byteBuffer, i, i2, i3, i4, fArr);
                }
            });
            return;
        }
        throw new IllegalStateException("textureToByteBuffer called with unexpected textureId");
    }
}

package com.ss.avframework.opengl;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ScopeMonitor;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class GLRenderVideoSink extends RenderVideoSink implements SurfaceHolder.Callback, View.OnLayoutChangeListener {
    public AsyncContext _async_context;
    public boolean mCanDrawer;
    public final boolean mEnableFixedSize;
    public boolean mEnableMixerInitOpt;
    public int mFixedHeight;
    public int mFixedWidth;
    public int mFrameHeight;
    public boolean mFrameSizeChanged;
    public int mFrameWidth;
    public GLRenderer mGLRenderer;
    public GLThread mGLThread;
    public Handler mHandler;
    public boolean mNeedReportFirstRender;
    public boolean mNeedSwapSurface;
    public int mRenderHeight;
    public RenderVideoSink.RenderInfoListener mRenderInfoListener;
    public boolean mRenderSizeChanged;
    public int mRenderWidth;
    public final boolean mShareGlThread;
    public GLSurface mSurface;
    public SurfaceView mSurfaceView;
    public Surface mSurfaceWithTexture;

    public interface GLRenderer {
        void onDrawFrame(VideoFrame videoFrame);

        void onSurfaceChanged(int i, int i2);

        void onSurfaceCreated();

        void onSurfaceDestroy();
    }

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void OnDiscardedFrame() {
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setTargetFixedMaxSize(int i, int i2) {
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_avframework_opengl_GLRenderVideoSink_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public Handler getGlThreadHandler() {
        return this.mHandler;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public float getRealRatePerSeconds() {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindHeight() {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindWidth() {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public boolean isEnable() {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isFitMode() {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public String name() {
        throw new AndroidRuntimeException("should not be here!");
    }

    public void init() {
        this.mNeedSwapSurface = false;
        if (this.mHandler == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LSGRK(");
            sb.append(this);
            sb.append(")");
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread(StringBuilderCache.release(sb));
            this.mGLThread = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.mHandler = this.mGLThread.getHandler();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSurfaceDestroy() {
        GLRenderer gLRenderer;
        if (this.mSurface == null) {
            return;
        }
        GLES20.glFinish();
        Surface surface = this.mSurfaceWithTexture;
        if (surface != null) {
            surface.release();
            this.mSurfaceWithTexture = null;
        }
        this.mSurface.surfaceDestroy();
        this.mSurface.release();
        this.mSurface = null;
        this.mCanDrawer = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" mSurface is released");
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
        Handler glThreadHandler = getGlThreadHandler();
        if ((glThreadHandler != null && glThreadHandler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLRenderer gLRenderer2 = GLRenderVideoSink.this.mGLRenderer;
                if (gLRenderer2 != null) {
                    gLRenderer2.onSurfaceDestroy();
                }
                RenderVideoSink.RenderInfoListener renderInfoListener = GLRenderVideoSink.this.mRenderInfoListener;
                if (renderInfoListener != null) {
                    renderInfoListener.onInfo(1, 0, 0);
                    AVLog.ioi("GLRenderVideoSink", "MSG_EGL_SURFACE_DESTROYED from GLRenderVideoSink");
                }
            }
        })) || (gLRenderer = this.mGLRenderer) == null) {
            return;
        }
        gLRenderer.onSurfaceDestroy();
        AVLog.w("GLRenderVideoSink", "surfaceDestroy at release");
        RenderVideoSink.RenderInfoListener renderInfoListener = this.mRenderInfoListener;
        if (renderInfoListener == null) {
            return;
        }
        renderInfoListener.onInfo(1, 0, 0);
        AVLog.ioi("GLRenderVideoSink", "MSG_EGL_SURFACE_DESTROYED from GLRenderVideoSink");
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin release[");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
        SurfaceView surfaceView = this.mSurfaceView;
        if (surfaceView != null && surfaceView.getHolder() != null) {
            this.mSurfaceView.getHolder().removeCallback(this);
            this.mSurfaceView.removeOnLayoutChangeListener(this);
        }
        Handler handler = this.mHandler;
        if (handler != null && !handler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLRenderVideoSink.this.onSurfaceDestroy();
                SafeHandlerThreadPoolExecutor.unlockThread(GLRenderVideoSink.this.mGLThread);
                GLRenderVideoSink.this.mHandler = null;
            }
        })) {
            AVLog.ioe("GLRenderVideoSink", Log.getStackTraceString(new Exception("Already release at")));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end release[");
        sb2.append(this);
        sb2.append("]");
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setRenderInfoListener(RenderVideoSink.RenderInfoListener renderInfoListener) {
        this.mRenderInfoListener = renderInfoListener;
    }

    public void setRenderer(GLRenderer gLRenderer) {
        this.mGLRenderer = gLRenderer;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isMirror(boolean z) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void registerToRenderFilter(IRenderFilter iRenderFilter) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setBitMap(Bitmap bitmap) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCustomMode(boolean z) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setEnable(boolean z) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setFitMode(boolean z) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        throw new AndroidRuntimeException("should not be here!");
    }

    public void initSurfaceView(SurfaceView surfaceView) {
        init();
        this.mSurfaceView = surfaceView;
        surfaceView.addOnLayoutChangeListener(this);
        android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceView.getHolder(), this);
    }

    public void initTextureView(TextureView textureView) {
        init();
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                GLRenderVideoSink.this.surfaceDestroyed(null);
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                GLRenderVideoSink.this.surfaceChanged(null, 3, i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                GLRenderVideoSink.this.mSurfaceWithTexture = new Surface(surfaceTexture);
                GLRenderVideoSink.this.surfaceCreated(null);
                GLRenderVideoSink.this.surfaceChanged(null, 3, i, i2);
            }
        });
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void onFrame(final VideoFrame videoFrame) {
        Handler handler = this.mHandler;
        if (handler != null) {
            videoFrame.retain();
            if (!handler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GLRenderVideoSink.this.onFrameAvailable(videoFrame);
                }
            })) {
                videoFrame.release();
            }
        }
    }

    public void com_ss_avframework_opengl_GLRenderVideoSink_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
        final Surface surface;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" surfaceCreated");
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
        this.mNeedSwapSurface = true;
        if (surfaceHolder != null) {
            surface = surfaceHolder.getSurface();
        } else {
            surface = this.mSurfaceWithTexture;
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GLRenderVideoSink.this.onSurfaceCreated(surface);
                }
            });
        }
    }

    public void onSurfaceCreated(Surface surface) {
        this.mNeedReportFirstRender = true;
        this.mSurface = new GLSurface();
        RenderVideoSink.RenderInfoListener renderInfoListener = this.mRenderInfoListener;
        if (renderInfoListener != null) {
            renderInfoListener.onInfo(2, 0, 0);
            AVLog.ioi("GLRenderVideoSink", "MSG_EGL_SURFACE_WILL_BE_CREATED  from GLRenderVideoSink");
        }
        this.mSurface.nativeSurfaceCreate(0, 0, surface);
        this.mSurface.nativeMakeCurrent();
        this.mCanDrawer = true;
        GLRenderer gLRenderer = this.mGLRenderer;
        if (gLRenderer != null) {
            gLRenderer.onSurfaceCreated();
        }
        GLSurface gLSurface = this.mSurface;
        if (gLSurface != null) {
            gLSurface.nativeSwapBuffers();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onSurfaceCreated: surface ");
        sb.append(surface);
        sb.append(", mGLRenderer ");
        sb.append(this.mGLRenderer);
        sb.append(", mSurface ");
        sb.append(this.mSurface);
        sb.append(", mCanDrawer ");
        sb.append(this.mCanDrawer);
        sb.append(", mNeedSwapSurface ");
        sb.append(this.mNeedSwapSurface);
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" surfaceDestroyed");
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
        this.mNeedSwapSurface = false;
        this.mCanDrawer = false;
        final Object obj = new Object();
        synchronized (obj) {
            Handler handler = this.mHandler;
            if (handler != null && AsyncStackHandler.postAtFrontOfQueue(handler, new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    GLRenderVideoSink.this.onSurfaceDestroy();
                    synchronized (obj) {
                        obj.notify();
                    }
                }
            })) {
                try {
                    obj.wait(PageSessionHandleDelay.DEFAULT);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.ope44.GLRenderVideoSink", "surdes5", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Waited exception ");
                    sb2.append(th.getMessage());
                    AVLog.ioe("GLRenderVideoSink", StringBuilderCache.release(sb2), th);
                }
            } else {
                AVLog.w("GLRenderVideoSink", "already surfaceDestroy");
            }
        }
    }

    public void onFrameAvailable(VideoFrame videoFrame) {
        GLSurface gLSurface;
        if (this.mEnableMixerInitOpt && !this.mFrameSizeChanged && videoFrame != null && videoFrame.getBuffer().getHeight() == 2 && videoFrame.getBuffer().getWidth() == 1) {
            videoFrame.release();
            return;
        }
        this.mFrameSizeChanged = true;
        ScopeMonitor.CalcElapse(9, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
        if (this.mGLRenderer != null && this.mCanDrawer) {
            if (this.mShareGlThread) {
                this.mSurface.nativeMakeCurrent();
            }
            if (this.mEnableFixedSize) {
                checkFixedSize(this.mSurfaceView, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
            }
            this.mGLRenderer.onDrawFrame(videoFrame);
            if (this.mNeedSwapSurface && (gLSurface = this.mSurface) != null) {
                gLSurface.nativeSwapBuffers();
                if (this.mNeedReportFirstRender) {
                    this.mNeedReportFirstRender = false;
                    RenderVideoSink.RenderInfoListener renderInfoListener = this.mRenderInfoListener;
                    if (renderInfoListener != null && videoFrame.getBuffer() != null) {
                        renderInfoListener.onInfo(3, (int) (TimeUtils.currentTimeMs() - videoFrame.getBuffer().getCaptureMs()), 0);
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this);
                sb.append(" mNeedSwapSurface ");
                sb.append(this.mNeedSwapSurface);
                sb.append(", mSurface ");
                sb.append(this.mSurface);
                AVLog.logToIODevice2(5, "GLRenderVideoSink", StringBuilderCache.release(sb), (Throwable) null, 43, 10000);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this);
            sb2.append(" mGLRenderer ");
            sb2.append(this.mGLRenderer);
            sb2.append(", mCanDrawer ");
            sb2.append(this.mCanDrawer);
            AVLog.logToIODevice2(5, "GLRenderVideoSink", StringBuilderCache.release(sb2), (Throwable) null, 44, 10000);
        }
        ScopeMonitor.CalcElapse(10, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
        videoFrame.release();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setMirror(boolean z, boolean z2) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2) {
        throw new AndroidRuntimeException("should not be here!");
    }

    private void checkFixedSize(SurfaceView surfaceView, int i, int i2) {
        int i3;
        if (surfaceView != null) {
            if (this.mFrameWidth != i || this.mFrameHeight != i2 || this.mRenderSizeChanged) {
                this.mRenderSizeChanged = false;
                this.mFrameWidth = i;
                this.mFrameHeight = i2;
                int i4 = this.mRenderWidth;
                if (i4 != 0 && (i3 = this.mRenderHeight) != 0) {
                    final float fMin = Math.min((i4 * 1.0f) / i, (i3 * 1.0f) / i2);
                    final SurfaceHolder holder = surfaceView.getHolder();
                    if (holder != null) {
                        TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                float f = fMin;
                                if (f > 1.0d) {
                                    GLRenderVideoSink gLRenderVideoSink = GLRenderVideoSink.this;
                                    int i5 = (int) (gLRenderVideoSink.mRenderWidth / f);
                                    gLRenderVideoSink.mFixedWidth = i5;
                                    int i6 = (int) (gLRenderVideoSink.mRenderHeight / f);
                                    gLRenderVideoSink.mFixedHeight = i6;
                                    holder.setFixedSize(i5, i6);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("setFixedSize:");
                                    sb.append(GLRenderVideoSink.this.mFixedWidth);
                                    sb.append("x");
                                    sb.append(GLRenderVideoSink.this.mFixedHeight);
                                    AVLog.iow("GLRenderVideoSink", StringBuilderCache.release(sb));
                                    return;
                                }
                                if (f >= 1.0d) {
                                    return;
                                }
                                holder.setSizeFromLayout();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("setSizeFromLayout:");
                                sb2.append(GLRenderVideoSink.this.mRenderWidth);
                                sb2.append("x");
                                sb2.append(GLRenderVideoSink.this.mRenderHeight);
                                AVLog.iow("GLRenderVideoSink", StringBuilderCache.release(sb2));
                            }
                        });
                    }
                }
            }
        }
    }

    public void onSurfaceChanged(int i, int i2, Surface surface) {
        GLSurface gLSurface = this.mSurface;
        if (gLSurface != null) {
            gLSurface.nativeSurfaceChanged(i, i2, 0);
        }
        GLRenderer gLRenderer = this.mGLRenderer;
        if (gLRenderer != null) {
            gLRenderer.onSurfaceChanged(i, i2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onSurfaceChanged: width ");
        sb.append(i);
        sb.append(", height ");
        sb.append(i2);
        sb.append(", surface ");
        sb.append(surface);
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
    }

    public GLRenderVideoSink(View view, Handler handler, boolean z, boolean z2) {
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Construct [");
        sb.append(this);
        sb.append("] with view ");
        sb.append(view);
        sb.append(",enableFixedSize:");
        sb.append(z);
        sb.append(". Stack: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        AVLog.iod("GLRenderVideoSink", StringBuilderCache.release(sb));
        this.mHandler = handler;
        this.mEnableFixedSize = z;
        if (handler != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.mShareGlThread = z3;
        this.mEnableMixerInitOpt = z2;
        if (view instanceof TextureView) {
            initTextureView((TextureView) view);
        } else {
            if (view instanceof SurfaceView) {
                initSurfaceView((SurfaceView) view);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unsupported view ");
            sb2.append(view);
            throw new AndroidRuntimeException(StringBuilderCache.release(sb2));
        }
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, final int i2, final int i3) {
        final Surface surface;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" surfaceChanged: format ");
        sb.append(i);
        sb.append(", width ");
        sb.append(i2);
        sb.append(", height ");
        sb.append(i3);
        AVLog.ioi("GLRenderVideoSink", StringBuilderCache.release(sb));
        if (surfaceHolder != null) {
            surface = surfaceHolder.getSurface();
        } else {
            surface = this.mSurfaceWithTexture;
        }
        Handler handler = this.mHandler;
        if (handler != null && handler.post(new Runnable() { // from class: com.ss.avframework.opengl.GLRenderVideoSink.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                GLRenderVideoSink.this.onSurfaceChanged(i2, i3, surface);
            }
        })) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(" surfaceChanged exception! thread already exit.");
        AVLog.iow("GLRenderVideoSink", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable) {
        throw new AndroidRuntimeException("should not be here!");
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i3 - i;
        int i10 = i4 - i2;
        if (this.mRenderWidth != i9 || this.mRenderHeight != i10) {
            this.mRenderWidth = i9;
            this.mRenderHeight = i10;
            this.mRenderSizeChanged = true;
        }
    }
}

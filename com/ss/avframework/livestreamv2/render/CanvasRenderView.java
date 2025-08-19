package com.ss.avframework.livestreamv2.render;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class CanvasRenderView extends RenderView {
    public AsyncContext _async_context;
    public SafeHandlerThread mCanvasThread;
    public Handler mCanvasThreadHandler;
    public int mFB;
    public boolean mFitMode;
    public int mFrameHeight;
    public int mFrameWidth;
    public Matrix mMatrix;
    public boolean mMirrorX;
    public boolean mMirrorY;
    public Paint mPaint;
    public boolean mSizedChanged;
    public SurfaceHolder mSurfaceHolder;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_avframework_livestreamv2_render_CanvasRenderView_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink
    public Handler getGlThreadHandler() {
        return this.mCanvasThreadHandler;
    }

    public void addViewCallback() {
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceHolder, this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addViewCallback() by ");
            sb.append(this);
            AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        }
    }

    public void removeViewCallback() {
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeViewCallback() by ");
            sb.append(this);
            AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink
    public void init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LSCanvas-(");
        sb.append(this);
        sb.append(")");
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread(StringBuilderCache.release(sb));
        this.mCanvasThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mCanvasThreadHandler = this.mCanvasThread.getHandler();
        setRenderer(this);
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin release[");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        Handler glThreadHandler = getGlThreadHandler();
        if (glThreadHandler != null) {
            if (!glThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.render.CanvasRenderView.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CanvasRenderView.this.onSurfaceDestroy();
                }
            })) {
                AVLog.ioe("CanvasRenderView", Log.getStackTraceString(new Exception("Already release at")));
                return;
            } else {
                SafeHandlerThreadPoolExecutor.unlockThread(this.mCanvasThread);
                this.mCanvasThread = null;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end release[");
        sb2.append(this);
        sb2.append("]");
        AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink
    public void initSurfaceView(SurfaceView surfaceView) {
        super.initSurfaceView(surfaceView);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink
    public void initTextureView(TextureView textureView) {
        throw new AndroidRuntimeException("BUG");
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public boolean isMirror(boolean z) {
        if (z) {
            return this.mMirrorX;
        }
        return this.mMirrorY;
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onDrawFrame(VideoFrame videoFrame) {
        throw new AndroidRuntimeException("BUG");
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setFitMode(boolean z) {
        this.mFitMode = z;
        this.mSizedChanged = true;
    }

    public CanvasRenderView(SurfaceView surfaceView) {
        super(surfaceView);
        this.mPaint = new Paint();
        this.mMatrix = new Matrix();
    }

    public void com_ss_avframework_livestreamv2_render_CanvasRenderView_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceCreated() [");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        this.mNeedReportFirstRender = true;
        if (this.mSurfaceHolder == null) {
            this.mSurfaceHolder = surfaceHolder;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mSurfaceHolder is set to ");
            sb2.append(this.mSurfaceHolder);
            AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb2));
            return;
        }
        AVLog.ioe("CanvasRenderView", Log.getStackTraceString(new Exception("Already received onSurfaceCreated at")));
    }

    public void onBuffer(final VideoFrame.Buffer buffer) {
        if (this.mFB == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.mFB = iArr[0];
        }
        VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
        GLES20.glBindFramebuffer(36160, this.mFB);
        GLES20.glFramebufferTexture2D(36160, 36064, textureBuffer.getType().getGlTarget(), textureBuffer.getTextureId(), 0);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(buffer.getWidth() * buffer.getHeight() * 4);
        GLES20.glReadPixels(0, 0, buffer.getWidth(), buffer.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        GlUtil.checkAnyGLES2Error("BUG");
        GLES20.glBindFramebuffer(36160, 0);
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(buffer.getWidth(), buffer.getHeight(), Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
        getGlThreadHandler().post(new Runnable() { // from class: com.ss.avframework.livestreamv2.render.CanvasRenderView.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                CanvasRenderView.this.onCanvasDrawBuffer(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, buffer);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.engine.VideoSink
    public void onFrame(final VideoFrame videoFrame) {
        if (this.mCanvasThread != null) {
            videoFrame.retain();
            if (this.mFB == 0) {
                int[] iArr = new int[1];
                GLES20.glGenFramebuffers(1, iArr, 0);
                this.mFB = iArr[0];
            }
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) videoFrame.getBuffer();
            GLES20.glBindFramebuffer(36160, this.mFB);
            GLES20.glFramebufferTexture2D(36160, 36064, textureBuffer.getType().getGlTarget(), textureBuffer.getTextureId(), 0);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(textureBuffer.getWidth() * textureBuffer.getHeight() * 4);
            GLES20.glReadPixels(0, 0, textureBuffer.getWidth(), textureBuffer.getHeight(), 6408, 5121, byteBufferAllocateDirect);
            GlUtil.checkAnyGLES2Error("BUG");
            GLES20.glBindFramebuffer(36160, 0);
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(textureBuffer.getWidth(), textureBuffer.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferAllocateDirect);
            getGlThreadHandler().post(new Runnable() { // from class: com.ss.avframework.livestreamv2.render.CanvasRenderView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CanvasRenderView.this.onCanvasDrawFrame(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, videoFrame);
                }
            });
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceDestroy() [");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        if (this.mSurfaceHolder == null) {
            return;
        }
        synchronized (this) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mSurfaceHolder: ");
            sb2.append(this.mSurfaceHolder);
            sb2.append(" is set to null");
            AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb2));
            this.mSurfaceHolder = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.RenderView, com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setMirror(boolean z, boolean z2) {
        if (z2) {
            this.mMirrorX = z;
        } else {
            this.mMirrorY = z;
        }
        this.mSizedChanged = true;
    }

    public CanvasRenderView(SurfaceView surfaceView, boolean z) {
        super(surfaceView, null, z, false, false, "");
        this.mPaint = new Paint();
        this.mMatrix = new Matrix();
    }

    @Override // com.ss.avframework.livestreamv2.RenderView
    public void calcViewRatio(int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        boolean z = this.mFitMode;
        float f5 = i;
        float f6 = i2;
        float f7 = f5 / f6;
        int i3 = this.mWindWidth;
        int i4 = this.mWindHeight;
        float f8 = i3 / i4;
        float f9 = 0.0f;
        if (z) {
            if (f7 > f8) {
                f = i3 / f5;
                f3 = (-(i4 - (f6 * f))) / 2.0f;
            } else {
                f = i3 / f5;
                f2 = -(i3 - (f5 * f));
                f9 = f2 / 2.0f;
                f3 = 0.0f;
            }
        } else if (f7 < f8) {
            f = i3 / f5;
            f3 = ((f6 * f) - i4) / 2.0f;
        } else {
            f = i4 / f6;
            f2 = (f5 * f) - i3;
            f9 = f2 / 2.0f;
            f3 = 0.0f;
        }
        this.mMatrix.reset();
        this.mMatrix.postScale(f, f);
        this.mMatrix.postTranslate(-f9, -f3);
        this.mMatrix.postTranslate((-this.mWindWidth) / 2.0f, (-this.mWindHeight) / 2.0f);
        Matrix matrix = this.mMatrix;
        float f10 = -1.0f;
        if (this.mMirrorX) {
            f4 = -1.0f;
        } else {
            f4 = 1.0f;
        }
        if (!this.mMirrorY) {
            f10 = 1.0f;
        }
        matrix.postScale(f4, f10);
        this.mMatrix.postTranslate(this.mWindWidth / 2.0f, this.mWindHeight / 2.0f);
        this.mFrameHeight = i2;
        this.mFrameWidth = i;
    }

    public void onCanvasDrawBuffer(Bitmap bitmap, VideoFrame.Buffer buffer) {
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
            if (canvasLockCanvas == null) {
                return;
            }
            int width = buffer.getWidth();
            int height = buffer.getHeight();
            if (this.mSizedChanged || height != this.mFrameHeight || width != this.mFrameWidth) {
                calcViewRatio(width, height);
                this.mSizedChanged = false;
            }
            canvasLockCanvas.drawBitmap(bitmap, this.mMatrix, null);
            this.mSurfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
            if (this.mNeedReportFirstRender) {
                this.mNeedReportFirstRender = false;
                RenderVideoSink.RenderInfoListener renderInfoListener = this.mRenderInfoListener;
                if (renderInfoListener != null) {
                    renderInfoListener.onInfo(3, (int) (TimeUtils.currentTimeMs() - buffer.getCaptureMs()), 0);
                }
            }
        }
        buffer.release();
    }

    public void onCanvasDrawFrame(Bitmap bitmap, VideoFrame videoFrame) {
        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
        if (surfaceHolder != null) {
            Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
            if (canvasLockCanvas == null) {
                return;
            }
            int rotatedWidth = videoFrame.getRotatedWidth();
            int rotatedHeight = videoFrame.getRotatedHeight();
            if (this.mSizedChanged || rotatedHeight != this.mFrameHeight || rotatedWidth != this.mFrameWidth) {
                calcViewRatio(rotatedWidth, rotatedHeight);
                this.mSizedChanged = false;
            }
            VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
            if (videoFrameStatics != null) {
                videoFrameStatics.add();
            }
            canvasLockCanvas.drawBitmap(bitmap, this.mMatrix, null);
            this.mSurfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
            if (this.mNeedReportFirstRender) {
                this.mNeedReportFirstRender = false;
                RenderVideoSink.RenderInfoListener renderInfoListener = this.mRenderInfoListener;
                if (renderInfoListener != null && videoFrame.getBuffer() != null) {
                    renderInfoListener.onInfo(3, (int) (TimeUtils.currentTimeMs() - videoFrame.getBuffer().getCaptureMs()), 0);
                }
            }
        }
        videoFrame.release();
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceChanged() [");
        sb.append(this);
        sb.append("] + width: ");
        sb.append(i2);
        sb.append("height:");
        sb.append(i3);
        AVLog.ioi("CanvasRenderView", StringBuilderCache.release(sb));
        this.mWindWidth = i2;
        this.mWindHeight = i3;
        this.mSizedChanged = true;
    }
}

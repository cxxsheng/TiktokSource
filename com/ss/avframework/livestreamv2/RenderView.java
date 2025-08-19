package com.ss.avframework.livestreamv2;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLRenderVideoSink;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class RenderView extends GLRenderVideoSink implements GLRenderVideoSink.GLRenderer, TextureBufferImpl.ToI420Interface {
    public AsyncContext _async_context;
    public int frameCount;
    public long lastTime;
    public boolean mAspectRatio;
    public BgRenderManager mBgRenderManager;
    public RectF mCropRectF;
    public boolean mCustomMode;
    public RectF mDisplayRectF;
    public GlRenderDrawer mDrawer;
    public boolean mEnable;
    public boolean mFitMode;
    public int mFrameHeight;
    public VideoFrameRender mFrameRender;
    public int mFrameWidth;
    public boolean mMirrorX;
    public boolean mMirrorY;
    public final String mName;
    public final float[] mPrj;
    public VideoFrameStatics mRealRateStatistict;
    public WeakReference<RenderFilter> mRenderFilter;
    public boolean mSizedChanged;
    public final float[] mTextureMatrix;
    public int mWindHeight;
    public int mWindWidth;

    public static /* synthetic */ void lambda$pushVideoFrame$0() {
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int getWindHeight() {
        return this.mWindHeight;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int getWindWidth() {
        return this.mWindWidth;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public boolean isEnable() {
        return this.mEnable;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public boolean isFitMode() {
        return this.mFitMode;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public String name() {
        return this.mName;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public float getRealRatePerSeconds() {
        VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
        if (videoFrameStatics != null) {
            return videoFrameStatics.getRealRatePerSecond();
        }
        return -1.0f;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink
    public void init() {
        super.init();
        setRenderer(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" setRenderer");
        AVLog.iod("RenderView", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        AVLog.iow("RenderView", "RenderView released.");
        BgRenderManager bgRenderManager = this.mBgRenderManager;
        if (bgRenderManager != null) {
            bgRenderManager.release();
        }
        super.release();
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceCreated() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onSurfaceCreated");
        AVLog.iow("RenderView", StringBuilderCache.release(sb));
        this.mDrawer = new GlRenderDrawer();
        this.mFrameRender = new VideoFrameRender();
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onSurfaceDestroy");
        AVLog.iow("RenderView", StringBuilderCache.release(sb));
        GlRenderDrawer glRenderDrawer = this.mDrawer;
        if (glRenderDrawer != null) {
            glRenderDrawer.release();
            this.mDrawer = null;
        }
        VideoFrameRender videoFrameRender = this.mFrameRender;
        if (videoFrameRender != null) {
            videoFrameRender.release();
            this.mFrameRender = null;
        }
    }

    public void setAutoFullAspectRatioOnFit(boolean z) {
        this.mAspectRatio = z;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setEnable(boolean z) {
        this.mEnable = z;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public boolean isMirror(boolean z) {
        if (z) {
            return this.mMirrorX;
        }
        return this.mMirrorY;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setFitMode(boolean z) {
        this.mFitMode = z;
        this.mSizedChanged = true;
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
        throw new AndroidRuntimeException("BUG! Should not be here.");
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
        throw new AndroidRuntimeException("BUG! cannot updateDescription when using renderview");
    }

    public RenderView(View view) {
        this(view, null, false, false, false, "RenderView");
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void registerToRenderFilter(IRenderFilter iRenderFilter) {
        if (iRenderFilter instanceof RenderFilter) {
            this.mRenderFilter = new WeakReference<>(iRenderFilter);
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setBitMap(Bitmap bitmap) {
        if (this.mBgRenderManager == null) {
            this.mBgRenderManager = new BgRenderManager(null);
        }
        this.mBgRenderManager.setBitMap(bitmap);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setCustomMode(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("setCustomMode enable:");
        sb.append(z);
        AVLog.iow("RenderView", StringBuilderCache.release(sb));
        this.mCustomMode = z;
        this.mSizedChanged = true;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.engine.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        RenderFilter renderFilter;
        this.frameCount++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastTime >= 30000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[repeat ");
            sb.append(this.frameCount);
            sb.append(" times] ");
            sb.append(this);
            sb.append(" onFrame videoFps is: ");
            sb.append(getRealRatePerSeconds());
            AVLog.iow("RenderView", StringBuilderCache.release(sb));
            this.lastTime = jCurrentTimeMillis;
            this.frameCount = 0;
        }
        WeakReference<RenderFilter> weakReference = this.mRenderFilter;
        if (weakReference != null && (renderFilter = weakReference.get()) != null && renderFilter.process(this.mName, videoFrame)) {
            return;
        }
        if (!this.mCustomMode || (this.mDisplayRectF == null && this.mCropRectF == null)) {
            setCropAndDisplayRect(null, null);
        }
        super.onFrame(videoFrame);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onDrawFrame(VideoFrame videoFrame) {
        if (this.mDrawer == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" mDrawer is null");
            AVLog.logToIODevice2(5, "RenderView", StringBuilderCache.release(sb), (Throwable) null, 45, 10000);
            return;
        }
        VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
        if (videoFrameStatics != null) {
            videoFrameStatics.add();
        }
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (this.mSizedChanged || rotatedHeight != this.mFrameHeight || rotatedWidth != this.mFrameWidth) {
            if (this.mCropRectF == null && this.mDisplayRectF == null) {
                calcViewRatio(rotatedWidth, rotatedHeight);
            } else {
                updateFrameInfo(rotatedWidth, rotatedHeight);
            }
            this.mSizedChanged = false;
            this.mFrameHeight = rotatedHeight;
            this.mFrameWidth = rotatedWidth;
        }
        VideoFrameRender videoFrameRender = this.mFrameRender;
        GlRenderDrawer glRenderDrawer = this.mDrawer;
        if (videoFrameRender != null && glRenderDrawer != null) {
            if (!videoFrameRender.drawFrame(videoFrame, glRenderDrawer, this.mPrj, this.mTextureMatrix, 0, 0, this.mWindWidth, this.mWindHeight, !drawBgBitmapIfNeeded(videoFrameRender, glRenderDrawer))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this);
                sb2.append(" Render frame failed timestamp ");
                sb2.append(videoFrame.getTimestampNs());
                AVLog.logToIODevice2(5, "RenderView", StringBuilderCache.release(sb2), (Throwable) null, 46, 10000);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this);
        sb3.append(" Render frame failed: render ");
        sb3.append(videoFrameRender);
        sb3.append(", drawer ");
        sb3.append(glRenderDrawer);
        AVLog.logToIODevice2(5, "RenderView", StringBuilderCache.release(sb3), (Throwable) null, 47, 10000);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        if (this.mDisplayRectF != rectF2 || this.mCropRectF != rectF) {
            this.mDisplayRectF = rectF2;
            this.mCropRectF = rectF;
            this.mSizedChanged = true;
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void setMirror(boolean z, boolean z2) {
        if (z2) {
            this.mMirrorX = z;
        } else {
            this.mMirrorY = z;
        }
        this.mSizedChanged = true;
    }

    private boolean drawBgBitmapIfNeeded(VideoFrameRender videoFrameRender, GlRenderDrawer glRenderDrawer) {
        VideoFrame bgVideoFrame;
        BgRenderManager bgRenderManager = this.mBgRenderManager;
        if (bgRenderManager == null || !bgRenderManager.prepareBitmap(this.mWindWidth, this.mWindHeight) || (bgVideoFrame = this.mBgRenderManager.getBgVideoFrame()) == null) {
            return false;
        }
        videoFrameRender.drawFrame(bgVideoFrame, glRenderDrawer, this.mBgRenderManager.getBitMapPrj(), this.mBgRenderManager.getBitMapTexMatrix(), 0, 0, this.mWindWidth, this.mWindHeight, true);
        return true;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink.GLRenderer
    public void onSurfaceChanged(int i, int i2) {
        this.mWindWidth = i;
        this.mWindHeight = i2;
        this.mSizedChanged = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" onSurfaceChanged (");
        sb.append(i);
        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(")");
        AVLog.iow("RenderView", StringBuilderCache.release(sb));
    }

    public void calcViewRatio(int i, int i2) {
        int i3;
        int i4;
        boolean z = this.mFitMode;
        if (this.mAspectRatio && (i3 = this.mWindWidth) > 0 && (i4 = this.mWindHeight) > 0) {
            float f = (i3 * 1.0f) / i4;
            if (f > 0.0f && ((i > i2 && f > 1.0f) || (i < i2 && f < 1.0f))) {
                AVLog.iow("RenderView", "Using full mode instead of fit");
                z = false;
            }
        }
        this.mFrameHeight = i2;
        this.mFrameWidth = i;
        Matrix.setIdentityM(this.mTextureMatrix, 0);
        Matrix.setIdentityM(this.mPrj, 0);
        calcWindRatio(z, this.mMirrorX, this.mMirrorY, this.mWindWidth, this.mWindHeight, i, i2, this.mPrj);
    }

    private void updateFrameInfo(int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i3;
        float f8;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        RectF rectF = this.mCropRectF;
        if (rectF != null) {
            f = rectF.left;
        } else {
            f = 0.0f;
        }
        float f9 = 1.0f;
        if (rectF != null) {
            f2 = rectF.right;
            f3 = rectF.bottom;
        } else {
            f2 = 1.0f;
            f3 = 1.0f;
        }
        float f10 = 1.0f - f3;
        if (rectF != null) {
            f4 = rectF.top;
        } else {
            f4 = 0.0f;
        }
        float f11 = 1.0f - f4;
        float f12 = f2 - f;
        float f13 = f11 - f10;
        float f14 = i;
        int i9 = ((((int) (f12 * f14)) + 1) / 2) * 2;
        float f15 = i2;
        int i10 = ((((int) (f13 * f15)) + 1) / 2) * 2;
        RectF rectF2 = this.mDisplayRectF;
        if (rectF2 != null) {
            f5 = rectF2.left;
            f9 = rectF2.right;
        } else {
            f5 = 0.0f;
        }
        if (rectF2 != null) {
            f6 = rectF2.top;
            f7 = rectF2.bottom;
        } else {
            f6 = 0.0f;
            f7 = 1.0f;
        }
        boolean z = this.mCustomMode;
        if (z && ((f7 <= f6 || f9 <= f5) && i > i2 && (i7 = this.mWindWidth) < (i8 = this.mWindHeight))) {
            f7 = f6 + ((((i7 * i2) / i) * 1.0f) / i8);
            f9 = 1.0f;
        }
        float f16 = f9 - f5;
        float f17 = f7 - f6;
        int i11 = this.mWindWidth;
        int i12 = ((((int) (i11 * f16)) + 1) / 2) * 2;
        int i13 = this.mWindHeight;
        int i14 = ((((int) (i13 * f17)) + 1) / 2) * 2;
        if (!this.mFitMode) {
            float f18 = i9;
            float f19 = i10;
            if (i12 / i14 < f18 / f19) {
                if (i14 != 0) {
                    i6 = ((((i10 * i12) / i14) + 1) / 2) * 2;
                } else {
                    i6 = 0;
                }
                float f20 = ((f18 - i6) / 2.0f) / f14;
                f += f20;
                f8 = (f2 - f20) - f;
            } else {
                if (i12 != 0) {
                    i5 = ((((i9 * i14) / i12) + 1) / 2) * 2;
                } else {
                    i5 = 0;
                }
                float f21 = ((f19 - i5) / 2.0f) / f15;
                f10 += f21;
                f13 = (f11 - f21) - f10;
                f8 = f12;
            }
        } else {
            int i15 = i12 * i10;
            int i16 = i14 * i9;
            if (i15 < i16) {
                if (i9 != 0) {
                    i4 = (((i15 / i9) + 1) / 2) * 2;
                } else {
                    i4 = 0;
                }
                float f22 = (i14 - i4) / 2.0f;
                f6 += f22 / i13;
                f7 -= f22 / i13;
                f17 = f7 - f6;
                f8 = f12;
            } else {
                if (i10 != 0) {
                    i3 = (((i16 / i10) + 1) / 2) * 2;
                } else {
                    i3 = 0;
                }
                float f23 = (i12 - i3) / 2.0f;
                f5 += f23 / i11;
                f9 -= f23 / i13;
                f16 = f9 - f5;
                f8 = f12;
            }
        }
        if (z) {
            f = 0.0f;
            f10 = 0.0f;
            f8 = 1.0f;
            f13 = 1.0f;
        }
        Matrix.setIdentityM(this.mTextureMatrix, 0);
        Matrix.translateM(this.mTextureMatrix, 0, f, f10, 0.0f);
        Matrix.scaleM(this.mTextureMatrix, 0, f8, f13, 1.0f);
        Matrix.setIdentityM(this.mPrj, 0);
        Matrix.scaleM(this.mPrj, 0, f16, f17, 1.0f);
        Matrix.translateM(this.mPrj, 0, ((f9 + f5) - 1.0f) / f16, ((1.0f - f7) - f6) / f17, 0.0f);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2) {
        setCropAndDisplayRect(rectF, rectF2);
        super.onFrame(videoFrame);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        return pushVideoFrame(byteBuffer, i, i2, i3, j, null);
    }

    public RenderView(View view, Handler handler, boolean z, boolean z2, boolean z3) {
        this(view, handler, z, z2, z3, "RenderView");
    }

    public RenderView(View view, Handler handler, boolean z, boolean z2, boolean z3, String str) {
        super(view, handler, z2, z3);
        float[] fArr = new float[16];
        this.mPrj = fArr;
        float[] fArr2 = new float[16];
        this.mTextureMatrix = fArr2;
        this.mEnable = true;
        this.mName = str;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        this.mFrameRender = new VideoFrameRender();
        if (z) {
            this.mRealRateStatistict = new VideoFrameStatics(1000);
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable) {
        if (!this.mEnable) {
            return -1;
        }
        JavaI420Buffer[] javaI420BufferArr = {null};
        int i4 = (i + 1) / 2;
        int i5 = i * i2;
        int i6 = ((i2 + 1) / 2) * i4;
        int i7 = i5 + i6;
        byteBuffer.position(0);
        byteBuffer.limit(i5);
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBuffer.position(i5);
        byteBuffer.limit(i7);
        ByteBuffer byteBufferSlice2 = byteBuffer.slice();
        byteBuffer.position(i7);
        byteBuffer.limit(i7 + i6);
        JavaI420Buffer javaI420BufferWrap = JavaI420Buffer.wrap(i, i2, byteBufferSlice, i, byteBufferSlice2, i4, byteBuffer.slice(), i4, 0L, runnable);
        javaI420BufferArr[0] = javaI420BufferWrap;
        javaI420BufferWrap.setColorRange(i3);
        onFrame(new VideoFrame(javaI420BufferArr[0], 0, 0L));
        return 0;
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        android.graphics.Matrix matrixConvertMatrixToAndroidGraphicsMatrix;
        VideoFrame.TextureBuffer.Type type;
        if (!this.mEnable) {
            return -1;
        }
        if (fArr == null) {
            matrixConvertMatrixToAndroidGraphicsMatrix = new android.graphics.Matrix();
        } else {
            matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        }
        if (z) {
            type = VideoFrame.TextureBuffer.Type.OES;
        } else {
            type = VideoFrame.TextureBuffer.Type.RGB;
        }
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(i2, i3, type, i, matrixConvertMatrixToAndroidGraphicsMatrix, this, new Runnable() { // from class: X.0Od7
            @Override // java.lang.Runnable
            public final void run() {
                RenderView.lambda$pushVideoFrame$0();
            }
        });
        textureBufferImpl.updateCaptureMs(TimeUtils.currentTimeMs());
        onFrame(new VideoFrame(textureBufferImpl, i4, 1000 * j));
        return 0;
    }

    public void calcWindRatio(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, float[] fArr) {
        RendererCommon.calcWindRatio(z, z2, z3, i, i2, i3, i4, fArr);
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink, com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable) {
        android.graphics.Matrix matrixConvertMatrixToAndroidGraphicsMatrix;
        VideoFrame.TextureBuffer.Type type;
        if (!this.mEnable) {
            if (runnable != null) {
                runnable.run();
                return -1;
            }
            return -1;
        }
        if (fArr == null) {
            matrixConvertMatrixToAndroidGraphicsMatrix = new android.graphics.Matrix();
        } else {
            matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        }
        if (z) {
            type = VideoFrame.TextureBuffer.Type.OES;
        } else {
            type = VideoFrame.TextureBuffer.Type.RGB;
        }
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(i2, i3, type, i, matrixConvertMatrixToAndroidGraphicsMatrix, this, runnable);
        textureBufferImpl.updateCaptureMs(TimeUtils.currentTimeMs());
        VideoFrame videoFrame = new VideoFrame(textureBufferImpl, i4, 1000 * j);
        onFrame(videoFrame);
        videoFrame.release();
        return 0;
    }
}

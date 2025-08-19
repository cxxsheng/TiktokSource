package com.ss.avframework.opengl;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.app.LiveCoreApp;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.BgRenderManager;
import com.ss.avframework.livestreamv2.render.DirectVideoMixer;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLRenderViewWrapper;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class GLRenderViewWrapper extends RenderVideoSink {
    public RectF mAdjustedCropRectF;
    public RectF mAdjustedDisplayRectF;
    public BgRenderManager mBgRenderManager;
    public boolean mCustomMode;
    public long mElement;
    public boolean mEnableBitmapRender;
    public boolean mFitMode;
    public int mFrameHeight;
    public int mFrameWidth;
    public boolean mMirrorX;
    public boolean mMirrorY;
    public final String mName;
    public final float[] mRenderArray;
    public WeakReference<RenderFilter> mRenderFilter;
    public boolean mSizedChanged;
    public int mTargetFixedMaxHeight;
    public boolean mTargetFixedMaxSizeChanged;
    public int mTargetFixedMaxWidth;
    public RectF mUserSetCropRectF;
    public RectF mUserSetDisplayRectF;
    public final WeakReference<DirectVideoMixer> mVideoMixer;
    public final View mView;
    public int mViewHeight;
    public int mViewWidth;
    public int mWindHeight;
    public int mWindWidth;
    public final Handler mWorkThreadHandler;

    private native long nativeCreateGLRenderElement(long j);

    private native long nativeGetPreviewFps(long j);

    private native void nativeOnFrameAvailable(long j, VideoFrame videoFrame);

    private native void nativeReleaseGLRenderElement(long j);

    private native void nativeSetBgBitmapInfo(long j, boolean z, int i, float[] fArr, float[] fArr2, int i2, int i3);

    private native void nativeSetDisplay(long j, View view);

    @Override // com.ss.avframework.engine.VideoSink
    public void OnDiscardedFrame() {
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public boolean isEnable() {
        return false;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        return 0;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable) {
        return 0;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        return 0;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable) {
        return 0;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void setEnable(boolean z) {
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setRenderInfoListener(RenderVideoSink.RenderInfoListener renderInfoListener) {
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindHeight() {
        return this.mWindHeight;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public int getWindWidth() {
        return this.mWindWidth;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isFitMode() {
        return this.mFitMode;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public String name() {
        return this.mName;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
    public float getRealRatePerSeconds() {
        return nativeGetPreviewFps(this.mElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBitmapInfo$0() {
        this.mBgRenderManager.prepareBitmap(this.mWindWidth, this.mWindHeight);
    }

    private void checkForUpdateBitmapInfo() {
        BgRenderManager bgRenderManager;
        if (this.mEnableBitmapRender && (bgRenderManager = this.mBgRenderManager) != null && bgRenderManager.isBitmapChange() && this.mWindWidth > 0 && this.mWindHeight > 0) {
            updateBitmapInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRelease() {
        AVLog.iow("GLRenderViewWrapper", "GLRenderViewWrapper released.");
        BgRenderManager bgRenderManager = this.mBgRenderManager;
        if (bgRenderManager != null) {
            bgRenderManager.release();
        }
        long j = this.mElement;
        if (j > 0) {
            nativeReleaseGLRenderElement(j);
            this.mElement = 0L;
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        Handler handler = this.mWorkThreadHandler;
        if (handler == null || !handler.post(new Runnable() { // from class: X.0Od8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.doRelease();
            }
        })) {
            doRelease();
        }
    }

    private void checkFixedSize() {
        View view = this.mView;
        if (view instanceof SurfaceView) {
            if ((this.mTargetFixedMaxWidth > 0 && this.mTargetFixedMaxHeight > 0) || this.mTargetFixedMaxSizeChanged) {
                SurfaceView surfaceView = (SurfaceView) view;
                int width = surfaceView.getWidth();
                int height = surfaceView.getHeight();
                if (this.mViewWidth != width || this.mViewHeight != height || this.mTargetFixedMaxSizeChanged) {
                    this.mViewWidth = width;
                    this.mViewHeight = height;
                    reCalculateView(surfaceView);
                }
                this.mTargetFixedMaxSizeChanged = false;
            }
        }
    }

    private void updateBitmapInfo() {
        ThreadUtils.invokeAtFrontUninterruptibly(GLThreadManager.getMainGlHandle(), new Runnable() { // from class: X.0Od9
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$updateBitmapInfo$0();
            }
        });
        VideoFrame bgVideoFrame = this.mBgRenderManager.getBgVideoFrame();
        if (bgVideoFrame != null && (bgVideoFrame.getBuffer() instanceof VideoFrame.TextureBuffer)) {
            bgVideoFrame.retain();
            nativeSetBgBitmapInfo(this.mElement, this.mEnableBitmapRender, ((VideoFrame.TextureBuffer) bgVideoFrame.getBuffer()).getTextureId(), this.mBgRenderManager.getBitMapTexMatrix(), this.mBgRenderManager.getBitMapPrj(), bgVideoFrame.getRotatedWidth(), bgVideoFrame.getRotatedHeight());
            bgVideoFrame.release();
        }
    }

    public static /* synthetic */ void lambda$reCalculateView$2(SurfaceView surfaceView) {
        surfaceView.getHolder().setSizeFromLayout();
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public boolean isMirror(boolean z) {
        if (z) {
            return this.mMirrorX;
        }
        return this.mMirrorY;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void registerToRenderFilter(IRenderFilter iRenderFilter) {
        if (iRenderFilter instanceof RenderFilter) {
            this.mRenderFilter = new WeakReference<>(iRenderFilter);
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setFitMode(boolean z) {
        if (this.mFitMode != z) {
            this.mFitMode = z;
            this.mSizedChanged = true;
        }
    }

    private boolean checkFrameSize(VideoFrame videoFrame) {
        float rotatedWidth = videoFrame.getRotatedWidth();
        float rotatedHeight = videoFrame.getRotatedHeight();
        int i = (int) rotatedWidth;
        if (this.mFrameWidth == i && this.mFrameHeight == ((int) rotatedHeight)) {
            return false;
        }
        this.mFrameWidth = i;
        this.mFrameHeight = (int) rotatedHeight;
        return true;
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        RenderFilter renderFilter;
        checkFixedSize();
        WeakReference<RenderFilter> weakReference = this.mRenderFilter;
        if (weakReference != null && (renderFilter = weakReference.get()) != null && renderFilter.process(this.mName, videoFrame)) {
            return;
        }
        onFrame(videoFrame, this.mUserSetCropRectF, this.mUserSetDisplayRectF);
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setBitMap(Bitmap bitmap) {
        boolean z;
        if (this.mBgRenderManager == null) {
            this.mBgRenderManager = new BgRenderManager(null);
        }
        this.mBgRenderManager.setBitMap(bitmap);
        if (bitmap != null) {
            z = true;
        } else {
            z = false;
        }
        this.mEnableBitmapRender = z;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCustomMode(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("setCustomMode enable:");
        sb.append(z);
        AVLog.iow("GLRenderViewWrapper", StringBuilderCache.release(sb));
        this.mCustomMode = true;
    }

    private RectF checkCustomMode(RectF rectF) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.mCustomMode) {
            RectF rectF2 = new RectF(rectF);
            if ((rectF2.width() <= 0.0f || rectF2.height() <= 0.0f) && (i = this.mFrameWidth) > (i2 = this.mFrameHeight) && (i3 = this.mWindWidth) < (i4 = this.mWindHeight)) {
                rectF2.right = 1.0f;
                rectF2.bottom = rectF2.top + (((i3 * i2) / i) / i4);
                return rectF2;
            }
        }
        return rectF;
    }

    private void reCalculateView(final SurfaceView surfaceView) {
        int i;
        int i2;
        int i3 = this.mTargetFixedMaxWidth;
        int i4 = this.mViewWidth;
        if (i3 < i4 && (i = this.mTargetFixedMaxHeight) < (i2 = this.mViewHeight)) {
            double dMin = Math.min(i4 / i3, i2 / i);
            final int i5 = ((((int) (this.mViewWidth / dMin)) + 1) / 2) * 2;
            final int i6 = ((((int) (this.mViewHeight / dMin)) + 1) / 2) * 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReCalculateView setFixedSize:");
            sb.append(i5);
            sb.append("x");
            sb.append(i6);
            sb.append(", viewSize:");
            sb.append(this.mViewWidth);
            sb.append("x");
            sb.append(this.mViewHeight);
            AVLog.logKibana(5, "GLRenderViewWrapper", StringBuilderCache.release(sb), null);
            TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0Od5
                @Override // java.lang.Runnable
                public final void run() {
                    GLRenderViewWrapper.lambda$reCalculateView$1(surfaceView, i5, i6);
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ReCalculateView setSizeFromLayout: viewSize:");
        sb2.append(this.mViewWidth);
        sb2.append("x");
        sb2.append(this.mViewHeight);
        AVLog.logKibana(5, "GLRenderViewWrapper", StringBuilderCache.release(sb2), null);
        TimonTransmit.android_view_View_post(surfaceView, new Runnable() { // from class: X.0Od6
            @Override // java.lang.Runnable
            public final void run() {
                GLRenderViewWrapper.lambda$reCalculateView$2(surfaceView);
            }
        });
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        if (checkRectChange(rectF, rectF2)) {
            this.mSizedChanged = true;
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setMirror(boolean z, boolean z2) {
        if (z2) {
            if (this.mMirrorX != z) {
                this.mMirrorX = z;
                this.mSizedChanged = true;
                return;
            }
            return;
        }
        if (this.mMirrorY == z) {
            return;
        }
        this.mMirrorY = z;
        this.mSizedChanged = true;
    }

    private boolean checkRectChange(RectF rectF, RectF rectF2) {
        if (rectF == null) {
            rectF = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        }
        if (rectF2 == null) {
            rectF2 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        }
        if (rectF2.equals(this.mUserSetDisplayRectF) && rectF.equals(this.mUserSetCropRectF)) {
            return false;
        }
        this.mUserSetCropRectF = rectF;
        this.mUserSetDisplayRectF = rectF2;
        return true;
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void setTargetFixedMaxSize(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTargetFixedMaxSize:");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        AVLog.iow("GLRenderViewWrapper", StringBuilderCache.release(sb));
        this.mTargetFixedMaxWidth = i;
        this.mTargetFixedMaxHeight = i2;
        this.mTargetFixedMaxSizeChanged = true;
    }

    private void onSurfaceSizeChanged(int i, int i2) {
        if (this.mWindWidth == i && this.mWindHeight == i2) {
            return;
        }
        if (i <= 1 && i2 <= 1) {
            return;
        }
        this.mWindWidth = i;
        this.mWindHeight = i2;
        DirectVideoMixer directVideoMixer = this.mVideoMixer.get();
        if (directVideoMixer != null) {
            directVideoMixer.updateSize(i, i2);
        }
        this.mSizedChanged = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surface Change(");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(")");
        sb.append(this);
        AVLog.ioi("GLRenderViewWrapper", StringBuilderCache.release(sb));
    }

    private boolean checkCropAndDisplay(RectF rectF, RectF rectF2) {
        RectF rectFCheckCustomMode;
        float f;
        float f2;
        float f3;
        float f4;
        boolean z = false;
        if (this.mWindHeight <= 0 || this.mWindWidth <= 0 || (rectFCheckCustomMode = checkCustomMode(rectF2)) == null) {
            return false;
        }
        float fWidth = (rectFCheckCustomMode.width() * this.mWindWidth) / (rectFCheckCustomMode.height() * this.mWindHeight);
        float fWidth2 = (rectF.width() * this.mFrameWidth) / (rectF.height() * this.mFrameHeight);
        RectF rectF3 = new RectF(rectF);
        RectF rectF4 = new RectF(rectFCheckCustomMode);
        if (!this.mFitMode) {
            if (fWidth2 < fWidth) {
                float fHeight = (rectF.height() - (fWidth2 / fWidth)) / 2.0f;
                rectF3.top += fHeight;
                rectF3.bottom -= fHeight;
            } else {
                float fWidth3 = (rectF.width() - (fWidth / fWidth2)) / 2.0f;
                rectF3.left += fWidth3;
                rectF3.right -= fWidth3;
            }
        } else if (fWidth2 < fWidth) {
            float fWidth4 = (rectFCheckCustomMode.width() - (fWidth / fWidth2)) / 2.0f;
            rectF4.left += fWidth4;
            rectF4.right -= fWidth4;
        } else {
            float fHeight2 = (rectFCheckCustomMode.height() - (fWidth2 / fWidth)) / 2.0f;
            rectF4.top += fHeight2;
            rectF4.right -= fHeight2;
        }
        if (!rectF3.equals(this.mAdjustedCropRectF)) {
            this.mAdjustedCropRectF = rectF3;
            float[] fArr = this.mRenderArray;
            boolean z2 = this.mMirrorX;
            if (!z2) {
                f = rectF3.left;
            } else {
                f = rectF3.right;
            }
            fArr[0] = f;
            boolean z3 = this.mMirrorY;
            if (!z3) {
                f2 = rectF3.top;
            } else {
                f2 = rectF3.bottom;
            }
            fArr[1] = f2;
            if (!z2) {
                f3 = rectF3.right;
            } else {
                f3 = rectF3.left;
            }
            fArr[2] = f3;
            if (!z3) {
                f4 = rectF3.bottom;
            } else {
                f4 = rectF3.top;
            }
            fArr[3] = f4;
            z = true;
        }
        if (!rectF4.equals(this.mAdjustedDisplayRectF)) {
            this.mAdjustedDisplayRectF = rectF4;
            float[] fArr2 = this.mRenderArray;
            fArr2[4] = rectF4.left;
            fArr2[5] = rectF4.top;
            fArr2[6] = rectF4.right;
            fArr2[7] = rectF4.bottom;
            return true;
        }
        return z;
    }

    public static /* synthetic */ void lambda$reCalculateView$1(SurfaceView surfaceView, int i, int i2) {
        surfaceView.getHolder().setFixedSize(i, i2);
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink
    public void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2) {
        if (checkFrameSize(videoFrame) || checkRectChange(rectF, rectF2)) {
            this.mSizedChanged = true;
        }
        if (this.mSizedChanged && checkCropAndDisplay(rectF, rectF2)) {
            LiveCoreApp.nativeSetFloatArrayPropCpp(this.mElement, "RENDER_INFO", this.mRenderArray, 8);
            this.mSizedChanged = false;
        }
        checkForUpdateBitmapInfo();
        nativeOnFrameAvailable(this.mElement, videoFrame);
    }

    public GLRenderViewWrapper(DirectVideoMixer directVideoMixer, View view, long j, boolean z, String str, Handler handler) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Create GLRenderViewWrapper @");
        sb.append(directVideoMixer);
        AVLog.iow("GLRenderViewWrapper", StringBuilderCache.release(sb));
        LiveCoreApp.init();
        this.mName = str;
        this.mWorkThreadHandler = handler;
        this.mVideoMixer = new WeakReference<>(directVideoMixer);
        long jNativeCreateGLRenderElement = nativeCreateGLRenderElement(j);
        this.mElement = jNativeCreateGLRenderElement;
        this.mView = view;
        this.mRenderArray = new float[]{0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        nativeSetDisplay(jNativeCreateGLRenderElement, view);
    }
}

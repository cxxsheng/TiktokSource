package com.ss.avframework.livestreamv2.core;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.livestreamv2.render.DirectVideoMixer;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderViewFactory;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class LayerControl implements ILayerControlExt, View.OnTouchListener {
    public static final AtomicInteger mAtomicInteger = new AtomicInteger(0);
    public final String TAG = "LayerControl";
    public final boolean mCreateTrackOptimize;
    public long mIntervalUs;
    public LayerEventListener mLayerEventListener;
    public final List<ILayerControlExt.ILayerExt> mLayers;
    public long mNextFrameTimestampUs;
    public String mOriginName;
    public RenderVideoSink mRenderView;
    public DirectVideoMixer mVideoMixer;

    public interface LayerEventListener {
        void onHide();

        void onShow();

        boolean onTouch(View view, MotionEvent motionEvent);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer[] getLayers() {
        return null;
    }

    public class Layer extends RenderVideoSink implements ILayerControlExt.ILayerExt, TextureBufferImpl.ToI420Interface {
        public int mAnimationMode;
        public FrameAnimationBase mCurrentAnimation;
        public int mHeight;
        public String mName;
        public FrameAnimationBase mNextAnimation;
        public boolean mPause;
        public int mTrackId;
        public VideoMixer.VideoMixerDescription mVideoMixerDescription;
        public int mWidth;
        public boolean mFirstFrame = true;
        public VideoFrameStatics mRealRateStatistict = new VideoFrameStatics(1000);

        @Override // com.ss.avframework.engine.VideoSink
        public void OnDiscardedFrame() {
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public Canvas lockCanvas() {
            return null;
        }

        @Override // com.ss.avframework.engine.VideoSink
        public void onFrame(VideoFrame videoFrame) {
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void pause() {
            this.mPause = true;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void registerToRenderFilter(IRenderFilter iRenderFilter) {
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void resume() {
            this.mPause = false;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setBitMap(Bitmap bitmap) {
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setTargetFixedMaxSize(int i, int i2) {
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void unlockCanvasAndPost(Canvas canvas, long j) {
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public int getHeight() {
            return this.mHeight;
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public VideoMixer.VideoMixerDescription getLayerDescription() {
            return this.mVideoMixerDescription;
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public int getWidth() {
            return this.mWidth;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public String name() {
            return this.mName;
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public void release() {
            dispose();
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int getWindHeight() {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int getWindWidth() {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public boolean isFitMode() {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
        public int getMixerOutHeight() {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                return directVideoMixer.getHeight();
            }
            return -1;
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
        public int getMixerOutWidth() {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                return directVideoMixer.getWidth();
            }
            return -1;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public float getRealRatePerSeconds() {
            VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
            if (videoFrameStatics != null) {
                return videoFrameStatics.getRealRatePerSecond();
            }
            return -1.0f;
        }

        public void removeTrackFromVideoMix() {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                directVideoMixer.removeTrack(this.mTrackId);
            }
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public boolean isEnable() {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null && directVideoMixer.isEnable(this.mTrackId)) {
                return true;
            }
            return false;
        }

        public void dispose() {
            synchronized (LayerControl.this.mLayers) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Remove Layer(name:");
                sb.append(name());
                sb.append(",w:");
                sb.append(getWidth());
                sb.append(",h:");
                sb.append(getHeight());
                sb.append(")");
                AVLog.ioi("LayerControl", StringBuilderCache.release(sb));
                DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
                if (directVideoMixer != null) {
                    directVideoMixer.removeTrack(this.mTrackId);
                }
                LayerControl.this.mLayers.remove(this);
            }
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public boolean isMirror(boolean z) {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setCustomMode(boolean z) {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setFitMode(boolean z) {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setRenderInfoListener(RenderVideoSink.RenderInfoListener renderInfoListener) {
            throw new AndroidRuntimeException("BUG! should no be here");
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void setVisibility(int i) {
            throw new AndroidRuntimeException("Support later version");
        }

        @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
        public VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
            throw new AndroidRuntimeException("BUG! Should not be here.");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void setEnable(boolean z) {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                directVideoMixer.setEnable(this.mTrackId, z);
            }
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
            VideoMixer.VideoMixerDescription videoMixerDescription2;
            if (videoMixerDescription != null && (videoMixerDescription2 = this.mVideoMixerDescription) != null) {
                videoMixerDescription2.copy(videoMixerDescription);
                DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
                if (directVideoMixer != null) {
                    synchronized (directVideoMixer) {
                        directVideoMixer.updateDescription(this.mTrackId, this.mVideoMixerDescription);
                    }
                }
            }
        }

        private void animationUpdateOnPerFrame(VideoMixer.VideoMixerTexture videoMixerTexture) {
            if (this.mNextAnimation != null) {
                FrameAnimationBase frameAnimationBase = this.mCurrentAnimation;
                if (frameAnimationBase != null) {
                    frameAnimationBase.restore();
                    this.mCurrentAnimation = null;
                }
                this.mCurrentAnimation = this.mNextAnimation;
                this.mNextAnimation = null;
            }
            FrameAnimationBase frameAnimationBase2 = this.mCurrentAnimation;
            if (frameAnimationBase2 != null) {
                if (frameAnimationBase2.valid()) {
                    this.mCurrentAnimation.update(videoMixerTexture);
                } else {
                    this.mCurrentAnimation.restore();
                    this.mCurrentAnimation = null;
                }
            }
        }

        public void renderFrame(VideoMixer.VideoMixerTexture videoMixerTexture) {
            animationUpdateOnPerFrame(videoMixerTexture);
            if (this.mFirstFrame) {
                updateFrameInfo(videoMixerTexture.getWidth(), videoMixerTexture.getHeight());
                this.mFirstFrame = false;
            }
            LayerControl layerControl = LayerControl.this;
            DirectVideoMixer directVideoMixer = layerControl.mVideoMixer;
            if (!this.mPause && directVideoMixer != null && layerControl.keepFrame(TimeUtils.nanoTime() / 1000)) {
                VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
                if (videoFrameStatics != null) {
                    videoFrameStatics.add();
                }
                directVideoMixer.onFrame(this.mTrackId, videoMixerTexture);
            }
        }

        private void animationUpdateOnPerFrame(VideoFrame videoFrame) {
            if (this.mNextAnimation != null) {
                FrameAnimationBase frameAnimationBase = this.mCurrentAnimation;
                if (frameAnimationBase != null) {
                    frameAnimationBase.restore();
                    this.mCurrentAnimation = null;
                }
                this.mCurrentAnimation = this.mNextAnimation;
                this.mNextAnimation = null;
            }
            FrameAnimationBase frameAnimationBase2 = this.mCurrentAnimation;
            if (frameAnimationBase2 != null) {
                if (frameAnimationBase2.valid()) {
                    this.mCurrentAnimation.update(videoFrame);
                } else {
                    this.mCurrentAnimation.restore();
                    this.mCurrentAnimation = null;
                }
            }
        }

        public void renderFrame(VideoFrame videoFrame) {
            animationUpdateOnPerFrame(videoFrame);
            if (this.mFirstFrame) {
                updateFrameInfo(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
                this.mFirstFrame = false;
            }
            LayerControl layerControl = LayerControl.this;
            DirectVideoMixer directVideoMixer = layerControl.mVideoMixer;
            if (!this.mPause && directVideoMixer != null && layerControl.keepFrame(videoFrame.getTimestampNs() / 1000)) {
                VideoFrameStatics videoFrameStatics = this.mRealRateStatistict;
                if (videoFrameStatics != null) {
                    videoFrameStatics.add();
                }
                if (directVideoMixer.isDirectRenderWhenOneLayerOnly() && LayerControl.this.layerSize() < 2) {
                    LayerControl.this.mRenderView.onFrameOnJava(videoFrame);
                } else {
                    directVideoMixer.onFrame(this.mTrackId, videoFrame);
                }
            }
        }

        private void updateFrameInfo(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void setMirror(boolean z, boolean z2) {
            throw new AndroidRuntimeException("BUG! should not be here");
        }

        public void createMixerTrack(String str, VideoMixer.VideoMixerDescription videoMixerDescription) {
            LayerControl layerControl = LayerControl.this;
            DirectVideoMixer directVideoMixer = layerControl.mVideoMixer;
            if (directVideoMixer != null) {
                if (layerControl.mCreateTrackOptimize && videoMixerDescription != null) {
                    this.mTrackId = directVideoMixer.createTrack(videoMixerDescription);
                } else {
                    this.mTrackId = directVideoMixer.createTrack();
                }
                LayerControl.this.mVideoMixer.setLayerName(this.mTrackId, str);
                this.mVideoMixerDescription = LayerControl.this.mVideoMixer.getDescription(this.mTrackId);
            }
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public void onFrame(VideoFrame videoFrame, RectF rectF, RectF rectF2) {
            throw new AndroidRuntimeException("Should not be here!");
        }

        @Override // com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void setAnimationMode(int i, long j, RectF rectF) {
            this.mNextAnimation = FrameAnimationFactory.create(i, this, j, rectF, 30);
            this.mAnimationMode = i;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
            return pushVideoFrame(byteBuffer, i, i2, i3, j, null);
        }

        public Layer(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            this.mName = str;
            this.mWidth = i;
            this.mHeight = i2;
            createMixerTrack(str, videoMixerDescription);
            updateDescription(videoMixerDescription);
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j, Runnable runnable) {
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
            JavaI420Buffer javaI420BufferWrap = JavaI420Buffer.wrap(i, i2, byteBufferSlice, i, byteBufferSlice2, i4, byteBuffer.slice(), i4, 0L, null);
            javaI420BufferArr[0] = javaI420BufferWrap;
            javaI420BufferWrap.setColorRange(i3);
            VideoFrame videoFrame = new VideoFrame(javaI420BufferArr[0], 0, 0L);
            renderFrame(videoFrame);
            videoFrame.release();
            return 0;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
            int i5;
            if (z) {
                i5 = VideoMixer.TEXTURE_TYPE_OES;
            } else {
                i5 = VideoMixer.TEXTURE_TYPE_2D;
            }
            renderFrame(new VideoMixer.VideoMixerTexture(i2, i3, i4, i5, new int[]{i, 0, 0}, fArr, 0));
            return 0;
        }

        @Override // com.ss.avframework.opengl.RenderVideoSink
        public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Runnable runnable) {
            Matrix matrixConvertMatrixToAndroidGraphicsMatrix;
            VideoFrame.TextureBuffer.Type type;
            if (fArr == null) {
                matrixConvertMatrixToAndroidGraphicsMatrix = new Matrix();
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
            renderFrame(videoFrame);
            videoFrame.release();
            return 0;
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public RenderVideoSink getRenderView() {
        return this.mRenderView;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public VideoMixer getVideoMixer() {
        return this.mVideoMixer;
    }

    public static int getStreamId() {
        return mAtomicInteger.incrementAndGet();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer getLocalOriginLayer() {
        return findLayer(this.mOriginName);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int layerSize() {
        return this.mLayers.size();
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void pause() {
        LayerEventListener layerEventListener = this.mLayerEventListener;
        if (layerEventListener != null) {
            layerEventListener.onHide();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void resume() {
        LayerEventListener layerEventListener = this.mLayerEventListener;
        if (layerEventListener != null) {
            layerEventListener.onShow();
        }
    }

    public class DirectLayer extends Layer {
        public RectF mRect;

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void dispose() {
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                directVideoMixer.enableDirectRender(false);
            }
            super.dispose();
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public boolean isEnable() {
            VideoMixer.VideoMixerDescription videoMixerDescription = this.mVideoMixerDescription;
            if (videoMixerDescription != null && (videoMixerDescription.flags & 8) == 0) {
                return true;
            }
            return false;
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
        public void renderFrame(VideoMixer.VideoMixerTexture videoMixerTexture) {
            throw new AndroidRuntimeException("later support");
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void updateDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
            if (videoMixerDescription != null) {
                this.mVideoMixerDescription.copy(videoMixerDescription);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.opengl.RenderVideoSink, com.ss.avframework.livestreamv2.core.ILayerControl.ILayer
        public void setEnable(boolean z) {
            VideoMixer.VideoMixerDescription videoMixerDescription = this.mVideoMixerDescription;
            if (videoMixerDescription != null) {
                if (z) {
                    videoMixerDescription.flags &= -9;
                } else {
                    videoMixerDescription.flags |= 8;
                }
            }
            DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
            if (directVideoMixer != null) {
                directVideoMixer.enableDirectRender(z);
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer, com.ss.avframework.livestreamv2.core.ILayerControlExt.ILayerExt
        public void renderFrame(VideoFrame videoFrame) {
            if (isEnable() && LayerControl.this.keepFrame(videoFrame.getTimestampNs() / 1000)) {
                DirectVideoMixer directVideoMixer = LayerControl.this.mVideoMixer;
                if (!this.mPause && directVideoMixer != null) {
                    directVideoMixer.onDirectFrame(videoFrame);
                }
            }
        }

        @Override // com.ss.avframework.livestreamv2.core.LayerControl.Layer
        public void createMixerTrack(String str, VideoMixer.VideoMixerDescription videoMixerDescription) {
            this.mTrackId = -1;
            this.mVideoMixerDescription = VideoMixer.VideoMixerDescription.FILL();
            setEnable(false);
        }

        public DirectLayer(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            super(str, i, i2, videoMixerDescription);
            updateDescription(videoMixerDescription);
        }
    }

    private void releaseSurface() {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.release();
            this.mRenderView = null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int getCanvasHeight() {
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        if (directVideoMixer != null) {
            return directVideoMixer.getHeight();
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public int getCanvasWidth() {
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        if (directVideoMixer != null) {
            return directVideoMixer.getWidth();
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public float getRealRenderFps() {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            return renderVideoSink.getRealRatePerSeconds();
        }
        return 0.0f;
    }

    public int getRenderViewHeight() {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            return renderVideoSink.getWindHeight();
        }
        return 0;
    }

    public int getRenderViewWidth() {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            return renderVideoSink.getWindWidth();
        }
        return 0;
    }

    public boolean isDirectRenderMode() {
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        if (directVideoMixer != null) {
            return directVideoMixer.isDirectRenderMode();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public boolean isFitMode() {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            return renderVideoSink.isFitMode();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void reportLayerControlLayersInfo() {
        VideoMixer videoMixer = getVideoMixer();
        if (videoMixer != null) {
            videoMixer.reportLayersInfo();
        }
    }

    public void dump() {
        String string;
        synchronized (this.mLayers) {
            for (ILayerControlExt.ILayerExt iLayerExt : this.mLayers) {
                if (iLayerExt != null) {
                    VideoMixer.VideoMixerDescription layerDescription = iLayerExt.getLayerDescription();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Dump Layer(name:");
                    sb.append(iLayerExt.name());
                    sb.append(",w:");
                    sb.append(iLayerExt.getWidth());
                    sb.append(",h:");
                    sb.append(iLayerExt.getHeight());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (layerDescription == null) {
                        string = "";
                    } else {
                        string = layerDescription.toString();
                    }
                    sb.append(string);
                    AVLog.ioi("LayerControl", StringBuilderCache.release(sb));
                }
            }
        }
    }

    public void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Release ");
        sb.append(this);
        AVLog.ioi("LayerControl", StringBuilderCache.release(sb));
        dump();
        synchronized (this.mLayers) {
            Iterator<ILayerControlExt.ILayerExt> it = this.mLayers.iterator();
            while (it.hasNext()) {
                ((Layer) it.next()).removeTrackFromVideoMix();
            }
            this.mLayers.clear();
        }
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.release();
            this.mRenderView = null;
        }
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        if (directVideoMixer != null) {
            synchronized (directVideoMixer) {
                this.mVideoMixer.release();
                this.mVideoMixer = null;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setEventListener(LayerEventListener layerEventListener) {
        this.mLayerEventListener = layerEventListener;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setLocalOrigin(String str) {
        this.mOriginName = str;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer getLayer(String str) {
        return findLayer(str);
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setBgBitmap(Bitmap bitmap) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.setBitMap(bitmap);
        }
    }

    public void setDirectRenderWhenOneLayerOnly(boolean z) {
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        if (directVideoMixer != null) {
            directVideoMixer.setDirectRenderWhenOneLayerOnly(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setFitMode(boolean z) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.setFitMode(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public boolean isMirror(boolean z) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            return renderVideoSink.isMirror(z);
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setOriginTriggering(String str) {
        ILayerControlExt.ILayerExt iLayerExtFindLayer = findLayer(str);
        if (iLayerExtFindLayer != null) {
            this.mVideoMixer.setOriginTrackIndex(((Layer) iLayerExtFindLayer).mTrackId);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setPreViewFps(int i) {
        if (i != 0) {
            this.mIntervalUs = 1000000 / i;
        } else {
            this.mIntervalUs = 0L;
        }
    }

    public LayerControl(boolean z) {
        this.mCreateTrackOptimize = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Construct ");
        sb.append(this);
        AVLog.ioi("LayerControl", StringBuilderCache.release(sb));
        this.mLayers = new ArrayList();
    }

    private ILayerControlExt.ILayerExt findLayer(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.mLayers) {
            for (ILayerControlExt.ILayerExt iLayerExt : this.mLayers) {
                if (iLayerExt.name().equals(str)) {
                    return iLayerExt;
                }
            }
            return null;
        }
    }

    public boolean keepFrame(long j) {
        if (this.mIntervalUs <= 0) {
            return true;
        }
        long j2 = this.mNextFrameTimestampUs;
        if (j2 != 0) {
            long j3 = j2 - j;
            long jAbs = Math.abs(j3);
            long j4 = this.mIntervalUs;
            if (jAbs < j4 * 2) {
                if (j3 > 0) {
                    return false;
                }
                this.mNextFrameTimestampUs += j4;
                return true;
            }
        }
        this.mNextFrameTimestampUs = j + (this.mIntervalUs / 2);
        return true;
    }

    private void addLayer(ILayerControlExt.ILayerExt iLayerExt) {
        synchronized (this.mLayers) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create Layer(name:");
            sb.append(iLayerExt.name());
            sb.append(",w:");
            sb.append(iLayerExt.getWidth());
            sb.append(",h:");
            sb.append(iLayerExt.getHeight());
            sb.append(")");
            AVLog.ioi("LayerControl", StringBuilderCache.release(sb));
            if (!this.mLayers.contains(iLayerExt)) {
                this.mLayers.add(iLayerExt);
            } else {
                throw new AndroidRuntimeException("BUG");
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setCropAndDisplayRect(RectF rectF, RectF rectF2) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.setCropAndDisplayRect(rectF, rectF2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public void setMirror(boolean z, boolean z2) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.setMirror(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public void setTargetFixedMaxSize(int i, int i2) {
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.setTargetFixedMaxSize(i, i2);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        LayerEventListener layerEventListener = this.mLayerEventListener;
        if (layerEventListener != null) {
            return layerEventListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControl
    public ILayerControl.ILayer createLayer(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2) {
        return createLayerExt(str, videoMixerDescription, i, i2, 1);
    }

    public void setDisplay(View view, Handler handler, String str, long j) {
        DirectVideoMixer directVideoMixer = this.mVideoMixer;
        boolean z = true;
        if (directVideoMixer == null) {
            DirectVideoMixer directVideoMixer2 = new DirectVideoMixer(j);
            this.mVideoMixer = directVideoMixer2;
            directVideoMixer2.setEnable(true);
            directVideoMixer = this.mVideoMixer;
        }
        if (view == null) {
            directVideoMixer.updateView(null);
            releaseSurface();
            return;
        }
        RenderVideoSink renderVideoSinkCreateRenderVideoSink = RenderViewFactory.createRenderVideoSink(str, view, handler, directVideoMixer, j);
        if ((2 & j) == 0 && (32 & j) == 0) {
            renderVideoSinkCreateRenderVideoSink.setFitMode(false);
        } else {
            renderVideoSinkCreateRenderVideoSink.setFitMode(true);
        }
        if ((4 & j) == 0 && (64 & j) == 0) {
            renderVideoSinkCreateRenderVideoSink.setMirror(false, true);
        } else {
            renderVideoSinkCreateRenderVideoSink.setMirror(true, true);
        }
        if ((8 & j) == 0 && (128 & j) == 0) {
            renderVideoSinkCreateRenderVideoSink.setMirror(false, false);
        } else {
            renderVideoSinkCreateRenderVideoSink.setMirror(true, false);
        }
        if (0 == (j & 1024)) {
            z = false;
        }
        renderVideoSinkCreateRenderVideoSink.setCustomMode(z);
        directVideoMixer.updateView(renderVideoSinkCreateRenderVideoSink);
        RenderVideoSink renderVideoSink = this.mRenderView;
        if (renderVideoSink != null) {
            renderVideoSink.release();
        }
        this.mRenderView = renderVideoSinkCreateRenderVideoSink;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, this);
    }

    public class CanvasLayer extends Layer {
        public CanvasLayer(String str, int i, int i2, VideoMixer.VideoMixerDescription videoMixerDescription) {
            super(str, i, i2, videoMixerDescription);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.ILayerControlExt
    public ILayerControlExt.ILayerExt createLayerExt(String str, VideoMixer.VideoMixerDescription videoMixerDescription, int i, int i2, int i3) {
        ILayerControlExt.ILayerExt canvasLayer;
        if (findLayer(str) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Layer name '");
            sb.append(str);
            sb.append("' already exist.");
            InvalidParameterException invalidParameterException = new InvalidParameterException(StringBuilderCache.release(sb));
            AVLog.ioe("LayerControl", invalidParameterException.getMessage(), invalidParameterException);
            return null;
        }
        if (i3 != 1) {
            if (i3 != 4) {
                canvasLayer = new Layer(str, i, i2, videoMixerDescription);
            } else {
                canvasLayer = new DirectLayer(str, i, i2, videoMixerDescription);
            }
        } else {
            canvasLayer = new CanvasLayer(str, i, i2, videoMixerDescription);
        }
        addLayer(canvasLayer);
        return canvasLayer;
    }
}

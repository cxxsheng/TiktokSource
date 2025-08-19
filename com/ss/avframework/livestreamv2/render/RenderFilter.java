package com.ss.avframework.livestreamv2.render;

import android.content.res.AssetManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.effect.ExternalEffectBridge;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLRenderViewWrapper;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.GlobalGLConverter;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class RenderFilter extends VideoSink implements IRenderFilter, TextureBufferImpl.ToI420Interface {
    public boolean mDeedUpdateNewLayout;
    public int mDropFirstFrames;
    public int mDropFirstFramesMax;
    public IVideoEffectProcessor mEffect;
    public boolean mEnable;
    public final WeakReference<LiveCore> mLiveCore;
    public RenderVideoSink mLocalRenderView;
    public int mMixOutHeight;
    public int mMixOutWidth;
    public VideoMixer mMixer;
    public int mOutHeight;
    public int mOutTex;
    public int mOutWidth;
    public Handler mRenderFilterHandler;
    public SafeHandlerThread mRenderFilterThread;
    public IRenderFilter.RequireLayoutUpdate mRequireLayoutUpdate;
    public final Handler mWorkThreadHandler;
    public boolean mCrashFix = true;
    public boolean mReleased = true;
    public final Object mReleasedFence = new Object();
    public volatile boolean mSingleInputMode = false;
    public List<IRenderFilter.FrameCallBack> mFrameCallBacks = new ArrayList();
    public final Object mCallbackFence = new Object();
    public final Map<String, LayerRectDescription> mLayerDescriptions = new ConcurrentHashMap();

    public static /* synthetic */ void lambda$wrapperFrame$0() {
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void OnDiscardedFrame() {
    }

    public void initLocalLayer() {
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public IVideoEffectProcessor getVideoEffectManager() {
        return this.mEffect;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean isEnable() {
        return this.mEnable;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean isSingleInputMode() {
        return this.mSingleInputMode;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public int getStatus() {
        return !this.mReleased ? 1 : 0;
    }

    public void releaseEffect() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        this.mEffect = null;
        if (iVideoEffectProcessor != null) {
            iVideoEffectProcessor.release();
        }
    }

    public void releaseVideoMixer() {
        VideoMixer videoMixer = this.mMixer;
        this.mMixer = null;
        if (videoMixer != null) {
            videoMixer.release();
        }
    }

    private void registerLocalRenderView() {
        VideoMixer videoMixer = this.mMixer;
        RenderVideoSink renderVideoSink = this.mLocalRenderView;
        if (videoMixer != null && renderVideoSink != null) {
            videoMixer.setOriginTrackIndex(registerVideoFrameRender(renderVideoSink.name(), renderVideoSink, new RectF(0.0f, 0.0f, 1.0f, 1.0f)));
        }
    }

    private void unregisterLocalRenderView() {
        RenderVideoSink renderVideoSink = this.mLocalRenderView;
        VideoMixer videoMixer = this.mMixer;
        if (renderVideoSink != null && videoMixer != null) {
            videoMixer.setOriginTrackIndex(-1);
            unRegisterVideoFrameRender(renderVideoSink.name());
        }
    }

    public String getExternalEffectError() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeRenderFilter)) {
            return ((ExternalEffectBridge) iVideoEffectProcessor).getErrorCount();
        }
        return "";
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        if (!this.mReleased) {
            synchronized (this.mReleasedFence) {
                ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        VideoMixer videoMixer;
                        RenderFilter renderFilter = RenderFilter.this;
                        if (!renderFilter.mReleased) {
                            renderFilter.mReleased = true;
                            renderFilter.mEnable = false;
                            if (renderFilter.mCrashFix && (videoMixer = renderFilter.mMixer) != null) {
                                videoMixer.removeAllVideoSink();
                            }
                            RenderFilter.super.release();
                            RenderFilter.this.releaseEffect();
                            RenderFilter.this.releaseVideoMixer();
                            RenderFilter.this.mLayerDescriptions.clear();
                        }
                    }
                });
                SafeHandlerThread safeHandlerThread = this.mRenderFilterThread;
                if (safeHandlerThread != null) {
                    SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
                    this.mRenderFilterThread = null;
                }
            }
        }
    }

    private void checkVideoLayout() {
        IRenderFilter.RequireLayoutUpdate requireLayoutUpdate = this.mRequireLayoutUpdate;
        VideoMixer videoMixer = this.mMixer;
        if (requireLayoutUpdate != null && this.mDeedUpdateNewLayout && videoMixer != null) {
            this.mDeedUpdateNewLayout = false;
            int size = this.mLayerDescriptions.size();
            if ((requireLayoutUpdate.updateLayout(this.mLayerDescriptions, size) & 1) > 0) {
                if (this.mLayerDescriptions.size() == size) {
                    synchronized (this.mLayerDescriptions) {
                        StringBuilder sb = new StringBuilder("requireNewLayoutUpdate:");
                        Iterator<Map.Entry<String, LayerRectDescription>> it = this.mLayerDescriptions.entrySet().iterator();
                        while (it.hasNext()) {
                            LayerRectDescription value = it.next().getValue();
                            if (value != null) {
                                videoMixer.updateDescription(value.layerId, convertToDescription(value.rectValue));
                                sb.append(String.format("[name:%s id:%d x:%.2f y:%.2f w:%.2f h:%.2f ].", value.layerName, Integer.valueOf(value.layerId), Float.valueOf(value.rectValue.left), Float.valueOf(value.rectValue.top), Float.valueOf(value.rectValue.width()), Float.valueOf(value.rectValue.height())));
                            }
                        }
                        AVLog.onLiveCoreAPI("RenderFilter.requireNewLayoutUpdate", sb.toString());
                    }
                    return;
                }
                throw new AndroidRuntimeException("BUG! size error");
            }
        }
    }

    public void setCrashFix(boolean z) {
        this.mCrashFix = z;
    }

    public void setDropFirstFrames(int i) {
        this.mDropFirstFramesMax = i;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void requireNewLayoutUpdate(IRenderFilter.RequireLayoutUpdate requireLayoutUpdate) {
        this.mRequireLayoutUpdate = requireLayoutUpdate;
        this.mDeedUpdateNewLayout = true;
    }

    public static class LayerRectDescription {
        public final int layerId;
        public final String layerName;
        public final RectF rectValue;
        public int renderFlag;
        public final RenderVideoSink renderView;

        public void onRenderFilteredFrame(VideoFrame videoFrame) {
            this.renderView.onFrame(videoFrame, this.rectValue, null);
        }

        public LayerRectDescription(String str, int i, RectF rectF, RenderVideoSink renderVideoSink) {
            this.layerId = i;
            this.layerName = str;
            this.renderFlag = 3;
            this.rectValue = rectF;
            this.renderView = renderVideoSink;
        }
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        if (this.mSingleInputMode) {
            return;
        }
        processEffect(videoFrame);
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setEnable(final boolean z) {
        if (this.mEnable != z) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        Iterator<Map.Entry<String, LayerRectDescription>> it = RenderFilter.this.mLayerDescriptions.entrySet().iterator();
                        while (it.hasNext()) {
                            LayerRectDescription value = it.next().getValue();
                            if (value != null) {
                                value.renderFlag |= 2;
                            }
                        }
                    }
                    RenderFilter renderFilter = RenderFilter.this;
                    renderFilter.mDropFirstFrames = renderFilter.mDropFirstFramesMax;
                    renderFilter.mEnable = z;
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setIProcessorForRenderFilter(IExternalEffectProcessor.IProcessorForRenderFilter iProcessorForRenderFilter) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeRenderFilter)) {
            ((ExternalEffectBridge.ExternalEffectBridgeRenderFilter) iVideoEffectProcessor).setIProcessorForRenderFilter(iProcessorForRenderFilter);
        }
    }

    public void setRenderView(RenderVideoSink renderVideoSink) {
        this.mLocalRenderView = renderVideoSink;
        unregisterLocalRenderView();
        registerLocalRenderView();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean addFrameCallBack(IRenderFilter.FrameCallBack frameCallBack) {
        if (!this.mSingleInputMode) {
            return false;
        }
        synchronized (this.mCallbackFence) {
            if (this.mFrameCallBacks.contains(frameCallBack)) {
                return false;
            }
            this.mFrameCallBacks.add(frameCallBack);
            return true;
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void init(final IRenderFilter.RenderFilterConfig renderFilterConfig) {
        if (this.mReleased) {
            synchronized (this.mReleasedFence) {
                ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        RenderFilter renderFilter = RenderFilter.this;
                        if (renderFilter.mReleased) {
                            renderFilter.mReleased = false;
                            renderFilter.initLocalLayer();
                            RenderFilter.this.initVideoMixer(renderFilterConfig);
                            RenderFilter.this.initEffect(renderFilterConfig);
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean removeFrameCallBack(IRenderFilter.FrameCallBack frameCallBack) {
        if (!this.mSingleInputMode) {
            return false;
        }
        synchronized (this.mCallbackFence) {
            if (!this.mFrameCallBacks.contains(frameCallBack)) {
                return false;
            }
            this.mFrameCallBacks.remove(frameCallBack);
            return true;
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void unRegisterVideoFrameRender(String str) {
        VideoMixer videoMixer;
        synchronized (this.mLayerDescriptions) {
            LayerRectDescription layerRectDescriptionRemove = this.mLayerDescriptions.remove(str);
            if (layerRectDescriptionRemove != null && (videoMixer = this.mMixer) != null) {
                videoMixer.removeTrack(layerRectDescriptionRemove.layerId);
            }
        }
    }

    private VideoMixer.VideoMixerDescription convertToDescription(RectF rectF) {
        VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
        videoMixerDescriptionFILL.setLeft(rectF.left);
        videoMixerDescriptionFILL.setTop(1.0f - rectF.bottom);
        videoMixerDescriptionFILL.setRight(rectF.right);
        videoMixerDescriptionFILL.setBottom(1.0f - rectF.top);
        videoMixerDescriptionFILL.setMirror(true, true);
        return videoMixerDescriptionFILL;
    }

    public void initVideoMixer(IRenderFilter.RenderFilterConfig renderFilterConfig) {
        if (this.mMixer != null) {
            return;
        }
        VideoMixer videoMixer = new VideoMixer(false);
        videoMixer.setEnable(true);
        videoMixer.addVideoSink(this);
        TEBundle tEBundle = new TEBundle();
        videoMixer.getParameter(tEBundle);
        tEBundle.setInt("vmixer_bg_color", 0);
        tEBundle.setInt("vmixer_width", this.mMixOutWidth);
        tEBundle.setInt("vmixer_height", this.mMixOutHeight);
        tEBundle.setBool("vmixer_planar_render", true);
        videoMixer.setParameter(tEBundle);
        tEBundle.release();
        this.mMixer = videoMixer;
        registerLocalRenderView();
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public boolean pushVideoFrameInSingleInputMode(final VideoFrame videoFrame) {
        if (!this.mSingleInputMode) {
            return false;
        }
        if (this.mRenderFilterThread == null) {
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSRenderFilterGLThread");
            this.mRenderFilterThread = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.mRenderFilterHandler = this.mRenderFilterThread.getHandler();
        }
        this.mRenderFilterThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (RenderFilter.this.isSingleInputMode() && RenderFilter.this.isEnable()) {
                    if (videoFrame.getBuffer().isTexture()) {
                        TextureBufferImpl textureBufferImpl = (TextureBufferImpl) videoFrame.getBuffer();
                        VideoFrame.TextureBuffer.Type type = textureBufferImpl.getType();
                        VideoFrame.TextureBuffer.Type type2 = VideoFrame.TextureBuffer.Type.RGB;
                        if (type == type2) {
                            RenderFilter.this.processEffect(videoFrame);
                            return;
                        } else {
                            if (textureBufferImpl.getType() != VideoFrame.TextureBuffer.Type.OES) {
                                return;
                            }
                            final int iConvertAndLockTexture = GlobalGLConverter.converter().convertAndLockTexture(textureBufferImpl.getTextureId(), textureBufferImpl.getWidth(), textureBufferImpl.getHeight());
                            VideoFrame videoFrame2 = new VideoFrame(new TextureBufferImpl(textureBufferImpl.getWidth(), textureBufferImpl.getHeight(), type2, iConvertAndLockTexture, new Matrix(), (TextureBufferImpl.ToI420Interface) null, new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.4.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    GlobalGLConverter.converter().unLockTexture(iConvertAndLockTexture);
                                }
                            }), 0, videoFrame.getTimestampNs());
                            RenderFilter.this.processEffect(videoFrame2);
                            videoFrame2.release();
                            return;
                        }
                    }
                    if (!(videoFrame.getBuffer() instanceof JavaI420Buffer)) {
                        return;
                    }
                    JavaI420Buffer javaI420Buffer = (JavaI420Buffer) videoFrame.getBuffer();
                    final int iConvertAndLockTexture2 = GlobalGLConverter.converter().convertAndLockTexture(javaI420Buffer.getDataY(), javaI420Buffer.getDataU(), javaI420Buffer.getDataV(), javaI420Buffer.getColorRange(), javaI420Buffer.getWidth(), javaI420Buffer.getHeight());
                    VideoFrame videoFrame3 = new VideoFrame(new TextureBufferImpl(javaI420Buffer.getWidth(), javaI420Buffer.getHeight(), VideoFrame.TextureBuffer.Type.RGB, iConvertAndLockTexture2, new Matrix(), (TextureBufferImpl.ToI420Interface) null, new Runnable() { // from class: com.ss.avframework.livestreamv2.render.RenderFilter.4.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            GlobalGLConverter.converter().unLockTexture(iConvertAndLockTexture2);
                        }
                    }), 0, videoFrame.getTimestampNs());
                    RenderFilter.this.processEffect(videoFrame3);
                    videoFrame3.release();
                }
            }
        });
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public void setSingleInputMode(boolean z) {
        SafeHandlerThread safeHandlerThread;
        if (this.mSingleInputMode == z) {
            return;
        }
        this.mSingleInputMode = z;
        if (!this.mSingleInputMode) {
            synchronized (this.mCallbackFence) {
                this.mFrameCallBacks.clear();
            }
        }
        if (!this.mSingleInputMode && (safeHandlerThread = this.mRenderFilterThread) != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
            this.mRenderFilterThread = null;
        }
    }

    public void initEffect(IRenderFilter.RenderFilterConfig renderFilterConfig) {
        LiveCore liveCore;
        if (this.mEffect != null || (liveCore = this.mLiveCore.get()) == null) {
            return;
        }
        LiveCore.Builder builder = liveCore.getBuilder();
        if (builder.getEnableExternalEffect()) {
            this.mEffect = new ExternalEffectBridge.ExternalEffectBridgeRenderFilter();
            return;
        }
        EffectWrapper effectWrapper = new EffectWrapper(liveCore.getADM());
        Object effectResourceFinder = builder.getEffectResourceFinder();
        if (effectResourceFinder != null) {
            effectWrapper.setResourceFinder(effectResourceFinder);
        }
        Object assetManager = builder.getAssetManager();
        if (assetManager instanceof AssetManager) {
            effectWrapper.setAssetManager((AssetManager) assetManager);
        }
        effectWrapper.setEffectABInfo(renderFilterConfig.effectABInfo, renderFilterConfig.effectABLicense);
        effectWrapper.insertEffectLicense(renderFilterConfig.effectABLicense);
        effectWrapper.configEffect(this.mMixOutWidth, this.mMixOutHeight, builder.getEffectModePath(), Build.MODEL, builder.isUseTTFaceDetect(), builder.isUseNewEffectEngine(), renderFilterConfig.effectPlatformConfig);
        this.mEffect = effectWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void processEffect(com.ss.avframework.buffer.VideoFrame r23) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.render.RenderFilter.processEffect(com.ss.avframework.buffer.VideoFrame):void");
    }

    private void setOutputTexSize(int i, int i2) {
        if (this.mOutTex <= 0) {
            this.mOutTex = GlUtil.generateTexture(3553);
        }
        if (this.mOutWidth != i || this.mOutHeight != i2) {
            this.mOutWidth = i;
            this.mOutHeight = i2;
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.mOutTex);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
            GlUtil.checkNoGLES2Error("GLRenderFilter setOutputTexSize");
        }
    }

    private VideoFrame wrapperFrame(VideoFrame videoFrame, int i) {
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), VideoFrame.TextureBuffer.Type.RGB, i, matrix, this, new Runnable() { // from class: X.0OdK
            @Override // java.lang.Runnable
            public final void run() {
                RenderFilter.lambda$wrapperFrame$0();
            }
        }, (VideoFrame.IExtraData) null);
        textureBufferImpl.updateCaptureMs(videoFrame.getBuffer().getCaptureMs());
        return new VideoFrame(textureBufferImpl, 0, videoFrame.getTimestampNs());
    }

    public boolean process(String str, VideoFrame videoFrame) {
        if (this.mSingleInputMode) {
            LayerRectDescription layerRectDescription = this.mLayerDescriptions.get(str);
            if (layerRectDescription != null) {
                int i = layerRectDescription.renderFlag;
                if ((i & 1) > 0) {
                    layerRectDescription.renderFlag = i & (-3);
                }
            }
            return true;
        }
        synchronized (this.mLayerDescriptions) {
            LayerRectDescription layerRectDescription2 = this.mLayerDescriptions.get(str);
            if (layerRectDescription2 != null && (layerRectDescription2.renderFlag & 1) > 0) {
                VideoMixer videoMixer = this.mMixer;
                if (this.mEnable && videoMixer != null && videoMixer.enable()) {
                    videoMixer.mixFrame(layerRectDescription2.layerId, videoFrame);
                    layerRectDescription2.renderFlag &= -3;
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public synchronized void setMixOutput(int i, int i2) {
        if (this.mMixOutHeight == i2 && this.mMixOutWidth == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        AVLog.onLiveCoreAPI("RenderFilter.setMixOutput", StringBuilderCache.release(sb));
        this.mMixOutWidth = i;
        this.mMixOutHeight = i2;
        VideoMixer videoMixer = this.mMixer;
        if (videoMixer != null) {
            TEBundle tEBundle = new TEBundle();
            videoMixer.getParameter(tEBundle);
            tEBundle.setInt("vmixer_width", i);
            tEBundle.setInt("vmixer_height", i2);
            videoMixer.setParameter(tEBundle);
            tEBundle.release();
        }
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeRenderFilter)) {
            ((ExternalEffectBridge.ExternalEffectBridgeRenderFilter) iVideoEffectProcessor).setMixOutput(i, i2);
        }
    }

    public RenderFilter(LiveCore liveCore, RenderVideoSink renderVideoSink, Handler handler) {
        this.mLiveCore = new WeakReference<>(liveCore);
        this.mWorkThreadHandler = handler;
        this.mLocalRenderView = renderVideoSink;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter
    public int registerVideoFrameRender(String str, RenderVideoSink renderVideoSink, RectF rectF) {
        if (!(renderVideoSink instanceof RenderView) && !(renderVideoSink instanceof GLRenderViewWrapper)) {
            return -2;
        }
        if (this.mLayerDescriptions.containsKey(str)) {
            return -1;
        }
        VideoMixer videoMixer = this.mMixer;
        if (videoMixer == null) {
            return -3;
        }
        int iCreateTrack = videoMixer.createTrack();
        synchronized (this.mLayerDescriptions) {
            this.mLayerDescriptions.put(str, new LayerRectDescription(str, iCreateTrack, rectF, renderVideoSink));
        }
        videoMixer.updateDescription(iCreateTrack, convertToDescription(rectF));
        renderVideoSink.registerToRenderFilter(this);
        return iCreateTrack;
    }
}

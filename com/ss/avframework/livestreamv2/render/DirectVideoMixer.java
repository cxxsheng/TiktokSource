package com.ss.avframework.livestreamv2.render;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.TEBundle;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class DirectVideoMixer extends VideoMixer {
    public boolean mDirectRender;
    public boolean mDirectRenderWhenOneLayerOnly;
    public int mHeight;
    public WeakReference<RenderVideoSink> mRenderView;
    public VideoSinkInternal mVideoSinkInternal;
    public int mWidth;

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean isDirectRenderMode() {
        return this.mDirectRender;
    }

    public boolean isDirectRenderWhenOneLayerOnly() {
        return this.mDirectRenderWhenOneLayerOnly;
    }

    public class VideoSinkInternal extends VideoSink {
        @Override // com.ss.avframework.engine.VideoSink
        public void OnDiscardedFrame() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            super.release();
        }

        public VideoSinkInternal() {
        }

        @Override // com.ss.avframework.engine.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            RenderVideoSink renderVideoSink = DirectVideoMixer.this.mRenderView.get();
            if (renderVideoSink != null) {
                renderVideoSink.onFrameOnJava(videoFrame);
            }
        }
    }

    @Override // com.ss.avframework.mixer.VideoMixer, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mRenderView = new WeakReference<>(null);
        removeVideoSink(this.mVideoSinkInternal);
        this.mVideoSinkInternal.release();
        this.mVideoSinkInternal = null;
        super.release();
    }

    public void setDirectRenderWhenOneLayerOnly(boolean z) {
        this.mDirectRenderWhenOneLayerOnly = z;
    }

    public void enableDirectRender(boolean z) {
        this.mDirectRender = z;
        setEnable(!z);
    }

    public void updateView(RenderVideoSink renderVideoSink) {
        this.mRenderView = new WeakReference<>(renderVideoSink);
    }

    public int onDirectFrame(VideoFrame videoFrame) {
        RenderVideoSink renderVideoSink;
        if (this.mDirectRender && (renderVideoSink = this.mRenderView.get()) != null) {
            renderVideoSink.onFrameOnJava(videoFrame);
            return 0;
        }
        return 0;
    }

    public DirectVideoMixer(long j) {
        VideoSinkInternal videoSinkInternal = new VideoSinkInternal();
        this.mVideoSinkInternal = videoSinkInternal;
        addVideoSink(videoSinkInternal);
        TEBundle tEBundle = new TEBundle();
        getParameter(tEBundle);
        this.mWidth = tEBundle.getInt("vmixer_width");
        this.mHeight = tEBundle.getInt("vmixer_height");
        tEBundle.setBool("vmixer_enable_gl_finish", GLThreadManager.isNeedFinish());
        setParameter(tEBundle);
        tEBundle.release();
        enableDirectRender(false);
    }

    public int onFrame(int i, VideoFrame videoFrame) {
        synchronized (this) {
            if (!this.mDirectRender) {
                return mixFrame(i, videoFrame);
            }
            return -1;
        }
    }

    public void updateSize(int i, int i2) {
        TEBundle tEBundle = new TEBundle();
        getParameter(tEBundle);
        tEBundle.setInt("vmixer_width", i);
        tEBundle.setInt("vmixer_height", i2);
        setParameter(tEBundle);
        tEBundle.release();
        this.mWidth = i;
        this.mHeight = i2;
    }

    public int onFrame(int i, VideoMixer.VideoMixerTexture videoMixerTexture) {
        synchronized (this) {
            if (!this.mDirectRender) {
                return mixFrame(i, videoMixerTexture);
            }
            return -1;
        }
    }
}

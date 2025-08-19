package com.ss.texturerender;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.VideoSurface;

/* loaded from: classes47.dex */
public class FrameRenderChecker {
    public final String TAG = TextureRenderLog.getLogTag(this);
    public RenderCheckDispatcher checkDispatcher;
    public long continuousNoCallbackCount;
    public long continuousNoDrawCount;
    public volatile boolean failedCallback;
    public volatile boolean failedRender;
    public boolean isStarted;
    public long lastCallbackTime;
    public VideoSurface.OnNoRenderListener listener;
    public VideoSurfaceTexture videoSurfaceTexture;

    private void reset() {
        this.failedCallback = false;
        this.failedRender = false;
        this.continuousNoCallbackCount = 0L;
        this.continuousNoDrawCount = 0L;
    }

    public void onDrawSucceed() {
        this.continuousNoDrawCount = 0L;
        if (this.failedRender) {
            this.failedRender = false;
            if (this.listener != null && !this.failedCallback) {
                this.listener.onNoRenderEnd(1);
            }
        }
    }

    public void onFrameCome() {
        this.continuousNoDrawCount++;
        if (!this.failedRender && this.continuousNoDrawCount > 30) {
            this.failedRender = true;
            VideoSurface.OnNoRenderListener onNoRenderListener = this.listener;
            if (onNoRenderListener != null) {
                onNoRenderListener.onNoRenderStart(1);
            }
        }
    }

    public void checkSurfaceTextureCallbackTime() {
        if (!this.isStarted || this.failedCallback) {
            return;
        }
        if (System.currentTimeMillis() - this.lastCallbackTime >= 1000) {
            this.continuousNoCallbackCount++;
        } else {
            this.continuousNoCallbackCount = 0L;
        }
        if (this.continuousNoCallbackCount >= 2) {
            this.failedCallback = true;
            VideoSurface.OnNoRenderListener onNoRenderListener = this.listener;
            if (onNoRenderListener != null) {
                onNoRenderListener.onNoRenderStart(0);
            }
        }
    }

    public void onSurfaceTextureCallbackCalled() {
        if (!this.isStarted) {
            return;
        }
        this.lastCallbackTime = System.currentTimeMillis();
        if (this.failedCallback) {
            this.failedCallback = false;
            this.continuousNoCallbackCount = 0L;
            if (this.listener != null && !this.failedRender) {
                this.listener.onNoRenderEnd(0);
            }
        }
    }

    public void start() {
        VideoSurfaceTexture videoSurfaceTexture = this.videoSurfaceTexture;
        if (videoSurfaceTexture != null) {
            int iTexType = videoSurfaceTexture.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start, isStarted: ");
            sb.append(this.isStarted);
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
        }
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        reset();
        RenderCheckDispatcher renderCheckDispatcher = this.checkDispatcher;
        if (renderCheckDispatcher != null) {
            renderCheckDispatcher.increase(this.videoSurfaceTexture, this);
        }
    }

    public void stop() {
        VideoSurfaceTexture videoSurfaceTexture = this.videoSurfaceTexture;
        if (videoSurfaceTexture != null) {
            int iTexType = videoSurfaceTexture.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop, isStarted: ");
            sb.append(this.isStarted);
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
        }
        if (!this.isStarted) {
            return;
        }
        this.isStarted = false;
        reset();
        RenderCheckDispatcher renderCheckDispatcher = this.checkDispatcher;
        if (renderCheckDispatcher != null) {
            renderCheckDispatcher.decrease(this.videoSurfaceTexture, this);
        }
    }

    public void setListener(VideoSurface.OnNoRenderListener onNoRenderListener) {
        this.listener = onNoRenderListener;
    }

    public void setCheckDispatcher(RenderCheckDispatcher renderCheckDispatcher) {
        this.checkDispatcher = renderCheckDispatcher;
        if (this.isStarted && renderCheckDispatcher != null) {
            renderCheckDispatcher.increase(this.videoSurfaceTexture, this);
        }
    }

    public FrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher, VideoSurfaceTexture videoSurfaceTexture) {
        this.checkDispatcher = renderCheckDispatcher;
        this.videoSurfaceTexture = videoSurfaceTexture;
    }
}

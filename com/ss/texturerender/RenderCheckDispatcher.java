package com.ss.texturerender;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class RenderCheckDispatcher {
    public final String TAG = TextureRenderLog.getLogTag(this);
    public ConcurrentHashMap<VideoSurfaceTexture, FrameRenderChecker> checkerMap = new ConcurrentHashMap<>();
    public volatile boolean isEnabled;
    public int mTexType;
    public final Handler msgHandler;
    public volatile int startCount;

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isStarted() {
        if (this.startCount > 0) {
            return true;
        }
        return false;
    }

    private void doStart() {
        TextureRenderLog.i(this.mTexType, this.TAG, "doStart");
        Handler handler = this.msgHandler;
        if (handler != null) {
            handler.sendEmptyMessage(38);
        }
    }

    private void doStop() {
        TextureRenderLog.i(this.mTexType, this.TAG, "doStop");
        Handler handler = this.msgHandler;
        if (handler != null) {
            handler.sendEmptyMessage(39);
        }
    }

    public void checkSurfaceTextureCallbackTime() {
        if (!this.isEnabled) {
            return;
        }
        for (Map.Entry<VideoSurfaceTexture, FrameRenderChecker> entry : this.checkerMap.entrySet()) {
            if (entry != null && entry.getValue() != null) {
                entry.getValue().checkSurfaceTextureCallbackTime();
            }
        }
    }

    public void onDrawSucceed(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = this.checkerMap.get(videoSurfaceTexture)) != null) {
            frameRenderChecker.onDrawSucceed();
        }
    }

    public void onFrameCome(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = this.checkerMap.get(videoSurfaceTexture)) != null) {
            frameRenderChecker.onFrameCome();
        }
    }

    public void onSurfaceTextureCallbackCalled(VideoSurfaceTexture videoSurfaceTexture) {
        FrameRenderChecker frameRenderChecker;
        if (this.isEnabled && (frameRenderChecker = this.checkerMap.get(videoSurfaceTexture)) != null) {
            frameRenderChecker.onSurfaceTextureCallbackCalled();
        }
    }

    public void setEnabled(boolean z) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnabled, ");
        sb.append(z);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.isEnabled = z;
    }

    public RenderCheckDispatcher(Handler handler, int i) {
        this.mTexType = -1;
        this.msgHandler = handler;
        this.mTexType = i;
    }

    public void decrease(VideoSurfaceTexture videoSurfaceTexture, FrameRenderChecker frameRenderChecker) {
        if (videoSurfaceTexture != null) {
            int iTexType = videoSurfaceTexture.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decrease, VideoSurfaceTexture ");
            sb.append(videoSurfaceTexture);
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
            if (frameRenderChecker != null) {
                this.checkerMap.remove(videoSurfaceTexture);
                if (this.startCount <= 0) {
                    return;
                }
                this.startCount--;
                if (this.startCount == 0) {
                    doStop();
                }
            }
        }
    }

    public void increase(VideoSurfaceTexture videoSurfaceTexture, FrameRenderChecker frameRenderChecker) {
        if (videoSurfaceTexture != null) {
            int iTexType = videoSurfaceTexture.texType();
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("increase, VideoSurfaceTexture ");
            sb.append(videoSurfaceTexture);
            TextureRenderLog.i(iTexType, str, StringBuilderCache.release(sb));
            if (frameRenderChecker != null) {
                this.checkerMap.put(videoSurfaceTexture, frameRenderChecker);
                if (this.startCount == 0) {
                    doStart();
                }
                this.startCount++;
            }
        }
    }
}

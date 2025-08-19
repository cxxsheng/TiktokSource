package com.ss.avframework.capture.video;

import android.content.Context;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSource;

/* loaded from: classes8.dex */
public abstract class VideoCapturer extends VideoSource {

    public interface VideoCapturerObserver {
        void onVideoCaptureError(int i, Exception exc);

        void onVideoCaptureInfo(int i, int i2, int i3, String str);

        void onVideoCaptureStarted();

        void onVideoCaptureStopped();
    }

    public float getInCapFps() {
        return 0.0f;
    }

    public void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context) {
    }

    @Override // com.ss.avframework.engine.VideoSource
    public boolean isScreenCast() {
        return false;
    }

    public abstract void start(int i, int i2, int i3);

    public abstract void stop();

    public int onFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        return nativeOnFrame(buffer, i, i2, i3, j);
    }
}

package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.buffer.VideoFrame;

/* loaded from: classes8.dex */
public abstract class VideoSink extends NativeObject {
    public abstract void OnDiscardedFrame();

    public boolean isNative() {
        return false;
    }

    public abstract void onFrame(VideoFrame videoFrame);

    public static class NativeVideoSink extends VideoSink {
        @Override // com.ss.avframework.engine.VideoSink
        public void OnDiscardedFrame() {
        }

        @Override // com.ss.avframework.engine.VideoSink
        public boolean isNative() {
            return true;
        }

        @Override // com.ss.avframework.engine.VideoSink
        public void onFrame(VideoFrame videoFrame) {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            setNativeObj(0L);
        }

        public NativeVideoSink(long j) {
            setNativeObj(j);
        }
    }

    public void onFrameOnJava(VideoFrame videoFrame) {
        onFrame(videoFrame);
    }
}

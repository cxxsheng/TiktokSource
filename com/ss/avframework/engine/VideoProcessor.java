package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.buffer.VideoFrame;

/* loaded from: classes8.dex */
public abstract class VideoProcessor extends NativeObject {
    public boolean isEnabled() {
        return true;
    }

    public abstract VideoFrame process(VideoFrame videoFrame);
}

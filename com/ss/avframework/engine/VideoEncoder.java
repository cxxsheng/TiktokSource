package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.TEBundle;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public abstract class VideoEncoder extends NativeObject {
    public abstract int Encode(VideoFrame videoFrame);

    public abstract boolean InitEncoder(TEBundle tEBundle);

    public abstract void RequestIDRFrame();

    public abstract void SetBitrate(int i);

    public String getEncoderInfo() {
        return "";
    }

    public int getIntValue(String str) {
        return 0;
    }

    public native void nativeEncoded(ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2);

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
    }
}

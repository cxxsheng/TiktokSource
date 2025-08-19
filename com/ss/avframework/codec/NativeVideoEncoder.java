package com.ss.avframework.codec;

import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoEncoder;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class NativeVideoEncoder extends VideoEncoder {
    private native String nativeGetVersion(long j);

    @Override // com.ss.avframework.engine.VideoEncoder
    public void RequestIDRFrame() {
        throw new AndroidRuntimeException("RequestIDRFrame");
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public String getEncoderInfo() {
        return nativeGetVersion(this.mNativeObj);
    }

    public static boolean isNativeVideoEncoderInstence(Object obj) {
        return obj instanceof NativeVideoEncoder;
    }

    public NativeVideoEncoder(long j) {
        this.mNativeObj = j;
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public int Encode(VideoFrame videoFrame) {
        throw new AndroidRuntimeException("Native direct mode");
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public boolean InitEncoder(TEBundle tEBundle) {
        throw new AndroidRuntimeException("Native direct mode");
    }

    @Override // com.ss.avframework.engine.VideoEncoder
    public void SetBitrate(int i) {
        throw new AndroidRuntimeException("SetBitrate");
    }
}

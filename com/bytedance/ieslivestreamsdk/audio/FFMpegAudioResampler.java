package com.bytedance.ieslivestreamsdk.audio;

import com.bytedance.velivepusher.engine.NativeObject;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class FFMpegAudioResampler extends NativeObject {
    private native int nativeConvert(ByteBuffer[] byteBufferArr, int i, ByteBuffer[] byteBufferArr2);

    private native void nativeCreate(int i, int i2, int i3, int i4, int i5, int i6);

    private native void nativeRelease(long j);

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public final void finalize() {
        release();
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        nativeRelease(this.mNativeObj);
    }
}

package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public abstract class AudioDecoder extends NativeObject {
    private native void nativeCreate();

    public abstract int Decode(ByteBuffer byteBuffer);

    public void Decoded(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
    }

    public abstract int Init();

    public AudioDecoder() {
        nativeCreate();
    }
}

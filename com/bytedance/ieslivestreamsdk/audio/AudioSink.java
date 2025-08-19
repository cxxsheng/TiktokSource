package com.bytedance.ieslivestreamsdk.audio;

import com.bytedance.ieslivestreamsdk.tools.NativeObject;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public abstract class AudioSink extends NativeObject {
    public boolean isNative() {
        return false;
    }

    public void onData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer) {
    }

    public abstract void onData(Buffer buffer, int i, int i2, int i3, long j);

    public abstract void onNoData();
}

package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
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

    public static class NativeAudioSink extends AudioSink {
        @Override // com.ss.avframework.engine.AudioSink
        public boolean isNative() {
            return true;
        }

        @Override // com.ss.avframework.engine.AudioSink
        public void onData(Buffer buffer, int i, int i2, int i3, long j) {
        }

        @Override // com.ss.avframework.engine.AudioSink
        public void onNoData() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            setNativeObj(0L);
        }

        public NativeAudioSink(long j) {
            setNativeObj(j);
        }
    }
}

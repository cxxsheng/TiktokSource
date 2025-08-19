package com.ss.avframework.engine;

import android.util.AndroidRuntimeException;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class AudioSinkForPipeline extends AudioSink {
    private native long nativeCreate(VeLivePipeNode veLivePipeNode);

    private native long nativeGetVeLiveNode(long j);

    @Override // com.ss.avframework.engine.AudioSink
    public boolean isNative() {
        return true;
    }

    public long getNativeVeLiveNode() {
        return nativeGetVeLiveNode(this.mNativeObj);
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onNoData() {
        throw new AndroidRuntimeException("");
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer) {
        throw new AndroidRuntimeException("");
    }

    public AudioSinkForPipeline(VeLivePipeNode veLivePipeNode) {
        this.mNativeObj = nativeCreate(veLivePipeNode);
    }

    @Override // com.ss.avframework.engine.AudioSink
    public void onData(Buffer buffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("");
    }
}

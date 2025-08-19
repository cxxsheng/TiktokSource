package com.bytedance.ieslivestreamsdk.audio;

import android.util.AndroidRuntimeException;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class AudioSinkForPipeline extends AudioSink {
    private native long nativeCreate(VeLivePipeNode veLivePipeNode);

    private native long nativeGetVeLiveNode(long j);

    @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
    public final boolean isNative() {
        return true;
    }

    public final long LIZ() {
        return nativeGetVeLiveNode(this.mNativeObj);
    }

    @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
    public final void onNoData() {
        throw new AndroidRuntimeException("");
    }

    @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
    public final void onData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer) {
        throw new AndroidRuntimeException("");
    }

    public AudioSinkForPipeline(VeLivePipeNode veLivePipeNode) {
        this.mNativeObj = nativeCreate(veLivePipeNode);
    }

    @Override // com.bytedance.ieslivestreamsdk.audio.AudioSink
    public final void onData(Buffer buffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("");
    }
}

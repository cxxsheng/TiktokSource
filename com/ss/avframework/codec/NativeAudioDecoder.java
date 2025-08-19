package com.ss.avframework.codec;

import com.ss.avframework.engine.AudioDecoder;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeAudioDecoder extends AudioDecoder {
    @Override // com.ss.avframework.engine.AudioDecoder
    public int Decode(ByteBuffer byteBuffer) {
        return 0;
    }

    @Override // com.ss.avframework.engine.AudioDecoder
    public int Init() {
        return 0;
    }

    public static boolean isNativeAudioDecoderInstance(Object obj) {
        return obj instanceof NativeAudioDecoder;
    }

    public NativeAudioDecoder(long j) {
        this.mNativeObj = j;
    }
}

package com.ss.avframework.codec;

import android.util.AndroidRuntimeException;
import com.ss.avframework.engine.AudioEncoder;
import com.ss.avframework.utils.TEBundle;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeAudioEncoder extends AudioEncoder {
    public static boolean isNativeAudioEncoderInstance(Object obj) {
        return obj instanceof NativeAudioEncoder;
    }

    public NativeAudioEncoder(long j) {
        this.mNativeObj = j;
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public boolean InitEncoder(TEBundle tEBundle) {
        throw new AndroidRuntimeException("Native direct mode");
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public int SetBitrate(int i) {
        throw new AndroidRuntimeException("Native direct mode");
    }

    @Override // com.ss.avframework.engine.AudioEncoder
    public int Encode(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("Native direct mode");
    }
}

package com.bytedance.grecorder.base.api;

import X.C1799900wpV;
import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public interface IConsumer {
    void LIZ(String str);

    void LIZIZ(MediaFormat mediaFormat, MediaFormat mediaFormat2);

    void LIZJ(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    void LIZLLL(C1799900wpV c1799900wpV);

    void LJ(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);

    void end();

    boolean isEnd();

    void reset();
}

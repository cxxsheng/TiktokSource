package com.ss.bytedance.ies.videoclip.base;

import java.nio.ByteBuffer;

/* loaded from: classes34.dex */
public interface IAVResample {
    byte[] resample(ByteBuffer byteBuffer, int i);

    void updateSrcFormat(int i, int i2);
}

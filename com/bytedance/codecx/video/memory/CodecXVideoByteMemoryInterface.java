package com.bytedance.codecx.video.memory;

import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public interface CodecXVideoByteMemoryInterface extends CodecXVideoMemoryInterface {
    int getNumberOfPlanes();

    ByteBuffer getPlaneData(int i);

    int getPlaneLineSize(int i);
}

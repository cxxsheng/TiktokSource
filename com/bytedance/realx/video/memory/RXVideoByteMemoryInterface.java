package com.bytedance.realx.video.memory;

import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public interface RXVideoByteMemoryInterface extends RXVideoMemoryInterface {
    int getNumberOfPlanes();

    ByteBuffer getPlaneData(int i);

    int getPlaneLineSize(int i);
}

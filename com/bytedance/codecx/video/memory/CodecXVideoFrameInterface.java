package com.bytedance.codecx.video.memory;

import com.bytedance.codecx.base.RefCounted;
import com.bytedance.codecx.video.CodecXColorSpace;
import com.bytedance.codecx.video.CodecXVideoRotation;
import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public interface CodecXVideoFrameInterface extends RefCounted {
    CodecXVideoMemoryInterface getAndRetainVideoFrameMemory();

    CodecXColorSpace getColorSpace();

    int getHeight();

    long getNativeHandle();

    int getRotatedHeight();

    int getRotatedWidth();

    CodecXVideoRotation getRotation();

    ByteBuffer getSupplementData();

    long getTimestampNs();

    long getTimestampUs();

    int getWidth();

    @Override // com.bytedance.codecx.base.RefCounted
    void release();

    @Override // com.bytedance.codecx.base.RefCounted
    void retain();

    void setRotation(CodecXVideoRotation codecXVideoRotation);

    void setTimestampNs(long j);

    void setTimestampUs(long j);

    CodecXVideoFrameInterface toI420();
}

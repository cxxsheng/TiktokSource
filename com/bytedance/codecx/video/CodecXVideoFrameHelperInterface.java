package com.bytedance.codecx.video;

import com.bytedance.codecx.base.RefCounted;

/* loaded from: classes48.dex */
public interface CodecXVideoFrameHelperInterface extends RefCounted {
    long getNativeHandle();

    @Override // com.bytedance.codecx.base.RefCounted
    void release();

    @Override // com.bytedance.codecx.base.RefCounted
    void retain();
}

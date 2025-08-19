package com.bytedance.codecx.base;

/* loaded from: classes.dex */
public interface RefCounted {
    void release();

    void retain();
}

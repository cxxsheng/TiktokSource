package com.bytedance.classroom.hostapi.dependency.network;

/* loaded from: classes32.dex */
public interface ClassroomHttpCall<T> {
    void cancel();

    T execute();
}

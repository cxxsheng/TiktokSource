package com.bytedance.avframework.live;

/* loaded from: classes8.dex */
public interface VeLivePusher {
    long getNativeHandler();

    void release();

    void setNativeVeLivePusherObserver(long j);

    void setNativeVeLivePusherStatisticsObserver(long j, int i);

    void setNativeVeLivePusherStatus(int i, String str);
}

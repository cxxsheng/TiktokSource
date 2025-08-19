package com.bytedance.apm6.consumer.slardar.weedout;

/* loaded from: classes21.dex */
public interface WeedOutStrategy {
    void doWeedOut(long j);

    String getName();

    long getSize();
}

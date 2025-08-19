package com.bytedance.bdp.appbase.network;

/* loaded from: classes43.dex */
public interface IBdpNetCall {
    void cancel();

    void enqueue(BdpNetCallback bdpNetCallback);

    BdpNetResponse execute();

    BdpNetRequest getRequest();
}

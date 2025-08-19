package com.bytedance.bdp.serviceapi.defaults.network;

/* loaded from: classes43.dex */
public interface IBdpHostNetCall {
    void cancel();

    BdpNetworkMetric collectMetric();

    void enqueue(BdpHostNetCallback bdpHostNetCallback);

    BdpHostResponse execute();

    BdpHostRequest getRequest();
}

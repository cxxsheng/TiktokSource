package com.bytedance.common.wschannel.heartbeat.monitor;

/* loaded from: classes49.dex */
public interface IHeartBeatMonitor {
    void onPingFail(Throwable th);

    void onPingSuccess();

    void onPingTimeout();
}

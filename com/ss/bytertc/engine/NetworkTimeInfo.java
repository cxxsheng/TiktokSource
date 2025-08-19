package com.ss.bytertc.engine;

/* loaded from: classes8.dex */
public class NetworkTimeInfo {
    public long timestamp;

    public static NetworkTimeInfo create() {
        return new NetworkTimeInfo();
    }

    public void nativeSetTimestamp(long j) {
        this.timestamp = j;
    }
}

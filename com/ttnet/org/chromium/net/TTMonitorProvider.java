package com.ttnet.org.chromium.net;

/* loaded from: classes49.dex */
public abstract class TTMonitorProvider {
    public abstract void handleApiResult(boolean z, String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z2, long j11, long j12, String str4, String str5, String str6, int i, int i2, String str7);

    public abstract boolean handleApiSample(String str, String str2);

    public abstract void sendAppMonitorEvent(String str, String str2);
}

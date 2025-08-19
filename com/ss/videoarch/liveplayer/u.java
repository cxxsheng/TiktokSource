package com.ss.videoarch.liveplayer;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class u {
    public boolean LIZ;
    public boolean LIZJ;
    public int LIZIZ = 5;
    public String LIZLLL = "";
    public long LJ = 60000;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeLivePlayerConfiguration{enableSei=");
        sb.append(this.LIZ);
        sb.append(", enableHardwareDecode=");
        sb.append(true);
        sb.append(", networkTimeoutMs=");
        sb.append(5000);
        sb.append(", retryIntervalTimeMs=");
        sb.append(5000);
        sb.append(", retryMaxCount=");
        sb.append(this.LIZIZ);
        sb.append(", enableLiveDNS=");
        sb.append(this.LIZJ);
        sb.append(", enableStatisticsCallback=");
        sb.append(false);
        sb.append(", statisticsCallbackInterval=");
        sb.append(5);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

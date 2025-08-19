package com.bytedance.im.core.metric;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public final class ReceiverMsgMetricsModel {
    public final long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiverMsgModel(msgServerId=");
        sb.append(this.LIZ);
        sb.append(", recieve_start_time=");
        sb.append(this.LIZIZ);
        sb.append(", send_start_time=");
        sb.append(this.LIZJ);
        sb.append(", recieve_end_time=");
        sb.append(this.LIZLLL);
        sb.append(", recieve_cost_time=");
        sb.append(this.LJ);
        sb.append(", load_cost_time=");
        sb.append(this.LJFF);
        sb.append(", total_cost_time=");
        sb.append(this.LJI);
        sb.append(", isWs=");
        sb.append(this.LJIIIIZZ);
        sb.append(", logId='");
        sb.append(this.LJIIIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public ReceiverMsgMetricsModel(long j) {
        this.LIZ = j;
    }
}

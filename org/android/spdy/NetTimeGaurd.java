package org.android.spdy;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class NetTimeGaurd {
    public static long[] totaltime = new long[4];

    public static long begin() {
        if (SpdyAgent.enableTimeGaurd) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void start(int i) {
        if (SpdyAgent.enableTimeGaurd) {
            totaltime[i] = 0;
        }
    }

    public static void finish(int i) {
        if (SpdyAgent.enableTimeGaurd && totaltime[i] > 50) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CallBack totaltimeconsuming:");
            sb.append(totaltime[i]);
            sb.append("  mustlessthan:");
            sb.append(50L);
            throw new SpdyErrorException(StringBuilderCache.release(sb), -1);
        }
    }

    public static void end(String str, int i, long j) {
        if (SpdyAgent.enableTimeGaurd) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            long[] jArr = totaltime;
            jArr[i] = jArr[i] + jCurrentTimeMillis;
            if (jCurrentTimeMillis > 10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CallBack:");
                sb.append(str);
                sb.append(" timeconsuming:");
                sb.append(jCurrentTimeMillis);
                sb.append("  mustlessthan:");
                sb.append(10L);
                throw new SpdyErrorException(StringBuilderCache.release(sb), -1);
            }
        }
    }
}

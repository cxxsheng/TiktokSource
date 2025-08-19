package com.bytedance.helios.common.utils;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes12.dex */
public final class CostTimeline {
    public final CopyOnWriteArrayList<CostTimeLog> costTimeLogs;
    public final long init;

    public final void printLog(String str) {
    }

    public final CopyOnWriteArrayList<CostTimeLog> getCostTimeLogs() {
        return this.costTimeLogs;
    }

    public final long getInit() {
        return this.init;
    }

    public CostTimeline() {
        this(SystemClock.elapsedRealtimeNanos());
    }

    public CostTimeline(long j) {
        this.init = j;
        this.costTimeLogs = new CopyOnWriteArrayList<>();
    }

    public final void logTotal(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("(total)");
        this.costTimeLogs.add(new CostTimeLog(StringBuilderCache.release(sb), Long.valueOf(this.init), SystemClock.elapsedRealtimeNanos(), str2));
    }

    public final void logCostTime(String str, Long l, long j, String str2) {
        long end;
        Long lValueOf = l;
        CostTimeLog costTimeLog = (CostTimeLog) CollectionsKt___CollectionsKt.lastOrNull((List) this.costTimeLogs);
        if (lValueOf == null) {
            if (costTimeLog != null) {
                end = costTimeLog.getEnd();
            } else {
                end = this.init;
            }
            lValueOf = Long.valueOf(end);
        }
        this.costTimeLogs.add(new CostTimeLog(str, lValueOf, j, str2));
    }
}

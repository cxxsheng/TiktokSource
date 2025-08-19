package com.bytedance.timon.network.hook.api.model;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes21.dex */
public final class CostTimeline {
    public final CopyOnWriteArrayList<CostTimeLog> costTimeLogs = new CopyOnWriteArrayList<>();
    public final long init;
    public final String labelPrefix;

    public final long getInit() {
        return this.init;
    }

    public final String getLabelPrefix() {
        return this.labelPrefix;
    }

    public final CopyOnWriteArrayList<CostTimeLog> getReportTimeLogs() {
        long cost;
        String label;
        if (this.costTimeLogs.isEmpty()) {
            return null;
        }
        CopyOnWriteArrayList<CostTimeLog> copyOnWriteArrayList = this.costTimeLogs;
        ArrayList arrayList = new ArrayList();
        Iterator<CostTimeLog> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            CostTimeLog next = it.next();
            CostTimeLog costTimeLog = next;
            if (costTimeLog != null && (label = costTimeLog.getLabel()) != null && label.length() > 0) {
                arrayList.add(next);
            }
        }
        CopyOnWriteArrayList<CostTimeLog> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>(arrayList);
        Iterator<CostTimeLog> it2 = copyOnWriteArrayList2.iterator();
        long j = 0;
        while (it2.hasNext()) {
            CostTimeLog next2 = it2.next();
            if (next2 != null) {
                cost = next2.getCost();
            } else {
                cost = 0;
            }
            j += cost;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.labelPrefix);
        sb.append("total");
        CostTimeLog costTimeLog2 = new CostTimeLog(StringBuilderCache.release(sb), null, SystemClock.elapsedRealtimeNanos());
        costTimeLog2.setCost(j);
        copyOnWriteArrayList2.add(costTimeLog2);
        return copyOnWriteArrayList2;
    }

    public CostTimeline(long j, String str) {
        this.init = j;
        this.labelPrefix = str;
    }

    public final void logCostTime(String str, Long l, long j) {
        String strRelease;
        long end;
        CostTimeLog costTimeLog = (CostTimeLog) CollectionsKt___CollectionsKt.lastOrNull((List) this.costTimeLogs);
        if (str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.labelPrefix);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        if (l == null) {
            if (costTimeLog != null) {
                end = costTimeLog.getEnd();
            } else {
                end = this.init;
            }
            l = Long.valueOf(end);
        }
        this.costTimeLogs.add(new CostTimeLog(strRelease, l, j));
    }
}

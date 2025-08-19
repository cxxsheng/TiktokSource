package com.tt.miniapp.report.pagetimeline;

import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MemPerfCollector {
    public static final Companion Companion = new Companion();
    public long avgMem;
    public float avgMemRate;
    public long mFirstTrimTs;
    public long mLastTrimTs;
    public int mTrimMemTimes;
    public long maxMem;
    public float maxMemRate;
    public long minMem = 1000001;
    public int recordTimes;

    public static final class Companion {
    }

    public final synchronized JSONObject getMemInfo() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("max_mem", this.maxMem);
        jSONObject.put("min_mem", this.minMem);
        jSONObject.put("avg_mem", this.avgMem);
        jSONObject.put("max_mem_rate", Float.valueOf(this.maxMemRate));
        jSONObject.put("avg_mem_rate", Float.valueOf(this.avgMemRate));
        jSONObject.put("trim_mem_times", this.mTrimMemTimes);
        jSONObject.put("trim_mem_first_ts", this.mFirstTrimTs);
        jSONObject.put("trim_mem_last_ts", this.mLastTrimTs);
        jSONObject.put("mem_record_times", this.recordTimes);
        return jSONObject;
    }

    public final synchronized void recordTrimMem(int i) {
        if (i == 15) {
            this.mTrimMemTimes++;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.mFirstTrimTs != 0) {
                this.mFirstTrimTs = jCurrentTimeMillis;
            }
            this.mLastTrimTs = jCurrentTimeMillis;
        }
    }

    public final synchronized void recordMemInfo(PerformanceEntity.MemoryInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.minMem = RangesKt___RangesKt.coerceAtMost(this.minMem, info.totalPss);
        this.maxMem = RangesKt___RangesKt.coerceAtLeast(this.maxMem, info.totalPss);
        this.avgMem = ((this.avgMem * this.recordTimes) + info.totalPss) / (r4 + 1);
        this.maxMemRate = RangesKt___RangesKt.coerceAtLeast(this.maxMemRate, info.memoryUsedRate());
        float fMemoryUsedRate = (this.avgMemRate * this.recordTimes) + info.memoryUsedRate();
        int i = this.recordTimes;
        this.avgMemRate = fMemoryUsedRate / (i + 1);
        this.recordTimes = i + 1;
    }
}

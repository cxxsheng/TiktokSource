package com.tt.miniapp.report.pagetimeline;

import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CPUPerfCollector {
    public static final Companion Companion = new Companion();
    public float avgValue;
    public PerformanceEntity.CpuInfo lastCPURecord;
    public float maxValue;
    public long maxValueTs;
    public float minValue = 101.0f;
    public int recordTimes;

    public static final class Companion {
    }

    public final synchronized JSONObject getCPUInfo() {
        JSONObject jSONObject;
        Double dValueOf;
        jSONObject = new JSONObject();
        PerformanceEntity.CpuInfo cpuInfo = this.lastCPURecord;
        if (cpuInfo != null) {
            dValueOf = Double.valueOf(cpuInfo.cpuRate);
        } else {
            dValueOf = null;
        }
        jSONObject.put("last_cpu", dValueOf);
        jSONObject.put("max_cpu", Float.valueOf(this.maxValue));
        jSONObject.put("min_cpu", Float.valueOf(this.minValue));
        jSONObject.put("avg_cpu", Float.valueOf(this.avgValue));
        jSONObject.put("max_cpu_ts", this.maxValueTs);
        jSONObject.put("cpu_collect_times", this.recordTimes);
        return jSONObject;
    }

    public final synchronized void recordCpuInfo(PerformanceEntity.CpuInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.lastCPURecord = info;
        float f = (float) info.cpuRate;
        this.minValue = RangesKt___RangesKt.coerceAtMost(this.minValue, f);
        if (f >= this.maxValue) {
            this.maxValue = f;
            this.maxValueTs = info.timestamp;
        }
        float f2 = this.avgValue;
        int i = this.recordTimes;
        int i2 = i + 1;
        this.recordTimes = i2;
        this.avgValue = ((f2 * i) + f) / i2;
    }
}

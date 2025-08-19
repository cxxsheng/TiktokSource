package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class SysStats {
    public double cpuAppUsage;
    public int cpuCores;
    public double cpuTotalUsage;
    public long freeMemory;
    public long fullMemory;
    public double memoryRatio;
    public double memoryUsage;
    public double totalMemoryRatio;
    public long totalMemoryUsage;

    public SysStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SysStats{cpu_cores=");
        sb.append(this.cpuCores);
        sb.append('\'');
        sb.append(" cpu_app_usage=");
        sb.append(this.cpuAppUsage);
        sb.append('\'');
        sb.append(", cpu_total_usage=");
        sb.append(this.cpuTotalUsage);
        sb.append(", memory_usage=");
        sb.append(this.memoryUsage);
        sb.append("full_memory=");
        sb.append(this.fullMemory);
        sb.append('\'');
        sb.append("total_memory_usage=");
        sb.append(this.totalMemoryUsage);
        sb.append('\'');
        sb.append("free_memory=");
        sb.append(this.freeMemory);
        sb.append('\'');
        sb.append("memory_ratio=");
        sb.append(this.memoryRatio);
        sb.append('\'');
        sb.append("total_memory_ratio=");
        sb.append(this.totalMemoryRatio);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static SysStats create(int i, double d, double d2, double d3, long j, long j2, long j3, double d4, double d5) {
        return new SysStats(i, d, d2, d3, j, j2, j3, d4, d5);
    }

    public SysStats(int i, double d, double d2, double d3, long j, long j2, long j3, double d4, double d5) {
        this.cpuCores = i;
        this.cpuAppUsage = d;
        this.cpuTotalUsage = d2;
        this.memoryUsage = d3;
        this.fullMemory = j;
        this.totalMemoryUsage = j2;
        this.freeMemory = j3;
        this.memoryRatio = d4;
        this.totalMemoryRatio = d5;
    }
}

package com.bytedance.apm6.cpu.collect;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class CpuCacheItem {
    public final CpuDataType LIZ;
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;
    public double LJ;
    public String LJFF;
    public final long LJI;
    public int LJII;

    public enum CpuDataType {
        MIX,
        FRONT,
        BACK
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpuCacheItem{type=");
        sb.append(this.LIZ);
        sb.append(", metricRate=");
        sb.append(this.LIZIZ);
        sb.append(", metricMaxRate=");
        sb.append(this.LIZJ);
        sb.append(", metricCpuStats=");
        sb.append(this.LIZLLL);
        sb.append(", metricMaxCpuStats=");
        sb.append(this.LJ);
        sb.append(", sceneString='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", firstTs=");
        sb.append(this.LJI);
        sb.append(", times=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public CpuCacheItem(CpuDataType cpuDataType, long j) {
        this.LIZ = cpuDataType;
        this.LJI = j;
    }
}

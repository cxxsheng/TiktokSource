package com.bytedance.sysoptimizer.anr;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public class ResourceUsage {
    public long idRss;
    public long majFlt;
    public long maxPss;
    public long maxRss;
    public long minFlt;
    public long nivcsw;
    public long nvcsw;
    public long readSizeMB;
    public long recordTimestamp;
    public long sysTimeSec;
    public long sysTimeUsec;
    public long userTimeSec;
    public long userTimeUsec;
    public long writeSizeMB;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UsageInfo{userTimeSec=");
        sb.append(this.userTimeSec);
        sb.append(", userTimeUsec=");
        sb.append(this.userTimeUsec);
        sb.append(", sysTimeSec=");
        sb.append(this.sysTimeSec);
        sb.append(", sysTimeUsec=");
        sb.append(this.sysTimeUsec);
        sb.append(", maxRss=");
        sb.append(this.maxRss);
        sb.append(", idRss=");
        sb.append(this.idRss);
        sb.append(", minFlt=");
        sb.append(this.minFlt);
        sb.append(", majFlt=");
        sb.append(this.majFlt);
        sb.append(", readSizeMB=");
        sb.append(this.readSizeMB);
        sb.append(", writeSizeMB=");
        sb.append(this.writeSizeMB);
        sb.append(", nvcsw=");
        sb.append(this.nvcsw);
        sb.append(", nivcsw=");
        sb.append(this.nivcsw);
        sb.append(", recordTimestamp=");
        sb.append(this.recordTimestamp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

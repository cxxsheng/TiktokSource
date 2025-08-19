package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public class ApplogCacheConfig {
    public boolean useTransactionEvent;
    public boolean useTransactionMiscLog;
    public int maxMiscLogCacheSize = -1;
    public long miscLogTime = -1;
    public int maxEventCacheSize = -1;
    public long eventTime = -1;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplogCacheConfig{useTransactionEvent=");
        sb.append(this.useTransactionEvent);
        sb.append(", useTransactionMiscLog=");
        sb.append(this.useTransactionMiscLog);
        sb.append(", maxMiscLogCacheSize=");
        sb.append(this.maxMiscLogCacheSize);
        sb.append(", miscLogTime=");
        sb.append(this.miscLogTime);
        sb.append(", maxEventCacheSize=");
        sb.append(this.maxEventCacheSize);
        sb.append(", eventTime=");
        sb.append(this.eventTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

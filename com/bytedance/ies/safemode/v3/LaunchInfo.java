package com.bytedance.ies.safemode.v3;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;

/* loaded from: classes3.dex */
public class LaunchInfo {
    public String dumpExitInfo;
    public int pid;
    public long timestamp;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchInfo{timestamp=");
        sb.append(this.timestamp);
        sb.append("(");
        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(Long.valueOf(this.timestamp)));
        sb.append("), pid=");
        sb.append(this.pid);
        sb.append(", dumpExitInfo='");
        sb.append(this.dumpExitInfo);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

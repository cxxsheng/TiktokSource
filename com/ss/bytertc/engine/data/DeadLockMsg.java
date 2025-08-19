package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class DeadLockMsg {
    public String blockPaths;
    public String blockSessionId;
    public boolean isCritical;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeadLockMsg{blockSessionId:");
        sb.append(this.blockSessionId);
        sb.append("blockPths:");
        sb.append(this.blockPaths);
        sb.append("isCritical");
        sb.append(this.isCritical);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public DeadLockMsg(String str, String str2, boolean z) {
        this.blockSessionId = str;
        this.blockPaths = str2;
        this.isCritical = z;
    }
}

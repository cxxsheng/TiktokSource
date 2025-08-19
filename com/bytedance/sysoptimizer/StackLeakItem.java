package com.bytedance.sysoptimizer;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class StackLeakItem {
    public int leakCount;
    public String soBuildId;
    public long soEndAddr;
    public String soPath;
    public long soStartAddr;
    public long startRoutine;
    public long startRoutineOffset;

    public String getBuildId() {
        return this.soBuildId;
    }

    public int getLeakCount() {
        return this.leakCount;
    }

    public long getOffset() {
        return this.startRoutineOffset;
    }

    public String getSoName() {
        int iLastIndexOf;
        String str = this.soPath;
        if (str != null && (iLastIndexOf = str.lastIndexOf(47)) >= 0 && iLastIndexOf < this.soPath.length() - 1) {
            return this.soPath.substring(iLastIndexOf + 1);
        }
        return "UNKNOWN";
    }

    public String getLeakItem() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.leakCount);
        sb.append("] stacks leaked: ");
        sb.append(Long.toHexString(this.startRoutineOffset));
        sb.append(" ");
        sb.append(Long.toHexString(this.soStartAddr));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Long.toHexString(this.soEndAddr));
        sb.append(" r-xp ");
        sb.append(getSoName());
        sb.append(" (");
        sb.append(this.soBuildId);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public StackLeakItem(int i, long j, long j2, long j3, String str, String str2) {
        this.leakCount = i;
        this.startRoutine = j;
        this.soStartAddr = j2;
        this.soEndAddr = j3;
        this.soPath = str;
        this.soBuildId = str2;
        this.startRoutineOffset = j - j2;
    }
}

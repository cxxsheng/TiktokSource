package com.bytedance.minigame.merge.appbase.service.protocol.log;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CpLog {
    public final List<String> filterMsg;
    public final String message;
    public final String method;
    public final long timestamp;

    public final CpLog copy(String message, long j, String method, List<String> list) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(method, "method");
        return new CpLog(message, j, method, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CpLog)) {
            return false;
        }
        CpLog cpLog = (CpLog) obj;
        return Intrinsics.areEqual(this.message, cpLog.message) && this.timestamp == cpLog.timestamp && Intrinsics.areEqual(this.method, cpLog.method) && Intrinsics.areEqual(this.filterMsg, cpLog.filterMsg);
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        long j = this.timestamp;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.method.hashCode()) * 31;
        List<String> list = this.filterMsg;
        return iHashCode2 + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CpLog(message=");
        sb.append(this.message);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", method=");
        sb.append(this.method);
        sb.append(", filterMsg=");
        sb.append(this.filterMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getFilterMsg() {
        return this.filterMsg;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMethod() {
        return this.method;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public CpLog(String message, long j, String method, List<String> list) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(method, "method");
        this.message = message;
        this.timestamp = j;
        this.method = method;
        this.filterMsg = list;
    }
}

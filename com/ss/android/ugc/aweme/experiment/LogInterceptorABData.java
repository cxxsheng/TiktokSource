package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LogInterceptorABData {
    public final boolean enable;
    public final List<LogInterceptorInfo> logInterceptorInfo;

    public final LogInterceptorABData copy(boolean z, List<LogInterceptorInfo> list) {
        return new LogInterceptorABData(z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogInterceptorABData)) {
            return false;
        }
        LogInterceptorABData logInterceptorABData = (LogInterceptorABData) obj;
        return this.enable == logInterceptorABData.enable && Intrinsics.areEqual(this.logInterceptorInfo, logInterceptorABData.logInterceptorInfo);
    }

    public int hashCode() {
        int i = (this.enable ? 1231 : 1237) * 31;
        List<LogInterceptorInfo> list = this.logInterceptorInfo;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogInterceptorABData(enable=");
        sb.append(this.enable);
        sb.append(", logInterceptorInfo=");
        sb.append(this.logInterceptorInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<LogInterceptorInfo> getLogInterceptorInfo() {
        return this.logInterceptorInfo;
    }

    public LogInterceptorABData() {
        this(false, null);
    }

    public LogInterceptorABData(boolean z, List<LogInterceptorInfo> list) {
        this.enable = z;
        this.logInterceptorInfo = list;
    }
}

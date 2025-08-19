package com.huawei.hms.framework.common.hianalytics;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class CrashHianalyticsData extends HianalyticsBaseData {
    public CrashHianalyticsData() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(System.currentTimeMillis());
        put("time", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(Process.myPid());
        put("process_id", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(Process.myTid());
        put("thread_id", StringBuilderCache.release(sb3));
    }
}

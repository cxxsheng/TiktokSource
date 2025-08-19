package com.bytedance.bdp.bdpbase.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class LogUtils {
    public static void asyncLogImpl(int i, String str, String str2, long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ts=");
        sb.append(j2);
        sb.append(" tid=");
        sb.append(j);
        sb.append(" ");
        sb.append(str2);
        StringBuilderCache.release(sb);
    }
}

package com.ss.android.ugc.campaign.coin.task.common;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public final class StartTaskFailed extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public StartTaskFailed(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start_task_failed :");
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }
}

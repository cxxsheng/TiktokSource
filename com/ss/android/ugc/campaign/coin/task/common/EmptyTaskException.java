package com.ss.android.ugc.campaign.coin.task.common;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public final class EmptyTaskException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public EmptyTaskException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("empty_task_exception: ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }
}

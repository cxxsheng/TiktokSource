package com.ss.android.ugc.campaign.coin.task.common;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class UnexpectedStatusCodeException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public UnexpectedStatusCodeException(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unexpected_status_code: ");
        sb.append(num);
        super(StringBuilderCache.release(sb));
    }
}

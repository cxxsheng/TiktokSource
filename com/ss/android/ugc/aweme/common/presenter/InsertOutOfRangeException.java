package com.ss.android.ugc.aweme.common.presenter;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public class InsertOutOfRangeException extends RuntimeException {
    public final int insertPosition;
    public final int listSize;

    /* JADX WARN: Illegal instructions before constructor call */
    public InsertOutOfRangeException(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decide to insert position:");
        sb.append(i);
        sb.append(",but listSize limit:");
        sb.append(i2);
        sb.append(".");
        super(StringBuilderCache.release(sb));
        this.insertPosition = i;
        this.listSize = i2;
    }
}

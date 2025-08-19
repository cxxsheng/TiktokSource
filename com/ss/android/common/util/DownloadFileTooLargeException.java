package com.ss.android.common.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class DownloadFileTooLargeException extends Exception {
    public static final long serialVersionUID = -1098012010869697449L;
    public final long length;
    public final int maxSize;

    public long getLength() {
        return this.length;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DownloadFileTooLargeException(int i, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Download file too large: ");
        sb.append(i);
        sb.append(" ");
        sb.append(j);
        super(StringBuilderCache.release(sb));
        this.maxSize = i;
        this.length = j;
    }
}

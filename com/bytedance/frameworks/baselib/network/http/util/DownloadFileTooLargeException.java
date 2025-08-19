package com.bytedance.frameworks.baselib.network.http.util;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes4.dex */
public class DownloadFileTooLargeException extends IOException {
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
        sb.append(j);
        sb.append(" exceed maxsize: ");
        sb.append(i);
        super(StringBuilderCache.release(sb));
        this.maxSize = i;
        this.length = j;
    }
}

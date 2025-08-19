package com.ttnet.org.chromium.base.library_loader;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class ProcessInitException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public ProcessInitException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode=");
        sb.append(i);
        super(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProcessInitException(int i, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode=");
        sb.append(i);
        super(StringBuilderCache.release(sb), th);
    }
}

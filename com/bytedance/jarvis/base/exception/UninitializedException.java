package com.bytedance.jarvis.base.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class UninitializedException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public UninitializedException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" is not initialized.");
        super(StringBuilderCache.release(sb));
    }
}

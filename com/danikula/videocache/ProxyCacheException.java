package com.danikula.videocache;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class ProxyCacheException extends Exception {
    public ProxyCacheException(Throwable th) {
        super("No explanation error. Version: 1.0", th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProxyCacheException(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(". Version: 1.0");
        super(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProxyCacheException(String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(". Version: 1.0");
        super(StringBuilderCache.release(sb), th);
    }
}

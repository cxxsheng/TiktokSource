package com.bytedance.badger.g;

import com.bytedance.badger.monitor.CollectStage;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public final class a extends RuntimeException {
    public final String a;
    public final int b;
    public final CollectStage c;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(String str, int i, CollectStage collectStage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMessage: ");
        sb.append(str);
        sb.append(", errorCode: ");
        sb.append(i);
        sb.append(", stage: ");
        sb.append(collectStage);
        super(StringBuilderCache.release(sb));
        this.a = str;
        this.b = i;
        this.c = collectStage;
    }

    public final CollectStage a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }
}

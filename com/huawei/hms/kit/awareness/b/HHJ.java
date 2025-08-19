package com.huawei.hms.kit.awareness.b;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes23.dex */
public class HHJ extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public HHJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HMSBase Exception Code: ");
        sb.append(i);
        super(StringBuilderCache.release(sb));
    }
}

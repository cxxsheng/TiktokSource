package com.huawei.hms.kit.awareness.b;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.AwarenessStatusCodes;

/* loaded from: classes19.dex */
public class HHG extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public HHG(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error Code: ");
        sb.append(i);
        sb.append(" Desc: ");
        sb.append(AwarenessStatusCodes.getMessage(i));
        super(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HHG(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error Code: ");
        sb.append(i);
        sb.append(" Desc: ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }

    public HHG(String str) {
        super(str);
    }
}

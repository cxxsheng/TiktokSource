package com.bytedance.im.core.customer_box.notify;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public final class ProcessCSBNotifyResult {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CSBNotifyResult(isIgnored=");
        sb.append(this.LIZ);
        sb.append(", discontinuous=");
        sb.append(this.LIZIZ);
        sb.append(", delayDiscontinuous=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

package com.huawei.hms.kit.awareness.b;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.kit.awareness.AwarenessStatusCodes;

/* loaded from: classes19.dex */
public abstract class HHI<T> {
    public final T mStatus;

    public HHI(T t2) {
        this.mStatus = t2;
    }

    public final void checkStatus(int i) {
        if (i == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getErrorMsg());
        sb.append(AwarenessStatusCodes.getMessage(i));
        throw new HHG(10009, StringBuilderCache.release(sb));
    }

    public abstract String getErrorMsg();

    public T getStatus() {
        return this.mStatus;
    }
}

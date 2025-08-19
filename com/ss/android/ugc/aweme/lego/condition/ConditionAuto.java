package com.ss.android.ugc.aweme.lego.condition;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class ConditionAuto {
    public static final ConditionAuto INSTANCE = new ConditionAuto();
    public static final AtomicInteger autoId = new AtomicInteger(268435455);

    public final int autoId() {
        AtomicInteger atomicInteger = autoId;
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        if (iIncrementAndGet < 0) {
            synchronized (this) {
                iIncrementAndGet = atomicInteger.incrementAndGet();
                if (iIncrementAndGet < 0) {
                    atomicInteger.set(268435455);
                    iIncrementAndGet = atomicInteger.incrementAndGet();
                }
            }
        }
        return iIncrementAndGet;
    }
}

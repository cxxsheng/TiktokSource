package com.lynx.tasm.base;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public class GlobalRefQueue {
    public final ConcurrentHashMap<Long, Object> mRefs = new ConcurrentHashMap<>();
    public final AtomicLong mIndex = new AtomicLong(0);

    public Object pop(long j) {
        if (j < 0) {
            return null;
        }
        return this.mRefs.remove(Long.valueOf(j));
    }

    public long push(Object obj) {
        if (obj == null) {
            return -1L;
        }
        long jIncrementAndGet = this.mIndex.incrementAndGet();
        this.mRefs.put(Long.valueOf(jIncrementAndGet), obj);
        return jIncrementAndGet;
    }
}

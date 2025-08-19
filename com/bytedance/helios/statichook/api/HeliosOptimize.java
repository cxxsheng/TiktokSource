package com.bytedance.helios.statichook.api;

import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class HeliosOptimize {
    public static final HeliosOptimize INSTANCE = new HeliosOptimize();
    public static final Lazy filters$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(82));
    public static final ReentrantReadWriteLock mLock = new ReentrantReadWriteLock();

    public interface Filter {

        /* loaded from: classes21.dex */
        public static final class DefaultImpls {
            public static boolean shouldSkip(Filter filter, int i, Object obj) {
                return false;
            }

            public static boolean shouldSkip(Filter filter, int i, Object obj, Object[] objArr) {
                return false;
            }
        }

        boolean shouldSkip(int i, Object obj);

        boolean shouldSkip(int i, Object obj, Object[] objArr);
    }

    private final Map<Integer, Filter> getFilters() {
        return (Map) filters$delegate.getValue();
    }

    @JvmStatic
    public static final Filter getFilter(int i) {
        return INSTANCE.getFilters().get(Integer.valueOf(i));
    }

    @JvmStatic
    public static final void removeFilter(int i) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = mLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            INSTANCE.getFilters().remove(Integer.valueOf(i));
        } finally {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @JvmStatic
    public static final boolean shouldSkip(int i, Object obj) {
        Filter filter = INSTANCE.getFilters().get(Integer.valueOf(i));
        if (filter != null) {
            return filter.shouldSkip(i, obj);
        }
        return false;
    }

    @JvmStatic
    public static final void addFilter(int i, Filter filter) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = mLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i3 = 0; i3 < readHoldCount; i3++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            INSTANCE.getFilters().put(Integer.valueOf(i), filter);
        } finally {
            while (i2 < readHoldCount) {
                lock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @JvmStatic
    public static final boolean shouldSkip(int i, Object obj, Object[] objArr) {
        Filter filter = INSTANCE.getFilters().get(Integer.valueOf(i));
        if (filter != null) {
            return filter.shouldSkip(i, obj, objArr);
        }
        return false;
    }
}

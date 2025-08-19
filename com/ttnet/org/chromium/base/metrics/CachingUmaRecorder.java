package com.ttnet.org.chromium.base.metrics;

import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Callback;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.build.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes48.dex */
public final class CachingUmaRecorder implements UmaRecorder {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public UmaRecorder mDelegate;
    public int mDroppedUserActionCount;
    public List<Callback<String>> mUserActionCallbacksForTesting;
    public final ReentrantReadWriteLock mRwLock = new ReentrantReadWriteLock(false);
    public Map<String, Histogram> mHistogramByName = new HashMap();
    public AtomicInteger mDroppedHistogramSampleCount = new AtomicInteger();
    public List<UserAction> mUserActions = new ArrayList();

    public static class UserAction {
        public final long mElapsedRealtimeMillis;
        public final String mName;

        public void flushTo(UmaRecorder umaRecorder) {
            umaRecorder.recordUserAction(this.mName, this.mElapsedRealtimeMillis);
        }

        public UserAction(String str, long j) {
            this.mName = str;
            this.mElapsedRealtimeMillis = j;
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void addUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            if (this.mUserActionCallbacksForTesting == null) {
                this.mUserActionCallbacksForTesting = new ArrayList();
            }
            this.mUserActionCallbacksForTesting.add(callback);
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.addUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void removeUserActionCallbackForTesting(Callback<String> callback) {
        this.mRwLock.writeLock().lock();
        try {
            List<Callback<String>> list = this.mUserActionCallbacksForTesting;
            if (list == null) {
                return;
            }
            list.remove(callback);
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.removeUserActionCallbackForTesting(callback);
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public int getHistogramTotalCountForTesting(String str) {
        int size;
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                return umaRecorder.getHistogramTotalCountForTesting(str);
            }
            Histogram histogram = this.mHistogramByName.get(str);
            if (histogram == null) {
                this.mRwLock.readLock().unlock();
                return 0;
            }
            synchronized (histogram) {
                size = histogram.mSamples.size();
            }
            return size;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    public static class Histogram {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final int mMax;
        public final int mMin;
        public final String mName;
        public final int mNumBuckets;
        public final List<Integer> mSamples = new ArrayList(1);
        public final int mType;

        public synchronized int flushTo(UmaRecorder umaRecorder) {
            boolean z;
            int size;
            int i = this.mType;
            int i2 = 0;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            while (i2 < this.mSamples.size()) {
                                umaRecorder.recordSparseHistogram(this.mName, this.mSamples.get(i2).intValue());
                                i2++;
                            }
                        }
                    } else {
                        while (i2 < this.mSamples.size()) {
                            umaRecorder.recordLinearHistogram(this.mName, this.mSamples.get(i2).intValue(), this.mMin, this.mMax, this.mNumBuckets);
                            i2++;
                        }
                    }
                } else {
                    while (i2 < this.mSamples.size()) {
                        umaRecorder.recordExponentialHistogram(this.mName, this.mSamples.get(i2).intValue(), this.mMin, this.mMax, this.mNumBuckets);
                        i2++;
                    }
                }
            } else {
                for (int i3 = 0; i3 < this.mSamples.size(); i3++) {
                    int iIntValue = this.mSamples.get(i3).intValue();
                    String str = this.mName;
                    if (iIntValue != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    umaRecorder.recordBooleanHistogram(str, z);
                }
            }
            size = this.mSamples.size();
            this.mSamples.clear();
            return size;
        }

        public Histogram(int i, String str, int i2, int i3, int i4) {
            this.mType = i;
            this.mName = str;
            this.mMin = i2;
            this.mMax = i3;
            this.mNumBuckets = i4;
        }

        public synchronized boolean addSample(int i, String str, int i2, int i3, int i4, int i5) {
            if (this.mSamples.size() >= 256) {
                return false;
            }
            this.mSamples.add(Integer.valueOf(i2));
            return true;
        }
    }

    public UmaRecorder setDelegate(UmaRecorder umaRecorder) {
        Map<String, Histogram> map;
        int andSet;
        this.mRwLock.writeLock().lock();
        try {
            UmaRecorder umaRecorder2 = this.mDelegate;
            this.mDelegate = umaRecorder;
            if (BuildConfig.IS_FOR_TEST) {
                swapUserActionCallbacksForTesting(umaRecorder2, umaRecorder);
            }
            if (umaRecorder == null) {
                return umaRecorder2;
            }
            List<UserAction> list = null;
            int i = 0;
            if (!this.mHistogramByName.isEmpty()) {
                map = this.mHistogramByName;
                this.mHistogramByName = new HashMap();
                andSet = this.mDroppedHistogramSampleCount.getAndSet(0);
            } else {
                map = null;
                andSet = 0;
            }
            if (!this.mUserActions.isEmpty()) {
                list = this.mUserActions;
                this.mUserActions = new ArrayList();
                int i2 = this.mDroppedUserActionCount;
                this.mDroppedUserActionCount = 0;
                i = i2;
            }
            this.mRwLock.readLock().lock();
            if (map != null) {
                try {
                    flushHistogramsAlreadyLocked(map, andSet);
                } finally {
                    this.mRwLock.readLock().unlock();
                }
            }
            if (list != null) {
                flushUserActionsAlreadyLocked(list, i);
            }
            return umaRecorder2;
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void recordBooleanHistogram(String str, boolean z) {
        cacheOrRecordHistogramSample(1, str, z ? 1 : 0, 0, 0, 0);
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void recordSparseHistogram(String str, int i) {
        cacheOrRecordHistogramSample(4, str, i, 0, 0, 0);
    }

    private void flushUserActionsAlreadyLocked(List<UserAction> list, int i) {
        Iterator<UserAction> it = list.iterator();
        while (it.hasNext()) {
            it.next().flushTo(this.mDelegate);
        }
        this.mDelegate.recordExponentialHistogram("UMA.JavaCachingRecorder.DroppedUserActionCount", i, 1, 1000, 50);
        this.mDelegate.recordExponentialHistogram("UMA.JavaCachingRecorder.InputUserActionCount", list.size() + i, 1, 10000, 50);
    }

    private void swapUserActionCallbacksForTesting(UmaRecorder umaRecorder, UmaRecorder umaRecorder2) {
        if (this.mUserActionCallbacksForTesting == null) {
            return;
        }
        for (int i = 0; i < this.mUserActionCallbacksForTesting.size(); i++) {
            if (umaRecorder != null) {
                umaRecorder.removeUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i));
            }
            if (umaRecorder2 != null) {
                umaRecorder2.addUserActionCallbackForTesting(this.mUserActionCallbacksForTesting.get(i));
            }
        }
    }

    private void flushHistogramsAlreadyLocked(Map<String, Histogram> map, int i) {
        int size = map.size();
        Iterator<Histogram> it = map.values().iterator();
        int iFlushTo = 0;
        while (it.hasNext()) {
            iFlushTo += it.next().flushTo(this.mDelegate);
        }
        Log.i("CachingUmaRecorder", "Flushed %d samples from %d histograms.", Integer.valueOf(iFlushTo), Integer.valueOf(size));
        this.mDelegate.recordExponentialHistogram("UMA.JavaCachingRecorder.DroppedHistogramSampleCount", i, 1, 1000000, 50);
        this.mDelegate.recordExponentialHistogram("UMA.JavaCachingRecorder.FlushedHistogramCount", size, 1, 100000, 50);
        this.mDelegate.recordExponentialHistogram("UMA.JavaCachingRecorder.InputHistogramSampleCount", iFlushTo + i, 1, 1000000, 50);
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public int getHistogramValueCountForTesting(String str, int i) {
        int i2;
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                return umaRecorder.getHistogramValueCountForTesting(str, i);
            }
            Histogram histogram = this.mHistogramByName.get(str);
            if (histogram == null) {
                return 0;
            }
            synchronized (histogram) {
                i2 = 0;
                for (int i3 = 0; i3 < histogram.mSamples.size(); i3++) {
                    if (histogram.mSamples.get(i3).intValue() == i) {
                        i2++;
                    }
                }
            }
            return i2;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void recordUserAction(String str, long j) {
        this.mRwLock.readLock().lock();
        try {
            UmaRecorder umaRecorder = this.mDelegate;
            if (umaRecorder != null) {
                umaRecorder.recordUserAction(str, j);
                return;
            }
            this.mRwLock.readLock().unlock();
            this.mRwLock.writeLock().lock();
            try {
                if (this.mDelegate == null) {
                    if (this.mUserActions.size() < 256) {
                        this.mUserActions.add(new UserAction(str, j));
                    } else {
                        this.mDroppedUserActionCount++;
                    }
                    if (this.mUserActionCallbacksForTesting != null) {
                        for (int i = 0; i < this.mUserActionCallbacksForTesting.size(); i++) {
                            this.mUserActionCallbacksForTesting.get(i).onResult(str);
                        }
                    }
                    return;
                }
                this.mRwLock.readLock().lock();
                try {
                    this.mDelegate.recordUserAction(str, j);
                } finally {
                }
            } finally {
                this.mRwLock.writeLock().unlock();
            }
        } finally {
        }
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void recordExponentialHistogram(String str, int i, int i2, int i3, int i4) {
        cacheOrRecordHistogramSample(2, str, i, i2, i3, i4);
    }

    @Override // com.ttnet.org.chromium.base.metrics.UmaRecorder
    public void recordLinearHistogram(String str, int i, int i2, int i3, int i4) {
        cacheOrRecordHistogramSample(3, str, i, i2, i3, i4);
    }

    private void cacheHistogramSampleAlreadyWriteLocked(int i, String str, int i2, int i3, int i4, int i5) {
        Histogram histogram = this.mHistogramByName.get(str);
        if (histogram == null) {
            if (this.mHistogramByName.size() >= 256) {
                this.mDroppedHistogramSampleCount.incrementAndGet();
                return;
            } else {
                histogram = new Histogram(i, str, i3, i4, i5);
                this.mHistogramByName.put(str, histogram);
            }
        }
        if (!histogram.addSample(i, str, i2, i3, i4, i5)) {
            this.mDroppedHistogramSampleCount.incrementAndGet();
        }
    }

    private void cacheOrRecordHistogramSample(int i, String str, int i2, int i3, int i4, int i5) {
        if (tryAppendOrRecordSample(i, str, i2, i3, i4, i5)) {
            return;
        }
        this.mRwLock.writeLock().lock();
        try {
            if (this.mDelegate == null) {
                cacheHistogramSampleAlreadyWriteLocked(i, str, i2, i3, i4, i5);
                return;
            }
            this.mRwLock.readLock().lock();
            try {
                recordHistogramSampleAlreadyLocked(i, str, i2, i3, i4, i5);
            } finally {
                this.mRwLock.readLock().unlock();
            }
        } finally {
            this.mRwLock.writeLock().unlock();
        }
    }

    private void recordHistogramSampleAlreadyLocked(int i, String str, int i2, int i3, int i4, int i5) {
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.mDelegate.recordSparseHistogram(str, i2);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown histogram type ");
                    sb.append(i);
                    throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                }
                this.mDelegate.recordLinearHistogram(str, i2, i3, i4, i5);
                return;
            }
            this.mDelegate.recordExponentialHistogram(str, i2, i3, i4, i5);
            return;
        }
        UmaRecorder umaRecorder = this.mDelegate;
        if (i2 == 0) {
            z = false;
        }
        umaRecorder.recordBooleanHistogram(str, z);
    }

    private boolean tryAppendOrRecordSample(int i, String str, int i2, int i3, int i4, int i5) {
        this.mRwLock.readLock().lock();
        try {
            if (this.mDelegate != null) {
                recordHistogramSampleAlreadyLocked(i, str, i2, i3, i4, i5);
            } else {
                Histogram histogram = this.mHistogramByName.get(str);
                if (histogram == null) {
                    this.mRwLock.readLock().unlock();
                    return false;
                }
                if (!histogram.addSample(i, str, i2, i3, i4, i5)) {
                    this.mDroppedHistogramSampleCount.incrementAndGet();
                }
            }
            return true;
        } finally {
            this.mRwLock.readLock().unlock();
        }
    }
}

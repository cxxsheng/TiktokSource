package com.ttnet.org.chromium.base.jank_tracker;

import com.ttnet.org.chromium.build.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class FrameMetricsStore {
    public final Object mLock = new Object();
    public final ArrayList<Long> mTimestampsNs = new ArrayList<>();
    public final ArrayList<Long> mTotalDurationsNs = new ArrayList<>();
    public final ArrayList<Integer> mSkippedFrames = new ArrayList<>();
    public final HashMap<Integer, Long> mScenarioPreviousFrameTimestampNs = new HashMap<>();

    private long findFirstUsedTimestamp() {
        Iterator<Long> it = this.mScenarioPreviousFrameTimestampNs.values().iterator();
        long j = Long.MAX_VALUE;
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            if (jLongValue < j) {
                j = jLongValue;
            }
        }
        return j;
    }

    public FrameMetrics getAllStoredMetricsForTesting() {
        FrameMetrics frameMetrics;
        synchronized (this.mLock) {
            ArrayList<Long> arrayList = this.mTimestampsNs;
            Long[] lArr = (Long[]) arrayList.toArray(new Long[arrayList.size()]);
            ArrayList<Long> arrayList2 = this.mTotalDurationsNs;
            Long[] lArr2 = (Long[]) arrayList2.toArray(new Long[arrayList2.size()]);
            ArrayList<Integer> arrayList3 = this.mSkippedFrames;
            frameMetrics = new FrameMetrics(lArr, lArr2, (Integer[]) arrayList3.toArray(new Integer[arrayList3.size()]));
        }
        return frameMetrics;
    }

    private void removeUnusedFrames() {
        if (this.mScenarioPreviousFrameTimestampNs.isEmpty()) {
            this.mTimestampsNs.clear();
            this.mTotalDurationsNs.clear();
            this.mSkippedFrames.clear();
            return;
        }
        long jFindFirstUsedTimestamp = findFirstUsedTimestamp();
        if (jFindFirstUsedTimestamp == 0) {
            return;
        }
        int iIndexOf = this.mTimestampsNs.indexOf(Long.valueOf(jFindFirstUsedTimestamp));
        if (iIndexOf == -1) {
            if (!BuildConfig.ENABLE_ASSERTS) {
            } else {
                throw new IllegalStateException("Timestamp for tracked scenario not found");
            }
        } else {
            this.mTimestampsNs.subList(0, iIndexOf).clear();
            this.mTotalDurationsNs.subList(0, iIndexOf).clear();
            this.mSkippedFrames.subList(0, iIndexOf).clear();
        }
    }

    public void startTrackingScenario(int i) {
        synchronized (this.mLock) {
            if (this.mScenarioPreviousFrameTimestampNs.containsKey(Integer.valueOf(i))) {
                return;
            }
            Long l = 0L;
            if (!this.mTimestampsNs.isEmpty()) {
                l = this.mTimestampsNs.get(r1.size() - 1);
            }
            this.mScenarioPreviousFrameTimestampNs.put(Integer.valueOf(i), l);
        }
    }

    public FrameMetrics stopTrackingScenario(int i) {
        int iIndexOf;
        synchronized (this.mLock) {
            Long lRemove = this.mScenarioPreviousFrameTimestampNs.remove(Integer.valueOf(i));
            if (lRemove == null) {
                return new FrameMetrics();
            }
            if (lRemove.longValue() == 0) {
                iIndexOf = 0;
            } else {
                iIndexOf = this.mTimestampsNs.indexOf(lRemove) + 1;
                if (iIndexOf >= this.mTimestampsNs.size()) {
                    return new FrameMetrics();
                }
            }
            int size = this.mTimestampsNs.size();
            int i2 = size - iIndexOf;
            FrameMetrics frameMetrics = new FrameMetrics((Long[]) this.mTimestampsNs.subList(iIndexOf, size).toArray(new Long[i2]), (Long[]) this.mTotalDurationsNs.subList(iIndexOf, size).toArray(new Long[i2]), (Integer[]) this.mSkippedFrames.subList(iIndexOf, size).toArray(new Integer[i2]));
            removeUnusedFrames();
            return frameMetrics;
        }
    }

    public void addFrameMeasurement(long j, long j2, int i) {
        synchronized (this.mLock) {
            if (this.mScenarioPreviousFrameTimestampNs.isEmpty()) {
                return;
            }
            this.mTimestampsNs.add(Long.valueOf(j));
            this.mTotalDurationsNs.add(Long.valueOf(j2));
            this.mSkippedFrames.add(Integer.valueOf(i));
        }
    }
}

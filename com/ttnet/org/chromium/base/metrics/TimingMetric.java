package com.ttnet.org.chromium.base.metrics;

import com.ttnet.org.chromium.base.TimeUtils;

/* loaded from: classes48.dex */
public class TimingMetric implements AutoCloseable {
    public final String mMetricName;
    public long mStartTime;
    public final int mTimerType;

    @Override // java.lang.AutoCloseable
    public void close() {
        String str = this.mMetricName;
        long j = this.mStartTime;
        if (j == 0) {
            return;
        }
        this.mStartTime = 0L;
        int i = this.mTimerType;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    RecordHistogram.recordTimesHistogram(str, TimeUtils.currentThreadTimeMillis() - j);
                    return;
                }
                return;
            }
            RecordHistogram.recordMediumTimesHistogram(str, TimeUtils.uptimeMillis() - j);
            return;
        }
        RecordHistogram.recordTimesHistogram(str, TimeUtils.uptimeMillis() - j);
    }

    public static TimingMetric mediumUptime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 1);
        timingMetric.mStartTime = TimeUtils.uptimeMillis();
        return timingMetric;
    }

    public static TimingMetric shortThreadTime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 2);
        timingMetric.mStartTime = TimeUtils.currentThreadTimeMillis();
        return timingMetric;
    }

    public static TimingMetric shortUptime(String str) {
        TimingMetric timingMetric = new TimingMetric(str, 0);
        timingMetric.mStartTime = TimeUtils.uptimeMillis();
        return timingMetric;
    }

    public TimingMetric(String str, int i) {
        this.mMetricName = str;
        this.mTimerType = i;
    }
}

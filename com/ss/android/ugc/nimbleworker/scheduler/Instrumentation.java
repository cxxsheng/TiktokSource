package com.ss.android.ugc.nimbleworker.scheduler;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class Instrumentation {
    public final long[] costs;
    public final AtomicInteger[] counts;
    public final ConcurrentLinkedQueue<Record>[] records;
    public final long[] runningCosts;
    public volatile long updateDuration;
    public final AtomicBoolean[] updateLocks;
    public final long[] updates;
    public volatile long window;

    public static final class InstanceHolder {
        public static final Instrumentation instance = new Instrumentation();
    }

    public static Instrumentation get() {
        return InstanceHolder.instance;
    }

    public static final class Record {
        public long cpuDuration;
        public long duration;
        public long end;
        public long start;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Record{start=");
            sb.append(this.start);
            sb.append(", end=");
            sb.append(this.end);
            sb.append(", duration=");
            sb.append(this.duration);
            sb.append(", cpuDuration=");
            sb.append(this.cpuDuration);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public Instrumentation() {
        this.window = 1000L;
        this.updateDuration = 20L;
        this.runningCosts = new long[ScheduleType.ScheduleTypeCache.values().length];
        this.counts = new AtomicInteger[ScheduleType.ScheduleTypeCache.values().length];
        this.records = new ConcurrentLinkedQueue[ScheduleType.ScheduleTypeCache.values().length];
        this.updates = new long[ScheduleType.ScheduleTypeCache.values().length];
        this.updateLocks = new AtomicBoolean[ScheduleType.ScheduleTypeCache.values().length];
        this.costs = new long[ScheduleType.ScheduleTypeCache.values().length];
        for (ScheduleType scheduleType : ScheduleType.ScheduleTypeCache.values()) {
            int iOrdinal = scheduleType.ordinal();
            this.runningCosts[iOrdinal] = 20;
            this.counts[iOrdinal] = new AtomicInteger(0);
            this.records[iOrdinal] = new ConcurrentLinkedQueue<>();
            this.updateLocks[iOrdinal] = new AtomicBoolean(false);
        }
    }

    public void decrementRunningTaskCount(ScheduleType scheduleType) {
        this.counts[scheduleType.ordinal()].decrementAndGet();
    }

    public void incrementRunningTaskCount(ScheduleType scheduleType) {
        this.counts[scheduleType.ordinal()].incrementAndGet();
    }

    public void setUpdateDuration(long j) {
        if (j < 0) {
            return;
        }
        this.updateDuration = j;
    }

    public void setWindow(long j) {
        if (j < 10) {
            return;
        }
        this.window = j;
    }

    public long getCost(ScheduleType scheduleType) {
        int iOrdinal = scheduleType.ordinal();
        if (this.updateLocks[iOrdinal].compareAndSet(false, true)) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.updates[iOrdinal] > this.updateDuration) {
                this.updates[iOrdinal] = jUptimeMillis;
                updateCostLocked(iOrdinal, jUptimeMillis);
            }
            this.updateLocks[iOrdinal].compareAndSet(true, false);
        }
        return this.costs[iOrdinal];
    }

    private void updateCostLocked(int i, long j) {
        long j2;
        long j3 = j - this.window;
        Iterator<Record> it = this.records[i].iterator();
        long j4 = 0;
        while (it.hasNext()) {
            Record next = it.next();
            if (next == null) {
                it.remove();
            } else {
                long j5 = next.end;
                if (j3 > j5) {
                    it.remove();
                } else {
                    long j6 = next.start;
                    if (j3 > j6) {
                        j2 = j5 - j3;
                    } else {
                        j2 = j5 - j6;
                    }
                    j4 += j2;
                }
            }
        }
        this.costs[i] = j4 + (this.counts[i].get() * this.runningCosts[i]);
    }

    public void record(ScheduleType scheduleType, long j, long j2, long j3, long j4) {
        Record record = new Record();
        record.start = j;
        record.end = j2;
        record.duration = j3;
        record.cpuDuration = j4;
        this.records[scheduleType.ordinal()].offer(record);
    }

    public void setRunningCosts(long j, long j2, long j3, long j4, long j5, long j6) {
        if (j >= 0) {
            this.runningCosts[ScheduleType.IMMEDIATELY.ordinal()] = j;
        }
        if (j2 >= 0) {
            this.runningCosts[ScheduleType.NORMAL_HIGH.ordinal()] = j2;
        }
        if (j3 >= 0) {
            this.runningCosts[ScheduleType.NORMAL_HIGH_TYPE_1.ordinal()] = j3;
        }
        if (j4 >= 0) {
            this.runningCosts[ScheduleType.NORMAL_HIGH_TYPE_0.ordinal()] = j4;
        }
        if (j5 >= 0) {
            this.runningCosts[ScheduleType.NORMAL_DEFAULT.ordinal()] = j5;
        }
        if (j6 >= 0) {
            this.runningCosts[ScheduleType.NORMAL_LOW.ordinal()] = j6;
        }
    }
}

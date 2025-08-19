package com.ss.android.ugc.nimbleworker.scheduler;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.DefaultExecutors;
import com.ss.android.ugc.nimbleworker.core.ScheduleObserver;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.config.IntervalSchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public abstract class BaseScheduler implements Scheduler {
    public int capacity;
    public final int defaultCapacity;
    public final SchedulerDynamic defaultDynamic;
    public final long defaultExpirationTime;
    public final long defaultSparseTime;
    public SchedulerDynamic dynamic;
    public long expirationTime;
    public final long initialTime;
    public final ScheduleObserver observer;
    public final NimbleConfig.ExecutorProvider provider;
    public SchedulerDynamic sd;
    public long sparseTime;
    public final ScheduleType type;
    public long firstTime = -1;
    public long interval = -1;
    public long expiration = -1;
    public int limit = -1;
    public long intervalExpirationTime = -1;
    public final IntervalSchedulerControl intervalControl = new IntervalSchedulerControl();
    public final Env env = new Env();

    public boolean updateEnvScheduleParams(RunnableState runnableState) {
        return false;
    }

    public class IntervalSchedulerControl {
        public final Map<String, IntervalUnit> units = new HashMap();
        public final Map<String, IntervalUnit> preUnits = new HashMap();
        public final ConcurrentLinkedQueue<IntervalControlUnit> controlQueue = new ConcurrentLinkedQueue<>();
        public boolean refresh = false;

        public void preCheck() {
            preCheck(this.preUnits);
        }

        public void check() {
            preCheck(this.units);
            this.units.putAll(this.preUnits);
            this.preUnits.clear();
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (!this.refresh) {
                long j = BaseScheduler.this.intervalExpirationTime;
                if (j >= 0 && jUptimeMillis > j) {
                    this.refresh = true;
                }
            }
            if (this.refresh) {
                if (this.units.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    IntervalUnit intervalUnit = null;
                    for (Map.Entry<String, IntervalUnit> entry : this.units.entrySet()) {
                        String key = entry.getKey();
                        IntervalUnit value = entry.getValue();
                        if (jUptimeMillis > value.intervalExpirationTime) {
                            arrayList.add(key);
                        } else if (intervalUnit == null || compare(intervalUnit, value) < 0) {
                            intervalUnit = value;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.units.remove(it.next());
                    }
                    if (intervalUnit != null) {
                        BaseScheduler baseScheduler = BaseScheduler.this;
                        baseScheduler.interval = intervalUnit.interval;
                        baseScheduler.expiration = intervalUnit.expiration;
                        baseScheduler.limit = intervalUnit.limit;
                        baseScheduler.sd = intervalUnit.dynamic;
                        baseScheduler.intervalExpirationTime = intervalUnit.intervalExpirationTime;
                    } else {
                        BaseScheduler baseScheduler2 = BaseScheduler.this;
                        baseScheduler2.interval = -1L;
                        baseScheduler2.expiration = -1L;
                        baseScheduler2.limit = -2;
                        baseScheduler2.sd = null;
                        baseScheduler2.intervalExpirationTime = -1L;
                        this.units.clear();
                    }
                } else {
                    BaseScheduler baseScheduler3 = BaseScheduler.this;
                    baseScheduler3.interval = -1L;
                    baseScheduler3.expiration = -1L;
                    baseScheduler3.limit = -2;
                    baseScheduler3.sd = null;
                    baseScheduler3.intervalExpirationTime = -1L;
                }
                this.refresh = false;
            }
        }

        public void reset(String str) {
            if (str != null) {
                this.controlQueue.add(new IntervalControlUnit(2, str, null));
            }
        }

        public IntervalSchedulerControl() {
        }

        private IntervalUnit fixUnit(IntervalUnit intervalUnit) {
            long jMax;
            long j = intervalUnit.interval;
            if (j < 0) {
                j = BaseScheduler.this.defaultSparseTime;
            }
            intervalUnit.interval = j;
            long j2 = intervalUnit.expiration;
            if (j2 < 0) {
                jMax = Math.max(j, BaseScheduler.this.defaultExpirationTime);
            } else {
                jMax = Math.max(j, j2);
            }
            intervalUnit.expiration = jMax;
            int i = intervalUnit.limit;
            if (i < -1) {
                i = BaseScheduler.this.defaultCapacity;
            }
            intervalUnit.limit = i;
            return intervalUnit;
        }

        private void preCheck(Map<String, IntervalUnit> map) {
            while (true) {
                IntervalControlUnit intervalControlUnitPoll = this.controlQueue.poll();
                if (intervalControlUnitPoll != null) {
                    int i = intervalControlUnitPoll.type;
                    if (i == 1) {
                        IntervalUnit intervalUnit = intervalControlUnitPoll.unit;
                        if (intervalUnit != null) {
                            String str = intervalControlUnitPoll.key;
                            fixUnit(intervalUnit);
                            map.put(str, intervalUnit);
                            this.refresh = true;
                        }
                    } else if (i == 2) {
                        if (map != this.units) {
                            map.remove(intervalControlUnitPoll.key);
                        }
                        if (this.units.remove(intervalControlUnitPoll.key) != null) {
                            this.refresh = true;
                        }
                    }
                } else {
                    return;
                }
            }
        }

        private int compare(IntervalUnit intervalUnit, IntervalUnit intervalUnit2) {
            return BaseScheduler.compare(intervalUnit.interval, intervalUnit.expiration, intervalUnit.limit, intervalUnit2.interval, intervalUnit2.expiration, intervalUnit2.limit);
        }

        public void update(String str, SchedulerDynamic schedulerDynamic, long j, long j2, int i, long j3) {
            if (str != null) {
                this.controlQueue.add(new IntervalControlUnit(1, str, new IntervalUnit(schedulerDynamic, j, j2, i, j3)));
            }
        }
    }

    public static class Env {
        public RunnableState current;
        public int runningCount;
        public long runningStartTime = -1;
        public final PriorityQueue<RunnableState> endStates = new PriorityQueue<>();
        public final PriorityQueue<RunnableState> stateCache = new PriorityQueue<>();
        public final ConcurrentLinkedQueue<RunnableState> endCache = new ConcurrentLinkedQueue<>();

        private RunnableState getFirstEndState() {
            return this.endStates.peek();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Env{current=");
            sb.append(this.current);
            sb.append(", runningCount=");
            sb.append(this.runningCount);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public void cache(RunnableState runnableState) {
            this.endCache.add(runnableState);
        }

        public void clean(RunnableState runnableState) {
            this.endStates.remove(runnableState);
        }

        public RunnableState getUsableState(int i) {
            sync(i);
            if (i < 0) {
                return new RunnableState();
            }
            int i2 = this.runningCount;
            if (i2 >= i) {
                return null;
            }
            if (i2 + this.endStates.size() < i) {
                return new RunnableState();
            }
            return getFirstEndState();
        }

        private void sync(int i) {
            RunnableState runnableStatePoll;
            if (i < 0) {
                this.endStates.clear();
            }
            while (true) {
                RunnableState runnableStatePoll2 = this.endCache.poll();
                if (runnableStatePoll2 != null) {
                    if (runnableStatePoll2.startTime < 0 || runnableStatePoll2.endTime < 0) {
                        break;
                    }
                    this.runningCount--;
                    if (i >= 0) {
                        this.stateCache.add(runnableStatePoll2);
                    }
                } else {
                    int i2 = this.runningCount;
                    if (i2 >= i) {
                        this.endStates.clear();
                    } else {
                        int i3 = i - i2;
                        if (this.endStates.size() > i3) {
                            while (true) {
                                RunnableState runnableStatePoll3 = this.endStates.poll();
                                if (runnableStatePoll3 == null) {
                                    break;
                                } else {
                                    this.stateCache.add(runnableStatePoll3);
                                }
                            }
                        }
                        while (this.endStates.size() < i3 && (runnableStatePoll = this.stateCache.poll()) != null) {
                            this.endStates.add(runnableStatePoll);
                        }
                    }
                    this.stateCache.clear();
                    return;
                }
            }
            throw new RuntimeException("Impossible!!");
        }
    }

    public static class IntervalControlUnit {
        public final String key;
        public final int type;
        public final IntervalUnit unit;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IntervalControlUnit{type=");
            sb.append(this.type);
            sb.append(", key='");
            sb.append(this.key);
            sb.append('\'');
            sb.append(", unit=");
            sb.append(this.unit);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public IntervalControlUnit(int i, String str, IntervalUnit intervalUnit) {
            this.type = i;
            this.key = str;
            this.unit = intervalUnit;
        }
    }

    public static class IntervalUnit {
        public SchedulerDynamic dynamic;
        public long expiration;
        public long interval;
        public long intervalExpirationTime;
        public int limit;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IntervalUnit{dynamic=");
            sb.append(this.dynamic);
            sb.append(", interval=");
            sb.append(this.interval);
            sb.append(", expiration=");
            sb.append(this.expiration);
            sb.append(", limit=");
            sb.append(this.limit);
            sb.append(", intervalExpirationTime=");
            sb.append(this.intervalExpirationTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public IntervalUnit(SchedulerDynamic schedulerDynamic, long j, long j2, int i, long j3) {
            this.dynamic = schedulerDynamic;
            this.interval = j;
            this.expiration = j2;
            this.limit = i;
            this.intervalExpirationTime = j3;
        }
    }

    public static class RunnableState implements Comparable<RunnableState> {
        public volatile long startTime = -1;
        public volatile long endTime = -1;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RunnableState{startTime=");
            sb.append(this.startTime);
            sb.append(", endTime=");
            sb.append(this.endTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        @Override // java.lang.Comparable
        public int compareTo(RunnableState runnableState) {
            if (this.endTime < 0) {
                return 1;
            }
            if (runnableState.endTime < 0) {
                return -1;
            }
            return Long.compare(this.endTime, runnableState.endTime);
        }
    }

    public long delay() {
        RunnableState usableState = this.env.getUsableState(this.capacity);
        updateScheduleParams(usableState);
        if (usableState == null) {
            return delayNoRunnableState();
        }
        if (usableState.startTime < 0) {
            return delayNewRunnableState(usableState);
        }
        return delayOldRunnableState(usableState);
    }

    public boolean updateSelfScheduleParams() {
        this.intervalControl.check();
        if (this.intervalExpirationTime < 0) {
            this.sparseTime = this.defaultSparseTime;
            this.expirationTime = this.defaultExpirationTime;
            this.capacity = this.defaultCapacity;
            this.dynamic = this.defaultDynamic;
            return false;
        }
        this.sparseTime = this.interval;
        this.expirationTime = this.expiration;
        this.capacity = this.limit;
        this.dynamic = this.sd;
        return true;
    }

    /* renamed from: com.ss.android.ugc.nimbleworker.scheduler.BaseScheduler$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType;

        static {
            int[] iArr = new int[ResourceType.values().length];
            $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType = iArr;
            try {
                iArr[ResourceType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.MIXED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.LOCAL_IO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.REMOTE_IO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_LOW.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_HIGH.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_REALTIME.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.DIRECT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_NORMAL.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.a.u.ni.sch5.BaseScheduler$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private long delayNoRunnableState() {
        if (this.env.runningStartTime < 0) {
            if (this.initialTime > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = jUptimeMillis - this.firstTime;
                long j2 = this.initialTime;
                if (j >= j2) {
                    RunnableState runnableState = new RunnableState();
                    runnableState.startTime = jUptimeMillis;
                    runnableState.endTime = -1L;
                    Env env = this.env;
                    env.current = runnableState;
                    env.runningCount++;
                    env.runningStartTime = runnableState.startTime;
                    return 0L;
                }
                return checkIntervalExpiration(jUptimeMillis, j2 - j);
            }
            RunnableState runnableState2 = new RunnableState();
            runnableState2.startTime = SystemClock.uptimeMillis();
            runnableState2.endTime = -1L;
            Env env2 = this.env;
            env2.current = runnableState2;
            env2.runningCount++;
            env2.runningStartTime = runnableState2.startTime;
            return 0L;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        long j3 = jUptimeMillis2 - this.env.runningStartTime;
        long j4 = this.expirationTime;
        if (j3 >= j4) {
            RunnableState runnableState3 = new RunnableState();
            runnableState3.startTime = jUptimeMillis2;
            runnableState3.endTime = -1L;
            Env env3 = this.env;
            env3.current = runnableState3;
            env3.runningCount++;
            env3.runningStartTime = runnableState3.startTime;
            return 0L;
        }
        return checkIntervalExpiration(jUptimeMillis2, j4 - j3);
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.Scheduler
    public void reset(SchedulerConfig schedulerConfig) {
        ScheduleObserver scheduleObserver;
        if (resetConfig(schedulerConfig) && (scheduleObserver = this.observer) != null) {
            scheduleObserver.notifyConfigUpdate();
        }
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.Scheduler
    public void sync(int i) {
        if (i == 1) {
            this.firstTime = -1L;
            this.intervalControl.preCheck();
        }
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.Scheduler
    public void update(SchedulerConfig schedulerConfig) {
        ScheduleObserver scheduleObserver;
        if (updateConfig(schedulerConfig) && (scheduleObserver = this.observer) != null) {
            scheduleObserver.notifyConfigUpdate();
        }
    }

    private void updateScheduleParams(RunnableState runnableState) {
        if (this.firstTime < 0) {
            this.firstTime = SystemClock.uptimeMillis();
        }
        if (!updateSelfScheduleParams()) {
            updateEnvScheduleParams(runnableState);
        }
    }

    public boolean resetConfig(SchedulerConfig schedulerConfig) {
        if (schedulerConfig instanceof IntervalSchedulerConfig) {
            this.intervalControl.reset(((IntervalSchedulerConfig) schedulerConfig).scene);
            return true;
        }
        return false;
    }

    public boolean updateConfig(SchedulerConfig schedulerConfig) {
        if (schedulerConfig instanceof IntervalSchedulerConfig) {
            IntervalSchedulerConfig intervalSchedulerConfig = (IntervalSchedulerConfig) schedulerConfig;
            if (intervalSchedulerConfig.intervalExpiration > 0) {
                this.intervalControl.update(intervalSchedulerConfig.scene, intervalSchedulerConfig.dynamic, intervalSchedulerConfig.interval, intervalSchedulerConfig.expiration, intervalSchedulerConfig.limit, SystemClock.uptimeMillis() + intervalSchedulerConfig.intervalExpiration);
                return true;
            }
            return false;
        }
        return false;
    }

    private long delayNewRunnableState(RunnableState runnableState) {
        if (this.initialTime > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = jUptimeMillis - this.firstTime;
            long j2 = this.initialTime;
            if (j >= j2) {
                runnableState.startTime = jUptimeMillis;
                runnableState.endTime = -1L;
                Env env = this.env;
                env.current = runnableState;
                env.runningCount++;
                env.runningStartTime = runnableState.startTime;
                return 0L;
            }
            return checkIntervalExpiration(jUptimeMillis, j2 - j);
        }
        runnableState.startTime = SystemClock.uptimeMillis();
        runnableState.endTime = -1L;
        Env env2 = this.env;
        env2.current = runnableState;
        env2.runningCount++;
        env2.runningStartTime = runnableState.startTime;
        return 0L;
    }

    private long delayOldRunnableState(RunnableState runnableState) {
        long j = this.sparseTime;
        long j2 = this.initialTime;
        if (j2 > 0 && this.firstTime + j2 > runnableState.startTime + j) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j3 = jUptimeMillis - this.firstTime;
            long j4 = this.initialTime;
            if (j3 >= j4) {
                runnableState.startTime = jUptimeMillis;
                runnableState.endTime = -1L;
                Env env = this.env;
                env.current = runnableState;
                env.runningCount++;
                env.runningStartTime = runnableState.startTime;
                this.env.clean(runnableState);
                return 0L;
            }
            return checkIntervalExpiration(jUptimeMillis, j4 - j3);
        }
        if (this.sparseTime > 0) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            long j5 = jUptimeMillis2 - runnableState.startTime;
            if (j5 >= j) {
                runnableState.startTime = jUptimeMillis2;
                runnableState.endTime = -1L;
                Env env2 = this.env;
                env2.current = runnableState;
                env2.runningCount++;
                env2.runningStartTime = runnableState.startTime;
                this.env.clean(runnableState);
                return 0L;
            }
            return checkIntervalExpiration(jUptimeMillis2, j - j5);
        }
        runnableState.startTime = SystemClock.uptimeMillis();
        runnableState.endTime = -1L;
        Env env3 = this.env;
        env3.current = runnableState;
        env3.runningCount++;
        env3.runningStartTime = runnableState.startTime;
        this.env.clean(runnableState);
        return 0L;
    }

    public static int compareExpiration(long j, long j2) {
        return Long.compare(j, j2);
    }

    private long checkIntervalExpiration(long j, long j2) {
        long j3 = this.intervalExpirationTime;
        if (j3 >= 0 && j3 - j <= j2) {
            if (j3 <= j) {
                return -1L;
            }
            return j3 - j;
        }
        return j2;
    }

    public void schedule(ResourceType resourceType, CacheWrapper cacheWrapper) {
        switch (AnonymousClass1.$SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[resourceType.ordinal()]) {
            case 1:
                DefaultExecutors.getMainExecutor().execute(cacheWrapper);
                break;
            case 2:
                this.provider.getCpuExecutor().execute(cacheWrapper);
                break;
            case 3:
                this.provider.getLocalIOExecutor().execute(cacheWrapper);
                break;
            case 4:
                this.provider.getRemoteIOExecutor().execute(cacheWrapper);
                break;
            case 5:
                this.provider.getThreadLowExecutor().execute(cacheWrapper);
                break;
            case 6:
                this.provider.getThreadHighExecutor().execute(cacheWrapper);
                break;
            case 7:
                this.provider.getThreadRealtimeExecutor().execute(cacheWrapper);
                break;
            case 8:
                Executor executor = cacheWrapper.getExecutor();
                if (executor != null) {
                    executor.execute(cacheWrapper);
                    break;
                } else {
                    this.provider.getThreadNormalExecutor().execute(cacheWrapper);
                    break;
                }
            default:
                this.provider.getThreadNormalExecutor().execute(cacheWrapper);
                break;
        }
    }

    public static int compare(long j, long j2, int i, long j3, long j4, int i2) {
        if (i < 0) {
            return -1;
        }
        if (i2 < 0) {
            return 1;
        }
        if (i > 0) {
            if (i2 > 0) {
                return compareLimit(j, j2, i, j3, j4, i2);
            }
        } else {
            if (i == i2) {
                return compareExpiration(j2, j4);
            }
            if (i == 0) {
                return 1;
            }
        }
        return -1;
    }

    public static int compareLimit(long j, long j2, int i, long j3, long j4, int i2) {
        double d = j / i;
        double d2 = j3 / i2;
        if (d < d2) {
            return -1;
        }
        if (d > d2) {
            return 1;
        }
        return compareExpiration(j2, j4);
    }

    public BaseScheduler(ScheduleType scheduleType, long j, long j2, long j3, int i, SchedulerDynamic schedulerDynamic, NimbleConfig.ExecutorProvider executorProvider, ScheduleObserver scheduleObserver) {
        this.type = scheduleType;
        this.initialTime = Math.max(j, 0L);
        long jMax = Math.max(j2, 0L);
        this.defaultSparseTime = jMax;
        this.defaultExpirationTime = Math.max(j3, jMax);
        this.defaultCapacity = Math.max(i, -1);
        this.defaultDynamic = schedulerDynamic;
        this.provider = executorProvider;
        this.observer = scheduleObserver;
    }
}

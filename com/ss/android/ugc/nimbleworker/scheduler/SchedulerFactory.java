package com.ss.android.ugc.nimbleworker.scheduler;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.ScheduleObserver;
import com.ss.android.ugc.nimbleworker.scheduler.config.IntervalSchedulerConfig;

/* loaded from: classes21.dex */
public class SchedulerFactory {

    /* renamed from: com.ss.android.ugc.nimbleworker.scheduler.SchedulerFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType;

        static {
            int[] iArr = new int[ScheduleType.values().length];
            $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType = iArr;
            try {
                iArr[ScheduleType.IMMEDIATELY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.NORMAL_HIGH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.NORMAL_HIGH_TYPE_1.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.NORMAL_HIGH_TYPE_0.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.NORMAL_DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.NORMAL_LOW.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[ScheduleType.REMOTE_IO_LACK_DEFAULT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.ni.sch5.SchedulerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static Scheduler create(ScheduleType scheduleType, NimbleConfig.ExecutorProvider executorProvider, NimbleConfig.EnvConfig envConfig, ScheduleObserver scheduleObserver) {
        switch (AnonymousClass1.$SwitchMap$com$ss$android$ugc$nimbleworker$ScheduleType[scheduleType.ordinal()]) {
            case 1:
                return new DefaultScheduler(ScheduleType.IMMEDIATELY, 0L, 0L, 0L, -1, null, executorProvider, scheduleObserver);
            case 2:
                return new DefaultScheduler(ScheduleType.NORMAL_HIGH, 0L, 0L, 0L, -1, null, executorProvider, scheduleObserver);
            case 3:
                IntervalSchedulerConfig high1Config = envConfig.getHigh1Config();
                if (high1Config == null) {
                    return new EnvScheduler(ScheduleType.NORMAL_HIGH_TYPE_1, 0L, 0L, 0L, -1, null, executorProvider, scheduleObserver);
                }
                return new EnvScheduler(ScheduleType.NORMAL_HIGH_TYPE_1, 0L, high1Config.interval, high1Config.expiration, high1Config.limit, high1Config.dynamic, executorProvider, scheduleObserver);
            case 4:
                IntervalSchedulerConfig high0Config = envConfig.getHigh0Config();
                if (high0Config == null) {
                    return new EnvScheduler(ScheduleType.NORMAL_HIGH_TYPE_0, 0L, 0L, 0L, -1, null, executorProvider, scheduleObserver);
                }
                return new EnvScheduler(ScheduleType.NORMAL_HIGH_TYPE_0, 0L, high0Config.interval, high0Config.expiration, high0Config.limit, high0Config.dynamic, executorProvider, scheduleObserver);
            case 5:
                IntervalSchedulerConfig normalDefaultConfig = envConfig.getNormalDefaultConfig();
                if (normalDefaultConfig == null) {
                    return new EnvScheduler(ScheduleType.NORMAL_DEFAULT, 50L, 300L, 300L, 1, null, executorProvider, scheduleObserver);
                }
                return new EnvScheduler(ScheduleType.NORMAL_DEFAULT, 50L, normalDefaultConfig.interval, normalDefaultConfig.expiration, normalDefaultConfig.limit, normalDefaultConfig.dynamic, executorProvider, scheduleObserver);
            case 6:
                IntervalSchedulerConfig normalLowConfig = envConfig.getNormalLowConfig();
                if (normalLowConfig == null) {
                    return new EnvScheduler(ScheduleType.NORMAL_LOW, 50L, 300L, 1000L, 1, null, executorProvider, scheduleObserver);
                }
                return new EnvScheduler(ScheduleType.NORMAL_LOW, 50L, normalLowConfig.interval, normalLowConfig.expiration, normalLowConfig.limit, normalLowConfig.dynamic, executorProvider, scheduleObserver);
            case 7:
                return new EnvScheduler(ScheduleType.REMOTE_IO_LACK_DEFAULT, 1000L, 2000L, 2000L, 1, null, executorProvider, scheduleObserver);
            default:
                throw new RuntimeException("Unknown schedule type.");
        }
    }
}

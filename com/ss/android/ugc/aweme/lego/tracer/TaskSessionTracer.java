package com.ss.android.ugc.aweme.lego.tracer;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.nimbleworker.LocalConfig;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskSessionTracer implements WorkerHelper.Tracer {
    public static final Companion Companion = new Companion();
    public static volatile boolean enable = RunnableSessionExperiment.INSTANCE.getEnableTask();
    public static final int strategyAll = SessionStrategyType.AVOID.getValue() | SessionStrategyType.OVERRIDE.getValue();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduleType.values().length];
            try {
                iArr[ScheduleType.NORMAL_HIGH_TYPE_1.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.tracer.TaskSessionTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ScheduleType.NORMAL_HIGH_TYPE_0.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.tracer.TaskSessionTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ScheduleType.NORMAL_DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.tracer.TaskSessionTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ScheduleType.NORMAL_LOW.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.tracer.TaskSessionTracer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class Companion {
        public final boolean getEnable() {
            return TaskSessionTracer.enable;
        }

        public final int getStrategyAll() {
            return TaskSessionTracer.strategyAll;
        }

        public final void setEnable(boolean z) {
            TaskSessionTracer.enable = z;
        }

        public final CacheWrapper commit(CacheWrapper wrapper) {
            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
            SessionHelper.SessionPtr sessionPtrSessionLocal = SessionHelper.sessionLocal();
            if (sessionPtrSessionLocal != null) {
                if (RunnableSessionExperiment.INSTANCE.getEnableTaskSchedule()) {
                    Companion companion = TaskSessionTracer.Companion;
                    long j = sessionPtrSessionLocal.session;
                    companion.commitSessionAndStrategy(wrapper, j, SessionHelper.autoSessionKey(j), sessionPtrSessionLocal.level, sessionPtrSessionLocal.strategy, false, SessionStrategyType.OVERRIDE.getValue());
                } else {
                    Companion companion2 = TaskSessionTracer.Companion;
                    long j2 = sessionPtrSessionLocal.session;
                    companion2.commitSession(wrapper, j2, SessionHelper.autoSessionKey(j2), sessionPtrSessionLocal.level, sessionPtrSessionLocal.strategy);
                    return wrapper;
                }
            } else {
                if (TaskScheduleConfig.INSTANCE.isSessionStart(wrapper.key())) {
                    long jAutoSessionKey = SessionHelper.autoSessionKey();
                    if (RunnableSessionExperiment.INSTANCE.getEnableTaskSchedule()) {
                        commitSessionAndStrategy(wrapper, jAutoSessionKey, jAutoSessionKey, 0L, -1L, false, SessionStrategyType.OVERRIDE.getValue());
                        return wrapper;
                    }
                    commitSession(wrapper, jAutoSessionKey, jAutoSessionKey, 0L, -1L);
                    return wrapper;
                }
                RunnableSessionExperiment runnableSessionExperiment = RunnableSessionExperiment.INSTANCE;
                if (runnableSessionExperiment.getEnableRecord()) {
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey();
                    if (runnableSessionExperiment.getEnableTaskSchedule()) {
                        commitSessionAndStrategy(wrapper, jAutoSessionKey2, jAutoSessionKey2, 0L, -1L, false, SessionStrategyType.OVERRIDE.getValue());
                        return wrapper;
                    }
                    commitSession(wrapper, jAutoSessionKey2, jAutoSessionKey2, 0L, -1L);
                    return wrapper;
                }
            }
            return wrapper;
        }

        public final CacheWrapper commitStrategy(CacheWrapper wrapper, long j, long j2, final boolean z, int i) {
            final SessionStrategy sessionStrategy;
            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
            if (j2 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j2)) != null && sessionStrategy.enable(j) && (sessionStrategy.type().getValue() & i) > 0) {
                wrapper.setSessionStrategyProvider(new CacheWrapper.SessionStrategyProvider() { // from class: com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer$Companion$commitStrategy$1$1
                    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.SessionStrategyProvider
                    public boolean overrideImmediately() {
                        return z;
                    }

                    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.SessionStrategyProvider
                    public SessionStrategy sessionStrategy() {
                        return sessionStrategy;
                    }
                });
            }
            return wrapper;
        }

        public final CacheWrapper commitSession(CacheWrapper wrapper, long j, long j2, long j3, long j4) {
            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
            if (j2 < 0) {
                return wrapper;
            }
            wrapper.setSession(j, j2, j3, j4);
            if (LocalConfig.enableDebug) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Commit Task(");
                sb.append(wrapper.getDelegatedName());
                sb.append("), sessionParent(");
                sb.append(j);
                sb.append("), sessionKey(");
                sb.append(j2);
                sb.append(')');
                DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
                SessionHelper.printSessionStack("NimbleLocalSession", j2);
            }
            if (HandlerSessionHelper.canHook) {
                SessionHelper.hookRecord(j2, j2);
            }
            return wrapper;
        }

        public final CacheWrapper commitSessionAndStrategy(CacheWrapper wrapper, long j, long j2, long j3, long j4, boolean z, int i) {
            Intrinsics.checkNotNullParameter(wrapper, "wrapper");
            commitSession(wrapper, j, j2, j3, j4);
            commitStrategy(wrapper, j3, j4, z, i);
            return wrapper;
        }
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    public void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        long j;
        long j2;
        if (cacheWrapper != null) {
            long j3 = 0;
            if (cacheWrapper.getSessionKey() >= 0) {
                if (cacheWrapper.getSessionLevel() <= HandlerSessionHelper.sessionLimit) {
                    SessionHelper.recycle(SessionHelper.sessionEnd());
                }
                if (LocalConfig.enableDebug) {
                    SessionHelper.RecordPtr recordPtrRecordEnd = SessionHelper.recordEnd();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Run Task(");
                    sb.append(cacheWrapper.getDelegatedName());
                    sb.append("), sessionParent(");
                    sb.append(cacheWrapper.getSessionParent());
                    sb.append("), sessionKey(");
                    sb.append(cacheWrapper.getSessionKey());
                    sb.append("), duration(");
                    if (recordPtrRecordEnd != null) {
                        j = recordPtrRecordEnd.duration;
                    } else {
                        j = 0;
                    }
                    sb.append(j);
                    sb.append("), cpuDuration(");
                    if (recordPtrRecordEnd != null) {
                        j2 = recordPtrRecordEnd.cpuDuration;
                    } else {
                        j2 = 0;
                    }
                    sb.append(j2);
                    sb.append("), startTime(");
                    if (recordPtrRecordEnd != null) {
                        j3 = recordPtrRecordEnd.start;
                    }
                    sb.append(j3);
                    sb.append("), scheduleType(");
                    sb.append(scheduleType);
                    sb.append(')');
                    DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper.Tracer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void start(com.ss.android.ugc.nimbleworker.core.task.CacheWrapper r18, com.ss.android.ugc.nimbleworker.ScheduleType r19, com.ss.android.ugc.nimbleworker.ResourceType r20) {
        /*
            r17 = this;
            r6 = r18
            if (r6 == 0) goto Lb7
            com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment r0 = com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment.INSTANCE
            boolean r0 = r0.getEnableSchedulerSchedule()
            r11 = 0
            r15 = -1
            if (r0 == 0) goto L56
            long r1 = r6.getSessionStrategy()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L56
            if (r19 == 0) goto L56
            int[] r1 = com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer.WhenMappings.$EnumSwitchMapping$0
            int r0 = r19.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lea
            r0 = 2
            if (r1 == r0) goto Ldc
            r0 = 3
            if (r1 == r0) goto Lce
            r0 = 4
            if (r1 != r0) goto L56
            com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalLowSessionStrategy r0 = com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalLowSessionStrategy.INSTANCE
            com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl r0 = r0.getValue()
            if (r0 == 0) goto L56
            long r13 = r0.id()
        L3a:
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 < 0) goto L56
            long r1 = r6.getSessionKey()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto Lc7
            long r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.autoSessionKey()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            long r7 = r0.longValue()
            r9 = r7
            r6.setSession(r7, r9, r11, r13)
        L56:
            long r1 = r6.getSessionKey()
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 < 0) goto Lb7
            boolean r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.canHook
            if (r0 == 0) goto L71
            long r2 = r6.getSessionKey()
            long r0 = r6.getSessionKey()
            long r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.autoSessionKey(r0)
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.hookRecord(r2, r0)
        L71:
            com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig r1 = com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig.INSTANCE
            java.lang.String r0 = r6.key()
            com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy r5 = r1.getSessionStrategy(r0)
            r2 = 1
            if (r5 == 0) goto Lbd
            r6.setSessionLevel(r2)
        L82:
            boolean r0 = com.ss.android.ugc.nimbleworker.LocalConfig.enableDebug
            if (r0 == 0) goto L8d
            long r0 = r6.getSessionKey()
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.recordStart(r0)
        L8d:
            long r3 = r6.getSessionLevel()
            int r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.levelLimit
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto La1
            if (r5 == 0) goto Lb8
            com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper.record(r5)
            long r15 = r5.id()
        La1:
            long r3 = r6.getSessionLevel()
            int r0 = com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper.sessionLimit
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb7
            long r11 = r6.getSessionKey()
            long r13 = r6.getSessionLevel()
            com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper.sessionStart(r11, r13, r15)
        Lb7:
            return
        Lb8:
            long r15 = r6.getSessionStrategy()
            goto La1
        Lbd:
            long r0 = r6.getSessionLevel()
            long r0 = r0 + r2
            r6.setSessionLevel(r0)
            r5 = 0
            goto L82
        Lc7:
            r6.setSessionLevel(r11)
            r6.setSessionStrategy(r13)
            goto L56
        Lce:
            com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalDefaultSessionStrategy r0 = com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalDefaultSessionStrategy.INSTANCE
            com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl r0 = r0.getValue()
            if (r0 == 0) goto L56
            long r13 = r0.id()
            goto L3a
        Ldc:
            com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType0SessionStrategy r0 = com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType0SessionStrategy.INSTANCE
            com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl r0 = r0.getValue()
            if (r0 == 0) goto L56
            long r13 = r0.id()
            goto L3a
        Lea:
            com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType1SessionStrategy r0 = com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType1SessionStrategy.INSTANCE
            com.ss.android.ugc.aweme.lego.business.dynamic.SessionStrategyImpl r0 = r0.getValue()
            if (r0 == 0) goto L56
            long r13 = r0.id()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer.start(com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.ScheduleType, com.ss.android.ugc.nimbleworker.ResourceType):void");
    }
}

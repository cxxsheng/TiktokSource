package com.ss.android.ugc.aweme.lego.tracer;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.ReportBlackList;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportWhiteList;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class ReportHelper {
    public static volatile long app1Min;
    public static volatile long app2Min;
    public static volatile long app5Min;
    public static volatile long appBootEnd;
    public static volatile long appFirstFrame;
    public static volatile ReportEnvProvider provider;
    public static int reportCurrentState;
    public static int reportNextState;
    public static boolean reportRunning;
    public static final ReportHelper INSTANCE = new ReportHelper();
    public static volatile boolean enableRecord = true;
    public static final ThreadLocal<TaskInfoPtr> infoLocal = new ThreadLocal<>();
    public static final ConcurrentLinkedQueue<TaskInfoPtr> records = new ConcurrentLinkedQueue<>();
    public static final ConcurrentHashMap<String, TaskReport> reports = new ConcurrentHashMap<>();
    public static final Object reportLock = new Object();
    public static final Lazy uuid$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(742));
    public static final Runnable reportRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.lego.tracer.ReportHelper$reportRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            Pair pair;
            TaskInfoPtr taskInfoPtrPeek;
            while (true) {
                synchronized (ReportHelper.reportLock) {
                    if (ReportHelper.reportCurrentState < ReportHelper.reportNextState) {
                        int i = ReportHelper.reportCurrentState + 1;
                        ReportHelper.reportCurrentState = i;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i != 5) {
                                            ReportHelper.reportRunning = false;
                                            pair = new Pair(Long.MAX_VALUE, Boolean.FALSE);
                                        } else {
                                            pair = new Pair(Long.valueOf(ReportHelper.app5Min), Boolean.valueOf(ReportExperiment.INSTANCE.getEnableReport5Min()));
                                        }
                                    } else {
                                        pair = new Pair(Long.valueOf(ReportHelper.app2Min), Boolean.valueOf(ReportExperiment.INSTANCE.getEnableReport2Min()));
                                    }
                                } else {
                                    pair = new Pair(Long.valueOf(ReportHelper.app1Min), Boolean.valueOf(ReportExperiment.INSTANCE.getEnableReport1Min()));
                                }
                            } else {
                                pair = new Pair(Long.valueOf(ReportHelper.appFirstFrame), Boolean.valueOf(ReportExperiment.INSTANCE.getEnableReportFirstFrame()));
                            }
                        } else {
                            pair = new Pair(Long.valueOf(ReportHelper.appBootEnd), Boolean.valueOf(ReportExperiment.INSTANCE.getEnableReportBoot()));
                        }
                    } else {
                        ReportHelper.reportRunning = false;
                        if (!ReportHelper.enableRecord) {
                            pair = new Pair(Long.MAX_VALUE, Boolean.FALSE);
                        } else {
                            pair = new Pair(-1L, Boolean.FALSE);
                        }
                    }
                }
                if (((Number) pair.getFirst()).longValue() < 0) {
                    ReportHelper.INSTANCE.recordClear(false);
                    TaskInfoPtrControl.INSTANCE.clear();
                    return;
                }
                if (((Number) pair.getFirst()).longValue() == Long.MAX_VALUE) {
                    ReportHelper.INSTANCE.recordClear(true);
                    return;
                }
                while (true) {
                    ConcurrentLinkedQueue<TaskInfoPtr> concurrentLinkedQueue = ReportHelper.records;
                    if (concurrentLinkedQueue.size() <= 0 || ((taskInfoPtrPeek = concurrentLinkedQueue.peek()) != null && taskInfoPtrPeek.getStart() >= ((Number) pair.getFirst()).longValue())) {
                        break;
                    }
                    if (!((Boolean) pair.getSecond()).booleanValue()) {
                        TaskInfoPtr taskInfoPtrPoll = concurrentLinkedQueue.poll();
                        if (taskInfoPtrPoll != null) {
                            TaskInfoPtrControl.INSTANCE.recycle(taskInfoPtrPoll);
                        }
                    } else {
                        if (taskInfoPtrPeek != null && ReportHelper.provider != null) {
                            ReportEnvProvider reportEnvProvider = ReportHelper.provider;
                            Intrinsics.checkNotNull(reportEnvProvider);
                            if (reportEnvProvider.appBootTime() > 0 && taskInfoPtrPeek.getName() != null) {
                                String name = taskInfoPtrPeek.getName();
                                Intrinsics.checkNotNull(name);
                                if (name.length() > 0 && taskInfoPtrPeek.getTaskClass() != null) {
                                    ReportHelper reportHelper = ReportHelper.INSTANCE;
                                    String name2 = taskInfoPtrPeek.getName();
                                    Intrinsics.checkNotNull(name2);
                                    String taskClass = taskInfoPtrPeek.getTaskClass();
                                    Intrinsics.checkNotNull(taskClass);
                                    if (reportHelper.filterTask(name2, taskClass)) {
                                        ConcurrentHashMap<String, TaskReport> concurrentHashMap = ReportHelper.reports;
                                        TaskReport taskReport = concurrentHashMap.get(taskInfoPtrPeek.getName());
                                        if (taskReport == null) {
                                            String name3 = taskInfoPtrPeek.getName();
                                            Intrinsics.checkNotNull(name3);
                                            taskReport = new TaskReport(name3);
                                            long begin = taskInfoPtrPeek.getBegin();
                                            ReportEnvProvider reportEnvProvider2 = ReportHelper.provider;
                                            Intrinsics.checkNotNull(reportEnvProvider2);
                                            taskReport.setBegin((int) (begin - reportEnvProvider2.appBootTime()));
                                            taskReport.setDuration((int) (taskInfoPtrPeek.getEnd() - taskInfoPtrPeek.getStart()));
                                            taskReport.setCpuDuration((int) (taskInfoPtrPeek.getCpuEnd() - taskInfoPtrPeek.getCpuStart()));
                                            taskReport.setScheduleType(taskInfoPtrPeek.getScheduleType());
                                            taskReport.setResourceType(taskInfoPtrPeek.getResourceType());
                                            taskReport.setCount(0);
                                        }
                                        if (taskReport.getCount() > 0) {
                                            ReportExperiment reportExperiment = ReportExperiment.INSTANCE;
                                            if (reportExperiment.getCollectionType() == 2) {
                                                long begin2 = taskInfoPtrPeek.getBegin();
                                                ReportEnvProvider reportEnvProvider3 = ReportHelper.provider;
                                                Intrinsics.checkNotNull(reportEnvProvider3);
                                                taskReport.setBegin((int) (begin2 - reportEnvProvider3.appBootTime()));
                                                taskReport.setDuration((int) (taskInfoPtrPeek.getEnd() - taskInfoPtrPeek.getStart()));
                                                taskReport.setCpuDuration((int) (taskInfoPtrPeek.getCpuEnd() - taskInfoPtrPeek.getCpuStart()));
                                                taskReport.setScheduleType(taskInfoPtrPeek.getScheduleType());
                                                taskReport.setResourceType(taskInfoPtrPeek.getResourceType());
                                            } else if (reportExperiment.getCollectionType() == 3) {
                                                taskReport.setDuration(taskReport.getDuration() + ((int) (taskInfoPtrPeek.getEnd() - taskInfoPtrPeek.getStart())));
                                                taskReport.setCpuDuration(taskReport.getCpuDuration() + ((int) (taskInfoPtrPeek.getCpuEnd() - taskInfoPtrPeek.getCpuStart())));
                                            }
                                        }
                                        taskReport.setCount(taskReport.getCount() + 1);
                                        String name4 = taskInfoPtrPeek.getName();
                                        Intrinsics.checkNotNull(name4);
                                        concurrentHashMap.put(name4, taskReport);
                                    }
                                }
                            }
                        }
                        TaskInfoPtr taskInfoPtrPoll2 = concurrentLinkedQueue.poll();
                        if (taskInfoPtrPoll2 != null) {
                            TaskInfoPtrControl.INSTANCE.recycle(taskInfoPtrPoll2);
                        }
                    }
                }
                ConcurrentHashMap<String, TaskReport> concurrentHashMap2 = ReportHelper.reports;
                if (concurrentHashMap2.size() > 0) {
                    ReportHelper.INSTANCE.reportTea();
                }
                concurrentHashMap2.clear();
            }
        }
    };

    private final String getUuid() {
        return (String) uuid$delegate.getValue();
    }

    private final void tryStartRun() {
        synchronized (reportLock) {
            if (!reportRunning) {
                reportRunning = true;
                NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: com.ss.android.ugc.aweme.lego.tracer.ReportHelper$tryStartRun$1$1
                    @Override // com.ss.android.ugc.nimbleworker.Worker
                    public final Worker.Result<Boolean> doWork() {
                        ReportHelper.reportRunnable.run();
                        return null;
                    }
                }, ResourceType.MIXED);
            }
        }
    }

    public final void setAppBootEnd() {
        appBootEnd = System.currentTimeMillis();
        ReportExperiment reportExperiment = ReportExperiment.INSTANCE;
        if (reportExperiment.getReportTime() <= 256) {
            enableRecord = false;
        }
        if (reportExperiment.getEnableReportBoot()) {
            synchronized (reportLock) {
                reportNextState = 1;
            }
        }
    }

    public final void setAppFirstFrame() {
        appFirstFrame = System.currentTimeMillis();
        ReportExperiment reportExperiment = ReportExperiment.INSTANCE;
        if (reportExperiment.getReportTime() <= 768) {
            enableRecord = false;
        }
        if (reportExperiment.getEnableReportFirstFrame() || !enableRecord) {
            if (reportExperiment.getEnableReportFirstFrame()) {
                synchronized (reportLock) {
                    reportNextState = 2;
                }
            }
            tryStartRun();
        }
    }

    public final void setAppFiveMin() {
        app5Min = System.currentTimeMillis();
        if (enableRecord) {
            enableRecord = false;
            if (ReportExperiment.INSTANCE.getEnableReport5Min()) {
                synchronized (reportLock) {
                    reportNextState = 5;
                }
            }
            tryStartRun();
        }
    }

    public final void setAppOneMin() {
        app1Min = System.currentTimeMillis();
        if (enableRecord) {
            ReportExperiment reportExperiment = ReportExperiment.INSTANCE;
            if (reportExperiment.getReportTime() <= 1792) {
                enableRecord = false;
            }
            if (reportExperiment.getEnableReport1Min() || !enableRecord) {
                if (reportExperiment.getEnableReport1Min()) {
                    synchronized (reportLock) {
                        reportNextState = 3;
                    }
                }
                tryStartRun();
            }
        }
    }

    public final void setAppTwoMin() {
        app2Min = System.currentTimeMillis();
        if (enableRecord) {
            ReportExperiment reportExperiment = ReportExperiment.INSTANCE;
            if (reportExperiment.getReportTime() <= 3840) {
                enableRecord = false;
            }
            if (reportExperiment.getEnableReport2Min() || !enableRecord) {
                if (reportExperiment.getEnableReport2Min()) {
                    synchronized (reportLock) {
                        reportNextState = 4;
                    }
                }
                tryStartRun();
            }
        }
    }

    public final void reportTea() throws JSONException {
        JSONObject jSONObject = null;
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, TaskReport> entry : reports.entrySet()) {
            try {
                String key = entry.getKey();
                TaskReport value = entry.getValue();
                if (ReportExperiment.INSTANCE.getCollectionType() == 3) {
                    value.setDuration(value.getDuration() / value.getCount());
                    value.setCpuDuration(value.getCpuDuration() / value.getCount());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("b", value.getBegin());
                jSONObject2.put("d", value.getDuration());
                jSONObject2.put("cd", value.getCpuDuration());
                jSONObject2.put("s", value.getScheduleType());
                jSONObject2.put("r", value.getResourceType());
                jSONObject2.put("c", value.getCount());
                int length = key.length() + 6 + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).length() + i;
                if (length + 12 > 1024) {
                    if (jSONObject != null) {
                        INSTANCE.reportTea(jSONObject, i2);
                    }
                    try {
                        i2 = 0;
                        jSONObject = new JSONObject();
                        i = 0;
                    } catch (Exception e) {
                        e = e;
                        i = 0;
                        i2 = 0;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.tracer.ReportHelper", "rtea1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    i2++;
                    if (jSONObject == null) {
                        try {
                            jSONObject = new JSONObject();
                        } catch (Exception e2) {
                            e = e2;
                            i = length;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.tracer.ReportHelper", "rtea1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    jSONObject.put(key, jSONObject2);
                    i = length;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
        if (i > 0 && jSONObject != null) {
            INSTANCE.reportTea(jSONObject, i2);
        }
    }

    public final void init(ReportEnvProvider provider2) {
        Intrinsics.checkNotNullParameter(provider2, "provider");
        provider = provider2;
    }

    public final void recordClear(boolean z) {
        TaskInfoPtr taskInfoPtrPoll;
        if (z) {
            do {
                taskInfoPtrPoll = records.poll();
                if (taskInfoPtrPoll == null) {
                    break;
                }
            } while (TaskInfoPtrControl.INSTANCE.recycle(taskInfoPtrPoll));
        }
        records.clear();
    }

    public final boolean filterTask(String str, String str2) {
        ReportBlackList reportBlackList = ReportBlackList.INSTANCE;
        if (reportBlackList.keyFilter(str) || reportBlackList.taskFilter(str2) || reportBlackList.regexFilter(str2)) {
            return false;
        }
        ReportWhiteList reportWhiteList = ReportWhiteList.INSTANCE;
        if (!reportWhiteList.keyFilter(str) && !reportWhiteList.taskFilter(str2) && !reportWhiteList.regexFilter(str2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    private final void reportTea(JSONObject jSONObject, int i) throws JSONException {
        ReportEnvProvider reportEnvProvider = provider;
        if (reportEnvProvider != null) {
            try {
                jSONObject.put("_size", i);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("trace_session_id", INSTANCE.getUuid());
                jSONObject2.put("process_name", ProcessUtils.getCurProcessName(Lego.INSTANCE.getContext()));
                jSONObject2.put("task_stage", reportCurrentState);
                jSONObject2.put("data_type", ReportExperiment.INSTANCE.getCollectionType());
                jSONObject2.put("tasks", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                reportEnvProvider.reportTea("prf_task_trace_info", jSONObject2);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.tracer.ReportHelper", "rtea1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final void reportTeaBypass(final JSONObject jSONObject, final String str, final int i) {
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.lego.tracer.ReportHelper.reportTeaBypass.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ReportHelper reportHelper = ReportHelper.INSTANCE;
                JSONObject jSONObject2 = jSONObject;
                String str2 = str;
                int i2 = i;
                try {
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        int iOptInt = JSONObjectProtectorUtils.getJSONObject(jSONObject2, next).optInt("cd", -1);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("process_name", str2);
                        jSONObject3.put("task_stage", i2);
                        jSONObject3.put("task_name", next);
                        jSONObject3.put("task_duration", iOptInt);
                        ReportEnvProvider reportEnvProvider = ReportHelper.provider;
                        if (reportEnvProvider != null) {
                            reportEnvProvider.reportTea("prf_task_trace_info_bypass", jSONObject3);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.tracer.ReportHelper$reportTeaBypass$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public final void start(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        if (enableRecord && cacheWrapper != null && scheduleType != null && resourceType != null) {
            ThreadLocal<TaskInfoPtr> threadLocal = infoLocal;
            TaskInfoPtr taskInfoPtr = threadLocal.get();
            if (taskInfoPtr != null) {
                TaskInfoPtr taskInfoPtrCreate = TaskInfoPtrControl.INSTANCE.create();
                taskInfoPtr.push(taskInfoPtrCreate);
                threadLocal.set(taskInfoPtrCreate);
                return;
            }
            threadLocal.set(TaskInfoPtrControl.INSTANCE.create());
        }
    }

    public final void end(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType) {
        ThreadLocal<TaskInfoPtr> threadLocal;
        TaskInfoPtr taskInfoPtr;
        if (enableRecord && cacheWrapper != null && scheduleType != null && resourceType != null && (taskInfoPtr = (threadLocal = infoLocal).get()) != null) {
            taskInfoPtr.setName(cacheWrapper.key());
            taskInfoPtr.setTaskClass(cacheWrapper.getDelegatedName());
            taskInfoPtr.setEnd(SystemClock.uptimeMillis());
            taskInfoPtr.setCpuEnd(SystemClock.currentThreadTimeMillis());
            taskInfoPtr.setScheduleType(scheduleType.getLevel());
            taskInfoPtr.setResourceType(resourceType.getLevel());
            records.add(taskInfoPtr);
            threadLocal.set(taskInfoPtr.pop());
        }
    }
}

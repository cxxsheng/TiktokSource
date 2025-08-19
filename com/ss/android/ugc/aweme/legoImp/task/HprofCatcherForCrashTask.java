package com.ss.android.ugc.aweme.legoImp.task;

import X.C1258590ikQ;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.HprofUploadImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public class HprofCatcherForCrashTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        List<String> list;
        final C1258590ikQ c1258590ikQ = (C1258590ikQ) ABManager.getInstance().getValueSafely(true, "open_hprof_crash_dump", 31744, C1258590ikQ.class, null);
        if (c1258590ikQ != null && c1258590ikQ.LIZ) {
            int i = c1258590ikQ.LIZJ;
            if (i > 0 && new Random().nextInt(i) == 0 && (list = c1258590ikQ.LIZIZ) != null && list.size() > 0) {
                ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.0ikR
                    @Override // com.bytedance.crash.ICrashCallback
                    public final void onCrash(CrashType crashType, String str, Thread thread) {
                        if (!TextUtils.isEmpty(str)) {
                            for (int i2 = 0; i2 < c1258590ikQ.LIZIZ.size(); i2++) {
                                try {
                                    if (str.contains(c1258590ikQ.LIZIZ.get(i2))) {
                                        Map<String, String> mapLIZ = C1259060ilB.LIZ("crash");
                                        mapLIZ.put("crash_message", str);
                                        mapLIZ.put("crash_did", AppLog.getDid());
                                        mapLIZ.put("crash_time_stamp", String.valueOf(System.currentTimeMillis()));
                                        C1259060ilB.LIZIZ(context, 4, true, mapLIZ);
                                        Npth.addTag("hprof_caught_after_crash", "true");
                                        return;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.HprofCatcherForCrashTask$1", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                                    return;
                                }
                            }
                        }
                    }
                };
                Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
                Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
                Npth.registerCrashCallback(iCrashCallback, CrashType.ANR);
            }
            if (c1258590ikQ.LIZLLL > 0) {
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0iqm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        HprofUploadImpl.Companion companion = HprofUploadImpl.LIZ;
                        synchronized (HprofUploadImpl.class) {
                            HprofUploadImpl.LIZ.LIZIZ(context2, true);
                        }
                    }
                }, c1258590ikQ.LIZLLL, TimeUnit.SECONDS);
            }
        }
    }
}

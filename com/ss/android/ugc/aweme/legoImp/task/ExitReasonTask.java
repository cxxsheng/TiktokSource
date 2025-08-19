package com.ss.android.ugc.aweme.legoImp.task;

import X.C1255260if3;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ExitReasonReportAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ExitReasonTask implements LegoTask {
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
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws JSONException {
        ActivityManager activityManager;
        Lazy lazy = ExitReasonReportAB.LIZ;
        if (((Boolean) ExitReasonReportAB.LIZ.getValue()).booleanValue() && (activityManager = (ActivityManager) context.getSystemService("activity")) != null && Build.VERSION.SDK_INT >= 30) {
            try {
                List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 30);
                if (historicalProcessExitReasons != null) {
                    long j = Keva.getRepo("ab_repo_cold_boot").getLong("last_read_exit_reason_time", 0L);
                    JSONObject jSONObject = new JSONObject();
                    Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
                    while (it.hasNext()) {
                        C1255260if3 c1255260if3LIZJ = C1255260if3.LIZJ(it.next());
                        if (c1255260if3LIZJ.LIZIZ >= j) {
                            jSONObject.put("exit_reason", c1255260if3LIZJ.LIZLLL);
                            jSONObject.put("exit_process_name", c1255260if3LIZJ.LIZ.replaceAll("\\d+", ""));
                            jSONObject.put("exit_reason_status", c1255260if3LIZJ.LJ);
                            jSONObject.put("exit_importance", c1255260if3LIZJ.LJFF);
                            jSONObject.put("exit_pss", c1255260if3LIZJ.LJIIIZ);
                            jSONObject.put("exit_rss", c1255260if3LIZJ.LJIIJ);
                            jSONObject.put("exit_description", c1255260if3LIZJ.LJIIIIZZ.replaceAll("\\d+", "X"));
                            jSONObject.put("exit_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(c1255260if3LIZJ.LIZIZ)));
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("app_exit", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.ExitReasonTask", "com.ss.android.ugc.aweme.legoImp.task.ExitReasonTask", "run", "(Landroid/content/Context;)V", "0");
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ExitReasonTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
            Keva.getRepo("ab_repo_cold_boot").storeLong("last_read_exit_reason_time", System.currentTimeMillis());
        }
    }
}

package com.ss.android.ugc.aweme.logger;

import X.C0ODK;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class WarmBootLogger {
    public static boolean LIZ = false;
    public static long LIZIZ = 0;
    public static Map<String, Long> LIZJ = null;
    public static Map<String, String> LIZLLL = null;
    public static int LJ = -999;

    public static Map<String, Long> LIZ() {
        if (LIZJ == null) {
            synchronized (WarmBootLogger.class) {
                if (LIZJ == null) {
                    LIZJ = new ConcurrentHashMap();
                }
            }
        }
        return LIZJ;
    }

    public static Map<String, String> LIZIZ() {
        if (LIZLLL == null) {
            synchronized (WarmBootLogger.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ConcurrentHashMap();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZJ() {
        if (LIZ && LIZIZ > 0) {
            LIZ = false;
            final long jUptimeMillis = SystemClock.uptimeMillis() - LIZIZ;
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.logger.WarmBootLogger.1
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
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
                public final void run(Context context) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        for (Map.Entry<String, Long> entry : WarmBootLogger.LIZ().entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("feed_total", jUptimeMillis);
                        if (WarmBootLogger.LIZIZ() != null && WarmBootLogger.LIZIZ().size() > 0) {
                            C0ODK c0odk = new C0ODK();
                            for (Map.Entry<String, String> entry2 : WarmBootLogger.LIZIZ().entrySet()) {
                                ((HashMap) c0odk.LIZ).put(entry2.getKey(), entry2.getValue());
                            }
                            jSONObject.put("virtual_property", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c0odk.LIZ)));
                        }
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("warm_boot_feed_show_time", jSONObject, "com.ss.android.ugc.aweme.logger.WarmBootLogger", "com.ss.android.ugc.aweme.logger.WarmBootLogger$1", "run", "(Landroid/content/Context;)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.log3.WarmBootLogger$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            });
            transaction.commit();
        }
    }
}

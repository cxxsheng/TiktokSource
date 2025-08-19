package com.ss.android.ugc.aweme.legoImp.task;

import X.C1259090ilE;
import X.InterfaceC1259130ilI;
import Y.ACallableS122S0200000_27;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.AcodecHandler;
import com.google.gson.JsonArray;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.OsFixTask;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class OsFixTask implements LegoTask {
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
    public final void run(final Context context) {
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0iir
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                OsFixTask osFixTask = this.a;
                Context context2 = context;
                osFixTask.getClass();
                if (C335101Bq.LIZ()) {
                    Task.callInBackground(new ACallableS122S0200000_27(context2, osFixTask, 8));
                } else {
                    osFixTask.LIZ(context2);
                }
            }
        });
        LIZ(context);
    }

    public final void LIZ(Context context) {
        try {
            boolean booleanValue = SettingsManager.getInstance().getBooleanValue("osfix_OppoAcodec", false);
            ALog.i("OsFixTask", "OppoAcodec.isEnabled() " + booleanValue);
            if (booleanValue) {
                AcodecHandler.fixAcodecMessage(context);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.osf", "ruosfix", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            ALog.i("OsFixTask", "EnableTrimThreadPool.isEnabled() " + SettingsManager.getInstance().getBooleanValue("enable_trim_thread_pool", false));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.osf", "ruosfix", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        try {
            JsonArray jsonArray = (JsonArray) SettingsManager.getInstance().getValueSafely("safe_cushion_config", JsonArray.class, null);
            C1259090ilE.LIZ = true;
            C1259090ilE.LIZLLL = 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_protector_config_repo", 1).storeBoolean("safe_protector_enable_key", C1259090ilE.LIZ);
            C1259090ilE.LJ = new InterfaceC1259130ilI() { // from class: X.0iis
                @Override // X.InterfaceC1259130ilI
                public final void LIZ() {
                }

                @Override // X.InterfaceC1259130ilI
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1259130ilI
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1259130ilI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1259130ilI
                public final void LJ(Throwable th3) {
                    Ensure.ensureNotReachHereWithLogType("TYPE_CRASH_PROTECT", th3, "SAFE_PROTECTOR_PROTECTED");
                }
            };
            C1259090ilE.LIZLLL(jsonArray);
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0iiq
                @Override // com.bytedance.crash.AttachUserData
                public final Map getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    map.put("Protector/SelfData", C1259090ilE.LIZJ().toString());
                    return map;
                }
            }, CrashType.ALL);
            if (("SafeCushionSettings: " + jsonArray) != null) {
                jsonArray.toString();
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.osf", "ruosfix", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("OsFixTask", "SafeCushionSettings :" + th3);
        }
        try {
            ALog.i("OsFixTask", "EnablePthreadPluginExperiment :" + ABManager.getInstance().getBooleanValue(true, "enable_pthread_plugin", 31744, true));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.osf", "ruosfix", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("OsFixTask", "EnablePthreadPluginExperiment :" + e);
        }
    }
}

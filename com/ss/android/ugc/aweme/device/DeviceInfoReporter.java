package com.ss.android.ugc.aweme.device;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class DeviceInfoReporter {
    public static Boolean LIZ = null;
    public static boolean LIZIZ = false;
    public static boolean LIZJ = false;
    public static int LIZLLL = 255;
    public static boolean LJ;
    public static AudioManager LJFF;

    public static class ReportWebViewInfoTask implements LegoTask {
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
            return WorkType.APP_BACKGROUND;
        }

        public ReportWebViewInfoTask() {
        }

        public /* synthetic */ ReportWebViewInfoTask(int i) {
            this();
        }

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) throws JSONException {
            if (DeviceInfoReporter.LIZ()) {
                DeviceInfoReporter.LIZJ(context);
            }
        }
    }

    public static int LIZIZ() {
        if (LIZJ) {
            return LIZLLL;
        }
        try {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "config_screenBrightnessSettingMaximum", "integer", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                LIZLLL = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getInteger(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dev.dev15", "gmaxbri", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZJ = true;
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.device.DeviceInfoReporter.LIZ
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            com.bytedance.keva.Keva r0 = X.C0I71.LIZ
            java.lang.String r5 = "KEVA_KEY_TIME_DeviceInfoReporter"
            com.bytedance.keva.Keva r4 = X.C0I71.LIZ
            r6 = 0
            long r2 = r4.getLong(r5, r6)
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig r0 = X.C20058113Tk.LIZ
            java.util.Date r1 = new java.util.Date
            r1.<init>(r2)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.util.Calendar r3 = java.util.Calendar.getInstance()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r3.setTime(r1)
            r2.setTime(r0)
            r0 = 6
            int r1 = r3.get(r0)
            int r0 = r2.get(r0)
            if (r1 != r0) goto L54
            r0 = 1
            int r1 = r3.get(r0)
            int r0 = r2.get(r0)
            if (r1 != r0) goto L54
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.device.DeviceInfoReporter.LIZ = r0
        L4d:
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.device.DeviceInfoReporter.LIZ
            boolean r0 = r0.booleanValue()
            return r0
        L54:
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            long r0 = r0.getTime()
            r4.storeLong(r5, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.ss.android.ugc.aweme.device.DeviceInfoReporter.LIZ = r0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.device.DeviceInfoReporter.LIZ():boolean");
    }

    public static void LIZJ(Context context) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Chrome\\/[0-9\\.]*").matcher(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(context));
                if (matcher.find()) {
                    jSONObject.put("chrome_version", matcher.group());
                } else {
                    jSONObject.put("chrome_version", "default");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dev.dev15", "rwevi", "java/lang/Exception", ProfileManager.VERSION);
            }
            ApmAgent.monitorEvent("monitor_chrome_version", jSONObject, null, null);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dev.dev15", "rwevi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

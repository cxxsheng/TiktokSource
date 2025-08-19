package com.ss.android.ugc.aweme.requesttask.idle;

import X.C0IJF;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppAlertRequest implements LegoRequest {
    public RequestType a = RequestType.SPARSE;

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoRequest.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoRequest.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoRequest.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.REMOTE_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoRequest.CC.$default$getScheduleType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoRequest.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    public static void LIZ() {
        C0IJF c0ijfLJIIL = C0IJF.LJIIL();
        Application application = ApplicationHolder.getApplication();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c0ijfLJIIL.LJIIJJI(application, "last_active_version", appContextManager.getBussinessVersionName());
        C0IJF.LJIIL().LJIIJJI(ApplicationHolder.getApplication(), "last_channel", appContextManager.getChannel());
        C0IJF.LJIIL().LJIIJJI(ApplicationHolder.getApplication(), "last_device_id", AppLog.getServerDeviceId());
        C0IJF.LJIIL().LJIIJJI(ApplicationHolder.getApplication(), "last_install_id", AppLog.getInstallId());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0072  */
    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.lego.RequestType type() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherFlavorService r4 = com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService.LJJ()
            com.ss.android.ugc.aweme.lego.RequestType r3 = r8.a
            X.0IJF r2 = X.C0IJF.LJIIL()
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            java.lang.String r0 = "last_active_version"
            java.lang.String r7 = r2.LJFF(r1, r0)
            X.0IJF r2 = X.C0IJF.LJIIL()
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            java.lang.String r0 = "last_channel"
            java.lang.String r6 = r2.LJFF(r1, r0)
            X.0IJF r2 = X.C0IJF.LJIIL()
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            java.lang.String r0 = "last_device_id"
            java.lang.String r5 = r2.LJFF(r1, r0)
            X.0IJF r2 = X.C0IJF.LJIIL()
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            java.lang.String r0 = "last_install_id"
            java.lang.String r2 = r2.LJFF(r1, r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r1 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            java.lang.String r0 = r1.getBussinessVersionName()
            boolean r0 = android.text.TextUtils.equals(r0, r7)
            if (r0 == 0) goto L72
            java.lang.String r0 = r1.getChannel()
            boolean r0 = android.text.TextUtils.equals(r0, r6)
            if (r0 == 0) goto L72
            com.bytedance.ies.ugc.statisticlogger.DeviceidManager r1 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
            java.lang.String r0 = r1.tryGetDeviceId()
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 == 0) goto L72
            java.lang.String r0 = r1.tryGetInstallId()
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L72
            r0 = 1
        L6b:
            com.ss.android.ugc.aweme.lego.RequestType r0 = r4.LJIILLIIL(r3, r0)
            r8.a = r0
            return r0
        L72:
            r0 = 0
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.requesttask.idle.AppAlertRequest.type():com.ss.android.ugc.aweme.lego.RequestType");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            TeaAgent.activeUser(ApplicationHolder.getApplication());
            LIZ();
            MobClickCombiner.onEvent(context, "monitor", "app_alert", 0L, 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.req2.idl1.app41", "re", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

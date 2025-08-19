package com.ss.android.ugc.aweme.legoImp.task;

import X.C0H9N;
import X.C709802j7;
import android.content.Context;
import android.os.Handler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.experiment.PushProcessKillOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;

/* loaded from: classes.dex */
public class PushProcessKillerTask implements LegoTask {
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
    public final void run(Context context) {
        Lazy lazy = PushProcessKillOptAB.LIZ;
        final long jLongValue = ((Number) PushProcessKillOptAB.LIZ.getValue()).longValue();
        if (jLongValue < 0) {
            return;
        }
        if (C709802j7.LIZIZ() && !C0H9N.LIZ) {
            C0H9N.LIZ = true;
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0H9O
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                public final void onAppForeground() {
                    if (C0H9N.LJFF) {
                        ApplicationHolder.getApplication().unbindService(C0H9N.LJI);
                    }
                    if (C0H9N.LIZJ >= 1) {
                        Handler legoHandler = C0H9N.LIZLLL;
                        if (legoHandler == null) {
                            legoHandler = LegoExecutor.INSTANCE.getLegoHandler();
                            C0H9N.LIZLLL = legoHandler;
                        }
                        legoHandler.postDelayed(C0H9N.LJ, jLongValue);
                    }
                    C0H9N.LIZJ++;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x00ac  */
                @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onAppBackground() {
                    /*
                        r14 = this;
                        android.os.Handler r1 = X.C0H9N.LIZLLL
                        if (r1 != 0) goto Lc
                        com.ss.android.ugc.aweme.lego.LegoExecutor r0 = com.ss.android.ugc.aweme.lego.LegoExecutor.INSTANCE
                        android.os.Handler r1 = r0.getLegoHandler()
                        X.C0H9N.LIZLLL = r1
                    Lc:
                        X.0H71 r0 = X.C0H9N.LJ
                        com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
                        android.content.Intent r4 = new android.content.Intent
                        android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        java.lang.Class<com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService> r0 = com.ss.android.ugc.aweme.legoImp.task.appkiller.push.BackgroundPushService.class
                        r4.<init>(r1, r0)
                        android.os.Messenger r3 = new android.os.Messenger
                        com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
                        android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
                        r1.<init>(r0)
                        java.lang.String r0 = "PushKiller_bindService"
                        com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
                        r3.<init>(r1)
                        android.os.Bundle r2 = new android.os.Bundle
                        r2.<init>()
                        java.lang.String r1 = "main_process_exit_binder"
                        android.os.IBinder r0 = r3.getBinder()
                        r2.putBinder(r1, r0)
                        java.lang.String r1 = "main_process_pid"
                        int r0 = android.os.Process.myPid()
                        r2.putInt(r1, r0)
                        java.lang.String r0 = "main_process_exit_bundle"
                        r4.putExtra(r0, r2)
                        android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        if (r0 == 0) goto Lab
                        android.app.Application r10 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        X.0H9M r3 = X.C0H9N.LJI
                        com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r3)
                        r6 = 101401(0x18c19, float:1.42093E-40)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10)
                        r2 = 1
                        if (r0 != 0) goto Lac
                        r0 = 3
                        java.lang.Object[] r11 = new java.lang.Object[r0]
                        r5 = 0
                        r11[r5] = r4
                        r11[r2] = r3
                        r1 = 2
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                        r11[r1] = r0
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10, r11)
                        if (r0 != 0) goto Lac
                        com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r6.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z"
                        r13.<init>(r5, r0)
                        r0 = -1896081069(0xffffffff8efc1953, float:-6.2147183E-30)
                        r13.setHashTokenValue(r0)
                        r13.psm = r5
                        r7 = 101401(0x18c19, float:1.42093E-40)
                        java.lang.String r8 = "android/app/Application"
                        java.lang.String r9 = "bindService"
                        java.lang.String r12 = "boolean"
                        com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
                        boolean r0 = r1.isIntercept()
                        if (r0 == 0) goto Lac
                        java.lang.Object r0 = r1.getReturnValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        r0.booleanValue()
                    La9:
                        X.C0H9N.LJFF = r2
                    Lab:
                        return
                    Lac:
                        r10.bindService(r4, r3, r2)
                        goto La9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0H9O.onAppBackground():void");
                }
            };
            C0H9N.LIZIZ = onAppBackGroundListener;
            ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
            if (!ActivityStack.isAppBackGround()) {
                C0H9N.LIZJ = 1;
            }
        }
        C709802j7.LIZ().endsWith(":push");
    }
}

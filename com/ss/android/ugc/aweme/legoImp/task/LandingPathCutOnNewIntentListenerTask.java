package com.ss.android.ugc.aweme.legoImp.task;

import X.C1239130iF2;
import X.InterfaceC1254300idV;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAB;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCloseInterceptTime;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutGetMsgTimes;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.utils.AppMessageUtils;
import com.ss.android.ugc.aweme.legoImp.service.BootMessageScheduler;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutOnNewIntentListenerTask;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.helper.ReflectHelper;
import java.util.List;

/* loaded from: classes21.dex */
public class LandingPathCutOnNewIntentListenerTask implements LegoTask {
    public static IBinder a;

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
        return WorkType.MAIN;
    }

    public static IBinder LIZJ(Message message) {
        try {
            IBinder iBinder = (IBinder) ReflectHelper.getInstanceField(message.obj.getClass(), "mActivityToken", message.obj);
            if (iBinder == null) {
                List list = (List) ReflectHelper.getInstanceField(message.obj.getClass(), "mActivityCallbacks", message.obj);
                if (list == null || list.size() == 0) {
                    list = (List) ReflectHelper.getInstanceField(message.obj.getClass(), "mTransactionItems", message.obj);
                }
                if (list != null && list.size() > 0) {
                    for (int i = 0; i < list.size(); i++) {
                        Object obj = list.get(i);
                        IBinder iBinder2 = (IBinder) ReflectHelper.getInstanceField(obj.getClass(), "mActivityToken", obj);
                        if (iBinder2 != null) {
                            return iBinder2;
                        }
                    }
                }
            }
            return iBinder;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.lan9", "gtokfmes3", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LIZLLL(IBinder iBinder) {
        Handler handler;
        try {
            Reflect reflectCall = Reflect.on((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread")).call("currentActivityThread");
            if (reflectCall != null && (handler = (Handler) reflectCall.field("mH", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread$H")).get()) != null) {
                Reflect reflectOn = Reflect.on(handler);
                reflectOn.set("mCallback", new C1239130iF2(iBinder, (Handler.Callback) reflectOn.field("mCallback", Handler.Callback.class).get()));
                if (LandingPagePathCutCloseInterceptTime.INSTANCE.getTime() > 0) {
                    handler.postDelayed(new Runnable() { // from class: X.0iF4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1239130iF2.c = false;
                        }
                    }, r1.getTime());
                }
            }
            LandingPathCutHookIntentTask.a.compareAndSet(3, 4);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.lan9", "hocal1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static void LIZ(IBinder iBinder) {
        if (!LandingPathCutHookIntentTask.b.get()) {
            return;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i == 28) {
                Object objInvokeMethod = ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager"), "getService", new Object[0]);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager");
                Class cls = Integer.TYPE;
                ((Boolean) ReflectUtils.invokeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "finishActivity", new Class[]{IBinder.class, cls, Intent.class, cls}, new Object[]{iBinder, 0, null, 0}, objInvokeMethod)).booleanValue();
                return;
            }
            if (i > 28 && i <= 30) {
                Object objInvokeMethod2 = ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityTaskManager"), "getService", new Object[0]);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityTaskManager");
                Class cls2 = Integer.TYPE;
                ((Boolean) ReflectUtils.invokeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "finishActivity", new Class[]{IBinder.class, cls2, Intent.class, cls2}, new Object[]{iBinder, 0, null, 0}, objInvokeMethod2)).booleanValue();
                return;
            }
            Object objInvokeMethod3 = ReflectUtils.invokeMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityClient"), "getInstance", new Object[0]);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityClient");
            Class cls3 = Integer.TYPE;
            ((Boolean) ReflectUtils.invokeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3, "finishActivity", new Class[]{IBinder.class, cls3, Intent.class, cls3}, new Object[]{iBinder, 0, null, 0}, objInvokeMethod3)).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.lan9", "fin1dee1hanac", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0I1N] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intent intentFromMessage159;
        if (LandingPathCutHookIntentTask.a.get() < 3) {
            return;
        }
        LandingPagePathCutAB landingPagePathCutAB = LandingPagePathCutAB.INSTANCE;
        if (!landingPagePathCutAB.getCutDpActivityMessage()) {
            RouteMonitor.LJJJJLL().LJI(new InterfaceC1254300idV() { // from class: X.0I1N
                @Override // X.InterfaceC1254300idV
                public final void LJIIIIZZ(Activity activity) {
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
                @Override // X.InterfaceC1254300idV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZJ(android.app.Activity r24, android.content.Intent r25) {
                    /*
                        r23 = this;
                        r2 = r24
                        android.content.pm.PackageManager r0 = r2.getPackageManager()
                        r1 = r25
                        android.content.ComponentName r9 = r1.resolveActivity(r0)
                        r13 = 0
                        if (r9 == 0) goto L92
                        r4 = 101322(0x18bca, float:1.41982E-40)
                        boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
                        r0 = 1
                        if (r3 != 0) goto L8d
                        java.lang.Object[] r10 = new java.lang.Object[r13]
                        boolean r3 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
                        if (r3 != 0) goto L8d
                        com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r5.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r3 = "()Ljava/lang/String;"
                        r12.<init>(r13, r3)
                        r3 = 1491928053(0x58ed03f5, float:2.08481001E15)
                        r12.setHashTokenValue(r3)
                        r12.psm = r0
                        r6 = 101322(0x18bca, float:1.41982E-40)
                        java.lang.String r7 = "android/content/ComponentName"
                        java.lang.String r8 = "getPackageName"
                        java.lang.String r11 = "java.lang.String"
                        com.bytedance.helios.statichook.api.Result r4 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                        boolean r3 = r4.isIntercept()
                        if (r3 == 0) goto L75
                        java.lang.String r7 = "android/content/ComponentName"
                        java.lang.String r8 = "getPackageName"
                        java.lang.Object r11 = r4.getReturnValue()
                        r5.postInvoke(r6, r7, r8, r9, r10, r11, r12, r13)
                        java.lang.Object r3 = r4.getReturnValue()
                        java.lang.String r3 = (java.lang.String) r3
                    L59:
                        java.lang.String r4 = r2.getPackageName()
                        boolean r3 = android.text.TextUtils.equals(r3, r4)
                        if (r3 == 0) goto L92
                        com.ss.android.ugc.aweme.deeplink.IDeepLinkService r4 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
                        java.lang.String r3 = r9.getClassName()
                        boolean r3 = r4.isDeeplinkHandlerActivity(r3)
                        if (r3 == 0) goto L92
                        r4.execDeeplinkWithOnCreateTask(r2, r1)
                        return r0
                    L75:
                        java.lang.String r3 = r9.getPackageName()
                        java.lang.String r16 = "android/content/ComponentName"
                        java.lang.String r17 = "getPackageName"
                        r14 = r5
                        r15 = r6
                        r18 = r9
                        r19 = r10
                        r20 = r3
                        r21 = r12
                        r22 = r0
                        r14.postInvoke(r15, r16, r17, r18, r19, r20, r21, r22)
                        goto L59
                    L8d:
                        java.lang.String r3 = r9.getPackageName()
                        goto L59
                    L92:
                        return r13
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0I1N.LIZJ(android.app.Activity, android.content.Intent):boolean");
                }
            });
            return;
        }
        if (Build.VERSION.SDK_INT >= 28 && landingPagePathCutAB.getCutDpActivityMessageHookCallback()) {
            try {
                IBinder iBinderLIZJ = LIZJ(LandingPageChecker.getInstance().firstMessage);
                a = iBinderLIZJ;
                if (iBinderLIZJ != null && LIZLLL(iBinderLIZJ)) {
                    if (landingPagePathCutAB.getCutDpActivityFinishInBackground()) {
                        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0iF3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LandingPathCutOnNewIntentListenerTask.LIZ(LandingPathCutOnNewIntentListenerTask.a);
                            }
                        });
                    } else {
                        LIZ(a);
                    }
                    if (landingPagePathCutAB.getCutDpMoveMsg()) {
                        BootMessageScheduler.LIZLLL(BootMessageScheduler.WatchState.WATCH_DEEPLINK_ACTIVITY);
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.lan9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        Message messageFindNextMessage = AppMessageUtils.findNextMessage(LandingPageChecker.getInstance().firstMessage);
        int i = 0;
        while (i < LandingPagePathCutGetMsgTimes.INSTANCE.getTimes()) {
            if (messageFindNextMessage != null) {
                int i2 = messageFindNextMessage.what;
                if (i2 == 100) {
                    intentFromMessage159 = AppMessageUtils.getIntentFromMessage100(messageFindNextMessage);
                } else if (i2 == 159) {
                    intentFromMessage159 = AppMessageUtils.getIntentFromMessage159(messageFindNextMessage);
                }
                if (intentFromMessage159 != null) {
                    if (messageFindNextMessage != null) {
                        try {
                            Message message = new Message();
                            message.copyFrom(messageFindNextMessage);
                            message.setTarget(messageFindNextMessage.getTarget());
                            MessageQueue messageQueue = AppMessageUtils.messageQueue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            ReflectUtils.invokeMethod(MessageQueue.class, "removeMessages", new Class[]{Handler.class, Integer.TYPE, Object.class}, new Object[]{messageFindNextMessage.getTarget(), Integer.valueOf(messageFindNextMessage.what), messageFindNextMessage.obj}, messageQueue);
                            ReflectUtils.invokeMethod(MessageQueue.class, "enqueueMessage", new Class[]{Message.class, Long.TYPE}, new Object[]{message, 0}, messageQueue);
                            return;
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.lan9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            return;
                        }
                    }
                    return;
                }
            }
            messageFindNextMessage = AppMessageUtils.findNextMessage(messageFindNextMessage);
            if (messageFindNextMessage == null) {
                messageFindNextMessage = AppMessageUtils.findNextMessage(LandingPageChecker.getInstance().firstMessage);
                i++;
            }
        }
    }
}

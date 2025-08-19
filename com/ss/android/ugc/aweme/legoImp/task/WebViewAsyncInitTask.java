package com.ss.android.ugc.aweme.legoImp.task;

import X.C658002al;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.AdH5OptAsyncInitAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class WebViewAsyncInitTask implements LegoTask {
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
    public final void run(Context context) {
        IPCOpt.monitor();
        if (((Boolean) AdH5OptAsyncInitAB.LIZ.getValue()).booleanValue() && !C658002al.LIZ) {
            Task.callInBackground(new Callable() { // from class: X.02ak
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Method method;
                    try {
                        SystemClock.elapsedRealtime();
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebViewFactory");
                        Method[] declaredMethods = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i = 0;
                        while (true) {
                            if (i < length) {
                                method = declaredMethods[i];
                                if (TextUtils.equals(method.getName(), "getProvider")) {
                                    break;
                                }
                                i++;
                            } else {
                                method = null;
                                break;
                            }
                        }
                        method.setAccessible(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h5.WebViewInitHelper", "prefetchProvider", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        th.getMessage();
                    }
                    C658002al.LIZ = true;
                    return null;
                }
            });
        }
    }
}

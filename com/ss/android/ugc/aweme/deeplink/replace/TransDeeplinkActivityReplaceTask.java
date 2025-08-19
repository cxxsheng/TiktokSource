package com.ss.android.ugc.aweme.deeplink.replace;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.experiment.TransDeeplinkActivityExp;
import com.ss.android.ugc.aweme.app.experiment.TransDeeplinkActivityExpVid;
import com.ss.android.ugc.aweme.deeplink.replace.TransDeeplinkHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TransDeeplinkActivityReplaceTask implements LegoTask {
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
    public final void run(final Context context) {
        if (context == null) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TransDeeplinkActivityReplaceTask_run");
        transmitHandler.post(new Runnable() { // from class: X.0j3N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransDeeplinkHelper transDeeplinkHelper = TransDeeplinkHelper.LIZ;
                Context context2 = context;
                Intrinsics.checkNotNullParameter(context2, "context");
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                ComponentName componentName = new ComponentName(context2, "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity");
                ComponentName componentName2 = new ComponentName(context2, "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity");
                try {
                    if (((Boolean) TransDeeplinkActivityExp.LIZ.getValue()).booleanValue()) {
                        if (C1270350j3O.LIZJ(componentName2, context2)) {
                            CrashlyticsWrapper.log(4, "TransDeeplinkHelper", "no need to replace to TransDeepLinkHandlerActivity");
                        } else {
                            CrashlyticsWrapper.log(4, "TransDeeplinkHelper", "replace to TransDeepLinkHandlerActivity");
                            synchronized (transDeeplinkHelper) {
                                C1270350j3O.LIZIZ(componentName2, context2);
                                C1270350j3O.LIZ(componentName, context2);
                                TransDeeplinkHelper.LJFF = (Class) TransDeeplinkHelper.LIZJ.getValue();
                            }
                        }
                    } else if (C1270350j3O.LIZJ(componentName, context2)) {
                        CrashlyticsWrapper.log(4, "TransDeeplinkHelper", "no need to replace to DeepLinkHandlerActivity");
                    } else {
                        CrashlyticsWrapper.log(4, "TransDeeplinkHelper", "replace to DeepLinkHandlerActivity");
                        synchronized (transDeeplinkHelper) {
                            C1270350j3O.LIZIZ(componentName, context2);
                            C1270350j3O.LIZ(componentName2, context2);
                            TransDeeplinkHelper.LJFF = (Class) TransDeeplinkHelper.LIZIZ.getValue();
                        }
                    }
                    Keva keva = (Keva) TransDeeplinkHelper.LJ.getValue();
                    Object value = TransDeeplinkActivityExpVid.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    keva.storeString("trans_deeplink_activity_exp_vid_key", (String) value);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.replace.TransDeeplinkHelper", "tryReplaceDeepLinkHandlerActivity", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "TransDeeplinkHelper", O.C("tryReplaceDeepLinkHandlerActivity ", th.getMessage()));
                    EnsureManager.ensureNotReachHere(O.C("tryReplaceDeepLinkHandlerActivity ", th.getMessage()));
                    synchronized (transDeeplinkHelper) {
                        C1270350j3O.LIZIZ(componentName, context2);
                        C1270350j3O.LIZ(componentName2, context2);
                        TransDeeplinkHelper transDeeplinkHelper2 = TransDeeplinkHelper.LIZ;
                        TransDeeplinkHelper.LJFF = (Class) TransDeeplinkHelper.LIZIZ.getValue();
                    }
                }
            }
        });
    }
}

package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.C02V0;
import X.C154600bl;
import X.C625102Pe;
import X.C685502fC;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.client.WsChannelMultiProcessImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.AllocCheckGcOptAB;
import com.ss.android.ugc.aweme.experiment.LockMtkPowerAB;
import com.ss.android.ugc.aweme.experiment.LockOptHiviewAB;
import com.ss.android.ugc.aweme.experiment.MainSaveInstanceOptAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;

/* loaded from: classes.dex */
public final class LockOptTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        boolean z;
        Lazy lazy = AllocCheckGcOptAB.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int iIntValue = ((Number) lazy.getValue()).intValue();
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C625102Pe.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime"), "getRuntime", new Class[0]), null, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                    try {
                        C625102Pe.LIZIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass(), "notifyNativeInterval").set(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, Integer.valueOf(iIntValue));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.op.mem.all8", "unonatint6f", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.op.mem.all8", "gvmrun", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (C685502fC.LIZ) {
            ScreenUtils.getStatusBarHeight();
        }
        WsChannelMultiProcessImpl.setAsyncOpt(C154600bl.LIZ);
        if (((Boolean) LockOptHiviewAB.LIZ.getValue()).booleanValue()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("huawei.hiview.NativeWriter");
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.mai7.loc22", "ru", "java/lang/Exception", ProfileManager.VERSION);
                e3.getMessage();
            }
        }
        if (((Boolean) LockMtkPowerAB.LIZ.getValue()).booleanValue()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.mediatek.powerhalwrapper.PowerHalWrapper");
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.le.ta.mai7.loc22", "ru", "java/lang/Exception", ProfileManager.VERSION);
                e4.getMessage();
            }
        }
        if (((Boolean) MainSaveInstanceOptAB.LIZ.getValue()).booleanValue()) {
            C02V0.LIZIZ();
        }
    }
}

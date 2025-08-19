package com.ss.android.ugc.aweme.legoImp.task;

import X.C0VYM;
import X.C1027220cjF;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.MallDeeplinkFinderABV2;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.ECMallSubsidyBootTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class ECMallSubsidyBootTask implements LegoTask {
    public final String a;
    public final String b;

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

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final ScheduleType getScheduleType() {
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, X.0fBB] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (TTTokenManager.LIZ) {
            C1027220cjF.LIZIZ().runMallSubsidyBootPreTask(this.a, this.b, MallDeeplinkFinderABV2.LIZ());
            return;
        }
        objectRef.element = new C0VYM() { // from class: X.0fBB
            @Override // X.C0VYM
            public final void onInitComplete() {
                ECMallSubsidyBootTask eCMallSubsidyBootTask = this.LIZ;
                eCMallSubsidyBootTask.getClass();
                C1027220cjF.LIZIZ().runMallSubsidyBootPreTask(eCMallSubsidyBootTask.a, eCMallSubsidyBootTask.b, MallDeeplinkFinderABV2.LIZ());
                AccountProxyService.get().removeTokenInitListener(objectRef.element);
            }
        };
        AccountProxyService.get().addTokenInitListener((C0VYM) objectRef.element);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECMallSubsidyBootTask_run");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0LGa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AccountProxyService.get().removeTokenInitListener(objectRef.element);
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public ECMallSubsidyBootTask(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}

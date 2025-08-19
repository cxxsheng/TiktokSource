package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import X.C0VEN;
import Y.ACallableS406S0100000_19;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* loaded from: classes13.dex */
public final class FetchForceLoginConfigTask implements LegoTask {
    public static final FetchForceLoginConfigTask a = new FetchForceLoginConfigTask();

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
        if (AccountProxyService.userService().isLogin()) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r3) {
        /*
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L16
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L16:
            r2.getCallResult()
            kotlin.jvm.internal.ALambdaS850S0100000_19 r2 = new kotlin.jvm.internal.ALambdaS850S0100000_19
            r0 = 302(0x12e, float:4.23E-43)
            r2.<init>(r3, r0)
            java.lang.String[] r0 = com.ss.android.ugc.aweme.account.experiment.AccountRequestWaitSdkInitExp.LIZ
            java.lang.String r1 = "/passport/general/login_guiding_strategy/"
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.experiment.AccountRequestWaitSdkInitExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 == 0) goto L3d
            boolean r1 = kotlin.collections.ArraysKt.contains(r0, r1)
            r0 = 1
            if (r1 != r0) goto L3d
        L35:
            kotlin.jvm.functions.Function0 r0 = X.C0VRM.LIZJ(r2, r0)
            r0.invoke()
            return
        L3d:
            r0 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.popview.forcelogin.FetchForceLoginConfigTask.LIZ(android.content.Context):void");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (!C0VEN.LIZIZ.LIZJ()) {
            AccountLog.LIZJ("FetchForceLoginConfigTask", "switch disabled.");
            return;
        }
        if (AccountProxyService.userService().isLogin()) {
            LoginGuidingStrategyData.LIZJ(true);
            return;
        }
        if (LoginGuidingStrategyData.LIZJ(false)) {
            AccountLog.LIZJ("FetchForceLoginConfigTask", "has load force login data from cache");
        } else if (LoaderUtil.INSTANCE.isNotNullOrEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
            LIZ(context);
        } else {
            Task.callInBackground(new ACallableS406S0100000_19(new ALambdaS850S0100000_19(context, 303), 13));
        }
    }
}

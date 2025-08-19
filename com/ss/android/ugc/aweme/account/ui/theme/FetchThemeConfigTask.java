package com.ss.android.ugc.aweme.account.ui.theme;

import X.InterfaceC800540VLt;
import Y.ACallableS406S0100000_19;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FetchThemeConfigTask implements LegoTask {
    public static boolean b;
    public static final FetchThemeConfigTask a = new FetchThemeConfigTask();
    public static final List<InterfaceC800540VLt> c = new ArrayList();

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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            java.lang.String[] r0 = com.ss.android.ugc.aweme.account.experiment.AccountRequestWaitSdkInitExp.LIZ
            java.lang.String r1 = "/passport/login/panel_theme/"
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.experiment.AccountRequestWaitSdkInitExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 == 0) goto L25
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            r1 = 1
            if (r0 != r1) goto L25
        L15:
            r0 = 332(0x14c, float:4.65E-43)
            kotlin.jvm.internal.AFLambdaS317S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS317S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS317S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS317S0000000_19) r0
            kotlin.jvm.functions.Function0 r0 = X.C0VRM.LIZJ(r0, r1)
            r0.invoke()
            return
        L25:
            r1 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask.LIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        b = false;
        if (AccountProxyService.userService().isLogin()) {
            return;
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
            LIZ();
            return;
        }
        AFLambdaS317S0000000_19 block = AFLambdaS317S0000000_19.get$arr$(333);
        Intrinsics.checkNotNullParameter(block, "block");
        Task.callInBackground(new ACallableS406S0100000_19(block, 13));
    }
}

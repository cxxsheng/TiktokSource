package com.ss.android.ugc.aweme.base.task;

import X.C1133650fUu;
import X.C1136710fZq;
import X.C1137010faK;
import X.C1144030fle;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.shoot.toast.PublishExcitationToastHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PublishExcitationToastShowTask implements LegoTask {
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

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1133650fUu barResponse;
        Boolean boolLIZ;
        C1136710fZq c1136710fZqLJII;
        C1137010faK c1137010faKLIZIZ;
        C1136710fZq c1136710fZqLJII2;
        C1137010faK c1137010faKLIZIZ2;
        C1133650fUu c1133650fUu = PublishExcitationToastHelper.LIZ;
        try {
            Activity mainActivity = ActivityStack.getMainActivity();
            Integer numLIZIZ = null;
            if ((mainActivity instanceof FragmentActivity) && ((FragmentActivity) mainActivity) != null) {
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null) {
                    barResponse = iGoldBoosterServiceLIZ.getBarResponse();
                } else {
                    barResponse = null;
                }
                PublishExcitationToastHelper.LIZ = barResponse;
                if (barResponse == null || (c1136710fZqLJII2 = barResponse.LJII()) == null || (c1137010faKLIZIZ2 = c1136710fZqLJII2.LIZIZ()) == null) {
                    boolLIZ = null;
                } else {
                    boolLIZ = c1137010faKLIZIZ2.LIZ();
                }
                C1133650fUu c1133650fUu2 = PublishExcitationToastHelper.LIZ;
                if (c1133650fUu2 != null && (c1136710fZqLJII = c1133650fUu2.LJII()) != null && (c1137010faKLIZIZ = c1136710fZqLJII.LIZIZ()) != null) {
                    numLIZIZ = c1137010faKLIZIZ.LIZIZ();
                }
                if (boolLIZ == null || !Intrinsics.areEqual(boolLIZ, Boolean.FALSE)) {
                    if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                        return;
                    }
                    C1144030fle.LIZ.isCameraBottomEntrance();
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho34.toa.pub48", "chiscanstoa", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PublishExcitationToastHelper", String.valueOf(e.getMessage()));
        }
    }
}

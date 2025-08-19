package com.ss.android.ugc.aweme.legoImp.task.main_push;

import X.C454070HkY;
import android.content.Context;
import com.bytedance.common.jato.Jato;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ab.GcSuppressAB;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.InitPushEnsureOptExperiment;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.services.MainServiceForPush;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes21.dex */
public final class InitPushTask extends LegoRunStateTask {
    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 32803;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
                t2 = WorkType.BACKGROUND;
            } else {
                t2 = WorkType.MAIN;
            }
            callResult.value = t2;
        }
        return (WorkType) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!ComplianceServiceProvider.businessService().isGuestMode()) {
                if (((Boolean) GcSuppressAB.LIZLLL.getValue()).booleanValue()) {
                    Jato.requestBlockGc(5000L);
                }
                C454070HkY.LIZ().init(context, new MainServiceForPush());
                if (InitPushEnsureOptExperiment.LIZ() == 0) {
                    C454070HkY.LIZ().initAliveMonitor(context);
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}

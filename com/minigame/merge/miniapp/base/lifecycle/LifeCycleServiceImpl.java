package com.minigame.merge.miniapp.base.lifecycle;

import X.C484090Irs;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LifeCycleServiceImpl extends LifecycleService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCycleServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService
    public void exitApp(boolean z, boolean z2, SimpleOperateListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onCompleted(BaseOperateResult.Companion.createInternalError("activity is null"));
            return;
        }
        C484090Irs.LIZ = "others";
        C484090Irs.LIZIZ = true;
        callback.onCompleted(BaseOperateResult.Companion.createOK());
        if (z2) {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(202, ExitReason.API, "exitMiniProgram kill");
        } else if (z) {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(CameraPositionSearchWaitTime.DEFAULT, ExitReason.API, "exitMiniProgram kill");
        } else {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.API, "exitMiniProgram");
        }
    }
}

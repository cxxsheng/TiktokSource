package com.bytedance.bdp.app.interactgame.biz.lifecycle;

import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.lifecycle.contextservice.LifecycleService;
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
        } else {
            callback.onCompleted(BaseOperateResult.Companion.createOK());
            ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).tryFinishApp(CameraPositionSearchWaitTime.DEFAULT);
        }
    }
}

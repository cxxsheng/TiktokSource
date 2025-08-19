package com.tt.miniapp.modal;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import kotlin.jvm.internal.ALambdaS164S0400000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ShowModalHelper {
    public static final ShowModalHelper INSTANCE = new ShowModalHelper();

    public final BaseOperateResult show(BdpAppContext appContext, BdpModalConfig modalConfig, BdpShowModalCallback callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(modalConfig, "modalConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null) {
            return BaseOperateResult.Companion.createInternalError("Activity is null, can't get current activity");
        }
        BdpPool.runOnMain(new ALambdaS164S0400000_47(appContext, currentActivity, modalConfig, callback, 11));
        return BaseOperateResult.Companion.createOK();
    }
}

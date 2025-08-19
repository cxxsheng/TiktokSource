package com.minigame.merge.miniapphost.ubasicbase.ucbase.service;

import android.app.Activity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.guide.ReenterGuideHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes30.dex */
public class UcReenterGuideHelper extends ReenterGuideHelper {
    public UcReenterGuideHelper(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    @Override // com.minigame.merge.miniapp.guide.ReenterGuideHelper
    public boolean onBackPressed(int i) {
        Activity currentActivity;
        BdpLogger.d("UcReenterGuideHelper", "r64091: checkReenterGuideTip");
        if (i == 3 || (currentActivity = getAppContext().getCurrentActivity()) == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return false;
        }
        return checkReenterGuideTip(currentActivity, new Runnable() { // from class: X.0wlC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getAppContext().getCurrentActivity().finishAndRemoveTask();
            }
        });
    }
}

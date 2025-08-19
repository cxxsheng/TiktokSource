package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import X.C1838770xqC;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes54.dex */
public final class SelfFansBatchOperationAction implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (context != null && str != null && str.length() != 0 && bundle != null) {
            try {
                if (C1838770xqC.LIZ()) {
                    Intent intent = new Intent(context, (Class<?>) SelfFansBatchOperationActivity.class);
                    intent.putExtras(bundle);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    return null;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.bat3.sel35", "op", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(th);
                return null;
            }
        }
        return null;
    }
}

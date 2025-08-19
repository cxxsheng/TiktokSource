package com.bytedance.router.route;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class ServiceRoute extends SysComponentRoute {
    @Override // com.bytedance.router.route.SysComponentRoute
    public void openComponent(Context context, Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
    }
}

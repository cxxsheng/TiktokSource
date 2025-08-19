package com.ss.android.ugc.aweme.miniapp.utils;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.miniapp.hostmethod.RequestContactsPermissionMethod;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;

/* loaded from: classes30.dex */
public class MiniAppHostDependHelper {
    public static void LIZ(Activity activity, final RequestContactsPermissionMethod.AnonymousClass1 anonymousClass1) {
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 6);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniAppHostDependHelper.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle == null) {
                    anonymousClass1.onPermissionResult(false);
                } else {
                    anonymousClass1.onPermissionResult(bundle.getBoolean("proxy_result", false));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}

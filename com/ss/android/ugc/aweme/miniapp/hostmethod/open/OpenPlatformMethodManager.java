package com.ss.android.ugc.aweme.miniapp.hostmethod.open;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OpenPlatformMethodManager {
    public static final OpenPlatformMethodManager INSTANCE = new OpenPlatformMethodManager();

    public static void LIZ(OpenPlatformMethodManager openPlatformMethodManager, Activity activity, JSONObject data, final OpenPlatformMethodListener openPlatformMethodListener) {
        openPlatformMethodManager.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 16);
        intent.putExtra("open_platform_method", "authImMessage");
        intent.putExtra("open_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data));
        intent.putExtra("need_host_callback", true);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.open.OpenPlatformMethodManager$callOpenPlatformMethod$1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                JSONObject jSONObject;
                if (bundle != null) {
                    boolean z = bundle.getBoolean("open_success", false);
                    int i = bundle.getInt("authErrCode", 20001);
                    String string = bundle.getString("authErrMsg", "Unknown");
                    try {
                        jSONObject = new JSONObject(bundle.getString("open_extra"));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.ope1.OpenPlatformMethodManager$callOpenPlatformMethod$1", "onIpcCallback", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    OpenPlatformMethodListener openPlatformMethodListener2 = openPlatformMethodListener;
                    if (openPlatformMethodListener2 != null) {
                        openPlatformMethodListener2.onResult(z, i, string, jSONObject);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10011);
    }

    public final void onResponse(AsyncIpcHandler asyncIpcHandler, boolean z, int i, String str, JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putInt("authErrCode", i);
        if (str == null) {
            str = "";
        }
        bundle.putString("authErrMsg", str);
        bundle.putBoolean("open_success", z);
        if (jSONObject != null) {
            bundle.putString("open_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }
}

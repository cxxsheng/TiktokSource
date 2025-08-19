package com.ss.android.ugc.aweme.miniapp.bdp.service.aweme;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.ss.android.ugc.aweme.miniapp.webviewpage.MiniAppIsoWebViewActivity;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpAwemeCustomServiceImpl extends BdpAwemeServiceImpl {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl, com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final boolean openMiniAppIsoWebViewActivity(Activity source, Uri schema) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intent intent = new Intent(source, (Class<?>) MiniAppIsoWebViewActivity.class);
        intent.setData(schema);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(source, intent);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.bdp.service.aweme.BdpAwemeServiceImpl, com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService
    public final void callCJPayMethod(Activity activity, String method, JSONObject params, final Function1<? super JSONObject, Unit> onSuccess, final Function2<? super String, ? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        BdpLogger.d("BdpAwemeCustomServiceImpl_callCJPayMethod", "start");
        Intent intent = new Intent(activity, (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 23);
        intent.putExtra("method", method);
        intent.putExtra("extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.aweme.BdpAwemeCustomServiceImpl.callCJPayMethod.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                BdpLogger.e("BdpAwemeCustomServiceImpl_callCJPayMethod", "onIpcConnectError");
                onFail.invoke("ipc fail", null);
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onIpcCallback:");
                sb.append(bundle);
                BdpLogger.d("BdpAwemeCustomServiceImpl_callCJPayMethod", StringBuilderCache.release(sb));
                if (bundle == null) {
                    onFail.invoke(null, null);
                    return;
                }
                String string = bundle.getString("proxy_result_detail");
                if (bundle.getBoolean("proxy_result")) {
                    onSuccess.invoke(JsonUtils.Companion.safeToJsonObj(string));
                } else {
                    onFail.invoke(string, bundle.getString("proxy_result_code"));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}

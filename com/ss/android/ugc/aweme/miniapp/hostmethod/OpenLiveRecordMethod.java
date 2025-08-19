package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.VideoShareHelper;
import com.ss.android.ugc.aweme.miniapp.views.MainProcessProxyActivity;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapphost.process.callback.IpcCallback;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenLiveRecordMethod extends BdpHostMethod {
    public OpenLiveRecordMethod() {
        super("aweme_openLiveRecord");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("schema");
        Intent intent = new Intent(params.getActivity(), (Class<?>) MainProcessProxyActivity.class);
        intent.putExtra("proxy_type", 12);
        intent.putExtra("schema", strOptString);
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        if (appContext instanceof MiniAppContext) {
            MetaInfo metaInfo = ((MiniAppContext) appContext).getAppInfo().getMetaInfo();
            if (metaInfo != null) {
                str = metaInfo.appId;
            } else {
                str = null;
            }
            intent.putExtra("micro_app_id", str);
        }
        intent.addFlags(268435456);
        ProcessIpcUtil.fillCrossProcessCallbackIntent(intent, new IpcCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.OpenLiveRecordMethod.callAsync.1
            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcConnectError() {
                callback.onResponse(this.buildFail("ipc fail"));
            }

            @Override // com.tt.miniapphost.process.callback.IpcCallback
            public final void onIpcCallback(Bundle bundle) {
                if (bundle != null && bundle.getBoolean("proxy_result")) {
                    callback.onResponse(this.buildOk());
                } else {
                    callback.onResponse(this.buildFail(""));
                }
            }
        });
        VideoShareHelper videoShareHelper = VideoShareHelper.LIZ;
        Activity activity = params.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        videoShareHelper.getClass();
        VideoShareHelper.LJFF(activity, intent);
    }
}

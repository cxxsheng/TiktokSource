package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OpenExplainCardSettingDialogMethod extends BdpHostMethod {
    public final DouyinHostIpcProvider LIZ;

    public OpenExplainCardSettingDialogMethod() {
        super("openExplainCardSettingDialog");
        this.LIZ = (DouyinHostIpcProvider) HostProcessHelper.getProvider(DouyinHostIpcProvider.class);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(final BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
        String appId = ((BdpAppContext) appContext).getAppInfo().getAppId();
        if (appId != null && StringsKt__StringsKt.isBlank(appId)) {
            callback.onResponse(BdpHostMethodResult.Builder.createFail("appId is null", null).build());
            return;
        }
        DouyinHostIpcProvider douyinHostIpcProvider = this.LIZ;
        Intrinsics.checkNotNull(appId);
        JSONObject params2 = params.getParams();
        Intrinsics.checkNotNullExpressionValue(params2, "getParams(...)");
        douyinHostIpcProvider.openExplainCardSettingDialog(appId, params2, new IpcBaseCallback<BdpHostMethodResult>() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.OpenExplainCardSettingDialogMethod.callAsync.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, BdpHostMethodResult bdpHostMethodResult) {
                if (i == 100 && bdpHostMethodResult != null) {
                    callback.onResponse(bdpHostMethodResult);
                }
                final BdpHostMethodParams bdpHostMethodParams = params;
                BdpPool.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.OpenExplainCardSettingDialogMethod$callAsync$1$onResponse$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object appContext2 = bdpHostMethodParams.getAppContext();
                        Intrinsics.checkNotNull(appContext2, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
                        ((LaunchScheduler) ((BdpAppContext) appContext2).getService(LaunchScheduler.class)).tryFinishApp(100);
                    }
                });
            }
        });
    }
}

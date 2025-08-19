package com.ss.android.ugc.aweme.miniapp.bdp.ipc;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformOuterService;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.live.livecontainer.openapi.HostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class DouyinHostIpcProviderImpl implements DouyinHostIpcProvider {
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProvider
    public void openExplainCardSettingDialog(String appId, JSONObject params, final IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        ((IOpenPlatformOuterService) ServiceManager.LJIIJ(IOpenPlatformOuterService.class)).openExplainCardSettingDialog(appId, params, new LiveOpenApiCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProviderImpl.openExplainCardSettingDialog.1
            @Override // com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback
            public final void onSuccess(JSONObject jSONObject) {
                IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, BdpHostMethodResult.Builder.createOk(jSONObject).build());
                }
            }

            @Override // com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback
            public final void onError(String str, JSONObject jSONObject) {
                IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(100, null, BdpHostMethodResult.Builder.createFail(str, jSONObject).build());
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProvider
    public void invokeLiveOpenApi(String appId, boolean z, JSONObject params, final IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        if (z) {
            ((IOpenPlatformOuterService) ServiceManager.LJIIJ(IOpenPlatformOuterService.class)).invokeLiveOpenApi(appId, params, new LiveOpenApiCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProviderImpl.invokeLiveOpenApi.1
                @Override // com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback
                public final void onSuccess(JSONObject jSONObject) {
                    IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, BdpHostMethodResult.Builder.createOk(jSONObject).build());
                    }
                }

                @Override // com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback
                public final void onError(String str, JSONObject jSONObject) {
                    IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, BdpHostMethodResult.Builder.createFail(str, jSONObject).build());
                    }
                }
            });
        } else {
            HostMethodManager.INSTANCE.processMethodCall(appId, params, new BdpHostMethodCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProviderImpl.invokeLiveOpenApi.2
                @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
                public final void onResponse(BdpHostMethodResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    IpcBaseCallback<BdpHostMethodResult> ipcBaseCallback2 = ipcBaseCallback;
                    if (ipcBaseCallback2 != null) {
                        ipcBaseCallback2.onResponse(100, null, result);
                    }
                }
            });
        }
    }
}

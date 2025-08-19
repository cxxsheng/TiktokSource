package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.bytedance.bdp.appbase.ipc.HostProcessHelper;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.DouyinHostIpcProvider;
import com.tt.miniapp.base.MiniAppContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class LiveOpenApiMethod extends BdpHostMethod {
    public final DouyinHostIpcProvider LIZ;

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

    public LiveOpenApiMethod() {
        super("live_open_api");
        this.LIZ = (DouyinHostIpcProvider) HostProcessHelper.getProvider(DouyinHostIpcProvider.class);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("appId");
        Intrinsics.checkNotNull(strOptString);
        boolean z2 = true;
        if (strOptString.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            callback.onResponse(BdpHostMethodResult.Builder.createFail("appId must not null", null).build());
            return;
        }
        DouyinHostIpcProvider douyinHostIpcProvider = this.LIZ;
        Object appContext = params.getAppContext();
        if (!(appContext instanceof MiniAppContext) || appContext == null) {
            z2 = false;
        }
        JSONObject params2 = params.getParams();
        Intrinsics.checkNotNullExpressionValue(params2, "getParams(...)");
        douyinHostIpcProvider.invokeLiveOpenApi(strOptString, z2, params2, new IpcBaseCallback<BdpHostMethodResult>() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.LiveOpenApiMethod.callAsync.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, BdpHostMethodResult bdpHostMethodResult) {
                if (i == 100 && bdpHostMethodResult != null) {
                    callback.onResponse(bdpHostMethodResult);
                }
            }
        });
    }
}

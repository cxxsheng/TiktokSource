package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppShareUtils;
import com.tt.miniapphost.process.HostProcessBridge;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AddFriendsMethod extends BdpHostMethod {
    public long LIZ;

    public AddFriendsMethod() {
        super("aweme_addFriend");
    }

    public final long LIZ(BdpAppContext bdpAppContext) {
        Bundle userInfo = HostProcessBridge.getUserInfo(bdpAppContext.getAppInfo().getAppId());
        if (userInfo != null) {
            try {
                this.LIZ = Long.parseLong(userInfo.getString("userId"));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.add9", "gusid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.LIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final BdpHostMethodResult callSync(BdpHostMethodParams bdpHostMethodParams) {
        String shareToken;
        try {
            shareToken = ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).getShareToken();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.add9", "calsy", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            shareToken = null;
        }
        if (TextUtils.isEmpty(shareToken)) {
            return buildOk(new JSONObject().put("failed", "token is empty"));
        }
        MiniAppShareUtils.LIZ(bdpHostMethodParams.getActivity(), shareToken, LIZ((BdpAppContext) bdpHostMethodParams.getAppContext()), new BdpHostMethodCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.AddFriendsMethod.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
            public final void onResponse(BdpHostMethodResult bdpHostMethodResult) {
            }
        });
        return buildOk();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams bdpHostMethodParams, BdpHostMethodCallback bdpHostMethodCallback) {
        String shareToken;
        try {
            shareToken = ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).getShareToken();
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.hos4.add9", "calas", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            shareToken = null;
        }
        if (TextUtils.isEmpty(shareToken)) {
            bdpHostMethodCallback.onResponse(buildOk(new JSONObject().put("failed", "token is empty")));
        } else {
            MiniAppShareUtils.LIZ(bdpHostMethodParams.getActivity(), shareToken, LIZ((BdpAppContext) bdpHostMethodParams.getAppContext()), bdpHostMethodCallback);
        }
    }
}

package com.ss.android.ugc.aweme.miniapp.hostmethod;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.account.UserInfoManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class JoinGroupMethod extends BdpHostMethod {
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

    public JoinGroupMethod() {
        super("joinGroup");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(final BdpHostMethodParams params, final BdpHostMethodCallback callback) throws JSONException, InterruptedException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("group_id");
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
        final String appId = ((BdpAppContext) appContext).getAppInfo().getAppId();
        params.getParams().put("client_key", appId);
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            LIZ(-1, "param error", callback);
            return;
        }
        Object appContext2 = params.getAppContext();
        Intrinsics.checkNotNull(appContext2, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
        UserInfoManager userInfoManager = (UserInfoManager) ((BdpAppContext) appContext2).getService(UserInfoManager.class);
        if (userInfoManager.isLogin()) {
            String strRequestOpenId = userInfoManager.requestOpenId();
            if (strRequestOpenId != null && (!StringsKt__StringsKt.isBlank(strRequestOpenId))) {
                params.getParams().put("open_id", strRequestOpenId);
                MainHostIpcProvider mainHostIpcProvider = (MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class);
                JSONObject params2 = params.getParams();
                Intrinsics.checkNotNullExpressionValue(params2, "getParams(...)");
                mainHostIpcProvider.joinGroup(params2, new JoinGroupMethod$joinGroup$1(callback, params, this, appId));
                return;
            }
            LIZ(-5, "get openId fail", callback);
            return;
        }
        ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).login(params.getActivity(), null, new BdpLoginCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.JoinGroupMethod.callAsync.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onSuccess(BdpUserInfo bdpUserInfo) {
                JoinGroupMethod joinGroupMethod = this;
                BdpHostMethodParams bdpHostMethodParams = params;
                String str = appId;
                BdpHostMethodCallback bdpHostMethodCallback = callback;
                joinGroupMethod.getClass();
                MainHostIpcProvider mainHostIpcProvider2 = (MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class);
                JSONObject params3 = bdpHostMethodParams.getParams();
                Intrinsics.checkNotNullExpressionValue(params3, "getParams(...)");
                mainHostIpcProvider2.joinGroup(params3, new JoinGroupMethod$joinGroup$1(bdpHostMethodCallback, bdpHostMethodParams, joinGroupMethod, str));
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onCancel(String str, String str2) {
                this.LIZ(-4, "cancel login", callback);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
            public final void onFail(String str, String str2) {
                this.LIZ(-3, "login fail", callback);
            }
        }, appId);
    }

    public final void LIZ(int i, String str, BdpHostMethodCallback bdpHostMethodCallback) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("err_code", i);
        jSONObject.put("err_msg", str);
        bdpHostMethodCallback.onResponse(BdpHostMethodResult.Builder.createFail(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build());
    }
}

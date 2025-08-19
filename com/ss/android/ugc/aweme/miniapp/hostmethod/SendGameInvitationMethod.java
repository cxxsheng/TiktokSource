package com.ss.android.ugc.aweme.miniapp.hostmethod;

import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback;
import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp.bdp.ipc.MainHostIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SendGameInvitationMethod extends BdpHostMethod {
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

    public SendGameInvitationMethod() {
        super("sendGameInvitation");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(final BdpHostMethodParams params, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("targetOpenId");
        String strOptString2 = params.getParams().optString("clientKey");
        String strOptString3 = params.getParams().optString("conversation_id");
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
        final String appId = ((BdpAppContext) appContext).getAppInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append(strOptString3);
        if (StringBuilderCache.release(sb).length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
            BdpPool.postLogic(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.SendGameInvitationMethod.callAsync.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object appContext2 = params.getAppContext();
                    Intrinsics.checkNotNull(appContext2, "null cannot be cast to non-null type com.bytedance.bdp.appbase.context.BdpAppContext");
                    Bundle userInfo = HostProcessBridge.getUserInfo(((BdpAppContext) appContext2).getAppInfo().getAppId());
                    if (userInfo != null && new UserInfoManagerFlavor.UserInfo(userInfo).isLogin) {
                        SendGameInvitationMethod sendGameInvitationMethod = this;
                        Intrinsics.checkNotNullExpressionValue(params.getActivity(), "getActivity(...)");
                        JSONObject params2 = params.getParams();
                        Intrinsics.checkNotNullExpressionValue(params2, "getParams(...)");
                        String str = appId;
                        BdpHostMethodCallback bdpHostMethodCallback = callback;
                        sendGameInvitationMethod.getClass();
                        ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).sendImGameInvite(params2, str, new SendGameInvitationMethod$sendGameInvitation$1(bdpHostMethodCallback, sendGameInvitationMethod));
                        return;
                    }
                    BdpAccountService bdpAccountService = (BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class);
                    Activity activity = params.getActivity();
                    final SendGameInvitationMethod sendGameInvitationMethod2 = this;
                    final BdpHostMethodParams bdpHostMethodParams = params;
                    final String str2 = appId;
                    final BdpHostMethodCallback bdpHostMethodCallback2 = callback;
                    bdpAccountService.login(activity, null, new BdpLoginCallback() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.SendGameInvitationMethod.callAsync.1.1
                        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                        public final void onSuccess(BdpUserInfo bdpUserInfo) {
                            SendGameInvitationMethod sendGameInvitationMethod3 = sendGameInvitationMethod2;
                            Intrinsics.checkNotNullExpressionValue(bdpHostMethodParams.getActivity(), "getActivity(...)");
                            JSONObject params3 = bdpHostMethodParams.getParams();
                            Intrinsics.checkNotNullExpressionValue(params3, "getParams(...)");
                            String str3 = str2;
                            BdpHostMethodCallback bdpHostMethodCallback3 = bdpHostMethodCallback2;
                            sendGameInvitationMethod3.getClass();
                            ((MainHostIpcProvider) HostProcessBridge.getProvider(MainHostIpcProvider.class)).sendImGameInvite(params3, str3, new SendGameInvitationMethod$sendGameInvitation$1(bdpHostMethodCallback3, sendGameInvitationMethod3));
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                        public final void onCancel(String str3, String str4) {
                            sendGameInvitationMethod2.LIZ(-4, "取消登陆", bdpHostMethodCallback2);
                        }

                        @Override // com.bytedance.bdp.serviceapi.hostimpl.account.listener.BdpLoginCallback
                        public final void onFail(String str3, String str4) {
                            sendGameInvitationMethod2.LIZ(-3, "登陆失败", bdpHostMethodCallback2);
                        }
                    }, str2);
                }
            });
        } else {
            LIZ(-1, "param error", callback);
        }
    }

    public final void LIZ(int i, String str, BdpHostMethodCallback bdpHostMethodCallback) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ErrCode", i);
        jSONObject.put("ErrMsg", str);
        bdpHostMethodCallback.onResponse(BdpHostMethodResult.Builder.createFail(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build());
    }
}

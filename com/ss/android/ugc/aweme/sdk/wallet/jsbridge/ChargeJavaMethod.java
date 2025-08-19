package com.ss.android.ugc.aweme.sdk.wallet.jsbridge;

import X.InterfaceC19857112fu;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ChargeJavaMethod implements IJavaMethod {
    public IESJsBridge jsBridge;

    public ChargeJavaMethod(IESJsBridge iESJsBridge) {
        this.jsBridge = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        try {
            String string = JSONObjectProtectorUtils.getString(jsMsg.params, "type");
            if (!TextUtils.isEmpty(string)) {
                IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
                JSONObject jSONObjectOptJSONObject = jsMsg.params.optJSONObject("args");
                if (jSONObjectOptJSONObject != null) {
                    iWalletServiceCreateIWalletServicebyMonsterPlugin.pay(string, jSONObjectOptJSONObject, new InterfaceC19857112fu() { // from class: com.ss.android.ugc.aweme.sdk.wallet.jsbridge.ChargeJavaMethod.1
                        @Override // X.InterfaceC19857112fu
                        public void onFail(Exception exc) {
                        }

                        @Override // X.InterfaceC19857112fu
                        public void onSuccess(JSONObject jSONObject2) throws JSONException {
                            ChargeJavaMethod.this.jsBridge.sendJsEvent("H5_chargeStatus", jSONObject2);
                        }
                    });
                }
                jSONObject.put("code", 1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sd.wal.j.ChargeJavaMethod", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            try {
                jSONObject.put("code", 0);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sd.wal.j.ChargeJavaMethod", "cal", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }
}

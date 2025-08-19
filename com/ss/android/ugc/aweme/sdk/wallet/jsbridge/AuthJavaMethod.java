package com.ss.android.ugc.aweme.sdk.wallet.jsbridge;

import X.C815770Vsa;
import X.InterfaceC19857112fu;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class AuthJavaMethod extends C815770Vsa {
    public IESJsBridge jsBridge;

    public AuthJavaMethod(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        super(weakReference);
        this.jsBridge = iESJsBridge;
    }

    @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
    public void call(final JsMsg jsMsg, final JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jsMsg.params.has("args") && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args")) != null) {
            jsMsg.needCallback = false;
            String string = JSONObjectProtectorUtils.getString(jsMsg.params, "type");
            if (!TextUtils.isEmpty(string)) {
                IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
                if (this.mContextRef.get() != null) {
                    iWalletServiceCreateIWalletServicebyMonsterPlugin.auth(this.mContextRef.get(), string, jSONObject2.optString("info_str"), new InterfaceC19857112fu() { // from class: com.ss.android.ugc.aweme.sdk.wallet.jsbridge.AuthJavaMethod.1
                        @Override // X.InterfaceC19857112fu
                        public void onFail(Exception exc) {
                        }

                        @Override // X.InterfaceC19857112fu
                        public void onSuccess(JSONObject jSONObject3) throws JSONException {
                            AuthJavaMethod.this.jsBridge.invokeJsCallback(jsMsg.callback_id, jSONObject);
                        }
                    });
                }
            }
        }
    }
}

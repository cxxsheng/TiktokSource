package com.ss.android.ugc.aweme.sdk.wallet.module.pay;

import X.InterfaceC19857112fu;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class PayFactory {

    public static class DEFAULT implements IPay {
        @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
        public void checkOrderStatus() {
        }

        @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
        public void createOrder() {
        }

        @Override // com.ss.android.ugc.aweme.sdk.wallet.module.pay.IPay
        public boolean pay(JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu) {
            return false;
        }
    }

    public static IPay createIPay(String str) {
        if ("weixin".equals(str)) {
            return new WXPay();
        }
        return null;
    }
}

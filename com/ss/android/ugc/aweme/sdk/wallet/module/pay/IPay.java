package com.ss.android.ugc.aweme.sdk.wallet.module.pay;

import X.InterfaceC19857112fu;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IPay {
    void checkOrderStatus();

    void createOrder();

    boolean pay(JSONObject jSONObject, InterfaceC19857112fu interfaceC19857112fu);
}

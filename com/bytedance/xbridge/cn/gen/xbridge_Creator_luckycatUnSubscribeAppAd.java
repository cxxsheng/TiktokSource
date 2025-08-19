package com.bytedance.xbridge.cn.gen;

import X.AbstractC1150870fwg;
import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUnSubscribeAppAd {
    public static XBridgeMethod create() {
        return new AbstractC1150870fwg() { // from class: X.0fxL
            public final String a = "luckycatUnSubscribeAppAd";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1150870fwg
            public final boolean LJ(Context context, InterfaceC1151290fxM interfaceC1151290fxM, JSONObject jSONObject) {
                interfaceC1151290fxM.unSubscribeApp(jSONObject);
                return true;
            }
        };
    }
}

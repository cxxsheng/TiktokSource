package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497900oyP;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.commercialize.depend.LiveAdDependImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge2_Creator_open_live_local_life_shelf {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497900oyP() { // from class: X.0oyS
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
                InterfaceC1497920oyR params = (InterfaceC1497920oyR) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("enter_from", params.getEnter_from());
                jSONObject2.put("lynx_url", params.getLynx_url());
                String source_type = params.getSource_type();
                if (source_type != null) {
                    jSONObject2.put("source_type", source_type);
                }
                if (params.getCoupon_ids() != null) {
                    jSONObject2.put("coupon_ids", params.getCoupon_ids());
                }
                LiveAdDependImpl.LIZLLL().LIZ(jSONObject2, jSONObject);
            }
        };
    }
}

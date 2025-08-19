package com.bytedance.xbridge.cn.gen;

import X.AbstractC1191940h0v;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class xbridge2_Creator_updateRawDataWithKey {
    public static IDLXBridgeMethod create() {
        return new AbstractC1191940h0v() { // from class: X.0h0w
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                int iIntValue;
                InterfaceC1191960h0x params = (InterfaceC1191960h0x) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject json = params.toJSON();
                Number position = params.getPosition();
                if (position != null) {
                    iIntValue = position.intValue();
                } else {
                    iIntValue = 0;
                }
                String storage_key = params.getStorage_key();
                if (storage_key == null) {
                    storage_key = "storage_data";
                }
                JSONObject jSONObjectOptJSONObject = json.optJSONObject("storage_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                Number type2 = params.getType();
                if (type2 != null) {
                    type2.intValue();
                }
                EventBusWrapper.post(new C0ZGH(iIntValue, storage_key, jSONObjectOptJSONObject));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1191970h0y.class), null, 2, null);
            }
        };
    }
}

package com.bytedance.xbridge.cn.gen;

import X.AbstractC889370Yo0;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge2_Creator_searchCardStatusChange {
    public static IDLXBridgeMethod create() {
        return new AbstractC889370Yo0() { // from class: X.0Yo3
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC889410Yo4 params = (InterfaceC889410Yo4) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String aweme_id = params.getAweme_id();
                int iIntValue = params.getAweme_index().intValue();
                String sessionid = params.getSessionid();
                String action = params.getAction();
                String source = params.getSource();
                JSONObject jSONObjectOptJSONObject = params.toJSON().optJSONObject(MiPushMessage.KEY_EXTRA);
                if (aweme_id == null) {
                    aweme_id = "";
                }
                EventBusWrapper.post(new C889360Ynz(aweme_id, iIntValue, sessionid, action, source, jSONObjectOptJSONObject, null, callback));
            }
        };
    }
}

package com.bytedance.xbridge.cn.gen;

import X.AbstractC890460Ypl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class xbridge2_Creator_openSearchSharePanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC890460Ypl() { // from class: X.0Ypm
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC890480Ypn params = (InterfaceC890480Ypn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                JSONObject json = params.toJSON();
                String awemeId = params.getAwemeId();
                String str = "";
                if (awemeId == null) {
                    awemeId = "";
                }
                int iIntValue = params.getAwemeIndex().intValue();
                String sessionid = params.getSessionid();
                if (sessionid == null) {
                    sessionid = "";
                }
                String type2 = params.getType();
                if (type2 != null) {
                    str = type2;
                }
                EventBusWrapper.post(new C889330Ynw(awemeId, sessionid, iIntValue, json.optJSONObject("log_extra"), str));
            }
        };
    }
}

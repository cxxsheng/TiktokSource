package com.bytedance.xbridge.cn.gen;

import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class xbridge_Creator_campaign_getDeviceOaid {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0IJS
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "campaign.getDeviceOaid";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String oaidId = Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).getOaidId();
                if (oaidId != null && oaidId.length() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("oaid", oaidId);
                    onSuccess(callback, linkedHashMap, "success");
                    return;
                }
                XCoreBridgeMethod.onFailure$default(this, callback, 0, null, null, 12, null);
            }
        };
    }
}

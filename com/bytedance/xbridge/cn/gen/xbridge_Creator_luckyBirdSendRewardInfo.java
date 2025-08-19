package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckyBirdSendRewardInfo {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0faW
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckyBirdSendRewardInfo";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                InterfaceC1134780fWj interfaceC1134780fWj;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "rewardAmount", "");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("action_type", "account");
                linkedHashMap.put("data", strOptString);
                C1137190fac c1137190fac = C1137210fae.LIZJ;
                if (c1137190fac != null) {
                    ILuckyBirdComponent iLuckyBirdComponent = c1137190fac.LIZ.get(ILuckyBirdComponent.ComponentName.PENDANT);
                    if ((iLuckyBirdComponent instanceof InterfaceC1134780fWj) && (interfaceC1134780fWj = (InterfaceC1134780fWj) iLuckyBirdComponent) != null) {
                        interfaceC1134780fWj.onReceiveComponentEvent(ILuckyBirdComponent.ComponentName.RED_PACKET, false, linkedHashMap);
                    }
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}

package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.LinkedHashMap;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatBindLarkSSO {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0gEV
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatBindLarkSSO";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager.getInstance().bindLarkSSO(new InterfaceC2251311CxK() { // from class: X.0gEU
                    @Override // X.InterfaceC2251311CxK
                    public final void onFailed(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFail, code=");
                        sb.append(str);
                        C1160410gC4.LIZJ("luckycatBindLarkSSO", StringBuilderCache.release(sb));
                        C1161920gEV c1161920gEV = this.LIZ;
                        C1151110fx4 c1151110fx42 = c1151110fx4;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (str == null) {
                            str = "";
                        }
                        linkedHashMap.put("bind_lark_code", str);
                        c1161920gEV.onFailure(c1151110fx42, 0, "lark sso bind fail", linkedHashMap);
                    }

                    @Override // X.InterfaceC2251311CxK
                    public final void onSuccess(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onSuccess, code=");
                        sb.append(str);
                        C1160410gC4.LIZJ("luckycatBindLarkSSO", StringBuilderCache.release(sb));
                        C1161920gEV c1161920gEV = this.LIZ;
                        C1151110fx4 c1151110fx42 = c1151110fx4;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (str == null) {
                            str = "";
                        }
                        linkedHashMap.put("bind_lark_code", str);
                        XCoreBridgeMethod.onSuccess$default(c1161920gEV, c1151110fx42, linkedHashMap, null, 4, null);
                    }
                });
            }
        };
    }
}

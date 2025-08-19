package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_read_social_contact_permission {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ftz
            public final String a = "read_social_contact_permission";

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final XBridgeMethod.Access getAccess() {
                return XBridgeMethod.Access.PRIVATE;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1149240fu3.LIZIZ(params, this.a);
                int iLIZLLL = C19343610fH.LIZIZ.LIZIZ().LIZLLL();
                int i2 = 0;
                if (iLIZLLL != 3 && iLIZLLL != 2) {
                    i = 0;
                } else {
                    i = 1;
                }
                if (iLIZLLL == 3) {
                    i2 = 1;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("didPermission", Integer.valueOf(i));
                linkedHashMap.put("uidPermission", Integer.valueOf(i2));
                C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
                XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
            }
        };
    }
}

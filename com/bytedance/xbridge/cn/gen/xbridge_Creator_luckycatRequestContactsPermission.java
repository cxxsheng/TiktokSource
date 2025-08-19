package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatRequestContactsPermission {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxY
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatRequestContactsPermission";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [X.0fxa] */
            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                InterfaceC1151450fxc contactsConfig = luckyCatConfigManager.getContactsConfig();
                if (contactsConfig != 0) {
                    contactsConfig.LIZLLL(new InterfaceC1161750gEE() { // from class: X.0fxa
                        @Override // X.InterfaceC1161750gEE
                        public final void LIZ(int i) {
                        }

                        @Override // X.InterfaceC1161750gEE
                        public final void LIZIZ(int i) throws JSONException {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPermissionResult:");
                            sb.append(i);
                            C1160410gC4.LIZJ("luckycatRequestContactsPermission", StringBuilderCache.release(sb));
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("status", i);
                            c1151110fx4.LIZ(1, jSONObject, "success");
                        }
                    });
                } else {
                    c1151110fx4.LIZ(0, new JSONObject(), "");
                }
            }
        };
    }
}

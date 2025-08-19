package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatPopTuringVerifyView {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fx8
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatPopTuringVerifyView";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "decision", null);
                if (xReadableMapOptMap == null) {
                    C1160410gC4.LIZJ("luckycatPopTuringVerifyView", "decision is null");
                    c1151110fx4.invoke(C1151070fx0.LIZIZ(0, "decision is not null", new JSONObject()));
                } else {
                    LuckyCatConfigManager.getInstance().popTuringVerifyView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap)), new InterfaceC2251321CxL() { // from class: X.0fx7
                        @Override // X.InterfaceC2251321CxL
                        public final void onFail(int i) throws JSONException {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("popTuringVerifyView fail, code = ");
                            sb.append(i);
                            C1160410gC4.LIZJ("luckycatPopTuringVerifyView", StringBuilderCache.release(sb));
                            C1151110fx4 c1151110fx42 = c1151110fx4;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", i);
                            c1151110fx42.invoke(C1151070fx0.LIZIZ(0, "", jSONObject));
                        }

                        @Override // X.InterfaceC2251321CxL
                        public final void onSuccess(int i) throws JSONException {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("popTuringVerifyView success, code = ");
                            sb.append(i);
                            C1160410gC4.LIZJ("luckycatPopTuringVerifyView", StringBuilderCache.release(sb));
                            C1151110fx4 c1151110fx42 = c1151110fx4;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", i);
                            c1151110fx42.invoke(C1151070fx0.LIZIZ(1, "", jSONObject));
                        }
                    });
                }
            }
        };
    }
}

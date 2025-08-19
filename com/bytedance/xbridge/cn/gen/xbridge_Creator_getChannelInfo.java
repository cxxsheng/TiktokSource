package com.bytedance.xbridge.cn.gen;

import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_getChannelInfo {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fm2
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "getChannelInfo";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "channel", "");
                if (GoldBoosterDowngradeImpl.LIZ() != null) {
                    C1532150pre c1532150pre = C1532150pre.LJ;
                    Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(c1532150pre.LJI(), c1532150pre.LIZ(), strOptString);
                    JSONObject jSONObject = new JSONObject();
                    Intrinsics.checkNotNull(latestChannelVersion);
                    jSONObject.put("version", latestChannelVersion.longValue());
                    C639802Uv.LIZ(callback, 1, "success", jSONObject);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("err_msg", "service is null");
                C639802Uv.LIZ(callback, 0, "fail", jSONObject2);
            }
        };
    }
}

package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendAppLog {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwe
            public final String a = "luckycatSendAppLog";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                JSONObject jSONObject;
                ILuckyDogService iLuckyDogService;
                String actHash;
                String strOptString = XCollectionsKt.optString(xReadableMap, "event_name", "");
                int i = C1151070fx0.LIZ;
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "params", null);
                if (xReadableMapOptMap != null && xReadableMapOptMap != null) {
                    jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap);
                } else {
                    jSONObject = new JSONObject();
                }
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "activity_id", "");
                if (strOptString2.length() == 0) {
                    if (jSONObject != null) {
                        strOptString2 = jSONObject.optString("activity_id");
                    } else {
                        strOptString2 = null;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(strOptString2, "eventParams?.optString(\"activity_id\")");
                }
                if (strOptString2.length() != 0 && (iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class)) != null && (actHash = iLuckyDogService.getActHash(strOptString2)) != null) {
                    jSONObject.put("act_id", actHash);
                }
                C1156380g5Z.onAppLogEvent(strOptString, jSONObject, false);
                c1151110fx4.LIZ(1, new JSONObject(), "success");
            }
        };
    }
}

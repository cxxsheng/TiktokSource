package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendMonitorLog {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0pj8
            public final String a = "luckycatSendMonitorLog";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                Boolean boolValueOf;
                JSONObject jSONObjectXReadableMapToJSONObject;
                JSONObject jSONObjectXReadableMapToJSONObject2;
                JSONObject jSONObjectXReadableMapToJSONObject3;
                JSONObject jSONObjectXReadableMapToJSONObject4 = null;
                String strOptString = XCollectionsKt.optString(xReadableMap, "event_name", "");
                if (strOptString != null) {
                    boolValueOf = Boolean.valueOf(StringsKt__StringsKt.isBlank(strOptString));
                } else {
                    boolValueOf = null;
                }
                if (boolValueOf.booleanValue()) {
                    c1151110fx4.LIZ(0, new JSONObject(), "event name is null");
                    return;
                }
                String strOptString2 = XCollectionsKt.optString(xReadableMap, "vid", "");
                if (strOptString2 == null || StringsKt__StringsKt.isBlank(strOptString2) || strOptString2 == null) {
                    strOptString2 = "666";
                }
                String strOptString3 = XCollectionsKt.optString(xReadableMap, "url", "");
                if (strOptString3 == null || StringsKt__StringsKt.isBlank(strOptString3) || strOptString3 == null) {
                    InterfaceC1152050fya interfaceC1152050fyaLIZIZ = LIZIZ();
                    if (interfaceC1152050fyaLIZIZ != null) {
                        strOptString3 = interfaceC1152050fyaLIZIZ.getCurrentUrl();
                    } else {
                        strOptString3 = null;
                    }
                }
                String strOptString4 = XCollectionsKt.optString(xReadableMap, "biz", "");
                if (strOptString4 == null || StringsKt__StringsKt.isBlank(strOptString4) || strOptString4 == null) {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    if (luckyCatConfigManager.getAppInfo() != null) {
                        strOptString4 = "luckycat_lynxview";
                    } else {
                        strOptString4 = null;
                    }
                }
                XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "category", null);
                if (xReadableMapOptMap != null) {
                    jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap);
                } else {
                    jSONObjectXReadableMapToJSONObject = null;
                }
                XReadableMap xReadableMapOptMap2 = XCollectionsKt.optMap(xReadableMap, "metric", null);
                if (xReadableMapOptMap2 != null) {
                    jSONObjectXReadableMapToJSONObject2 = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap2);
                } else {
                    jSONObjectXReadableMapToJSONObject2 = null;
                }
                XReadableMap xReadableMapOptMap3 = XCollectionsKt.optMap(xReadableMap, MiPushMessage.KEY_EXTRA, null);
                if (xReadableMapOptMap3 != null) {
                    jSONObjectXReadableMapToJSONObject3 = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap3);
                } else {
                    jSONObjectXReadableMapToJSONObject3 = null;
                }
                XReadableMap xReadableMapOptMap4 = XCollectionsKt.optMap(xReadableMap, "common", null);
                if (xReadableMapOptMap4 != null) {
                    jSONObjectXReadableMapToJSONObject4 = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap4);
                }
                boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "is_sample", true);
                CustomInfo.Builder builder = new CustomInfo.Builder(strOptString);
                builder.setVirtualAID(strOptString2);
                builder.setUrl(strOptString3);
                builder.setBid(strOptString4);
                builder.setCategory(jSONObjectXReadableMapToJSONObject);
                builder.setMetric(jSONObjectXReadableMapToJSONObject2);
                builder.setExtra(jSONObjectXReadableMapToJSONObject3);
                builder.setCommon(jSONObjectXReadableMapToJSONObject4);
                builder.setSample(zOptBoolean ? 1 : 0);
                HybridMultiMonitor.getInstance().customReport(builder.build());
                c1151110fx4.LIZ(1, new JSONObject(), "");
            }
        };
    }
}

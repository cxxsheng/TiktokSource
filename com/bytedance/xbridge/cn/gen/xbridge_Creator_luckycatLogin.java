package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatLogin {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwz
            public final String a = "LuckycatLoginMethod";
            public final String b = "luckycatLogin";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                List<Object> listEmptyList;
                Map<String, Object> map;
                Activity curActivity = getCurActivity();
                if (curActivity != null) {
                    String strOptString = XCollectionsKt.optString(xReadableMap, "platform", "");
                    String strOptString2 = XCollectionsKt.optString(xReadableMap, "enter_from", "");
                    Bundle bundle = new Bundle();
                    XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "extra_data", null);
                    if (xReadableMapOptMap != null) {
                        for (String str : xReadableMapOptMap.toMap().keySet()) {
                            XDynamic xDynamic = xReadableMapOptMap.get(str);
                            switch (C524110KaE.LIZ[xDynamic.getType().ordinal()]) {
                                case 1:
                                    bundle.putBoolean(str, xDynamic.asBoolean());
                                    break;
                                case 2:
                                    bundle.putDouble(str, xDynamic.asDouble());
                                    break;
                                case 3:
                                    bundle.putInt(str, xDynamic.asInt());
                                    break;
                                case 4:
                                    String str2 = this.a;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("value is null when key is ");
                                    sb.append(xReadableMapOptMap);
                                    C1160410gC4.LIZJ(str2, StringBuilderCache.release(sb));
                                    break;
                                case 5:
                                    bundle.putString(str, xDynamic.asString());
                                    break;
                                case 6:
                                    XReadableArray xReadableArrayAsArray = xDynamic.asArray();
                                    if (xReadableArrayAsArray == null || (listEmptyList = xReadableArrayAsArray.toList()) == null) {
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    JSONArray jSONArray = new JSONArray();
                                    Iterator<T> it = listEmptyList.iterator();
                                    while (it.hasNext()) {
                                        jSONArray.put(it.next());
                                    }
                                    bundle.putString(str, jSONArray.toString());
                                    break;
                                case 7:
                                    XReadableMap xReadableMapAsMap = xDynamic.asMap();
                                    if (xReadableMapAsMap == null || (map = xReadableMapAsMap.toMap()) == null) {
                                        map = new HashMap<>();
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    Iterator<T> it2 = map.entrySet().iterator();
                                    while (it2.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it2.next();
                                        jSONObject.put((String) entry.getKey(), entry.getValue());
                                    }
                                    bundle.putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    break;
                            }
                        }
                    }
                    LuckyCatConfigManager.getInstance().login(curActivity, strOptString, strOptString2, bundle, new InterfaceC1144120fln() { // from class: X.0fwy
                        @Override // X.InterfaceC1144120fln
                        public final void loginSuccess() throws JSONException {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("status", 1);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckycatLoginMethod$handle$3", "loginSuccess", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            c1151110fx4.LIZ(1, jSONObject2, "login success");
                        }

                        @Override // X.InterfaceC1144120fln
                        public final void loginFailed(int i, String str3) throws JSONException {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("detail_err_code", i);
                                jSONObject2.put("detail_err_msg", str3);
                                jSONObject2.put("status", 2);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckycatLoginMethod$handle$3", "loginFailed", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            c1151110fx4.LIZ(1, jSONObject2, "login failed");
                        }
                    });
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "context null");
            }
        };
    }
}

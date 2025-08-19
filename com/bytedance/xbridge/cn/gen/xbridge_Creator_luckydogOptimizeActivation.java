package com.bytedance.xbridge.cn.gen;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class xbridge_Creator_luckydogOptimizeActivation {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0a
            public static final /* synthetic */ int a = 0;

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogOptimizeActivation";
            }

            public static ConcurrentHashMap LIZ(String str) {
                String queryParameter;
                String queryParameter2;
                Object queryParameter3;
                Object queryParameter4;
                String queryParameter5;
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                try {
                    Uri uri = Uri.parse(str);
                    String str2 = "";
                    if (uri == null || (queryParameter = uri.getQueryParameter("luckydog_activity_id")) == null) {
                        queryParameter = "";
                    }
                    concurrentHashMap.put("luckydog_activity_id", queryParameter);
                    if (uri == null || (queryParameter2 = uri.getQueryParameter("luckydog_task_id")) == null) {
                        queryParameter2 = "";
                    }
                    concurrentHashMap.put("luckydog_task_id", queryParameter2);
                    boolean z = false;
                    if (uri == null || (queryParameter3 = uri.getQueryParameter("luckydog_cross_ack_time")) == null) {
                        queryParameter3 = 0;
                    }
                    concurrentHashMap.put("luckydog_cross_ack_time", queryParameter3.toString());
                    if (uri == null || (queryParameter4 = uri.getQueryParameter("luckydog_cross_reack_install")) == null) {
                        queryParameter4 = 0;
                    }
                    concurrentHashMap.put("luckydog_cross_reack_install", queryParameter4.toString());
                    if (uri != null && (queryParameter5 = uri.getQueryParameter("luckydog_from_aid")) != null) {
                        str2 = queryParameter5;
                    }
                    concurrentHashMap.put("luckydog_from_aid", str2);
                    CharSequence charSequence = (CharSequence) concurrentHashMap.get("luckydog_from_aid");
                    if (charSequence == null || charSequence.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        concurrentHashMap.put("luckydog_from_aid", String.valueOf(LuckyDogApiConfigManager.INSTANCE.getAppId()));
                        return concurrentHashMap;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.xb.luc13", "gfur", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckydogOptimizeActivation", "getFromUrl e = " + e);
                }
                return concurrentHashMap;
            }

            /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ca: INVOKE 
              (r6 I:com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod)
              (r7 I:com.bytedance.ies.xbridge.XBridgeMethod$Callback)
              (r8 I:int)
              (r9 I:java.lang.String)
              (r10 I:java.util.Map)
              (r11 I:int)
              (r12 I:java.lang.Object)
             STATIC call: com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void A[MD:(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void (m)] (LINE:50725066), block:B:20:0x009f */
            /* JADX WARN: Not initialized variable reg: 7, insn: 0x00ca: INVOKE 
              (r6v0 ?? I:com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod)
              (r7 I:com.bytedance.ies.xbridge.XBridgeMethod$Callback)
              (r8 I:int)
              (r9 I:java.lang.String)
              (r10 I:java.util.Map)
              (r11 I:int)
              (r12 I:java.lang.Object)
             STATIC call: com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void A[MD:(com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod$Callback, int, java.lang.String, java.util.Map, int, java.lang.Object):void (m)] (LINE:50725066), block:B:20:0x009f */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                XCoreBridgeMethod xCoreBridgeMethodOnFailure$default;
                XBridgeMethod.Callback callbackOnFailure$default;
                String string;
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strOptString = XCollectionsKt.optString(xReadableMap, "url", "");
                    String strOptString2 = XCollectionsKt.optString(xReadableMap, "install_state", "");
                    int iOptInt = XCollectionsKt.optInt(xReadableMap, "optimize_type", 0);
                    String strOptString3 = XCollectionsKt.optString(xReadableMap, "pattern_token", "");
                    String strOptString4 = XCollectionsKt.optString(xReadableMap, "to_aid", "");
                    String strOptString5 = XCollectionsKt.optString(xReadableMap, "write_clipboard_toast", "");
                    XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(xReadableMap, "log_extra", null);
                    String queryParameter = Uri.parse(strOptString).getQueryParameter("luckydog_cross_token");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (xReadableMapOptMap == null || (string = xReadableMapOptMap.getString("luckydog_target_app_version_code")) == null) {
                        string = "";
                    }
                    LIZIZ(iOptInt, strOptString, strOptString2, strOptString3, strOptString4, string);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("luckydogOptimizeActivation onCall, url: ");
                    sb.append(strOptString);
                    sb.append(",  patternToken: ");
                    sb.append(strOptString3);
                    sb.append(", optimizeType: ");
                    sb.append(iOptInt);
                    sb.append(", installStatus: ");
                    sb.append(strOptString2);
                    LuckyDogLogger.i("LuckydogOptimizeActivation", StringBuilderCache.release(sb));
                    if (iOptInt != 2 && iOptInt != 3) {
                        onSuccess(luckyDogXBridgeCallbackProxy, linkedHashMap, "no need for anything");
                    } else {
                        C462320Hxr.LIZ(iOptInt, strOptString2, strOptString4, queryParameter, strOptString3, strOptString5);
                        onSuccess(luckyDogXBridgeCallbackProxy, linkedHashMap, "success");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.xb.luc13", "h", "java/lang/Exception", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckydogOptimizeActivation", e.getLocalizedMessage());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exception caught ");
                    sb2.append(e.getLocalizedMessage());
                    XCoreBridgeMethod.onFailure$default(xCoreBridgeMethodOnFailure$default, callbackOnFailure$default, 0, StringBuilderCache.release(sb2), null, 8, null);
                }
            }

            public static void LIZIZ(int i, String str, String str2, String str3, String str4, String str5) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    ConcurrentHashMap concurrentHashMapLIZ = LIZ(str);
                    jSONObject.put("url", str);
                    jSONObject.put("install_state", str2);
                    jSONObject.put("optimize_type", i);
                    jSONObject.put("pattern_token", str3);
                    jSONObject.put("luckydog_to_aid", str4);
                    jSONObject.put("luckydog_target_app_version_code", str5);
                    jSONObject.put("luckydog_activity_id", concurrentHashMapLIZ.get("luckydog_activity_id"));
                    jSONObject.put("luckydog_task_id", concurrentHashMapLIZ.get("luckydog_task_id"));
                    jSONObject.put("luckydog_cross_ack_time", concurrentHashMapLIZ.get("luckydog_cross_ack_time"));
                    jSONObject.put("luckydog_cross_reack_install", concurrentHashMapLIZ.get("luckydog_cross_reack_install"));
                    jSONObject.put("luckydog_from_aid", concurrentHashMapLIZ.get("luckydog_from_aid"));
                    LuckyDogAppLog.onAppLogEvent("luckydog_optimize_activation", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.xb.luc13", "rjsbp", "org/json/JSONException", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckydogOptimizeActivation", e.getLocalizedMessage());
                }
            }
        };
    }
}

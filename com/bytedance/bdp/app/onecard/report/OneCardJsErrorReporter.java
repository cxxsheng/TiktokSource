package com.bytedance.bdp.app.onecard.report;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OneCardJsErrorReporter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(185));

    public static void LIZ(Context context, String str, String str2, String str3) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                BdpLogger.d("OneCardJsReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                try {
                    Object objOpt = jSONObject.opt("error");
                    if (objOpt == null) {
                        objOpt = new JSONObject();
                    } else if (objOpt instanceof String) {
                        try {
                            objOpt = new JSONObject((String) objOpt);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.rep1.OneCardJsErrorReporter", "mod3job", "org/json/JSONException", ProfileManager.VERSION);
                            objOpt = null;
                        }
                    }
                    if (objOpt instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) objOpt;
                        jSONObject2.put("bid", "onecard_core");
                        jSONObject2.put("context", "{}");
                        jSONObject2.put("ev_type", "jserr");
                        jSONObject2.put("hostname", "");
                        String strOptString = jSONObject2.optString("pid");
                        if (strOptString == null || strOptString.length() == 0) {
                            jSONObject2.put("pid", "INTERNAL_ERROR");
                        }
                        jSONObject2.put("protocol", "file://");
                        jSONObject2.put("sample_rate", ProfileManager.VERSION);
                        Lazy lazy = LIZ;
                        BdpInfoService bdpHostService = (BdpInfoService) lazy.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(bdpHostService, "bdpHostService");
                        jSONObject2.put("slardar_web_id", bdpHostService.getHostInfo().getDeviceId(""));
                        try {
                            jSONObject2.put("timestamp", System.currentTimeMillis());
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("sentry");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                                jSONObject2.put("sentry", jSONObjectOptJSONObject);
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("tags");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                                jSONObjectOptJSONObject.put("tags", jSONObjectOptJSONObject2);
                                jSONObjectOptJSONObject2.put("jscrash", true);
                            }
                            jSONObjectOptJSONObject2.put("app_type", "card");
                            BdpInfoService bdpHostService2 = (BdpInfoService) lazy.getValue();
                            Intrinsics.checkExpressionValueIsNotNull(bdpHostService2, "bdpHostService");
                            jSONObjectOptJSONObject2.put("did", bdpHostService2.getHostInfo().getDeviceId(""));
                            BdpInfoService bdpHostService3 = (BdpInfoService) lazy.getValue();
                            Intrinsics.checkExpressionValueIsNotNull(bdpHostService3, "bdpHostService");
                            BdpHostInfo hostInfo = bdpHostService3.getHostInfo();
                            Intrinsics.checkExpressionValueIsNotNull(hostInfo, "bdpHostService.hostInfo");
                            jSONObjectOptJSONObject2.put("aid", hostInfo.getAppId());
                            BdpInfoService bdpHostService4 = (BdpInfoService) lazy.getValue();
                            Intrinsics.checkExpressionValueIsNotNull(bdpHostService4, "bdpHostService");
                            BdpHostInfo hostInfo2 = bdpHostService4.getHostInfo();
                            Intrinsics.checkExpressionValueIsNotNull(hostInfo2, "bdpHostService.hostInfo");
                            jSONObjectOptJSONObject2.put("app_name", hostInfo2.getAppName());
                            jSONObjectOptJSONObject2.put("group_id", str2);
                            jSONObjectOptJSONObject2.put("card_id", str3);
                            jSONObjectOptJSONObject2.put("system", "android");
                            JSONObject jSONObject3 = (JSONObject) objOpt;
                            if (jSONObject3 != null && context != null) {
                                if (TextUtils.isEmpty("https://i.snssdk.com/log/sentry/v2/api/slardar/main/")) {
                                    BdpLogger.w("OneCardJsReporter", "js report url not set");
                                    return;
                                }
                                try {
                                    ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).postJSON(context, "https://i.snssdk.com/log/sentry/v2/api/slardar/main/", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("Content-Type", "application/json"), TuplesKt.to("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_14_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/75.0.3770.100 Safari/537.36")), jSONObject3, new BdpResponseListener() { // from class: X.12Kv
                                        @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener
                                        public final void onResponse(BdpResponse bdpResponse) {
                                            String message;
                                            Object[] objArr = new Object[1];
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("resp: ");
                                            if (bdpResponse != null) {
                                                message = bdpResponse.getMessage();
                                            } else {
                                                message = null;
                                            }
                                            sb.append(message);
                                            objArr[0] = StringBuilderCache.release(sb);
                                            BdpLogger.e("OneCardJsReporter", objArr);
                                        }
                                    }, BdpRequest.FromSource.empty, (SchemaInfo) null);
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.bd.ap.one1.rep1.OneCardJsErrorReporter", "sendtser1", "java/io/IOException", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("e: ");
                                    sb.append(e2);
                                    BdpLogger.e("OneCardJsReporter", StringBuilderCache.release(sb));
                                }
                            }
                        } catch (JSONException e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.one1.rep1.OneCardJsErrorReporter", "mod3job", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                } catch (JSONException e4) {
                    e = e4;
                }
            } catch (JSONException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.bd.ap.one1.rep1.OneCardJsErrorReporter", "pajob", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}

package com.bytedance.bdp.appbase.network;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BdpNetRespFilter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(193));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(188));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(189));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(192));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(191));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(187));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(194));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(195));

    public static JSONObject LIZIZ() {
        return (JSONObject) LIZ.getValue();
    }

    public static int LIZJ() {
        return ((Number) LJIIIIZZ.getValue()).intValue();
    }

    public static int LIZLLL(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "response.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                int length = ((JSONArray) LJI.getValue()).length();
                for (int i = 0; i < length; i++) {
                    String codeKey = ((JSONArray) LJI.getValue()).optString(i);
                    if (!Intrinsics.areEqual(codeKey, "")) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        Intrinsics.checkNotNullExpressionValue(codeKey, "codeKey");
                        if (StringsKt__StringsKt.contains((CharSequence) key, (CharSequence) codeKey, true)) {
                            Object objOpt = jSONObject.opt(key);
                            if ((objOpt instanceof Integer) && objOpt != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("hit code_key: ");
                                sb.append(codeKey);
                                BdpLogger.i("BdpNetRespFilter", StringBuilderCache.release(sb));
                                return jSONObject.optInt(key, 0);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public static JSONObject LIZ(BdpFromSource from, String str, String str2, int i, BdpResponseBody bdpResponseBody) {
        boolean z;
        boolean z2;
        String str3;
        String strSubstring = str2;
        String strSubstring2 = str;
        Intrinsics.checkNotNullParameter(from, "from");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_abnormal_response", 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.bdp42", "afie1whhitnet1filrul1", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("BdpNetRespFilter", e.getMessage());
        }
        if (((Boolean) LIZIZ.getValue()).booleanValue() && ((from == BdpFromSource.cp || from == BdpFromSource.download_cp || from == BdpFromSource.upload_cp) && bdpResponseBody != null && bdpResponseBody.isReadFinished() && bdpResponseBody.stringBody().length() <= ((Number) LJFF.getValue()).intValue() && ((JSONArray) LIZLLL.getValue()).length() != 0)) {
            if (i >= 200 && i < 300) {
                if (strSubstring2 != null && StringsKt__StringsJVMKt.endsWith$default(strSubstring2, "/", false, 2, null)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                }
                if (strSubstring != null && StringsKt__StringsJVMKt.startsWith$default(strSubstring, "/", false, 2, null)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    strSubstring = strSubstring.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                if (strSubstring2 != null && strSubstring != null) {
                    str3 = strSubstring2 + '/' + strSubstring;
                } else {
                    str3 = null;
                }
                int length = ((JSONArray) LJ.getValue()).length();
                for (int i2 = 0; i2 < length; i2++) {
                    String ignoreUrl = ((JSONArray) LJ.getValue()).optString(i2);
                    Intrinsics.checkNotNullExpressionValue(ignoreUrl, "ignoreUrl");
                    if (StringsKt__StringsJVMKt.startsWith$default(ignoreUrl, "http", false, 2, null)) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ignoreUrl, new String[]{"://"}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() > 1) {
                            ignoreUrl = (String) listSplit$default.get(1);
                        }
                    }
                    if (ignoreUrl.equals(strSubstring2) || ignoreUrl.equals(str3)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hit ignored list, url = ");
                        sb.append(ignoreUrl);
                        BdpLogger.d("BdpNetRespFilter", StringBuilderCache.release(sb));
                        return jSONObject;
                    }
                }
                int length2 = ((JSONArray) LIZLLL.getValue()).length();
                for (int i3 = 0; i3 < length2; i3++) {
                    String word = ((JSONArray) LIZLLL.getValue()).optString(i3);
                    if (!Intrinsics.areEqual(word, "")) {
                        String strStringBody = bdpResponseBody.stringBody();
                        Intrinsics.checkNotNullExpressionValue(word, "word");
                        if (StringsKt__StringsKt.contains((CharSequence) strStringBody, (CharSequence) word, true)) {
                            try {
                                jSONObject.put("is_abnormal_response", 1);
                                jSONObject.put("business_code", LIZLLL(bdpResponseBody.jsonBody()));
                                if (((Boolean) LIZJ.getValue()).booleanValue()) {
                                    jSONObject.put("response_json", bdpResponseBody.stringBody());
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.app.n.bdp42", "afie1whhitnet1filrul1", "org/json/JSONException", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[response abnormal] ");
                                sb2.append(e2.getMessage());
                                BdpLogger.e("BdpNetRespFilter", StringBuilderCache.release(sb2));
                            }
                            BdpLogger.i("BdpNetRespFilter", "hit keyword: " + word);
                        }
                    }
                }
                return jSONObject;
            }
            try {
                jSONObject.put("response_json", bdpResponseBody.stringBody());
                return jSONObject;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.app.n.bdp42", "afie1whhitnet1filrul1", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[code abnormal] ");
                sb3.append(e3.getMessage());
                BdpLogger.e("BdpNetRespFilter", StringBuilderCache.release(sb3));
            }
        }
        return jSONObject;
    }
}

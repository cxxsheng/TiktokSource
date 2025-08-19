package com.bytedance.router.dynamic;

import O.O;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.util.Logger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class RouterConfig {
    public Map<String, String> mIncMapping = Collections.emptyMap();
    public Map<String, String> mRewriteMapping = Collections.emptyMap();
    public String mTag;

    public Map<String, String> getIncMapping() {
        return this.mIncMapping;
    }

    public Map<String, String> getRewriteMapping() {
        return this.mRewriteMapping;
    }

    public String toString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", this.mTag);
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry<String, String> entry : this.mIncMapping.entrySet()) {
                new StringBuilder();
                jSONArray.put(O.C(entry.getKey(), Constants.ACCEPT_TIME_SEPARATOR_SP, entry.getValue()));
            }
            jSONObject.put("incMapping", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (Map.Entry<String, String> entry2 : this.mRewriteMapping.entrySet()) {
                new StringBuilder();
                jSONArray2.put(O.C(entry2.getKey(), Constants.ACCEPT_TIME_SEPARATOR_SP, entry2.getValue()));
            }
            jSONObject.put("rewriteMapping", jSONArray2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.dy.RouterConfig", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static RouterConfig load(String str) {
        return parse(str);
    }

    public RouterConfig(String str) {
        this.mTag = "";
        this.mTag = str;
    }

    public void setIncMapping(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            this.mIncMapping = map;
        } else {
            this.mIncMapping = Collections.emptyMap();
        }
    }

    public void setRewriteMapping(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            this.mRewriteMapping = map;
        } else {
            this.mRewriteMapping = Collections.emptyMap();
        }
    }

    public static RouterConfig parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            RouterConfig routerConfig = new RouterConfig(jSONObject.optString("tag"));
            routerConfig.setIncMapping(parseJsonArray(jSONObject.optJSONArray("incMapping")));
            routerConfig.setRewriteMapping(parseJsonArray(jSONObject.optJSONArray("rewriteMapping")));
            return routerConfig;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.dy.RouterConfig", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.e(O.C("DynamicMapping#load failed: ", str));
            return null;
        }
    }

    public static Map<String, String> parseJsonArray(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length != 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DynamicMapping#parseJsonArray illegal schema mapping: ");
                        sb.append(strOptString);
                        Logger.e(StringBuilderCache.release(sb));
                    } else {
                        String str = strArrSplit[0];
                        if (str != null && strArrSplit[1] != null) {
                            strArrSplit[0] = str.trim();
                            strArrSplit[1] = strArrSplit[1].trim();
                            if (!TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                                map.put(strArrSplit[0], strArrSplit[1]);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("DynamicMapping#parseJsonArray illegal schema mapping empty: ");
                                sb2.append(strOptString);
                                Logger.e(StringBuilderCache.release(sb2));
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DynamicMapping#parseJsonArray illegal schema mapping(null): ");
                            sb3.append(strOptString);
                            Logger.e(StringBuilderCache.release(sb3));
                        }
                    }
                }
            }
            return map;
        }
        return null;
    }

    public static boolean isExpired(Context context, RouterConfig routerConfig) {
        String str = "";
        if (context == null || routerConfig == null) {
            return true;
        }
        try {
            str = "" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 128).versionCode;
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData;
            if (bundle != null) {
                str = str + "_" + String.valueOf(bundle.getInt("UPDATE_VERSION_CODE"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.dy.RouterConfig", "isexp1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (TextUtils.isEmpty(str) || !str.equals(routerConfig.mTag)) {
            return true;
        }
        return false;
    }
}

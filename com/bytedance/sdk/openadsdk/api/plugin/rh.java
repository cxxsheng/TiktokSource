package com.bytedance.sdk.openadsdk.api.plugin;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.api.plugin.c;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class rh {
    public static SharedPreferences z;
    public static ScheduledExecutorService fo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor(new c.fo("tt_pangle_thread_pl_report"));
    public static final List<Pair<String, JSONObject>> b = new ArrayList();
    public static final Map<String, String> yv = new HashMap();
    public static volatile boolean rh = false;

    public static Map<String, String> fo() {
        return yv;
    }

    public static void yv() {
        if (!rh) {
            try {
                rh = true;
                fo.shutdown();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.rh", "yv", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void yv(final Bundle bundle) {
        if (!rh) {
            fo.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.rh.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    JSONObject jSONObject;
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        return;
                    }
                    try {
                        String string = bundle2.getString("event_name");
                        String string2 = bundle.getString("event_extra");
                        if (TextUtils.isEmpty(string2)) {
                            jSONObject = new JSONObject();
                        } else {
                            jSONObject = new JSONObject(string2);
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(rh.dz(string, jSONObject));
                        rh.z(arrayList);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void yv(Context context) {
        z = KevaSpAopHook.getSharedPreferences(context, "tt_sdk_settings_other", 0);
    }

    public static void yv(final List<JSONObject> list) {
        if (!rh) {
            if (list != null && list.isEmpty() && b.isEmpty()) {
                return;
            }
            fo.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.rh.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    rh.z(list);
                }
            });
        }
    }

    public static void z(List<JSONObject> list) throws Throwable {
        if (list == null) {
            return;
        }
        SharedPreferences sharedPreferences = z;
        String string = "api-access.pangolin-sdk-toutiao.com";
        if (sharedPreferences != null) {
            string = sharedPreferences.getString("url_alog", "api-access.pangolin-sdk-toutiao.com");
        }
        String str = String.format("https://%s%s", string, "/api/ad/union/sdk/stats/batch/");
        JSONObject jSONObject = new JSONObject();
        try {
            List<Pair<String, JSONObject>> list2 = b;
            if (list2.size() > 0) {
                Iterator<Pair<String, JSONObject>> it = list2.iterator();
                while (it.hasNext()) {
                    Pair<String, JSONObject> next = it.next();
                    list.add(dz((String) next.first, (JSONObject) next.second));
                    it.remove();
                }
            }
            jSONObject.put("stats_list", new JSONArray((Collection) list));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh", "z", "org/json/JSONException", ProfileManager.VERSION);
        }
        com.bytedance.sdk.openadsdk.api.plugin.yv.z.yv().yv(true, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(com.bytedance.sdk.openadsdk.api.plugin.fo.fo.yv(jSONObject)).getBytes());
    }

    public static void yv(AdConfig adConfig) {
        if (adConfig == null) {
            return;
        }
        Map<String, String> map = yv;
        map.put("appid", adConfig.getAppId());
        Object extra = adConfig.getExtra("plugin_update_conf");
        if (extra instanceof Integer) {
            String string = ((Integer) extra).toString();
            if (string == null) {
                string = "2";
            }
            map.put("plugin_update_conf", string);
        }
        TTCustomController customController = adConfig.getCustomController();
        if (customController != null) {
            try {
                map.put("oaid", customController.getDevOaid());
                map.put("imei", customController.getDevImei());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh", "yv", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void fo(final String str, final JSONObject jSONObject) {
        if (!rh) {
            fo.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.rh.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rh.dz(str, jSONObject));
                    rh.z(arrayList);
                }
            });
        }
    }

    public static void z(String str, JSONObject jSONObject) {
        b.add(new Pair<>(str, jSONObject));
    }

    public static void rh(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("action", 1);
            bundle.putString("event_name", str);
            bundle.putString("event_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            adManager.getExtra(Bundle.class, bundle);
            return;
        }
        fo(str, jSONObject);
    }

    public static JSONObject dz(String str, JSONObject jSONObject) throws JSONException {
        String str2 = BuildConfig.VERSION_NAME;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("support_abi", Arrays.toString(Build.SUPPORTED_ABIS));
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            String strYv = aq.yv("com.byted.pangle");
            if (!TextUtils.isEmpty(strYv)) {
                str2 = strYv;
            }
            jSONObject2.put("plugin_version", str2);
            jSONObject2.put("timestamp", System.currentTimeMillis() / 1000);
            jSONObject2.put("is_plugin", true);
            Map<String, String> map = yv;
            jSONObject.put("appid", map.get("appid"));
            jSONObject2.put("event_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            jSONObject2.put("type", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("model", Build.MODEL);
            jSONObject3.put("vendor", Build.MANUFACTURER);
            jSONObject3.put("imei", map.get("imei"));
            jSONObject3.put("oaid", map.get("oaid"));
            jSONObject2.put("device_info", jSONObject3);
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh", "dz", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject2;
        }
    }

    public static void yv(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zeus_");
        sb.append(str);
        rh(StringBuilderCache.release(sb), jSONObject);
    }

    public static final void fo(int i, String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("duration", Long.valueOf(j));
            jSONObject.putOpt("code", Integer.valueOf(i));
            jSONObject.putOpt("message", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh", "fo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        fo("plugin_load_failed", jSONObject);
    }

    public static final void yv(int i, String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("duration", Long.valueOf(j));
            jSONObject.putOpt("code", Integer.valueOf(i));
            jSONObject.putOpt("message", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.rh", "yv", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        rh("plugin_load_failed", jSONObject);
    }
}

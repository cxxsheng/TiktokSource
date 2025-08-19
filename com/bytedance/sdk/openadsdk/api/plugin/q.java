package com.bytedance.sdk.openadsdk.api.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class q implements Runnable {
    public CallbackRunnable _d_p;
    public final Map<String, String> b = rh.fo();
    public String fo;
    public final Context yv;
    public String z;

    public void yv() {
        if (!com.bytedance.sdk.openadsdk.api.plugin.fo.b.yv(this.yv)) {
            return;
        }
        run();
    }

    private String b() {
        Context context;
        if (TextUtils.isEmpty(this.fo) && (context = this.yv) != null) {
            try {
                this.z = context.getPackageName();
                this.fo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.yv.getPackageManager(), this.z, 0).versionName;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.q", "b", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return this.fo;
    }

    private JSONObject z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Constants.APP_ID, this.b.get("appid"));
        jSONObject2.put("plugin_version", BuildConfig.VERSION_NAME);
        jSONObject2.put("sdk_version", BuildConfig.VERSION_NAME);
        jSONObject2.put("plugin_update_network", "2");
        jSONObject.put("com.byted.pangle", jSONObject2);
        return jSONObject;
    }

    public static final class yv {
        public int aq;
        public String b;
        public String c;
        public int dz;
        public int fo;
        public int q;
        public String rh;
        public boolean xu;
        public String yv;
        public String z;

        public String toString() {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put(Constants.PACKAGE_NAME, this.yv).put("version_code", this.fo).put("sign", this.b).put("max_version", this.q).put("min_version", this.dz).put("is_revert", this.xu).put("md5", this.rh).put("plugin_file", this.c));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.q$yv", "tstr", "org/json/JSONException", ProfileManager.VERSION);
                return "";
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String strYv = com.bytedance.sdk.openadsdk.api.plugin.yv.z.yv().yv(true, "https://api-access.pangolin-sdk-toutiao.com/api/ad/union/sdk/settings/plugins", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(com.bytedance.sdk.openadsdk.api.plugin.fo.fo.yv(fo())).getBytes());
        if (strYv == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strYv);
            if (jSONObject.optInt("cypher") == 3) {
                String strFo = com.bytedance.sdk.openadsdk.api.plugin.fo.fo.fo(jSONObject.optString("message"));
                if (!TextUtils.isEmpty(strFo)) {
                    fo.yv(this.yv).yv(yv(new JSONObject(strFo).optJSONArray("plugins")));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.q", "ru", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    private JSONObject fo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("conn_type", com.bytedance.sdk.openadsdk.api.plugin.fo.b.fo(this.yv));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("plugin_version", BuildConfig.VERSION_NAME);
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, b());
            jSONObject.put(Constants.PACKAGE_NAME, this.z);
            jSONObject.put("vendor", Build.MANUFACTURER);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String str = this.b.get("appid");
            jSONObject.put("ts", jCurrentTimeMillis);
            jSONObject.put(Constants.APP_ID, str);
            String strConcat = "";
            if (str != null) {
                strConcat = str.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.api.plugin.fo.z.yv(strConcat));
            jSONObject.put("channel", "internal");
            jSONObject.put("imei", this.b.get("imei"));
            jSONObject.put("source", 0);
            jSONObject.put("device_abi", Build.SUPPORTED_ABIS[0]);
            jSONObject.put("plugins", z());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.q", "fo", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public q(Context context) {
        this.yv = context;
    }

    private int yv(String str) throws NumberFormatException {
        int i = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            i = Integer.parseInt(str.replace(".", ""));
            return i;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.q", "yv", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return i;
        }
    }

    private List<yv> yv(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                yv yvVar = new yv();
                yvVar.yv = jSONObjectOptJSONObject.optString(Constants.PACKAGE_NAME);
                yvVar.fo = jSONObjectOptJSONObject.optInt("version_code");
                yvVar.z = jSONObjectOptJSONObject.optString("download_url");
                yvVar.b = jSONObjectOptJSONObject.optString("sign");
                yvVar.dz = yv(jSONObjectOptJSONObject.optString("min_version"));
                yvVar.q = yv(jSONObjectOptJSONObject.optString("max_version"));
                yvVar.aq = jSONObjectOptJSONObject.optInt("plugin_update_network");
                arrayList.add(yvVar);
            }
        }
        return arrayList;
    }
}

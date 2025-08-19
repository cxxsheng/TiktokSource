package com.bytedance.android.livesdkapi.util;

import android.content.Context;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class FrescoHostConfigUtil {
    public static String[] allowDomains(Context context) {
        if (context == null) {
            return null;
        }
        String string = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getString("live_fresco_config_key", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(string).optJSONArray("allowDomains");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    String[] strArr = new String[length];
                    for (int i = 0; i < length; i++) {
                        strArr[i] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    }
                    return strArr;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.fre21", "alldom1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static boolean enable(Context context) {
        if (context == null) {
            return false;
        }
        if (context.getApplicationInfo().targetSdkVersion == 26 && context.getSystemService(StorageManager.class) == null) {
            return false;
        }
        String string = KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getString("live_fresco_config_key", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                return new JSONObject(string).optBoolean("enable", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.fre21", "ena", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}

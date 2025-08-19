package com.ss.android.ugc.aweme.setting;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes13.dex */
public class ShareSettingSp {
    public static SharedPreferences sSharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "share_setting_preference", 0);

    public static String getString() {
        return sSharedPreferences.getString("share_setting_key", "");
    }

    public static boolean hasSetting() {
        return sSharedPreferences.getBoolean("key_has_setting", false);
    }

    public static void putString(String str) {
        sSharedPreferences.edit().putString("share_setting_key", str).commit();
        sSharedPreferences.edit().putBoolean("key_has_setting", !TextUtils.isEmpty(str)).commit();
    }

    public static Boolean getBoolean(String str, Boolean bool) {
        return Boolean.valueOf(sSharedPreferences.getBoolean(str, bool.booleanValue()));
    }

    public static void putBoolean(String str, Boolean bool) {
        sSharedPreferences.edit().putBoolean(str, bool.booleanValue()).commit();
    }
}

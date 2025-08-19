package com.bytedance.bdlocation.store;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.utils.BDLocationProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public enum ProcessScopedLocationCache {
    LAST_INFO_REQUEST_KEY_PARAMS_JSON_STR("last_info_request_key_params_json_str");

    public static volatile SharedPreferences SHARED_PREFERENCES = null;
    public final String mKey;

    public static SharedPreferences getSharedPreferencesOfCurrentProcess(Context context) {
        if (SHARED_PREFERENCES == null) {
            synchronized (ProcessScopedLocationCache.class) {
                if (SHARED_PREFERENCES == null) {
                    if (context == null) {
                        return null;
                    }
                    String currentProcessName = BDLocationProcessUtils.getCurrentProcessName(context);
                    if (currentProcessName == null) {
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PROCESS_SCOPED_LOCATION_CACHE_");
                    sb.append(currentProcessName);
                    SHARED_PREFERENCES = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Successfully created SharedPreferences: PROCESS_SCOPED_LOCATION_CACHE_");
                    sb2.append(currentProcessName);
                    Logger.i(StringBuilderCache.release(sb2));
                }
            }
        }
        return SHARED_PREFERENCES;
    }

    public String getString(Context context, String str) {
        SharedPreferences sharedPreferencesOfCurrentProcess = getSharedPreferencesOfCurrentProcess(context);
        if (sharedPreferencesOfCurrentProcess == null) {
            return str;
        }
        return sharedPreferencesOfCurrentProcess.getString(this.mKey, str);
    }

    public void applyString(Context context, String str) {
        SharedPreferences sharedPreferencesOfCurrentProcess = getSharedPreferencesOfCurrentProcess(context);
        if (sharedPreferencesOfCurrentProcess == null) {
            return;
        }
        sharedPreferencesOfCurrentProcess.edit().putString(this.mKey, str).apply();
    }

    ProcessScopedLocationCache(String str) {
        this.mKey = str;
    }
}

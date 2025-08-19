package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.PushService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class e {
    public Context d;
    public SharedPreferences e;
    public Object f;

    public static class a {
        public static e a = new e();
    }

    public e() {
        this.f = new Object();
        Context context = PushService.getInstance().getContext();
        if (context != null) {
            this.d = a(context);
        }
        Context context2 = this.d;
        if (context2 != null) {
            this.e = KevaSpAopHook.getSharedPreferences(context2, "shared_msg_sdk", 0);
        }
    }

    private Context a(Context context) {
        boolean zA = com.heytap.mcssdk.utils.a.a();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fbeVersion is ");
        sb.append(zA);
        d.b(StringBuilderCache.release(sb));
        return (!zA || Build.VERSION.SDK_INT < 24) ? context.getApplicationContext() : context.createDeviceProtectedStorageContext();
    }

    public static e c() {
        return a.a;
    }

    private SharedPreferences d() {
        Context context;
        SharedPreferences sharedPreferences = this.e;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        synchronized (this.f) {
            SharedPreferences sharedPreferences2 = this.e;
            if (sharedPreferences2 != null || (context = this.d) == null) {
                return sharedPreferences2;
            }
            SharedPreferences sharedPreferences3 = KevaSpAopHook.getSharedPreferences(context, "shared_msg_sdk", 0);
            this.e = sharedPreferences3;
            return sharedPreferences3;
        }
    }

    public void a(String str) {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putString("decryptTag", str).commit();
        }
    }

    public void a(boolean z) {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            sharedPreferencesD.edit().putBoolean("hasDefaultChannelCreated", z).commit();
        }
    }

    public boolean a() {
        SharedPreferences sharedPreferencesD = d();
        if (sharedPreferencesD != null) {
            return sharedPreferencesD.getBoolean("hasDefaultChannelCreated", false);
        }
        return false;
    }

    public String b() {
        SharedPreferences sharedPreferencesD = d();
        return sharedPreferencesD != null ? sharedPreferencesD.getString("decryptTag", "DES") : "DES";
    }
}

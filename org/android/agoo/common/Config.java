package org.android.agoo.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.taobao.accs.utl.ALog;

/* loaded from: classes3.dex */
public class Config {
    public static String a = "default";
    public static String b;
    public static String c;
    public static String d;

    public static String a() {
        return a;
    }

    public static int e(Context context) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getInt("agoo_UnReport_times", 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean c(Context context) {
        try {
            if (KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getInt("agoo_UnReport_times", 0) <= 0) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void d(Context context) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).edit();
            editorEdit.putInt("agoo_UnReport_times", 0);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String a(Context context) {
        String string = b;
        try {
            string = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getString("agoo_app_key", b);
        } catch (Throwable th) {
            ALog.e("Config", "getAgooAppKey", th, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.e("Config", "getAgooAppKey null!!", new Object[0]);
        }
        ALog.d("Config", "getAgooAppKey", "appkey", string);
        return string;
    }

    public static String b(Context context) {
        String string = c;
        try {
            string = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getString("agoo_secret", c);
        } catch (Throwable th) {
            ALog.e("Config", "getAgooMessageSecret", th, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            ALog.e("Config", "getAgooMessageSecret null!!", new Object[0]);
        }
        ALog.d("Config", "getAgooMessageSecret", "secret", string);
        return string;
    }

    public static String f(Context context) {
        String string = d;
        try {
            string = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getString("deviceId", d);
        } catch (Throwable th) {
            ALog.e("Config", "getDeviceToken", th, new Object[0]);
        }
        ALog.i("Config", "getDeviceToken", "token", string);
        return string;
    }

    public static void a(Context context, long j) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).edit();
            editorEdit.putLong("agoo_clear_time", j);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void setAgooAppKey(Context context, String str) {
        try {
        } catch (Throwable th) {
            ALog.e("Config", "setAgooAppKey", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.e("Config", "setAgooAppKey appkey null", new Object[0]);
            return;
        }
        b = str;
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).edit();
        editorEdit.putString("agoo_app_key", str);
        editorEdit.apply();
        ALog.d("Config", "setAgooAppKey", "appkey", str);
    }

    public static void a(Context context, String str) {
        try {
        } catch (Throwable th) {
            ALog.e("Config", "setAgooMessageSecret", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.e("Config", "setAgooMessageSecret secret null", new Object[0]);
            return;
        }
        c = str;
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).edit();
        editorEdit.putString("agoo_secret", c);
        editorEdit.apply();
        ALog.d("Config", "setAgooMessageSecret", "secret", str);
    }

    public static boolean b(Context context, long j) {
        boolean z;
        try {
            long j2 = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).getLong("agoo_clear_time", 0L);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now=");
            sb.append(j);
            sb.append(",now - lastTime=");
            long j3 = j - j2;
            sb.append(j3);
            sb.append(",istrue=");
            if (j3 > 86400000) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ALog.d("isClearTime", StringBuilderCache.release(sb), new Object[0]);
            if (j == 0 || j3 <= 86400000) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(Context context, int i) {
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("agoo_UnReport_times", sharedPreferences.getInt("agoo_UnReport_times", 0) + i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context, String str) {
        ALog.i("Config", "setDeviceToken", "token", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        d = str;
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "Agoo_AppStore", 4).edit();
            editorEdit.putString("deviceId", str);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.e("Config", "setDeviceToken", th, new Object[0]);
        }
    }
}

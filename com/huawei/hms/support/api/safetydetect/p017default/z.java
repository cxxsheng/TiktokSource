package com.huawei.hms.support.api.safetydetect.p017default;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes52.dex */
public class z {
    public final SharedPreferences a;

    public z(Context context) {
        this.a = KevaSpAopHook.getSharedPreferences(Build.VERSION.SDK_INT >= 24 ? context.createDeviceProtectedStorageContext() : context.getApplicationContext(), "safetydetect.token", 0);
    }

    public static z a(Context context) {
        return new z(context);
    }

    public String a(String str) {
        String string = this.a.getString(str, null);
        return TextUtils.isEmpty(string) ? "" : string;
    }

    public void a(String str, String str2) {
        this.a.edit().putString(str, str2).apply();
    }
}

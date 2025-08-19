package com.huawei.updatesdk.service.a;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class b {
    public SharedPreferences a;

    public b(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public static b a(String str, Context context) {
        SharedPreferences sharedPreferences;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                context = context.createDeviceProtectedStorageContext();
            }
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
        } catch (Exception unused) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("SharedPreferencesWrapper", "getSharedPreference error");
            sharedPreferences = null;
        }
        return new b(sharedPreferences);
    }

    public void a(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.remove(str);
            editorEdit.commit();
        } catch (Exception unused) {
            com.huawei.updatesdk.a.a.b.a.a.a.d("SharedPreferencesWrapper", O.C("remove error!!key:", str));
        }
    }

    public void a(String str, long j) {
        try {
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putLong(str, j);
            editorEdit.commit();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putLong error!!key:");
            sb.append(str);
            com.huawei.updatesdk.a.a.b.a.a.a.a("SharedPreferencesWrapper", StringBuilderCache.release(sb), e);
        }
    }

    public void a(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putString error!!key:");
            sb.append(str);
            com.huawei.updatesdk.a.a.b.a.a.a.a("SharedPreferencesWrapper", StringBuilderCache.release(sb), e);
        }
    }

    public long b(String str, long j) {
        try {
            return this.a.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    public String b(String str, String str2) {
        try {
            return this.a.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}

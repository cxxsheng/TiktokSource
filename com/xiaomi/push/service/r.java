package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class r {
    public static r a;

    /* renamed from: a, reason: collision with other field name */
    public Context f1105a;

    /* renamed from: a, reason: collision with other field name */
    public List<String> f1106a = new ArrayList();
    public final List<String> b = new ArrayList();
    public final List<String> c = new ArrayList();

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1824a(String str) {
        boolean zContains;
        synchronized (this.f1106a) {
            zContains = this.f1106a.contains(str);
        }
        return zContains;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1825b(String str) {
        boolean zContains;
        synchronized (this.b) {
            zContains = this.b.contains(str);
        }
        return zContains;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1826c(String str) {
        boolean zContains;
        synchronized (this.c) {
            zContains = this.c.contains(str);
        }
        return zContains;
    }

    public static r a(Context context) {
        if (a == null) {
            a = new r(context);
        }
        return a;
    }

    public void a(String str) {
        synchronized (this.f1106a) {
            if (!this.f1106a.contains(str)) {
                this.f1106a.add(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.ba.a(this.f1106a, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void b(String str) {
        synchronized (this.b) {
            if (!this.b.contains(str)) {
                this.b.add(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.ba.a(this.b, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void c(String str) {
        synchronized (this.c) {
            if (!this.c.contains(str)) {
                this.c.add(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.ba.a(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void d(String str) {
        synchronized (this.f1106a) {
            if (this.f1106a.contains(str)) {
                this.f1106a.remove(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.ba.a(this.f1106a, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void e(String str) {
        synchronized (this.b) {
            if (this.b.contains(str)) {
                this.b.remove(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.ba.a(this.b, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void f(String str) {
        synchronized (this.c) {
            if (this.c.contains(str)) {
                this.c.remove(str);
                KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.ba.a(this.c, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public r(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f1105a = applicationContext;
        if (applicationContext == null) {
            this.f1105a = context;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.f1105a, "mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (TextUtils.isEmpty(str)) {
                this.f1106a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!TextUtils.isEmpty(str2)) {
                this.b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!TextUtils.isEmpty(str3)) {
                this.c.add(str3);
            }
        }
    }
}

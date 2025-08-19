package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* loaded from: classes3.dex */
public class ap {
    public static ap a;

    /* renamed from: a, reason: collision with other field name */
    public int f1044a;

    /* renamed from: a, reason: collision with other field name */
    public Context f1045a;

    /* renamed from: a, reason: collision with other method in class */
    public Uri m1779a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1780a() {
        String str = com.xiaomi.push.w.f1139a;
        if (!str.contains("xmsf") && !str.contains("xiaomi") && !str.contains("miui")) {
            return false;
        }
        return true;
    }

    public int a() {
        int i = this.f1044a;
        if (i != 0) {
            return i;
        }
        try {
            this.f1044a = Settings.Global.getInt(this.f1045a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f1044a;
    }

    public ap(Context context) {
        this.f1045a = context.getApplicationContext();
    }

    public static ap a(Context context) {
        if (a == null) {
            a = new ap(context);
        }
        return a;
    }
}

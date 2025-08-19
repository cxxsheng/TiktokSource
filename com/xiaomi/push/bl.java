package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class bl {
    public static volatile bl a;

    /* renamed from: a, reason: collision with other field name */
    public Context f249a;

    public bl(Context context) {
        this.f249a = context;
    }

    public static bl a(Context context) {
        if (a == null) {
            synchronized (bl.class) {
                if (a == null) {
                    a = new bl(context);
                }
            }
        }
        return a;
    }

    public synchronized long a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return KevaSpAopHook.getSharedPreferences(this.f249a, str, 4).getLong(str2, j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1262a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.f249a, str, 4).edit();
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1261a(String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.f249a, str, 4).edit();
        editorEdit.putLong(str2, j);
        editorEdit.commit();
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return KevaSpAopHook.getSharedPreferences(this.f249a, str, 4).getString(str2, str3);
    }
}

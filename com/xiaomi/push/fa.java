package com.xiaomi.push;

import java.util.Map;

/* loaded from: classes3.dex */
public class fa implements Cloneable {
    public static String a = "wcc-ml-test10.bj";
    public static String b;

    /* renamed from: a, reason: collision with other field name */
    public int f542a;

    /* renamed from: a, reason: collision with other field name */
    public fd f543a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f544a = ez.f527a;

    /* renamed from: b, reason: collision with other field name */
    public boolean f545b = true;
    public String c;
    public String d;
    public String e;

    /* renamed from: a, reason: collision with other method in class */
    public byte[] mo1496a() {
        return null;
    }

    public String b() {
        return this.e;
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m1494a() {
        return this.f542a;
    }

    public String c() {
        if (this.d == null) {
            this.d = a();
        }
        return this.d;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1495a() {
        return this.f544a;
    }

    public static final String a() {
        String str = b;
        if (str != null) {
            return str;
        }
        if (w.m1845a()) {
            return "sandbox.xmpush.xiaomi.com";
        }
        if (w.b()) {
            return "10.38.162.35";
        }
        return "app.chat.xiaomi.net";
    }

    public void c(String str) {
        this.d = str;
    }

    public void a(boolean z) {
        this.f544a = z;
    }

    public void b(String str) {
        this.e = str;
    }

    public static final void a(String str) {
        if (w.b()) {
            return;
        }
        b = str;
    }

    public fa(Map<String, Integer> map, int i, String str, fd fdVar) {
        a(map, i, str, fdVar);
    }

    private void a(Map<String, Integer> map, int i, String str, fd fdVar) {
        this.f542a = i;
        this.c = str;
        this.f543a = fdVar;
    }
}

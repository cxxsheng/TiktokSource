package com.xiaomi.push;

/* loaded from: classes3.dex */
public class w {
    public static int a;

    /* renamed from: a, reason: collision with other field name */
    public static final String f1139a;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f1140a;

    public static int a() {
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1845a() {
        if (a == 2) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        if (a == 3) {
            return true;
        }
        return false;
    }

    static {
        String str;
        if (z.a) {
            str = "ONEBOX";
        } else {
            str = "@SHIP.TO.2A2FE0D7@";
        }
        f1139a = str;
        f1140a = false;
        a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            a = 2;
        } else if (str.equalsIgnoreCase("ONEBOX")) {
            a = 3;
        } else {
            a = 1;
        }
    }

    public static void a(int i) {
        a = i;
    }
}

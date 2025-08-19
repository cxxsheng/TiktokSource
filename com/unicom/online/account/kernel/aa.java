package com.unicom.online.account.kernel;

/* loaded from: classes3.dex */
public final class aa {
    public static boolean a;
    public static StringBuilder b = new StringBuilder();
    public static StringBuilder c = new StringBuilder();
    public static int d = 0;

    public static String a(int i) {
        if (a) {
            return (1 == i ? c : b).toString();
        }
        return "setLogEnable(false)";
    }

    public static void a() {
        d = 0;
        c.setLength(0);
        c.append("\n\n********************\n\n\n\n   debug info      \n\n\n\n********************\n\n");
        b.setLength(0);
        b.append("\n\n********************\n\n\n\n   debug info      \n\n\n\n********************\n\n");
    }

    public static void a(String str) {
        b.append(str);
    }

    public static void a(boolean z) {
        a = z;
    }

    public static void b(String str) {
        if (a) {
            e(str);
        }
    }

    public static void c(String str) {
        if (a) {
            e(str);
        }
    }

    public static void d(String str) {
        e(str);
    }

    public static void e(String str) {
        StringBuilder sb = new StringBuilder("【");
        int i = d;
        d = i + 1;
        sb.append(i);
        sb.append("】");
        sb.append(System.currentTimeMillis());
        sb.append("-->\n");
        sb.append(str);
        sb.append("\n\n");
        a(sb.toString());
    }
}

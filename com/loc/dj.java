package com.loc;

/* loaded from: classes41.dex */
public final class dj extends gg {
    public static int a(gf gfVar) {
        return gfVar.b();
    }

    public static int a(gf gfVar, int i, byte b, int i2, int i3) {
        gfVar.b(4);
        c(gfVar, i3);
        b(gfVar, i2);
        a(gfVar, i);
        a(gfVar, b);
        return a(gfVar);
    }

    public static int a(gf gfVar, int[] iArr) {
        gfVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            gfVar.a(iArr[length]);
        }
        return gfVar.a();
    }

    public static void a(gf gfVar, byte b) {
        gfVar.a(1, b);
    }

    public static void a(gf gfVar, int i) {
        gfVar.b(0, i);
    }

    public static int b(gf gfVar, int[] iArr) {
        gfVar.a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            gfVar.a(iArr[length]);
        }
        return gfVar.a();
    }

    public static void b(gf gfVar, int i) {
        gfVar.b(2, i);
    }

    public static void c(gf gfVar, int i) {
        gfVar.b(3, i);
    }
}

package com.loc;

import java.util.List;

/* loaded from: classes41.dex */
public final class da extends cx {
    public static da b = new da();

    public da() {
        super(5120);
    }

    public static String a(String str) {
        return str == null ? "" : str;
    }

    public static da b() {
        return b;
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, List<? extends de> list) {
        byte[] bArrC = null;
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size > 0 && bArr != null) {
                a();
                int iA = dh.a((gf) this.a, bArr);
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    de deVar = list.get(i);
                    iArr[i] = dm.a(this.a, (byte) deVar.a(), dm.a(this.a, deVar.b()));
                }
                this.a.c(dh.a(this.a, iA, bArr2 != null ? dh.b(this.a, bArr2) : 0, dh.a(this.a, iArr)));
                bArrC = this.a.c();
                return bArrC;
            }
        } catch (Throwable th) {
            el.a(th);
        }
        return bArrC;
    }

    public final byte[] c() {
        a();
        try {
            this.a.c(ek.a(this.a, ej.a(), this.a.a(ej.f()), this.a.a(ej.c()), (byte) ej.m(), this.a.a(ej.i()), this.a.a(ej.h()), this.a.a(a(ej.g())), this.a.a(a(ej.j())), ei.a(ej.n()), this.a.a(ej.l()), this.a.a(ej.k()), this.a.a(ej.d()), this.a.a(ej.e())));
            return this.a.c();
        } catch (Exception e) {
            el.a(e);
            return null;
        }
    }
}

package com.loc;

/* loaded from: classes41.dex */
public abstract class ck {
    public ck c;
    public byte[] d;

    public ck() {
    }

    public ck(ck ckVar) {
        this.c = ckVar;
    }

    public final byte[] a() {
        byte[] bArrA = a(this.d);
        ck ckVar = this.c;
        if (ckVar == null) {
            return bArrA;
        }
        ckVar.d = bArrA;
        return ckVar.a();
    }

    public abstract byte[] a(byte[] bArr);

    public void b(byte[] bArr) {
    }
}

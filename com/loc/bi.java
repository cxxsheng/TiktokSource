package com.loc;

/* loaded from: classes41.dex */
public abstract class bi {
    public bi a;

    public bi() {
    }

    public bi(bi biVar) {
        this.a = biVar;
    }

    public abstract byte[] a(byte[] bArr);

    public final byte[] b(byte[] bArr) {
        bi biVar = this.a;
        if (biVar != null) {
            bArr = biVar.b(bArr);
        }
        return a(bArr);
    }
}

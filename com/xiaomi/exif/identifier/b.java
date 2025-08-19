package com.xiaomi.exif.identifier;

/* loaded from: classes41.dex */
public abstract class b {
    public abstract void a(byte[] bArr);

    public abstract byte[] a();

    public abstract byte[] b();

    public abstract byte c();

    public abstract String d();

    public final boolean e() {
        byte[] bArrB;
        byte[] bArrA;
        return (c() < -31 || (bArrB = b()) == null || bArrB.length == 0 || (bArrA = a()) == null || bArrA.length == 0) ? false : true;
    }
}

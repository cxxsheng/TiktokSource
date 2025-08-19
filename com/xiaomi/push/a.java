package com.xiaomi.push;

/* loaded from: classes3.dex */
public final class a {
    public static final a a = new a(new byte[0]);

    /* renamed from: a, reason: collision with other field name */
    public volatile int f184a;

    /* renamed from: a, reason: collision with other field name */
    public final byte[] f185a;

    public int a() {
        return this.f185a.length;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1201a() {
        byte[] bArr = this.f185a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public int hashCode() {
        int length = this.f184a;
        if (length == 0) {
            byte[] bArr = this.f185a;
            length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            if (length == 0) {
                length = 1;
            }
            this.f184a = length;
        }
        return length;
    }

    public a(byte[] bArr) {
        this.f185a = bArr;
    }

    public static a a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        byte[] bArr = this.f185a;
        int length = bArr.length;
        byte[] bArr2 = ((a) obj).f185a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static a a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new a(bArr2);
    }
}

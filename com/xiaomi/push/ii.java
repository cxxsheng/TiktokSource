package com.xiaomi.push;

/* loaded from: classes3.dex */
public final class ii extends ij {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f940a;
    public int b;

    @Override // com.xiaomi.push.ij
    public byte[] a() {
        return this.f940a;
    }

    @Override // com.xiaomi.push.ij
    public int a_() {
        return this.a;
    }

    @Override // com.xiaomi.push.ij
    public int b() {
        return this.b - this.a;
    }

    public void a(byte[] bArr) {
        b(bArr, 0, bArr.length);
    }

    @Override // com.xiaomi.push.ij
    public void a(int i) {
        this.a += i;
    }

    @Override // com.xiaomi.push.ij
    /* renamed from: a */
    public void mo1698a(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    public void b(byte[] bArr, int i, int i2) {
        this.f940a = bArr;
        this.a = i;
        this.b = i + i2;
    }

    @Override // com.xiaomi.push.ij
    public int a(byte[] bArr, int i, int i2) {
        int iB = b();
        if (i2 > iB) {
            i2 = iB;
        }
        if (i2 > 0) {
            System.arraycopy(this.f940a, this.a, bArr, i, i2);
            a(i2);
        }
        return i2;
    }
}

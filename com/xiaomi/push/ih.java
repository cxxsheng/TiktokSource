package com.xiaomi.push;

/* loaded from: classes3.dex */
public class ih extends ij {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public hr f939a;

    public int a() {
        return this.f939a.size();
    }

    public ih(int i) {
        this.f939a = new hr(i);
    }

    @Override // com.xiaomi.push.ij
    /* renamed from: a */
    public void mo1698a(byte[] bArr, int i, int i2) {
        this.f939a.write(bArr, i, i2);
    }

    @Override // com.xiaomi.push.ij
    public int a(byte[] bArr, int i, int i2) {
        byte[] bArrM1674a = this.f939a.m1674a();
        if (i2 > this.f939a.a() - this.a) {
            i2 = this.f939a.a() - this.a;
        }
        if (i2 > 0) {
            System.arraycopy(bArrM1674a, this.a, bArr, i, i2);
            this.a += i2;
        }
        return i2;
    }
}

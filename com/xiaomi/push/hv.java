package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public class hv extends hz {
    public static final ie a = new ie();

    /* renamed from: a, reason: collision with other field name */
    public int f924a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f925a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f926a;
    public boolean b;

    /* renamed from: b, reason: collision with other field name */
    public byte[] f927b;
    public boolean c;

    /* renamed from: c, reason: collision with other field name */
    public byte[] f928c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public byte[] g;
    public byte[] h;

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public void mo1686a() {
    }

    @Override // com.xiaomi.push.hz
    public void a(ie ieVar) {
    }

    @Override // com.xiaomi.push.hz
    public void b() {
    }

    @Override // com.xiaomi.push.hz
    public void d() {
    }

    @Override // com.xiaomi.push.hz
    public void e() {
    }

    @Override // com.xiaomi.push.hz
    public void f() {
    }

    @Override // com.xiaomi.push.hz
    public void g() {
    }

    @Override // com.xiaomi.push.hz
    public void h() {
    }

    @Override // com.xiaomi.push.hz
    public void i() {
    }

    @Override // com.xiaomi.push.hz
    public void j() {
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public ie mo1682a() {
        return a;
    }

    @Override // com.xiaomi.push.hz
    public void a(hw hwVar) {
        a(hwVar.a);
        a(hwVar.f931a);
    }

    @Override // com.xiaomi.push.hz
    public void a(hy hyVar) {
        a(hyVar.a);
        a(hyVar.b);
        mo1687a(hyVar.f933a);
    }

    @Override // com.xiaomi.push.hz
    public void a(hx hxVar) {
        a(hxVar.a);
        mo1687a(hxVar.f932a);
    }

    @Override // com.xiaomi.push.hz
    public void a(long j) {
        byte[] bArr = this.d;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        ((hz) this).a.mo1698a(bArr, 0, 8);
    }

    @Override // com.xiaomi.push.hz
    public void a(String str) throws ht, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo1687a(bytes.length);
            ((hz) this).a.mo1698a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new ht("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.hz
    public void a(ByteBuffer byteBuffer) {
        int iLimit = (byteBuffer.limit() - byteBuffer.position()) - byteBuffer.arrayOffset();
        mo1687a(iLimit);
        ((hz) this).a.mo1698a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public hw mo1678a() {
        byte bA = a();
        return new hw("", bA, bA == 0 ? (short) 0 : mo1685a());
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public hy mo1680a() {
        return new hy(a(), a(), mo1676a());
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1688a() {
        return a() == 1;
    }

    @Override // com.xiaomi.push.hz
    public byte a() throws ht {
        if (((hz) this).a.b() >= 1) {
            byte b = ((hz) this).a.a()[((hz) this).a.a_()];
            ((hz) this).a.a(1);
            return b;
        }
        a(this.e, 0, 1);
        return this.e[0];
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public short mo1685a() throws ht {
        int iA_;
        byte[] bArrA = this.f;
        if (((hz) this).a.b() >= 2) {
            bArrA = ((hz) this).a.a();
            iA_ = ((hz) this).a.a_();
            ((hz) this).a.a(2);
        } else {
            a(this.f, 0, 2);
            iA_ = 0;
        }
        return (short) ((bArrA[iA_ + 1] & 255) | ((bArrA[iA_] & 255) << 8));
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public int mo1676a() throws ht {
        int iA_;
        byte[] bArrA = this.g;
        if (((hz) this).a.b() >= 4) {
            bArrA = ((hz) this).a.a();
            iA_ = ((hz) this).a.a_();
            ((hz) this).a.a(4);
        } else {
            a(this.g, 0, 4);
            iA_ = 0;
        }
        return (bArrA[iA_ + 3] & 255) | ((bArrA[iA_] & 255) << 24) | ((bArrA[iA_ + 1] & 255) << 16) | ((bArrA[iA_ + 2] & 255) << 8);
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public long mo1677a() throws ht {
        int iA_;
        byte[] bArrA = this.h;
        if (((hz) this).a.b() >= 8) {
            bArrA = ((hz) this).a.a();
            iA_ = ((hz) this).a.a_();
            ((hz) this).a.a(8);
        } else {
            a(this.h, 0, 8);
            iA_ = 0;
        }
        return (bArrA[iA_ + 7] & 255) | ((bArrA[iA_] & 255) << 56) | ((bArrA[iA_ + 1] & 255) << 48) | ((bArrA[iA_ + 2] & 255) << 40) | ((bArrA[iA_ + 3] & 255) << 32) | ((bArrA[iA_ + 4] & 255) << 24) | ((bArrA[iA_ + 5] & 255) << 16) | ((bArrA[iA_ + 6] & 255) << 8);
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public String mo1683a() throws ht {
        int iMo1676a = mo1676a();
        if (((hz) this).a.b() >= iMo1676a) {
            try {
                String str = new String(((hz) this).a.a(), ((hz) this).a.a_(), iMo1676a, "UTF-8");
                ((hz) this).a.a(iMo1676a);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new ht("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return a(iMo1676a);
    }

    public String a(int i) throws ht {
        try {
            c(i);
            byte[] bArr = new byte[i];
            ((hz) this).a.b(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new ht("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo1684a() throws ht {
        int iMo1676a = mo1676a();
        c(iMo1676a);
        if (((hz) this).a.b() >= iMo1676a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((hz) this).a.a(), ((hz) this).a.a_(), iMo1676a);
            ((hz) this).a.a(iMo1676a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo1676a];
        ((hz) this).a.b(bArr, 0, iMo1676a);
        return ByteBuffer.wrap(bArr);
    }

    public static class a implements ib {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f929a;
        public boolean b;

        public a() {
            this(false, true);
        }

        @Override // com.xiaomi.push.ib
        public hz a(ij ijVar) {
            hv hvVar = new hv(ijVar, this.f929a, this.b);
            int i = this.a;
            if (i != 0) {
                hvVar.b(i);
            }
            return hvVar;
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f929a = z;
            this.b = z2;
            this.a = i;
        }
    }

    @Override // com.xiaomi.push.hz
    public void c() {
        a((byte) 0);
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public id mo1681a() {
        return new id(a(), mo1676a());
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public hx mo1679a() {
        return new hx(a(), mo1676a());
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public double mo1675a() {
        return Double.longBitsToDouble(mo1677a());
    }

    @Override // com.xiaomi.push.hz
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    public void b(int i) {
        this.f924a = i;
        this.c = true;
    }

    @Override // com.xiaomi.push.hz
    public void a(short s) {
        byte[] bArr = this.f927b;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        ((hz) this).a.mo1698a(bArr, 0, 2);
    }

    @Override // com.xiaomi.push.hz
    /* renamed from: a, reason: collision with other method in class */
    public void mo1687a(int i) {
        byte[] bArr = this.f928c;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        ((hz) this).a.mo1698a(bArr, 0, 4);
    }

    public void c(int i) throws ht {
        if (i >= 0) {
            if (this.c) {
                int i2 = this.f924a - i;
                this.f924a = i2;
                if (i2 < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Message length exceeded: ");
                    sb.append(i);
                    throw new ht(StringBuilderCache.release(sb));
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Negative length: ");
        sb2.append(i);
        throw new ht(StringBuilderCache.release(sb2));
    }

    @Override // com.xiaomi.push.hz
    public void a(byte b) {
        byte[] bArr = this.f926a;
        bArr[0] = b;
        ((hz) this).a.mo1698a(bArr, 0, 1);
    }

    public hv(ij ijVar, boolean z, boolean z2) {
        super(ijVar);
        this.f926a = new byte[1];
        this.f927b = new byte[2];
        this.f928c = new byte[4];
        this.d = new byte[8];
        this.e = new byte[1];
        this.f = new byte[2];
        this.g = new byte[4];
        this.h = new byte[8];
        this.f925a = z;
        this.b = z2;
    }

    private int a(byte[] bArr, int i, int i2) throws ht {
        c(i2);
        return ((hz) this).a.b(bArr, i, i2);
    }
}

package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.InputStream;
import java.util.Vector;

/* loaded from: classes3.dex */
public final class b {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public final InputStream f239a;

    /* renamed from: a, reason: collision with other field name */
    public final byte[] f240a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public static b a(InputStream inputStream) {
        return new b(inputStream);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1244a(int i) throws d {
        int iA = f.a(i);
        if (iA == 0) {
            m1246b();
            return true;
        }
        if (iA == 1) {
            m1250d();
            return true;
        }
        if (iA == 2) {
            c(d());
            return true;
        }
        if (iA == 3) {
            m1241a();
            m1242a(f.a(f.b(i), 4));
            return true;
        }
        if (iA == 4) {
            return false;
        }
        if (iA == 5) {
            e();
            return true;
        }
        throw d.f();
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1240a() throws d {
        int iD = d();
        int i = this.a;
        int i2 = this.c;
        if (iD <= i - i2 && iD > 0) {
            String str = new String(this.f240a, i2, iD, "UTF-8");
            this.c += iD;
            return str;
        }
        return new String(m1245a(iD), "UTF-8");
    }

    public int a(int i) throws d {
        if (i < 0) {
            throw d.b();
        }
        int i2 = i + this.e + this.c;
        int i3 = this.f;
        if (i2 > i3) {
            throw d.a();
        }
        this.f = i2;
        b();
        return i3;
    }

    private boolean a(boolean z) throws d {
        int i = this.c;
        int i2 = this.a;
        if (i < i2) {
            throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
        }
        int i3 = this.e;
        if (i3 + i2 == this.f) {
            if (z) {
                throw d.a();
            }
            return false;
        }
        this.e = i3 + i2;
        this.c = 0;
        InputStream inputStream = this.f239a;
        int i4 = inputStream == null ? -1 : inputStream.read(this.f240a);
        this.a = i4;
        if (i4 == 0 || i4 < -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InputStream#read(byte[]) returned invalid result: ");
            sb.append(this.a);
            sb.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i4 == -1) {
            this.a = 0;
            if (z) {
                throw d.a();
            }
            return false;
        }
        b();
        int i5 = this.e + this.a + this.b;
        if (i5 > this.i || i5 < 0) {
            throw d.h();
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1245a(int i) throws d {
        int i2;
        if (i < 0) {
            throw d.b();
        }
        int i3 = this.e;
        int i4 = this.c;
        int i5 = i3 + i4 + i;
        int i6 = this.f;
        if (i5 > i6) {
            c((i6 - i3) - i4);
            throw d.a();
        }
        int i7 = this.a;
        if (i <= i7 - i4) {
            byte[] bArr = new byte[i];
            System.arraycopy(this.f240a, i4, bArr, 0, i);
            this.c += i;
            return bArr;
        }
        if (i < 4096) {
            byte[] bArr2 = new byte[i];
            int i8 = i7 - i4;
            System.arraycopy(this.f240a, i4, bArr2, 0, i8);
            this.c = this.a;
            a(true);
            while (true) {
                int i9 = i - i8;
                int i10 = this.a;
                if (i9 > i10) {
                    System.arraycopy(this.f240a, 0, bArr2, i8, i10);
                    int i11 = this.a;
                    i8 += i11;
                    this.c = i11;
                    a(true);
                } else {
                    System.arraycopy(this.f240a, 0, bArr2, i8, i9);
                    this.c = i9;
                    return bArr2;
                }
            }
        } else {
            this.e = i3 + i7;
            this.c = 0;
            this.a = 0;
            int length = i7 - i4;
            int i12 = i - length;
            Vector vector = new Vector();
            while (i12 > 0) {
                int iMin = Math.min(i12, 4096);
                byte[] bArr3 = new byte[iMin];
                int i13 = 0;
                while (i13 < iMin) {
                    InputStream inputStream = this.f239a;
                    if (inputStream == null || (i2 = inputStream.read(bArr3, i13, iMin - i13)) == -1) {
                        throw d.a();
                    }
                    this.e += i2;
                    i13 += i2;
                }
                i12 -= iMin;
                vector.addElement(bArr3);
            }
            byte[] bArr4 = new byte[i];
            System.arraycopy(this.f240a, i4, bArr4, 0, length);
            for (int i14 = 0; i14 < vector.size(); i14++) {
                byte[] bArr5 = (byte[]) vector.elementAt(i14);
                System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
                length += bArr5.length;
            }
            return bArr4;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1238a() {
        return m1249c();
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m1247b() {
        return m1249c();
    }

    public int c() {
        return d();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1241a() throws d {
        int iM1237a;
        do {
            iM1237a = m1237a();
            if (iM1237a == 0) {
                return;
            }
        } while (m1244a(iM1237a));
    }

    /* renamed from: b, reason: collision with other method in class */
    public int m1246b() {
        return d();
    }

    public byte a() throws d {
        if (this.c == this.a) {
            a(true);
        }
        byte[] bArr = this.f240a;
        int i = this.c;
        this.c = i + 1;
        return bArr[i];
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1248b() {
        if (this.c != this.a || a(false)) {
            return false;
        }
        return true;
    }

    /* renamed from: c, reason: collision with other method in class */
    public long m1249c() throws d {
        int i = 0;
        long j = 0;
        do {
            j |= (r2 & Byte.MAX_VALUE) << i;
            if ((a() & 128) == 0) {
                return j;
            }
            i += 7;
        } while (i < 64);
        throw d.c();
    }

    private void b() {
        int i = this.a + this.b;
        this.a = i;
        int i2 = this.e + i;
        int i3 = this.f;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.b = i4;
            this.a = i - i4;
            return;
        }
        this.b = 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public a m1239a() throws d {
        int iD = d();
        int i = this.a;
        int i2 = this.c;
        if (iD <= i - i2 && iD > 0) {
            a aVarA = a.a(this.f240a, i2, iD);
            this.c += iD;
            return aVarA;
        }
        return a.a(m1245a(iD));
    }

    public int e() throws d {
        return (a() & 255) | ((a() & 255) << 8) | ((a() & 255) << 16) | ((a() & 255) << 24);
    }

    public int d() throws d {
        int i;
        byte bA = a();
        if (bA >= 0) {
            return bA;
        }
        int i2 = bA & Byte.MAX_VALUE;
        byte bA2 = a();
        if (bA2 >= 0) {
            i = bA2 << 7;
        } else {
            i2 |= (bA2 & Byte.MAX_VALUE) << 7;
            byte bA3 = a();
            if (bA3 >= 0) {
                i = bA3 << 14;
            } else {
                i2 |= (bA3 & Byte.MAX_VALUE) << 14;
                byte bA4 = a();
                if (bA4 >= 0) {
                    i = bA4 << 21;
                } else {
                    byte bA5 = a();
                    int i3 = i2 | ((bA4 & Byte.MAX_VALUE) << 21) | (bA5 << 28);
                    if (bA5 >= 0) {
                        return i3;
                    }
                    int i4 = 0;
                    while (a() < 0) {
                        i4++;
                        if (i4 >= 5) {
                            throw d.c();
                        }
                    }
                    return i3;
                }
            }
        }
        return i2 | i;
    }

    /* renamed from: d, reason: collision with other method in class */
    public long m1250d() throws d {
        byte bA = a();
        return ((a() & 255) << 8) | (bA & 255) | ((a() & 255) << 16) | ((a() & 255) << 24) | ((a() & 255) << 32) | ((a() & 255) << 40) | ((a() & 255) << 48) | ((a() & 255) << 56);
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m1237a() throws d {
        if (m1248b()) {
            this.d = 0;
            return 0;
        }
        int iD = d();
        this.d = iD;
        if (iD != 0) {
            return iD;
        }
        throw d.d();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1243a() {
        if (d() != 0) {
            return true;
        }
        return false;
    }

    public b(InputStream inputStream) {
        this.f = UserPublishActiveness.INVALID_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f240a = new byte[4096];
        this.f239a = inputStream;
    }

    public void a(e eVar) throws d {
        int iD = d();
        if (this.g < this.h) {
            int iA = a(iD);
            this.g++;
            eVar.a(this);
            m1242a(0);
            this.g--;
            b(iA);
            return;
        }
        throw d.g();
    }

    public void b(int i) {
        this.f = i;
        b();
    }

    public void c(int i) throws d {
        int iSkip;
        if (i >= 0) {
            int i2 = this.e;
            int i3 = this.c;
            int i4 = i2 + i3 + i;
            int i5 = this.f;
            if (i4 <= i5) {
                int i6 = this.a;
                if (i <= i6 - i3) {
                    this.c = i3 + i;
                    return;
                }
                int i7 = i6 - i3;
                this.e = i2 + i6;
                this.c = 0;
                this.a = 0;
                while (i7 < i) {
                    InputStream inputStream = this.f239a;
                    if (inputStream != null && (iSkip = (int) inputStream.skip(i - i7)) > 0) {
                        i7 += iSkip;
                        this.e += iSkip;
                    } else {
                        throw d.a();
                    }
                }
                return;
            }
            c((i5 - i2) - i3);
            throw d.a();
        }
        throw d.b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1242a(int i) throws d {
        if (this.d == i) {
        } else {
            throw d.e();
        }
    }

    public b(byte[] bArr, int i, int i2) {
        this.f = UserPublishActiveness.INVALID_VALUE;
        this.h = 64;
        this.i = 67108864;
        this.f240a = bArr;
        this.a = i2 + i;
        this.c = i;
    }

    public static b a(byte[] bArr, int i, int i2) {
        return new b(bArr, i, i2);
    }
}

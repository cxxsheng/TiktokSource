package com.xiaomi.push;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public final class c {
    public final int a;

    /* renamed from: a, reason: collision with other field name */
    public final OutputStream f277a;

    /* renamed from: a, reason: collision with other field name */
    public final byte[] f278a;
    public int b;

    public static int a(boolean z) {
        return 1;
    }

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1278a(long j) throws IOException {
        m1289c(j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1271a(int i) throws IOException {
        if (i >= 0) {
            m1290d(i);
        } else {
            m1289c(i);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1281a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m1290d(bytes.length);
        a(bytes);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1280a(e eVar) throws IOException {
        m1290d(eVar.a());
        eVar.a(this);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1279a(com.xiaomi.push.a aVar) throws IOException {
        byte[] bArrM1201a = aVar.m1201a();
        m1290d(bArrM1201a.length);
        a(bArrM1201a);
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public static int a(long j) {
        return c(j);
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int a(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(e eVar) {
        int iB = eVar.b();
        return d(iB) + iB;
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1270a() throws IOException {
        if (this.f277a != null) {
            c();
        }
    }

    public int a() {
        if (this.f277a == null) {
            return this.a - this.b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    public void a(byte b) throws IOException {
        if (this.b == this.a) {
            c();
        }
        byte[] bArr = this.f278a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = b;
    }

    public static class a extends IOException {
        public a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private void c() throws IOException {
        OutputStream outputStream = this.f277a;
        if (outputStream != null) {
            outputStream.write(this.f278a, 0, this.b);
            this.b = 0;
            return;
        }
        throw new a();
    }

    public void b() {
        if (a() == 0) {
        } else {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1284b(int i) throws IOException {
        m1290d(i);
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m1288c(int i) throws IOException {
        a((byte) i);
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1287b(long j) throws IOException {
        m1289c(j);
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m1290d(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m1288c((i & NitaOptAB.OPEN_ALL) | 128);
            i >>>= 7;
        }
        m1288c(i);
    }

    public static int b(long j) {
        return c(j);
    }

    public static int b(int i) {
        return d(i);
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m1289c(long j) throws IOException {
        while (((-128) & j) != 0) {
            m1288c((((int) j) & NitaOptAB.OPEN_ALL) | 128);
            j >>>= 7;
        }
        m1288c((int) j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1282a(boolean z) throws IOException {
        m1288c(z ? 1 : 0);
    }

    public void a(byte[] bArr) throws IOException {
        m1283a(bArr, 0, bArr.length);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1274a(int i, com.xiaomi.push.a aVar) throws IOException {
        c(i, 2);
        m1279a(aVar);
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1285b(int i, int i2) throws IOException {
        c(i, 0);
        m1284b(i2);
    }

    public c(OutputStream outputStream, byte[] bArr) {
        this.f277a = outputStream;
        this.f278a = bArr;
        this.a = bArr.length;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1276a(int i, String str) throws IOException {
        c(i, 2);
        m1281a(str);
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1286b(int i, long j) throws IOException {
        c(i, 0);
        m1287b(j);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1275a(int i, e eVar) throws IOException {
        c(i, 2);
        m1280a(eVar);
    }

    public void c(int i, int i2) throws IOException {
        m1290d(f.a(i, i2));
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1277a(int i, boolean z) throws IOException {
        c(i, 0);
        m1282a(z);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1272a(int i, int i2) throws IOException {
        c(i, 0);
        m1271a(i2);
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1273a(int i, long j) throws IOException {
        c(i, 0);
        m1278a(j);
    }

    public static int b(int i, long j) {
        return c(i) + b(j);
    }

    public c(byte[] bArr, int i, int i2) {
        this.f278a = bArr;
        this.b = i;
        this.a = i + i2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1283a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a;
        int i4 = this.b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f278a, i4, i2);
            this.b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f278a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.b = this.a;
        c();
        if (i7 <= this.a) {
            System.arraycopy(bArr, i6, this.f278a, 0, i7);
            this.b = i7;
        } else {
            this.f277a.write(bArr, i6, i7);
        }
    }
}

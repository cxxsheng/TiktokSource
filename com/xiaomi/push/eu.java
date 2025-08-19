package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* loaded from: classes41.dex */
public class eu {
    public static final byte[] a = {80, 85, 83, 72};

    /* renamed from: a, reason: collision with other field name */
    public byte f513a;

    /* renamed from: a, reason: collision with other field name */
    public int f514a;

    /* renamed from: a, reason: collision with other field name */
    public short f515a;
    public byte[] b;

    public interface b {
        byte a();

        byte[] a(byte[] bArr, int i);
    }

    public static final class c {
    }

    public static class a {
        public static final c a = new c();

        /* renamed from: a, reason: collision with other field name */
        public static final d f516a = new d();

        public static byte[] a(byte[] bArr) {
            return a(bArr, f516a);
        }

        public static byte[] a(byte[] bArr, b bVar) {
            if (eu.m1478a(bArr)) {
                eu euVarA = eu.a(bArr);
                if (euVarA.f513a == 0 || euVarA.f513a != bVar.a()) {
                    return euVarA.b;
                }
                return bVar.a(euVarA.b, euVarA.f514a);
            }
            return bArr;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1478a(byte[] bArr) {
        byte[] bArr2 = a;
        return a(bArr2, bArr, bArr2.length);
    }

    public static eu a(byte[] bArr) {
        if (m1478a(bArr)) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            byteBufferOrder.getInt();
            short s = byteBufferOrder.getShort();
            byte b2 = byteBufferOrder.get();
            int i = byteBufferOrder.getInt();
            byte[] bArr2 = new byte[byteBufferOrder.getInt()];
            byteBufferOrder.get(bArr2);
            return a(s, b2, i, bArr2);
        }
        return a((byte) 0, bArr.length, bArr);
    }

    public static final class d implements b {
        @Override // com.xiaomi.push.eu.b
        public byte a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.eu.b
        public byte[] a(byte[] bArr, int i) throws Throwable {
            GZIPInputStream gZIPInputStream = null;
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
                try {
                    byte[] bArr2 = new byte[i];
                    gZIPInputStream2.read(bArr2);
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bArr2;
                } catch (IOException unused2) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public eu(byte b2, int i, byte[] bArr) {
        this((short) 1, b2, i, bArr);
    }

    public static eu a(byte b2, int i, byte[] bArr) {
        return new eu(b2, i, bArr);
    }

    public static boolean a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr.length < i || bArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public eu(short s, byte b2, int i, byte[] bArr) {
        this.f515a = s;
        this.f513a = b2;
        this.f514a = i;
        this.b = bArr;
    }

    public static eu a(short s, byte b2, int i, byte[] bArr) {
        return new eu(s, b2, i, bArr);
    }
}

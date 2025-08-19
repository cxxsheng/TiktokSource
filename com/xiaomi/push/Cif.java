package com.xiaomi.push;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.hv;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.if, reason: invalid class name */
/* loaded from: classes49.dex */
public class Cif extends hv {
    public static int b = 10000;
    public static int c = 10000;
    public static int d = 10000;
    public static int e = 10485760;
    public static int f = 104857600;

    /* renamed from: com.xiaomi.push.if$a */
    public static class a extends hv.a {
        public a() {
            super(false, true);
        }

        @Override // com.xiaomi.push.hv.a, com.xiaomi.push.ib
        public hz a(ij ijVar) {
            Cif cif = new Cif(ijVar, ((hv.a) this).f929a, this.b);
            int i = ((hv.a) this).a;
            if (i != 0) {
                cif.b(i);
            }
            return cif;
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }
    }

    @Override // com.xiaomi.push.hv, com.xiaomi.push.hz
    /* renamed from: a */
    public id mo1681a() throws ia {
        byte bA = a();
        int iMo1676a = mo1676a();
        if (iMo1676a <= d) {
            return new id(bA, iMo1676a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thrift set size ");
        sb.append(iMo1676a);
        sb.append(" out of range!");
        throw new ia(3, StringBuilderCache.release(sb));
    }

    @Override // com.xiaomi.push.hv, com.xiaomi.push.hz
    /* renamed from: a */
    public String mo1683a() throws ht {
        int iMo1676a = mo1676a();
        if (iMo1676a <= e) {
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thrift string size ");
        sb.append(iMo1676a);
        sb.append(" out of range!");
        throw new ia(3, StringBuilderCache.release(sb));
    }

    @Override // com.xiaomi.push.hv, com.xiaomi.push.hz
    /* renamed from: a */
    public ByteBuffer mo1684a() throws ht {
        int iMo1676a = mo1676a();
        if (iMo1676a <= f) {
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thrift binary size ");
        sb.append(iMo1676a);
        sb.append(" out of range!");
        throw new ia(3, StringBuilderCache.release(sb));
    }

    @Override // com.xiaomi.push.hv, com.xiaomi.push.hz
    /* renamed from: a */
    public hy mo1680a() throws ia {
        byte bA = a();
        byte bA2 = a();
        int iMo1676a = mo1676a();
        if (iMo1676a <= b) {
            return new hy(bA, bA2, iMo1676a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thrift map size ");
        sb.append(iMo1676a);
        sb.append(" out of range!");
        throw new ia(3, StringBuilderCache.release(sb));
    }

    @Override // com.xiaomi.push.hv, com.xiaomi.push.hz
    /* renamed from: a */
    public hx mo1679a() throws ia {
        byte bA = a();
        int iMo1676a = mo1676a();
        if (iMo1676a <= c) {
            return new hx(bA, iMo1676a);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thrift list size ");
        sb.append(iMo1676a);
        sb.append(" out of range!");
        throw new ia(3, StringBuilderCache.release(sb));
    }

    public Cif(ij ijVar, boolean z, boolean z2) {
        super(ijVar, z, z2);
    }
}

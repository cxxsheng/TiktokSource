package com.xiaomi.push;

import O.O;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.Cdo;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class eq {
    public static long a;

    /* renamed from: a, reason: collision with other field name */
    public static final byte[] f494a;
    public static String b;

    /* renamed from: a, reason: collision with other field name */
    public int f495a;

    /* renamed from: a, reason: collision with other field name */
    public Cdo.a f496a;

    /* renamed from: a, reason: collision with other field name */
    public String f497a;

    /* renamed from: a, reason: collision with other field name */
    public short f498a;

    /* renamed from: b, reason: collision with other field name */
    public final long f499b;

    /* renamed from: b, reason: collision with other field name */
    public byte[] f500b;

    public String f() {
        return this.f497a;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f496a.c(str);
        this.f496a.m1356a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f496a.d(str2);
    }

    public void a(long j, String str, String str2) {
        if (j != 0) {
            this.f496a.a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f496a.a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f496a.b(str2);
    }

    public void a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f496a.c(1);
            this.f500b = com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), bArr);
        } else {
            this.f496a.c(0);
            this.f500b = bArr;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1469a(String str) {
        if (this.f496a.e() == 1) {
            return er.a(this, com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(str, e()), this.f500b));
        }
        if (this.f496a.e() == 0) {
            return er.a(this, this.f500b);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknow cipher = ");
        sb.append(this.f496a.e());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        return er.a(this, this.f500b);
    }

    public static eq a(fn fnVar, String str) throws NumberFormatException {
        int i;
        eq eqVar = new eq();
        try {
            i = Integer.parseInt(fnVar.k());
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("Blob parse chid err ", e.getMessage()));
            i = 1;
        }
        eqVar.a(i);
        eqVar.a(fnVar.j());
        eqVar.c(fnVar.m());
        eqVar.b(fnVar.n());
        eqVar.a("XMLMSG", (String) null);
        try {
            eqVar.a(fnVar.mo1505a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                eqVar.a((short) 3);
                return eqVar;
            }
            eqVar.a((short) 2);
            eqVar.a("SECMSG", (String) null);
            return eqVar;
        } catch (UnsupportedEncodingException e2) {
            com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("Blob setPayload err： ", e2.getMessage()));
            return eqVar;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public ByteBuffer mo1465a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f498a);
        byteBuffer.putShort((short) this.f496a.a());
        byteBuffer.putInt(this.f500b.length);
        int iPosition = byteBuffer.position();
        this.f496a.m1447a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f496a.a());
        byteBuffer.position(iPosition + this.f496a.a());
        byteBuffer.put(this.f500b);
        return byteBuffer;
    }

    public static eq a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s = byteBufferSlice.getShort(0);
            short s2 = byteBufferSlice.getShort(2);
            int i = byteBufferSlice.getInt(4);
            Cdo.a aVar = new Cdo.a();
            aVar.a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            byteBufferSlice.position(s2 + 8);
            byteBufferSlice.get(bArr, 0, i);
            return new eq(aVar, s, bArr);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read Blob err :");
            sb.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            throw new IOException("Malformed Input");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1463a() {
        return this.f499b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public short m1466a() {
        return this.f498a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m1471b() {
        return this.f496a.m1365d();
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m1474c() {
        return this.f496a.m1369f();
    }

    public eq() {
        this.f498a = (short) 2;
        this.f500b = f494a;
        this.f499b = System.currentTimeMillis();
        this.f496a = new Cdo.a();
        this.f495a = 1;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1472b() {
        return this.f496a.l();
    }

    /* renamed from: c, reason: collision with other method in class */
    public long m1473c() {
        return this.f496a.m1355a();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fw.a(5));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        b = StringBuilderCache.release(sb);
        a = 0L;
        f494a = new byte[0];
    }

    public static synchronized String d() {
        StringBuilder sb;
        sb = StringBuilderCache.get();
        sb.append(b);
        long j = a;
        a = 1 + j;
        sb.append(Long.toString(j));
        return StringBuilderCache.release(sb);
    }

    public int b() {
        return this.f496a.f();
    }

    public int c() {
        return this.f496a.b() + 8 + this.f500b.length;
    }

    public String e() {
        String strM1367e = this.f496a.m1367e();
        if ("ID_NOT_AVAILABLE".equals(strM1367e)) {
            return null;
        }
        if (!this.f496a.g()) {
            String strD = d();
            this.f496a.e(strD);
            return strD;
        }
        return strM1367e;
    }

    public String g() {
        if (this.f496a.m1361b()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Long.toString(this.f496a.m1355a()));
            sb.append("@");
            sb.append(this.f496a.m1357a());
            sb.append("/");
            sb.append(this.f496a.m1360b());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m1470b() {
        return this.f496a.m1359b();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Blob [chid=");
        sb.append(a());
        sb.append("; Id=");
        sb.append(com.xiaomi.push.service.aj.a(e()));
        sb.append("; cmd=");
        sb.append(m1464a());
        sb.append("; type=");
        sb.append((int) m1466a());
        sb.append("; from=");
        sb.append(g());
        sb.append(" ]");
        return StringBuilderCache.release(sb);
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m1468a() {
        return er.a(this, this.f500b);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1464a() {
        return this.f496a.m1363c();
    }

    public int a() {
        return this.f496a.c();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1467a() {
        return this.f496a.j();
    }

    public void a(short s) {
        this.f498a = s;
    }

    public void b(String str) {
        this.f497a = str;
    }

    public void b(long j) {
        this.f496a.b(j);
    }

    public void c(long j) {
        this.f496a.c(j);
    }

    public void a(int i) {
        this.f496a.a(i);
    }

    public void a(String str) {
        this.f496a.e(str);
    }

    public void a(long j) {
        this.f496a.a(j);
    }

    public void c(String str) throws NumberFormatException {
        if (!TextUtils.isEmpty(str)) {
            int iIndexOf = str.indexOf("@");
            try {
                long j = Long.parseLong(str.substring(0, iIndexOf));
                int iIndexOf2 = str.indexOf("/", iIndexOf);
                String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
                String strSubstring2 = str.substring(iIndexOf2 + 1);
                this.f496a.a(j);
                this.f496a.a(strSubstring);
                this.f496a.b(strSubstring2);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Blob parse user err ");
                sb.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        }
    }

    public eq(Cdo.a aVar, short s, byte[] bArr) {
        this.f498a = (short) 2;
        this.f500b = f494a;
        this.f499b = System.currentTimeMillis();
        this.f496a = aVar;
        this.f498a = s;
        this.f500b = bArr;
        this.f495a = 2;
    }
}

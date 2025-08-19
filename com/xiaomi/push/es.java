package com.xiaomi.push;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.Cdo;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* loaded from: classes3.dex */
public class es {

    /* renamed from: a, reason: collision with other field name */
    public ex f501a;

    /* renamed from: a, reason: collision with other field name */
    public InputStream f502a;

    /* renamed from: a, reason: collision with other field name */
    public volatile boolean f505a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f506a;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f503a = ByteBuffer.allocate(2048);
    public ByteBuffer b = ByteBuffer.allocate(4);

    /* renamed from: a, reason: collision with other field name */
    public Adler32 f504a = new Adler32();
    public ev a = new ev();

    public void b() {
        this.f505a = true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1476a() throws IOException {
        try {
            c();
        } catch (IOException e) {
            if (!this.f505a) {
                throw e;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public eq m1475a() throws IOException {
        int iPosition;
        ByteBuffer byteBufferA;
        eq eqVarA;
        try {
            byteBufferA = a();
            iPosition = byteBufferA.position();
        } catch (IOException e) {
            e = e;
        }
        try {
            byteBufferA.flip();
            byteBufferA.position(8);
            if (iPosition == 8) {
                eqVarA = new ew();
            } else {
                eqVarA = eq.a(byteBufferA.slice());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Slim] Read {cmd=");
            sb.append(eqVarA.m1464a());
            sb.append(";chid=");
            sb.append(eqVarA.a());
            sb.append(";len=");
            sb.append(iPosition);
            sb.append("}");
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            return eqVarA;
        } catch (IOException e2) {
            e = e2;
            if (iPosition == 0) {
                iPosition = this.f503a.position();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Slim] read Blob [");
            byte[] bArrArray = this.f503a.array();
            if (iPosition > 128) {
                iPosition = 128;
            }
            sb2.append(aa.a(bArrArray, 0, iPosition));
            sb2.append("] Err:");
            sb2.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            throw e;
        }
    }

    private ByteBuffer a() throws IOException {
        this.f503a.clear();
        a(this.f503a, 8);
        short s = this.f503a.getShort(0);
        short s2 = this.f503a.getShort(2);
        if (s == -15618 && s2 == 5) {
            int i = this.f503a.getInt(4);
            int iPosition = this.f503a.position();
            if (i <= 32768) {
                if (i + 4 > this.f503a.remaining()) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i + 2048);
                    byteBufferAllocate.put(this.f503a.array(), 0, this.f503a.arrayOffset() + this.f503a.position());
                    this.f503a = byteBufferAllocate;
                } else if (this.f503a.capacity() > 4096 && i < 2048) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2048);
                    byteBufferAllocate2.put(this.f503a.array(), 0, this.f503a.arrayOffset() + this.f503a.position());
                    this.f503a = byteBufferAllocate2;
                }
                a(this.f503a, i);
                this.b.clear();
                a(this.b, 4);
                this.b.position(0);
                int i2 = this.b.getInt();
                this.f504a.reset();
                this.f504a.update(this.f503a.array(), 0, this.f503a.position());
                if (i2 == ((int) this.f504a.getValue())) {
                    byte[] bArr = this.f506a;
                    if (bArr != null) {
                        com.xiaomi.push.service.ar.a(bArr, this.f503a.array(), true, iPosition, i);
                    }
                    return this.f503a;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CRC = ");
                sb.append((int) this.f504a.getValue());
                sb.append(" and ");
                sb.append(i2);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                throw new IOException("Corrupted Blob bad CRC");
            }
            throw new IOException("Blob size too large");
        }
        throw new IOException("Malformed Input");
    }

    private void c() throws IOException {
        boolean z = false;
        this.f505a = false;
        eq eqVarM1475a = m1475a();
        if ("CONN".equals(eqVarM1475a.m1464a())) {
            Cdo.f fVarA = Cdo.f.a(eqVarM1475a.m1468a());
            if (fVarA.m1406a()) {
                this.f501a.a(fVarA.m1405a());
                z = true;
            }
            if (fVarA.c()) {
                Cdo.b bVarM1404a = fVarA.m1404a();
                eq eqVar = new eq();
                eqVar.a("SYNC", "CONF");
                eqVar.a(bVarM1404a.m1448a(), (String) null);
                this.f501a.a(eqVar);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Slim] CONN: host = ");
            sb.append(fVarA.m1407b());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            if (z) {
                this.f506a = this.f501a.m1482a();
                while (!this.f505a) {
                    eq eqVarM1475a2 = m1475a();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f501a.c();
                    short sM1466a = eqVarM1475a2.m1466a();
                    if (sM1466a != 1) {
                        if (sM1466a != 2) {
                            if (sM1466a != 3) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[Slim] unknow blob type ");
                                sb2.append((int) eqVarM1475a2.m1466a());
                                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                            } else {
                                try {
                                    this.f501a.b(this.a.a(eqVarM1475a2.m1468a(), this.f501a));
                                } catch (Exception e) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("[Slim] Parse packet from Blob chid=");
                                    sb3.append(eqVarM1475a2.a());
                                    sb3.append("; Id=");
                                    sb3.append(eqVarM1475a2.e());
                                    sb3.append(" failure:");
                                    sb3.append(e.getMessage());
                                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
                                }
                            }
                        } else if ("SECMSG".equals(eqVarM1475a2.m1464a()) && ((eqVarM1475a2.a() == 2 || eqVarM1475a2.a() == 3) && TextUtils.isEmpty(eqVarM1475a2.m1471b()))) {
                            try {
                                fn fnVarA = this.a.a(eqVarM1475a2.m1469a(com.xiaomi.push.service.am.a().a(Integer.valueOf(eqVarM1475a2.a()).toString(), eqVarM1475a2.g()).h), this.f501a);
                                fnVarA.f562a = jCurrentTimeMillis;
                                this.f501a.b(fnVarA);
                            } catch (Exception e2) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[Slim] Parse packet from Blob chid=");
                                sb4.append(eqVarM1475a2.a());
                                sb4.append("; Id=");
                                sb4.append(eqVarM1475a2.e());
                                sb4.append(" failure:");
                                sb4.append(e2.getMessage());
                                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb4));
                            }
                        } else {
                            this.f501a.a(eqVarM1475a2);
                        }
                    } else {
                        this.f501a.a(eqVarM1475a2);
                    }
                }
                return;
            }
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }

    private void a(ByteBuffer byteBuffer, int i) throws IOException {
        int iPosition = byteBuffer.position();
        do {
            int i2 = this.f502a.read(byteBuffer.array(), iPosition, i);
            if (i2 != -1) {
                i -= i2;
                iPosition += i2;
            } else {
                throw new EOFException();
            }
        } while (i > 0);
        byteBuffer.position(iPosition);
    }

    public es(InputStream inputStream, ex exVar) {
        this.f502a = new BufferedInputStream(inputStream);
        this.f501a = exVar;
    }
}

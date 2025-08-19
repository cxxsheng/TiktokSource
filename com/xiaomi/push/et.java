package com.xiaomi.push;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.Cdo;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* loaded from: classes3.dex */
public class et {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public ex f507a;

    /* renamed from: a, reason: collision with other field name */
    public OutputStream f508a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f511a;
    public int b;

    /* renamed from: a, reason: collision with other field name */
    public ByteBuffer f509a = ByteBuffer.allocate(2048);

    /* renamed from: b, reason: collision with other field name */
    public ByteBuffer f512b = ByteBuffer.allocate(4);

    /* renamed from: a, reason: collision with other field name */
    public Adler32 f510a = new Adler32();

    public void b() throws IOException {
        eq eqVar = new eq();
        eqVar.a("CLOSE", (String) null);
        a(eqVar);
        this.f508a.close();
    }

    public void a() throws IOException {
        Cdo.e eVar = new Cdo.e();
        eVar.a(106);
        String str = Build.MODEL;
        eVar.a(str);
        eVar.b(q.m1713a());
        eVar.c(com.xiaomi.push.service.ax.m1784a());
        eVar.b(48);
        eVar.d(this.f507a.m1490b());
        eVar.e(this.f507a.mo1488a());
        eVar.f(Locale.getDefault().toString());
        int i = Build.VERSION.SDK_INT;
        eVar.c(i);
        eVar.d(g.a(this.f507a.a(), "com.xiaomi.xmsf"));
        byte[] bArrMo1496a = this.f507a.m1487a().mo1496a();
        if (bArrMo1496a != null) {
            eVar.a(Cdo.b.a(bArrMo1496a));
        }
        eq eqVar = new eq();
        eqVar.a(0);
        eqVar.a("CONN", (String) null);
        eqVar.a(0L, "xiaomi.com", null);
        eqVar.a(eVar.m1448a(), (String) null);
        a(eqVar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[slim] open conn: andver=");
        sb.append(i);
        sb.append(" sdk=");
        sb.append(48);
        sb.append(" tz=");
        sb.append(this.a);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.b);
        sb.append(" Model=");
        sb.append(str);
        sb.append(" os=");
        sb.append(Build.VERSION.INCREMENTAL);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    public int a(eq eqVar) throws IOException {
        int iC = eqVar.c();
        if (iC > 32768) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Blob size=");
            sb.append(iC);
            sb.append(" should be less than ");
            sb.append(32768);
            sb.append(" Drop blob chid=");
            sb.append(eqVar.a());
            sb.append(" id=");
            sb.append(eqVar.e());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return 0;
        }
        this.f509a.clear();
        int i = iC + 8 + 4;
        if (i > this.f509a.capacity() || this.f509a.capacity() > 4096) {
            this.f509a = ByteBuffer.allocate(i);
        }
        this.f509a.putShort((short) -15618);
        this.f509a.putShort((short) 5);
        this.f509a.putInt(iC);
        int iPosition = this.f509a.position();
        this.f509a = eqVar.mo1465a(this.f509a);
        if (!"CONN".equals(eqVar.m1464a())) {
            if (this.f511a == null) {
                this.f511a = this.f507a.m1482a();
            }
            com.xiaomi.push.service.ar.a(this.f511a, this.f509a.array(), true, iPosition, iC);
        }
        this.f510a.reset();
        this.f510a.update(this.f509a.array(), 0, this.f509a.position());
        this.f512b.putInt(0, (int) this.f510a.getValue());
        this.f508a.write(this.f509a.array(), 0, this.f509a.position());
        this.f508a.write(this.f512b.array(), 0, 4);
        this.f508a.flush();
        int iPosition2 = this.f509a.position() + 4;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[Slim] Wrote {cmd=");
        sb2.append(eqVar.m1464a());
        sb2.append(";chid=");
        sb2.append(eqVar.a());
        sb2.append(";len=");
        sb2.append(iPosition2);
        sb2.append("}");
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
        return iPosition2;
    }

    public et(OutputStream outputStream, ex exVar) {
        this.f508a = new BufferedOutputStream(outputStream);
        this.f507a = exVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.a = timeZone.getRawOffset() / 3600000;
        this.b = timeZone.useDaylightTime() ? 1 : 0;
    }
}

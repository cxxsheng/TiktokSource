package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;

/* loaded from: classes3.dex */
public abstract class fg extends ez {
    public Exception a;

    /* renamed from: a, reason: collision with other field name */
    public Socket f547a;
    public XMPushService b;
    public int c;

    /* renamed from: c, reason: collision with other field name */
    public String f548c;
    public String d;
    public volatile long e;
    public volatile long f;
    public volatile long g;
    public long h;

    /* renamed from: a */
    public abstract void mo1480a(boolean z);

    public Context a() {
        return this.b;
    }

    public String c() {
        return ((ez) this).f533a;
    }

    public void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.g >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.c = 0;
            return;
        }
        if (at.m1225a((Context) this.b)) {
            int i = this.c + 1;
            this.c = i;
            if (i >= 2) {
                String strMo1488a = mo1488a();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("max short conn time reached, sink down current host:");
                sb.append(strMo1488a);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                a(strMo1488a, 0L, exc);
                this.c = 0;
            }
        }
    }

    @Override // com.xiaomi.push.ez
    /* renamed from: a */
    public String mo1488a() {
        return this.d;
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void mo1500a() {
    }

    /* renamed from: a, reason: collision with other method in class */
    public Socket m1499a() {
        return new Socket();
    }

    public synchronized void e() {
        try {
            if (!m1493c() && !m1492b()) {
                a(0, 0, (Exception) null);
                a(((ez) this).f530a);
            } else {
                com.xiaomi.channel.commonutils.logger.b.m1119a("WARNING: current xmpp has connected");
            }
        } catch (IOException e) {
            throw new fh(e);
        }
    }

    private void a(fa faVar) throws Throwable {
        a(faVar.c(), faVar.m1494a());
    }

    @Override // com.xiaomi.push.ez
    public void b(boolean z) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        mo1480a(z);
        com.xiaomi.push.service.m.a(this.b).m1807c();
        if (!z) {
            this.b.a(new XMPushService.j(13) { // from class: com.xiaomi.push.fg.1
                public CallbackRunnable _d_p;

                @Override // com.xiaomi.push.service.XMPushService.j
                public String a() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("check the ping-pong.");
                    sb.append(jCurrentTimeMillis);
                    return StringBuilderCache.release(sb);
                }

                @Override // com.xiaomi.push.service.XMPushService.j
                /* renamed from: a */
                public void mo1453a() {
                    Thread.yield();
                    if (fg.this.m1493c() && !fg.this.a(jElapsedRealtime)) {
                        com.xiaomi.push.service.m.a(fg.this.b).m1806b();
                        fg.this.b.a(22, (Exception) null);
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    @Override // com.xiaomi.push.ez
    public void a(eq[] eqVarArr) throws fh {
        throw new fh("Don't support send Blob");
    }

    public cb a(final String str) {
        cb cbVarA = cf.a().a(str, false);
        if (!cbVarA.b()) {
            fx.a(new Runnable() { // from class: com.xiaomi.push.fg.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    cf.a().a(str, true);
                }
            });
        }
        return cbVarA;
    }

    public fg(XMPushService xMPushService, fa faVar) {
        super(xMPushService, faVar);
        this.b = xMPushService;
    }

    public void c(final int i, final Exception exc) {
        at.b();
        this.b.a(new XMPushService.j(2) { // from class: com.xiaomi.push.fg.2
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                fg.this.b.a(i, exc);
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("shutdown the connection. ");
                sb.append(i);
                sb.append(", ");
                sb.append(exc);
                return StringBuilderCache.release(sb);
            }
        });
    }

    @Override // com.xiaomi.push.ez
    public void b(int i, Exception exc) {
        a(i, exc);
        if ((exc != null || i == 18) && this.g != 0) {
            a(exc);
        }
    }

    public synchronized void a(int i, Exception exc) {
        if (b() == 2) {
            return;
        }
        a(2, i, exc);
        ((ez) this).f533a = "";
        try {
            this.f547a.close();
        } catch (Throwable unused) {
        }
        this.e = 0L;
        this.f = 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0284 A[EDGE_INSN: B:108:0x0284->B:76:0x0284 BREAK  A[LOOP:1: B:17:0x008d->B:78:0x029a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0284 A[EDGE_INSN: B:109:0x0284->B:76:0x0284 BREAK  A[LOOP:1: B:17:0x008d->B:78:0x029a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e7  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11, types: [int] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r35, int r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.fg.a(java.lang.String, int):void");
    }

    public void a(String str, long j, Exception exc) {
        cb cbVarA = cf.a().a(fa.a(), false);
        if (cbVarA != null) {
            cbVarA.b(str, j, 0L, exc);
            cf.a().m1310c();
        }
    }
}

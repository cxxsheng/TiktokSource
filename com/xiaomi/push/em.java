package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.service.XMPushService;

/* loaded from: classes3.dex */
public class em implements fc {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f483a;

    /* renamed from: a, reason: collision with other field name */
    public ez f484a;

    /* renamed from: a, reason: collision with other field name */
    public XMPushService f485a;

    /* renamed from: a, reason: collision with other field name */
    public Exception f486a;

    /* renamed from: a, reason: collision with other field name */
    public String f487a = "";
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;

    public Exception a() {
        return this.f486a;
    }

    private void b() {
        this.b = 0L;
        this.d = 0L;
        this.f483a = 0L;
        this.c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (at.m1225a((Context) this.f485a)) {
            this.f483a = jElapsedRealtime;
        }
        if (this.f485a.m1747c()) {
            this.c = jElapsedRealtime;
        }
    }

    private synchronized void c() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stat connpt = ");
        sb.append(this.f487a);
        sb.append(" netDuration = ");
        sb.append(this.b);
        sb.append(" ChannelDuration = ");
        sb.append(this.d);
        sb.append(" channelConnectedTime = ");
        sb.append(this.c);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        ei eiVar = new ei();
        eiVar.f462a = (byte) 0;
        eiVar.a(eh.CHANNEL_ONLINE_RATE.a());
        eiVar.a(this.f487a);
        eiVar.d((int) (System.currentTimeMillis() / 1000));
        eiVar.b((int) (this.b / 1000));
        eiVar.c((int) (this.d / 1000));
        en.m1456a().a(eiVar);
        b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1455a() {
        XMPushService xMPushService = this.f485a;
        if (xMPushService == null) {
            return;
        }
        String strM1221a = at.m1221a((Context) xMPushService);
        boolean zB = at.b(this.f485a);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f483a;
        if (j > 0) {
            this.b += jElapsedRealtime - j;
            this.f483a = 0L;
        }
        long j2 = this.c;
        if (j2 != 0) {
            this.d += jElapsedRealtime - j2;
            this.c = 0L;
        }
        if (zB) {
            if ((!TextUtils.equals(this.f487a, strM1221a) && this.b > 30000) || this.b > 5400000) {
                c();
            }
            this.f487a = strM1221a;
            if (this.f483a == 0) {
                this.f483a = jElapsedRealtime;
            }
            if (this.f485a.m1747c()) {
                this.c = jElapsedRealtime;
            }
        }
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar) {
        this.a = 0;
        this.f486a = null;
        this.f484a = ezVar;
        this.f487a = at.m1221a((Context) this.f485a);
        eo.a(0, eh.CONN_SUCCESS.a());
    }

    @Override // com.xiaomi.push.fc
    public void b(ez ezVar) {
        m1455a();
        this.c = SystemClock.elapsedRealtime();
        eo.a(0, eh.CONN_SUCCESS.a(), ezVar.mo1488a(), ezVar.a());
    }

    public em(XMPushService xMPushService) {
        this.f485a = xMPushService;
        b();
        int iMyUid = Process.myUid();
        try {
            this.f = TrafficStats.getUidRxBytes(iMyUid);
            this.e = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to obtain traffic data during initialization: ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            this.f = -1L;
            this.e = -1L;
        }
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar, Exception exc) {
        eo.a(0, eh.CHANNEL_CON_FAIL.a(), 1, ezVar.mo1488a(), at.b(this.f485a) ? 1 : 0);
        m1455a();
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar, int i, Exception exc) {
        long uidRxBytes;
        long uidTxBytes;
        if (this.a == 0 && this.f486a == null) {
            this.a = i;
            this.f486a = exc;
            eo.b(ezVar.mo1488a(), exc);
        }
        if (i == 22 && this.c != 0) {
            long jM1486a = ezVar.m1486a() - this.c;
            if (jM1486a < 0) {
                jM1486a = 0;
            }
            this.d += jM1486a + (ff.b() / 2);
            this.c = 0L;
        }
        m1455a();
        int iMyUid = Process.myUid();
        try {
            uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to obtain traffic data: ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            uidRxBytes = -1;
            uidTxBytes = -1;
        }
        com.xiaomi.channel.commonutils.logger.b.c("Stats rx=" + (uidRxBytes - this.f) + ", tx=" + (uidTxBytes - this.e));
        this.f = uidRxBytes;
        this.e = uidTxBytes;
    }
}

package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.ez;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ex extends fg {
    public es a;

    /* renamed from: a, reason: collision with other field name */
    public et f517a;

    /* renamed from: a, reason: collision with other field name */
    public Thread f518a;

    /* renamed from: a, reason: collision with other field name */
    public byte[] f519a;

    @Override // com.xiaomi.push.ez
    /* renamed from: a, reason: collision with other method in class */
    public boolean mo1481a() {
        return true;
    }

    @Override // com.xiaomi.push.fg
    /* renamed from: a, reason: collision with other method in class */
    public void mo1480a(boolean z) throws fh {
        if (this.f517a != null) {
            eq eqVarA = a(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Slim] SND ping id=");
            sb.append(eqVarA.e());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            b(eqVarA);
            f();
            return;
        }
        throw new fh("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.fg, com.xiaomi.push.ez
    public void a(eq[] eqVarArr) {
        for (eq eqVar : eqVarArr) {
            b(eqVar);
        }
    }

    @Override // com.xiaomi.push.fg
    /* renamed from: a */
    public synchronized void mo1500a() {
        h();
        this.f517a.a();
    }

    private void h() throws fh {
        try {
            this.a = new es(((fg) this).f547a.getInputStream(), this);
            this.f517a = new et(((fg) this).f547a.getOutputStream(), this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Blob Reader (");
            sb.append(((ez) this).b);
            sb.append(")");
            TransmitThread transmitThread = new TransmitThread(StringBuilderCache.release(sb)) { // from class: com.xiaomi.push.ex.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_xiaomi_push_ex$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public void com_xiaomi_push_ex$1_fork_by_async_run() {
                    try {
                        ex.this.a.m1476a();
                    } catch (Exception e) {
                        ex.this.c(9, e);
                    }
                }
            };
            this.f518a = transmitThread;
            ThreadMethodProxy.start(transmitThread);
        } catch (Exception e) {
            throw new fh("Error to init reader and writer", e);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized byte[] m1482a() {
        if (this.f519a == null && !TextUtils.isEmpty(((ez) this).f533a)) {
            String strM1784a = com.xiaomi.push.service.ax.m1784a();
            StringBuilder sb = StringBuilderCache.get();
            String str = ((ez) this).f533a;
            sb.append(str.substring(str.length() / 2));
            sb.append(strM1784a.substring(strM1784a.length() / 2));
            this.f519a = com.xiaomi.push.service.ar.a(((ez) this).f533a.getBytes(), StringBuilderCache.release(sb).getBytes());
        }
        return this.f519a;
    }

    @Override // com.xiaomi.push.ez
    public void a(fn fnVar) {
        b(eq.a(fnVar, (String) null));
    }

    public void b(fn fnVar) {
        if (fnVar == null) {
            return;
        }
        Iterator<ez.a> it = ((ez) this).f536a.values().iterator();
        while (it.hasNext()) {
            it.next().a(fnVar);
        }
    }

    @Override // com.xiaomi.push.ez
    public synchronized void a(am.b bVar) {
        ep.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.ez
    public void b(eq eqVar) throws fh {
        et etVar = this.f517a;
        if (etVar != null) {
            try {
                int iA = etVar.a(eqVar);
                ((ez) this).d = SystemClock.elapsedRealtime();
                String strF = eqVar.f();
                if (!TextUtils.isEmpty(strF)) {
                    fy.a(((ez) this).f532a, strF, iA, false, true, System.currentTimeMillis());
                }
                Iterator<ez.a> it = ((ez) this).f539b.values().iterator();
                while (it.hasNext()) {
                    it.next().a(eqVar);
                }
                return;
            } catch (Exception e) {
                throw new fh(e);
            }
        }
        throw new fh("the writer is null.");
    }

    public void a(eq eqVar) {
        if (eqVar == null) {
            return;
        }
        if (com.xiaomi.push.service.e.a(eqVar)) {
            eq eqVar2 = new eq();
            eqVar2.a(eqVar.a());
            eqVar2.a("SYNC", "ACK_RTT");
            eqVar2.a(eqVar.e());
            eqVar2.b(eqVar.m1470b());
            eqVar2.a(eqVar.m1473c());
            XMPushService xMPushService = ((ez) this).f532a;
            xMPushService.a(new com.xiaomi.push.service.aw(xMPushService, eqVar2));
        }
        if (eqVar.m1467a()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Slim] RCV blob chid=");
            sb.append(eqVar.a());
            sb.append("; id=");
            sb.append(eqVar.e());
            sb.append("; errCode=");
            sb.append(eqVar.b());
            sb.append("; err=");
            sb.append(eqVar.m1474c());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
        if (eqVar.a() == 0) {
            if ("PING".equals(eqVar.m1464a())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Slim] RCV ping id=");
                sb2.append(eqVar.e());
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                g();
            } else if ("CLOSE".equals(eqVar.m1464a())) {
                c(13, null);
            }
        }
        Iterator<ez.a> it = ((ez) this).f536a.values().iterator();
        while (it.hasNext()) {
            it.next().a(eqVar);
        }
    }

    private eq a(boolean z) {
        ew ewVar = new ew();
        if (z) {
            ewVar.a(ProfileManager.VERSION);
        }
        byte[] bArrM1462a = eo.m1462a();
        if (bArrM1462a != null) {
            Cdo.j jVar = new Cdo.j();
            jVar.a(a.a(bArrM1462a));
            ewVar.a(jVar.m1448a(), (String) null);
        }
        return ewVar;
    }

    public ex(XMPushService xMPushService, fa faVar) {
        super(xMPushService, faVar);
    }

    @Override // com.xiaomi.push.ez
    public synchronized void a(String str, String str2) {
        ep.a(str, str2, this);
    }

    @Override // com.xiaomi.push.fg
    public synchronized void a(int i, Exception exc) {
        es esVar = this.a;
        if (esVar != null) {
            esVar.b();
            this.a = null;
        }
        et etVar = this.f517a;
        if (etVar != null) {
            try {
                etVar.b();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("SlimConnection shutdown cause exception: " + e);
            }
            this.f517a = null;
            this.f519a = null;
            super.a(i, exc);
        } else {
            this.f519a = null;
            super.a(i, exc);
        }
    }
}

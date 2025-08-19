package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.Cif;
import com.xiaomi.push.aw;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.ax;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class en {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f488a;

    /* renamed from: a, reason: collision with other field name */
    public aw f489a = aw.a();

    /* renamed from: a, reason: collision with other field name */
    public em f490a;

    /* renamed from: a, reason: collision with other field name */
    public String f491a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f492a;

    public static class a {
        public static final en a = new en();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1461a() {
        return this.f492a;
    }

    private ei a(aw.a aVar) {
        if (aVar.f234a == 0) {
            Object obj = aVar.f235a;
            if (obj instanceof ei) {
                return (ei) obj;
            }
            return null;
        }
        ei eiVarM1458a = m1458a();
        eiVarM1458a.a(eh.CHANNEL_STATS_COUNTER.a());
        eiVarM1458a.c(aVar.f234a);
        eiVarM1458a.c(aVar.f236a);
        return eiVarM1458a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static en m1456a() {
        return a.a;
    }

    public static em a() {
        em emVar;
        en enVar = a.a;
        synchronized (enVar) {
            emVar = enVar.f490a;
        }
        return emVar;
    }

    public boolean b() {
        m1457a();
        if (this.f492a && this.f489a.m1233a() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ej m1459a() {
        ej ejVarA;
        int i;
        if (b()) {
            if (!at.d(this.f490a.f485a)) {
                i = 375;
            } else {
                i = 750;
            }
            ejVarA = a(i);
        } else {
            ejVarA = null;
        }
        return ejVarA;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ei m1458a() {
        ei eiVar;
        eiVar = new ei();
        eiVar.a(at.m1221a((Context) this.f490a.f485a));
        eiVar.f462a = (byte) 0;
        eiVar.f466b = 1;
        eiVar.d((int) (System.currentTimeMillis() / 1000));
        return eiVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m1457a() {
        if (this.f492a && System.currentTimeMillis() - this.f488a > this.a) {
            this.f492a = false;
            this.f488a = 0L;
        }
    }

    public synchronized void a(ei eiVar) {
        this.f489a.a(eiVar);
    }

    private ej a(int i) {
        ArrayList arrayList = new ArrayList();
        ej ejVar = new ej(this.f491a, arrayList);
        if (!at.d(this.f490a.f485a)) {
            ejVar.a(i.i(this.f490a.f485a));
        }
        ih ihVar = new ih(i);
        hz hzVarA = new Cif.a().a(ihVar);
        try {
            ejVar.b(hzVarA);
        } catch (ht unused) {
        }
        LinkedList<aw.a> linkedListM1234a = this.f489a.m1234a();
        while (linkedListM1234a.size() > 0) {
            try {
                ei eiVarA = a(linkedListM1234a.getLast());
                if (eiVarA != null) {
                    eiVarA.b(hzVarA);
                }
                if (ihVar.a() > i) {
                    break;
                }
                if (eiVarA != null) {
                    arrayList.add(eiVarA);
                }
                linkedListM1234a.removeLast();
            } catch (ht | NoSuchElementException unused2) {
            }
        }
        return ejVar;
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f490a = new em(xMPushService);
        this.f491a = "";
        com.xiaomi.push.service.ax.a().a(new ax.a() { // from class: com.xiaomi.push.en.1
            @Override // com.xiaomi.push.service.ax.a
            public void a(Cdo.b bVar) {
                if (bVar.m1375e()) {
                    en.m1456a().m1460a(bVar.e());
                }
            }
        });
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1460a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.a != i2 || !this.f492a) {
                this.f492a = true;
                this.f488a = System.currentTimeMillis();
                this.a = i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enable dot duration = ");
                sb.append(i2);
                sb.append(" start = ");
                sb.append(this.f488a);
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            }
        }
    }
}

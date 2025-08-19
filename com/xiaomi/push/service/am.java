package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class am {
    public static am a;

    /* renamed from: a, reason: collision with other field name */
    public ConcurrentHashMap<String, HashMap<String, b>> f1025a = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with other field name */
    public List<a> f1024a = new ArrayList();

    public interface a {
        void a();
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    public synchronized void a(b bVar) {
        HashMap<String, b> map = this.f1025a.get(bVar.g);
        if (map == null) {
            map = new HashMap<>();
            this.f1025a.put(bVar.g, map);
        }
        map.put(a(bVar.f1037b), bVar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add active client. ");
        sb.append(bVar.f1034a);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        Iterator<a> it = this.f1024a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1776a(String str, String str2) {
        HashMap<String, b> map = this.f1025a.get(str);
        if (map != null) {
            b bVar = map.get(a(str2));
            if (bVar != null) {
                bVar.m1778a();
            }
            map.remove(a(str2));
            if (map.isEmpty()) {
                this.f1025a.remove(str);
            }
        }
        Iterator<a> it = this.f1024a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1775a(String str) {
        HashMap<String, b> map = this.f1025a.get(str);
        if (map != null) {
            Iterator<b> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m1778a();
            }
            map.clear();
            this.f1025a.remove(str);
        }
        Iterator<a> it2 = this.f1024a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> map = this.f1025a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(a(str2));
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1774a() {
        Iterator<b> it = m1771a().iterator();
        while (it.hasNext()) {
            it.next().m1778a();
        }
        this.f1025a.clear();
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    public static class b {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public Context f1026a;

        /* renamed from: a, reason: collision with other field name */
        public Messenger f1028a;

        /* renamed from: a, reason: collision with other field name */
        public XMPushService f1030a;

        /* renamed from: a, reason: collision with other field name */
        public h f1033a;

        /* renamed from: a, reason: collision with other field name */
        public String f1034a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f1036a;

        /* renamed from: b, reason: collision with other field name */
        public String f1037b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* renamed from: a, reason: collision with other field name */
        public c f1032a = c.unbind;

        /* renamed from: a, reason: collision with other field name */
        public final CopyOnWriteArrayList<a> f1035a = new CopyOnWriteArrayList<>();
        public c b = null;

        /* renamed from: b, reason: collision with other field name */
        public boolean f1038b = false;

        /* renamed from: a, reason: collision with other field name */
        public XMPushService.c f1029a = new XMPushService.c(this);

        /* renamed from: a, reason: collision with other field name */
        public IBinder.DeathRecipient f1027a = null;

        /* renamed from: a, reason: collision with other field name */
        public final C0482b f1031a = new C0482b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        public String a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : "OPEN";
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m1778a() {
            try {
                Messenger messenger = this.f1028a;
                if (messenger != null && this.f1027a != null) {
                    messenger.getBinder().unlinkToDeath(this.f1027a, 0);
                }
            } catch (Exception unused) {
            }
            this.b = null;
        }

        public void a(Messenger messenger) {
            m1778a();
            try {
                if (messenger != null) {
                    this.f1028a = messenger;
                    this.f1038b = true;
                    this.f1027a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f1027a, 0);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("peer linked with old sdk chid = ");
                sb.append(this.g);
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("peer linkToDeath err: ");
                sb2.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
                this.f1028a = null;
                this.f1038b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            c cVar = this.b;
            if (cVar == null || !this.f1038b) {
                return true;
            }
            if (cVar == this.f1032a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" status recovered, don't notify client:");
                sb.append(this.g);
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
                return false;
            }
            if (this.f1028a != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Peer alive notify status to client:");
                sb2.append(this.g);
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("peer died, ignore notify ");
            sb3.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb3));
            return false;
        }

        /* renamed from: com.xiaomi.push.service.am$b$b, reason: collision with other inner class name */
        public class C0482b extends XMPushService.j {
            public CallbackRunnable _d_p;

            /* renamed from: a, reason: collision with other field name */
            public String f1039a;
            public int b;

            /* renamed from: b, reason: collision with other field name */
            public String f1040b;
            public int c;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                if (!b.this.a(this.b, this.c, this.f1040b)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" ignore notify client :");
                    sb.append(b.this.g);
                    com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
                    return;
                }
                b.this.a(this.b, this.c, this.f1039a, this.f1040b);
            }

            public C0482b() {
                super(0);
            }

            public XMPushService.j a(int i, int i2, String str, String str2) {
                this.b = i;
                this.c = i2;
                this.f1040b = str2;
                this.f1039a = str;
                return this;
            }
        }

        public class c implements IBinder.DeathRecipient {
            public final Messenger a;

            /* renamed from: a, reason: collision with other field name */
            public final b f1041a;

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("peer died, chid = ");
                sb.append(this.f1041a.g);
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
                int i = 0;
                b.this.f1030a.a(new XMPushService.j(i) { // from class: com.xiaomi.push.service.am.b.c.1
                    public CallbackRunnable _d_p;

                    @Override // com.xiaomi.push.service.XMPushService.j
                    public String a() {
                        return "clear peer job";
                    }

                    @Override // com.xiaomi.push.service.XMPushService.j
                    /* renamed from: a */
                    public void mo1453a() {
                        c cVar = c.this;
                        if (cVar.a == cVar.f1041a.f1028a) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("clean peer, chid = ");
                            sb2.append(c.this.f1041a.g);
                            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
                            c.this.f1041a.f1028a = null;
                        }
                    }
                }, 0L);
                if (GeckoXAdapter.DEFAULT_BUCKET_ID.equals(this.f1041a.g) && "com.xiaomi.xmsf".equals(b.this.f1030a.getPackageName())) {
                    b.this.f1030a.a(new XMPushService.j(i) { // from class: com.xiaomi.push.service.am.b.c.2
                        public CallbackRunnable _d_p;

                        @Override // com.xiaomi.push.service.XMPushService.j
                        public String a() {
                            return "check peer job";
                        }

                        @Override // com.xiaomi.push.service.XMPushService.j
                        /* renamed from: a */
                        public void mo1453a() {
                            am amVarA = am.a();
                            b bVar = c.this.f1041a;
                            if (amVarA.a(bVar.g, bVar.f1037b).f1028a != null) {
                                return;
                            }
                            XMPushService xMPushService = b.this.f1030a;
                            b bVar2 = c.this.f1041a;
                            xMPushService.a(bVar2.g, bVar2.f1037b, 2, null, null);
                        }
                    }, 60000L);
                }
            }

            public c(b bVar, Messenger messenger) {
                this.f1041a = bVar;
                this.a = messenger;
            }
        }

        public b() {
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((this.a + 1) * 15)) * 1000;
        }

        public void b(a aVar) {
            this.f1035a.remove(aVar);
        }

        public b(XMPushService xMPushService) {
            this.f1030a = xMPushService;
            a(new a() { // from class: com.xiaomi.push.service.am.b.1
                @Override // com.xiaomi.push.service.am.b.a
                public void a(c cVar, c cVar2, int i) {
                    if (cVar2 == c.binding) {
                        b.this.f1030a.a(b.this.f1029a, 60000L);
                    } else {
                        b.this.f1030a.b(b.this.f1029a);
                    }
                }
            });
        }

        public void a(a aVar) {
            this.f1035a.add(aVar);
        }

        public static String a(String str) {
            int iLastIndexOf;
            if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("/")) == -1) {
                return "";
            }
            return str.substring(iLastIndexOf + 1);
        }

        private boolean b(int i, int i2, String str) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return false;
                    }
                    return !"wait".equals(str);
                }
                return this.f1030a.m1747c();
            }
            if (this.f1032a != c.binded && this.f1030a.m1747c() && i2 != 21 && (i2 != 7 || !"wait".equals(str))) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            boolean z;
            c cVar = this.f1032a;
            this.b = cVar;
            if (i == 2) {
                this.f1033a.a(this.f1026a, this, i2);
                return;
            }
            if (i == 3) {
                this.f1033a.a(this.f1026a, this, str2, str);
                return;
            }
            if (i != 1) {
                return;
            }
            if (cVar == c.binded) {
                z = true;
                this.a = 0;
                if (this.f1028a != null) {
                    try {
                        AsyncStackHandler.send(this.f1028a, Message.obtain(null, 16, this.f1030a.f971a));
                    } catch (RemoteException unused) {
                    }
                }
            } else {
                z = false;
                if ("wait".equals(str2)) {
                    this.a++;
                }
            }
            this.f1033a.a(this.f1030a, this, z, i2, str);
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            Iterator<a> it = this.f1035a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next != null) {
                    next.a(this.f1032a, cVar, i2);
                }
            }
            c cVar2 = this.f1032a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), an.a(i2), str, str2, this.g));
                this.f1032a = cVar;
            }
            if (this.f1033a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.b != null && this.f1038b) {
                i3 = this.f1028a != null ? 1000 : 10100;
            }
            this.f1030a.b(this.f1031a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
                return;
            }
            XMPushService xMPushService = this.f1030a;
            C0482b c0482b = this.f1031a;
            c0482b.a(i, i2, str, str2);
            xMPushService.a(c0482b, i3);
        }
    }

    public synchronized void b() {
        this.f1024a.clear();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized int m1770a() {
        return this.f1025a.size();
    }

    public static synchronized am a() {
        if (a == null) {
            a = new am();
        }
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m1771a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f1025a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    public synchronized void a(a aVar) {
        this.f1024a.add(aVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m1772a(String str) {
        if (!this.f1025a.containsKey(str)) {
            return new ArrayList();
        }
        return ((HashMap) this.f1025a.get(str).clone()).values();
    }

    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f1025a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m1773a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f1025a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f1034a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f1025a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }
}

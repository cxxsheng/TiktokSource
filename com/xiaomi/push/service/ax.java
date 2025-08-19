package com.xiaomi.push.service;

import android.content.SharedPreferences;
import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.ae;
import com.xiaomi.push.ch;
import com.xiaomi.push.dn;
import com.xiaomi.push.fx;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ax {
    public static ax a = new ax();

    /* renamed from: a, reason: collision with other field name */
    public static String f1051a;

    /* renamed from: a, reason: collision with other field name */
    public ae.b f1052a;

    /* renamed from: a, reason: collision with other field name */
    public dn.a f1053a;

    /* renamed from: a, reason: collision with other field name */
    public List<a> f1054a = new ArrayList();

    public static abstract class a {
        public void a(dn.a aVar) {
        }

        public void a(Cdo.b bVar) {
        }
    }

    public void a(Cdo.b bVar) {
        a[] aVarArr;
        if (bVar.m1374d() && bVar.d() > m1787a()) {
            c();
        }
        synchronized (this) {
            List<a> list = this.f1054a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized String m1784a() {
        if (f1051a == null) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(com.xiaomi.push.q.m1712a(), "XMPushServiceConfig", 0);
            String string = sharedPreferences.getString("DeviceUUID", null);
            f1051a = string;
            if (string == null) {
                String strA = com.xiaomi.push.i.a(com.xiaomi.push.q.m1712a(), false);
                f1051a = strA;
                if (strA != null) {
                    sharedPreferences.edit().putString("DeviceUUID", f1051a).commit();
                }
            }
        }
        return f1051a;
    }

    private void b() throws Throwable {
        if (this.f1053a == null) {
            d();
        }
    }

    public static ax a() {
        return a;
    }

    private void c() {
        if (this.f1052a != null) {
            return;
        }
        ae.b bVar = new ae.b() { // from class: com.xiaomi.push.service.ax.1

            /* renamed from: a, reason: collision with other field name */
            public boolean f1055a;

            @Override // com.xiaomi.push.ae.b
            public void b() {
                try {
                    dn.a aVarA = dn.a.a(Base64.decode(ch.a(com.xiaomi.push.q.m1712a(), "https://resolver.msg.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.as>) null), 10));
                    if (aVarA == null) {
                        return;
                    }
                    ax.this.f1053a = aVarA;
                    this.f1055a = true;
                    ax.this.e();
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch config failure: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }

            @Override // com.xiaomi.push.ae.b
            /* renamed from: c */
            public void mo1339c() {
                a[] aVarArr;
                ax.this.f1052a = null;
                if (this.f1055a) {
                    synchronized (ax.this) {
                        aVarArr = (a[]) ax.this.f1054a.toArray(new a[ax.this.f1054a.size()]);
                    }
                    for (a aVar : aVarArr) {
                        aVar.a(ax.this.f1053a);
                    }
                }
            }
        };
        this.f1052a = bVar;
        fx.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() throws IOException {
        try {
            if (this.f1053a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.q.m1712a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c cVarA = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f1053a.a(cVarA);
                cVarA.m1270a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save config failure: ");
            sb.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() throws java.lang.Throwable {
        /*
            r5 = this;
            r4 = 0
            android.content.Context r1 = com.xiaomi.push.q.m1712a()     // Catch: java.lang.Exception -> L20 java.lang.Throwable -> L4a
            java.lang.String r0 = "XMCloudCfg"
            java.io.FileInputStream r0 = r1.openFileInput(r0)     // Catch: java.lang.Exception -> L20 java.lang.Throwable -> L4a
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Exception -> L20 java.lang.Throwable -> L4a
            r3.<init>(r0)     // Catch: java.lang.Exception -> L20 java.lang.Throwable -> L4a
            com.xiaomi.push.b r0 = com.xiaomi.push.b.a(r3)     // Catch: java.lang.Exception -> L1e java.lang.Throwable -> L48
            com.xiaomi.push.dn$a r0 = com.xiaomi.push.dn.a.b(r0)     // Catch: java.lang.Exception -> L1e java.lang.Throwable -> L48
            r5.f1053a = r0     // Catch: java.lang.Exception -> L1e java.lang.Throwable -> L48
            r3.close()     // Catch: java.lang.Exception -> L1e java.lang.Throwable -> L48
            goto L39
        L1e:
            r2 = move-exception
            goto L22
        L20:
            r2 = move-exception
            r3 = r4
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = "load config failure: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> L48
            r1.append(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L48
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)     // Catch: java.lang.Throwable -> L48
        L39:
            com.xiaomi.push.v.a(r3)
            com.xiaomi.push.dn$a r0 = r5.f1053a
            if (r0 != 0) goto L47
            com.xiaomi.push.dn$a r0 = new com.xiaomi.push.dn$a
            r0.<init>()
            r5.f1053a = r0
        L47:
            return
        L48:
            r0 = move-exception
            goto L4c
        L4a:
            r0 = move-exception
            r3 = r4
        L4c:
            com.xiaomi.push.v.a(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ax.d():void");
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1789a() {
        this.f1054a.clear();
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m1787a() throws Throwable {
        b();
        dn.a aVar = this.f1053a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public dn.a m1788a() throws Throwable {
        b();
        return this.f1053a;
    }

    public synchronized void a(a aVar) {
        this.f1054a.add(aVar);
    }
}

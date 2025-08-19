package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.service.XMJobService;

/* loaded from: classes3.dex */
public final class dy {

    /* renamed from: a, reason: collision with other field name */
    public static a f450a;

    /* renamed from: a, reason: collision with other field name */
    public static final String f451a = XMJobService.class.getCanonicalName();
    public static int a = 0;

    public interface a {
        void a();

        void a(boolean z);

        /* renamed from: a, reason: collision with other method in class */
        boolean mo1446a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m1445a() {
        a aVar = f450a;
        if (aVar == null) {
            return false;
        }
        return aVar.mo1446a();
    }

    public static synchronized void a() {
        if (f450a == null) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("[Alarm] stop alarm.");
        f450a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: Exception -> 0x009e, TRY_ENTER, TryCatch #1 {Exception -> 0x009e, blocks: (B:26:0x0074, B:19:0x005d, B:21:0x0067, B:24:0x0070, B:28:0x007f), top: B:37:0x0074 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r10) {
        /*
            java.lang.String r9 = "android.permission.BIND_JOB_SERVICE"
            android.content.Context r8 = r10.getApplicationContext()
            java.lang.String r1 = r8.getPackageName()
            java.lang.String r0 = "com.xiaomi.xmsf"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1a
            com.xiaomi.push.dz r0 = new com.xiaomi.push.dz
            r0.<init>(r8)
            com.xiaomi.push.dy.f450a = r0
            return
        L1a:
            android.content.pm.PackageManager r2 = r8.getPackageManager()
            r7 = 0
            java.lang.String r1 = r8.getPackageName()     // Catch: java.lang.Exception -> L2f
            r0 = 4
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r2, r1, r0)     // Catch: java.lang.Exception -> L2f
            android.content.pm.ServiceInfo[] r6 = r0.services     // Catch: java.lang.Exception -> L2f
            if (r6 == 0) goto L3d
            int r5 = r6.length     // Catch: java.lang.Exception -> L2f
            r4 = 0
            goto L72
        L2f:
            r0 = move-exception
        L30:
            java.lang.String r1 = "check service err : "
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
        L3d:
            boolean r0 = com.xiaomi.push.q.m1715a(r8)
            if (r0 == 0) goto L55
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r2 = "Should export service: "
            java.lang.String r1 = com.xiaomi.push.dy.f451a
            java.lang.String r0 = " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file"
            java.lang.String r0 = O.O.C(r2, r1, r0)
            r3.<init>(r0)
            throw r3
        L53:
            if (r4 != r2) goto L5d
        L55:
            com.xiaomi.push.dz r0 = new com.xiaomi.push.dz
            r0.<init>(r8)
            com.xiaomi.push.dy.f450a = r0
            return
        L5d:
            java.lang.String r1 = com.xiaomi.push.dy.f451a     // Catch: java.lang.Exception -> L9e
            java.lang.String r0 = r3.name     // Catch: java.lang.Exception -> L9e
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L70
            java.lang.String r0 = r3.permission     // Catch: java.lang.Exception -> L9e
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L9e
            if (r0 == 0) goto L70
            goto L55
        L70:
            int r7 = r7 + 1
        L72:
            if (r7 >= r5) goto L3d
            r3 = r6[r7]     // Catch: java.lang.Exception -> L9e
            java.lang.String r0 = r3.permission     // Catch: java.lang.Exception -> L9e
            boolean r0 = r9.equals(r0)     // Catch: java.lang.Exception -> L9e
            r2 = 1
            if (r0 == 0) goto L5d
            java.lang.String r1 = com.xiaomi.push.dy.f451a     // Catch: java.lang.Exception -> L9e
            java.lang.String r0 = r3.name     // Catch: java.lang.Exception -> L9e
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L9e
            if (r0 != 0) goto L55
            java.lang.String r0 = r3.name     // Catch: java.lang.Exception -> L53
            java.lang.Class r0 = com.xiaomi.push.q.a(r8, r0)     // Catch: java.lang.Exception -> L53
            java.lang.Class r0 = r0.getSuperclass()     // Catch: java.lang.Exception -> L53
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Exception -> L53
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> L53
            if (r0 == 0) goto L5d
            goto L55
        L9e:
            r0 = move-exception
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.dy.a(android.content.Context):void");
    }

    public static synchronized void a(boolean z) {
        if (f450a == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("timer is not initialized");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Alarm] register alarm. (");
        sb.append(z);
        sb.append(")");
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        f450a.a(z);
    }

    public static synchronized void a(Context context, int i) {
        int i2 = a;
        if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
            if (i != 2) {
                a = 0;
            } else {
                a = 2;
            }
        }
        int i3 = a;
        if (i2 != i3 && i3 == 2) {
            a();
            f450a = new eb(context);
        }
    }
}

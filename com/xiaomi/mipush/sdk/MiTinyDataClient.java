package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.xiaomi.push.ge;
import com.xiaomi.push.gi;
import com.xiaomi.push.gr;
import com.xiaomi.push.hd;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class MiTinyDataClient {
    public static final String PENDING_REASON_APPID = "com.xiaomi.xmpushsdk.tinydataPending.appId";
    public static final String PENDING_REASON_CHANNEL = "com.xiaomi.xmpushsdk.tinydataPending.channel";
    public static final String PENDING_REASON_INIT = "com.xiaomi.xmpushsdk.tinydataPending.init";

    public static class a {
        public static volatile a a;

        /* renamed from: a, reason: collision with other field name */
        public Context f129a;

        /* renamed from: a, reason: collision with other field name */
        public Boolean f131a;

        /* renamed from: a, reason: collision with other field name */
        public String f132a;

        /* renamed from: a, reason: collision with other field name */
        public C0480a f130a = new C0480a();

        /* renamed from: a, reason: collision with other field name */
        public final ArrayList<gi> f133a = new ArrayList<>();

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1142a() {
            if (this.f129a != null) {
                return true;
            }
            return false;
        }

        /* renamed from: com.xiaomi.mipush.sdk.MiTinyDataClient$a$a, reason: collision with other inner class name */
        public class C0480a {

            /* renamed from: a, reason: collision with other field name */
            public ScheduledFuture<?> f136a;

            /* renamed from: a, reason: collision with other field name */
            public ScheduledThreadPoolExecutor f137a = new TransmitScheduledThreadPoolExecutor(1);

            /* renamed from: a, reason: collision with other field name */
            public final ArrayList<gi> f135a = new ArrayList<>();

            /* renamed from: a, reason: collision with other field name */
            public final Runnable f134a = new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (C0480a.this.f135a.size() == 0) {
                        if (C0480a.this.f136a == null) {
                            return;
                        }
                        C0480a.this.f136a.cancel(false);
                        C0480a.this.f136a = null;
                        return;
                    }
                    C0480a.this.b();
                }
            };

            /* JADX INFO: Access modifiers changed from: private */
            public void a() {
                if (this.f136a == null) {
                    this.f136a = this.f137a.scheduleAtFixedRate(this.f134a, 1000L, 1000L, TimeUnit.MILLISECONDS);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b() {
                gi giVarRemove = this.f135a.remove(0);
                Iterator<hd> it = az.a(Arrays.asList(giVarRemove), a.this.f129a.getPackageName(), b.m1147a(a.this.f129a).m1148a(), 30720).iterator();
                while (it.hasNext()) {
                    hd next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MiTinyDataClient Send item by PushServiceClient.sendMessage(XmActionNotification).");
                    sb.append(giVarRemove.d());
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                    u.a(a.this.f129a).a((u) next, ge.Notification, true, (gr) null);
                }
            }

            public C0480a() {
            }

            public void a(final gi giVar) {
                this.f137a.execute(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiTinyDataClient.a.a.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        C0480a.this.f135a.add(giVar);
                        C0480a.this.a();
                    }
                });
            }
        }

        public static a a() {
            if (a == null) {
                synchronized (a.class) {
                    if (a == null) {
                        a = new a();
                    }
                }
            }
            return a;
        }

        private boolean b(Context context) {
            if (b.m1147a(context).m1148a() == null && !a(this.f129a)) {
                return true;
            }
            return false;
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m1141a(Context context) {
            if (context == null) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("context is null, MiTinyDataClientImp.init() failed.");
                return;
            }
            this.f129a = context;
            this.f131a = Boolean.valueOf(a(context));
            b(MiTinyDataClient.PENDING_REASON_INIT);
        }

        private boolean b(gi giVar) {
            if (az.a(giVar, false)) {
                return false;
            }
            if (this.f131a.booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiTinyDataClient Send item by PushServiceClient.sendTinyData(ClientUploadDataItem).");
                sb.append(giVar.d());
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                u.a(this.f129a).a(giVar);
                return true;
            }
            this.f130a.a(giVar);
            return true;
        }

        public synchronized void a(String str) {
            if (TextUtils.isEmpty(str)) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("channel is null, MiTinyDataClientImp.setChannel(String) failed.");
            } else {
                this.f132a = str;
                b(MiTinyDataClient.PENDING_REASON_CHANNEL);
            }
        }

        public void b(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MiTinyDataClient.processPendingList(");
            sb.append(str);
            sb.append(")");
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            synchronized (this.f133a) {
                arrayList.addAll(this.f133a);
                this.f133a.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m1143a((gi) it.next());
            }
        }

        private boolean a(Context context) {
            if (!u.a(context).m1193a()) {
                return true;
            }
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.xiaomi.xmsf", 4);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                    return false;
                }
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode >= 108) {
                    return true;
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public synchronized boolean m1143a(gi giVar) {
            boolean z;
            boolean z2;
            boolean z3 = false;
            if (giVar == null) {
                return false;
            }
            if (az.a(giVar, true)) {
                return false;
            }
            if (TextUtils.isEmpty(giVar.m1538a()) && TextUtils.isEmpty(this.f132a)) {
                z = true;
            } else {
                z = false;
            }
            if (!m1142a()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Context context = this.f129a;
            if (context == null || b(context)) {
                z3 = true;
            }
            if (!z2) {
                if (!z) {
                    if (!z3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiTinyDataClient Send item immediately.");
                        sb.append(giVar.d());
                        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                        if (TextUtils.isEmpty(giVar.d())) {
                            giVar.f(aj.a());
                        }
                        if (TextUtils.isEmpty(giVar.m1538a())) {
                            giVar.a(this.f132a);
                        }
                        if (TextUtils.isEmpty(giVar.c())) {
                            giVar.e(this.f129a.getPackageName());
                        }
                        if (giVar.a() <= 0) {
                            giVar.b(System.currentTimeMillis());
                        }
                        return b(giVar);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiTinyDataClient Pending ");
                    sb2.append(giVar.b());
                    sb2.append(" reason is ");
                    sb2.append(MiTinyDataClient.PENDING_REASON_APPID);
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MiTinyDataClient Pending ");
                sb3.append(giVar.b());
                sb3.append(" reason is ");
                sb3.append(MiTinyDataClient.PENDING_REASON_CHANNEL);
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb3));
            } else if (!z) {
                if (!z2) {
                    if (z3) {
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("MiTinyDataClient Pending ");
                        sb22.append(giVar.b());
                        sb22.append(" reason is ");
                        sb22.append(MiTinyDataClient.PENDING_REASON_APPID);
                        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb22));
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MiTinyDataClient Pending ");
                    sb4.append(giVar.b());
                    sb4.append(" reason is ");
                    sb4.append(MiTinyDataClient.PENDING_REASON_INIT);
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb4));
                }
            } else {
                StringBuilder sb32 = StringBuilderCache.get();
                sb32.append("MiTinyDataClient Pending ");
                sb32.append(giVar.b());
                sb32.append(" reason is ");
                sb32.append(MiTinyDataClient.PENDING_REASON_CHANNEL);
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb32));
            }
            a(giVar);
            return true;
        }

        private void a(gi giVar) {
            synchronized (this.f133a) {
                if (!this.f133a.contains(giVar)) {
                    this.f133a.add(giVar);
                    if (this.f133a.size() > 100) {
                        this.f133a.remove(0);
                    }
                }
            }
        }
    }

    public static void init(Context context, String str) {
        if (context == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("context is null, MiTinyDataClient.init(Context, String) failed.");
            return;
        }
        a.a().m1141a(context);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("channel is null or empty, MiTinyDataClient.init(Context, String) failed.");
        } else {
            a.a().a(str);
        }
    }

    public static boolean upload(Context context, gi giVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiTinyDataClient.upload ");
        sb.append(giVar.d());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        if (!a.a().m1142a()) {
            a.a().m1141a(context);
        }
        return a.a().m1143a(giVar);
    }

    public static boolean upload(String str, String str2, long j, String str3) {
        gi giVar = new gi();
        giVar.d(str);
        giVar.c(str2);
        giVar.a(j);
        giVar.b(str3);
        return a.a().m1143a(giVar);
    }

    public static boolean upload(Context context, String str, String str2, long j, String str3) {
        gi giVar = new gi();
        giVar.d(str);
        giVar.c(str2);
        giVar.a(j);
        giVar.b(str3);
        giVar.a(true);
        giVar.a("push_sdk_channel");
        return upload(context, giVar);
    }
}

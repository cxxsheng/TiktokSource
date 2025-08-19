package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.at;
import com.xiaomi.push.av;
import com.xiaomi.push.az;
import com.xiaomi.push.cr;
import com.xiaomi.push.ds;
import com.xiaomi.push.ge;
import com.xiaomi.push.gf;
import com.xiaomi.push.gi;
import com.xiaomi.push.gj;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import com.xiaomi.push.hk;
import com.xiaomi.push.ho;
import com.xiaomi.push.hp;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.ap;
import com.xiaomi.push.service.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class u {
    public static u a;

    /* renamed from: a, reason: collision with other field name */
    public static final ArrayList<a> f169a = new ArrayList<>();
    public static boolean b;

    /* renamed from: a, reason: collision with other field name */
    public long f170a;

    /* renamed from: a, reason: collision with other field name */
    public Context f171a;

    /* renamed from: a, reason: collision with other field name */
    public Handler f173a;

    /* renamed from: a, reason: collision with other field name */
    public Messenger f174a;

    /* renamed from: a, reason: collision with other field name */
    public List<Message> f177a = new ArrayList();
    public boolean c = false;

    /* renamed from: b, reason: collision with other field name */
    public String f179b = null;

    /* renamed from: a, reason: collision with other field name */
    public Intent f172a = null;

    /* renamed from: a, reason: collision with other field name */
    public Integer f175a = null;

    /* renamed from: a, reason: collision with other field name */
    public String f176a = null;

    /* renamed from: a, reason: collision with other field name */
    public boolean f178a = m1186c();

    public static class a<T extends hp<T, ?>> {
        public ge a;

        /* renamed from: a, reason: collision with other field name */
        public T f180a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f181a;
    }

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        m1180x5ba48fd7(contentResolver, uri, z, contentObserver);
    }

    /* renamed from: com_xiaomi_mipush_sdk_u_-1981199313_android_content_ContentResolver_registerContentObserver, reason: not valid java name */
    public static void m1180x5ba48fd7(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1981199313);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    public static synchronized u a(Context context) {
        if (a == null) {
            a = new u(context);
        }
        return a;
    }

    private synchronized int a() {
        return KevaSpAopHook.getSharedPreferences(this.f171a, "mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    public final void a(he heVar, boolean z) {
        ds.a(this.f171a.getApplicationContext()).a(this.f171a.getPackageName(), "E100003", heVar.a(), 6001, null);
        this.f172a = null;
        b.m1147a(this.f171a).f144a = heVar.a();
        Intent intentM1181a = m1181a();
        byte[] bArrA = ho.a(r.a(this.f171a, heVar, ge.Registration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("register fail, because msgBytes is null.");
            return;
        }
        intentM1181a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM1181a.putExtra("mipush_app_id", b.m1147a(this.f171a).m1148a());
        intentM1181a.putExtra("mipush_payload", bArrA);
        intentM1181a.putExtra("mipush_session", this.f176a);
        intentM1181a.putExtra("mipush_env_chanage", z);
        intentM1181a.putExtra("mipush_env_type", b.m1147a(this.f171a).a());
        if (!at.m1225a(this.f171a) || !m1196b()) {
            this.f172a = intentM1181a;
        } else {
            g();
            c(intentM1181a);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1190a() {
        b(m1181a());
    }

    public final void a(hk hkVar) {
        byte[] bArrA = ho.a(r.a(this.f171a, hkVar, ge.UnRegistration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM1181a.putExtra("mipush_app_id", b.m1147a(this.f171a).m1148a());
        intentM1181a.putExtra("mipush_payload", bArrA);
        c(intentM1181a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        if (z) {
            p pVarA = p.a(this.f171a);
            v vVar = v.DISABLE_PUSH;
            pVarA.a(vVar, "syncing");
            p.a(this.f171a).a(v.ENABLE_PUSH, "");
            a(str, vVar, true, (HashMap<String, String>) null);
            return;
        }
        p pVarA2 = p.a(this.f171a);
        v vVar2 = v.ENABLE_PUSH;
        pVarA2.a(vVar2, "syncing");
        p.a(this.f171a).a(v.DISABLE_PUSH, "");
        a(str, vVar2, true, (HashMap<String, String>) null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1191a(Context context) {
        if (com.xiaomi.push.j.m1702a()) {
            return;
        }
        q qVarA = h.a(context);
        if (q.HUAWEI.equals(qVarA)) {
            a((String) null, v.UPLOAD_HUAWEI_TOKEN, d.ASSEMBLE_PUSH_HUAWEI, "update");
        }
        if (q.OPPO.equals(qVarA)) {
            a((String) null, v.UPLOAD_COS_TOKEN, d.ASSEMBLE_PUSH_COS, "update");
        }
        if (q.VIVO.equals(qVarA)) {
            a((String) null, v.UPLOAD_FTOS_TOKEN, d.ASSEMBLE_PUSH_FTOS, "update");
        }
    }

    public final void a(String str, v vVar, d dVar, String str2) {
        p.a(this.f171a).a(vVar, "syncing");
        HashMap<String, String> mapM1166a = f.m1166a(this.f171a, dVar);
        mapM1166a.put("third_sync_reason", str2);
        a(str, vVar, false, mapM1166a);
    }

    public void a(int i, String str) {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.thirdparty");
        intentM1181a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM1181a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        b(intentM1181a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, v vVar, boolean z, HashMap<String, String> map) {
        hd hdVar;
        if (b.m1147a(this.f171a).m1154b() && at.m1225a(this.f171a)) {
            hd hdVar2 = new hd();
            hdVar2.a(true);
            Intent intentM1181a = m1181a();
            if (TextUtils.isEmpty(str)) {
                str = aj.a();
                hdVar2.a(str);
                hdVar = z ? new hd(str, true) : null;
                synchronized (p.class) {
                    p.a(this.f171a).m1176a(str);
                }
            } else {
                hdVar2.a(str);
                hdVar = z ? new hd(str, true) : null;
            }
            switch (AnonymousClass5.a[vVar.ordinal()]) {
                case 1:
                    go goVar = go.DisablePushMessage;
                    hdVar2.c(goVar.f630a);
                    hdVar.c(goVar.f630a);
                    if (map != null) {
                        hdVar2.a(map);
                        hdVar.a(map);
                    }
                    intentM1181a.setAction("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE");
                    break;
                case 2:
                    go goVar2 = go.EnablePushMessage;
                    hdVar2.c(goVar2.f630a);
                    hdVar.c(goVar2.f630a);
                    if (map != null) {
                        hdVar2.a(map);
                        hdVar.a(map);
                    }
                    intentM1181a.setAction("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE");
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    hdVar2.c(go.ThirdPartyRegUpdate.f630a);
                    if (map != null) {
                        hdVar2.a(map);
                        break;
                    }
                    break;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("type:");
            sb.append(vVar);
            sb.append(", ");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
            hdVar2.b(b.m1147a(this.f171a).m1148a());
            hdVar2.d(this.f171a.getPackageName());
            ge geVar = ge.Notification;
            a((u) hdVar2, geVar, false, (gr) null);
            if (z) {
                hdVar.b(b.m1147a(this.f171a).m1148a());
                hdVar.d(this.f171a.getPackageName());
                Context context = this.f171a;
                byte[] bArrA = ho.a(r.a(context, hdVar, geVar, false, context.getPackageName(), b.m1147a(this.f171a).m1148a()));
                if (bArrA != null) {
                    cr.a(this.f171a.getPackageName(), this.f171a, hdVar, geVar, bArrA.length);
                    intentM1181a.putExtra("mipush_payload", bArrA);
                    intentM1181a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM1181a.putExtra("mipush_app_id", b.m1147a(this.f171a).m1148a());
                    intentM1181a.putExtra("mipush_app_token", b.m1147a(this.f171a).b());
                    c(intentM1181a);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal = vVar.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal;
            if (map != null && map.get("third_sync_reason") != null) {
                Bundle bundle = new Bundle();
                bundle.putString("third_sync_reason", map.get("third_sync_reason"));
                messageObtain.setData(bundle);
            }
            this.f173a.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, gr grVar) {
        a((u) t2, geVar, !geVar.equals(ge.Registration), grVar);
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, gr grVar, boolean z2) {
        a(t2, geVar, z, true, grVar, z2);
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, boolean z2, gr grVar, boolean z3) {
        a(t2, geVar, z, z2, grVar, z3, this.f171a.getPackageName(), b.m1147a(this.f171a).m1148a());
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, boolean z2, gr grVar, boolean z3, String str, String str2) {
        a(t2, geVar, z, z2, grVar, z3, str, str2, true);
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, boolean z2, gr grVar, boolean z3, String str, String str2, boolean z4) {
        a(t2, geVar, z, z2, grVar, z3, str, str2, z4, true);
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, boolean z2, gr grVar, boolean z3, String str, String str2, boolean z4, boolean z5) {
        ha haVarB;
        if (z5 && !b.m1147a(this.f171a).m1156c()) {
            if (z2) {
                a((u) t2, geVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m1119a("drop the message before initialization.");
                return;
            }
        }
        if (z4) {
            haVarB = r.a(this.f171a, t2, geVar, z, str, str2);
        } else {
            haVarB = r.b(this.f171a, t2, geVar, z, str, str2);
        }
        if (grVar != null) {
            haVarB.a(grVar);
        }
        byte[] bArrA = ho.a(haVarB);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("send message fail, because msgBytes is null.");
            return;
        }
        cr.a(this.f171a.getPackageName(), this.f171a, t2, geVar, bArrA.length);
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM1181a.putExtra("mipush_payload", bArrA);
        intentM1181a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        c(intentM1181a);
    }

    public final void a(gi giVar) {
        Intent intentM1181a = m1181a();
        byte[] bArrA = ho.a(giVar);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM1181a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM1181a.putExtra("mipush_payload", bArrA);
        b(intentM1181a);
    }

    /* renamed from: a, reason: collision with other method in class */
    private Intent m1181a() {
        if (m1193a() && !"com.xiaomi.xmsf".equals(this.f171a.getPackageName())) {
            return d();
        }
        return e();
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m1184a() {
        String str = this.f179b;
        if (str != null) {
            return str;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f171a.getPackageManager(), "com.xiaomi.xmsf", 4).versionCode >= 106) {
                this.f179b = "com.xiaomi.push.service.XMPushService";
                return "com.xiaomi.push.service.XMPushService";
            }
        } catch (Exception unused) {
        }
        this.f179b = "com.xiaomi.xmsf.push.service.XMPushService";
        return "com.xiaomi.xmsf.push.service.XMPushService";
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1193a() {
        return this.f178a && 1 == b.m1147a(this.f171a).a();
    }

    public <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z) {
        a aVar = new a();
        aVar.f180a = t2;
        aVar.a = geVar;
        aVar.f181a = z;
        ArrayList<a> arrayList = f169a;
        synchronized (arrayList) {
            arrayList.add(aVar);
            if (arrayList.size() > 10) {
                arrayList.remove(0);
            }
        }
    }

    public void a(int i) {
        a(i, 0);
    }

    public void a(int i, int i2) {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM1181a.putExtra(an.F, this.f171a.getPackageName());
        intentM1181a.putExtra(an.G, i);
        intentM1181a.putExtra(an.H, i2);
        c(intentM1181a);
    }

    public void a(String str, String str2) {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM1181a.putExtra(an.F, this.f171a.getPackageName());
        intentM1181a.putExtra(an.L, str);
        intentM1181a.putExtra(an.M, str2);
        c(intentM1181a);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1192a(Intent intent) {
        intent.fillIn(m1181a(), 24);
        c(intent);
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1194a(int i) {
        if (!b.m1147a(this.f171a).m1154b()) {
            return false;
        }
        c(i);
        hd hdVar = new hd();
        hdVar.a(aj.a());
        hdVar.b(b.m1147a(this.f171a).m1148a());
        hdVar.d(this.f171a.getPackageName());
        hdVar.c(go.ClientABTest.f630a);
        HashMap map = new HashMap();
        hdVar.f769a = map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        map.put("boot_mode", StringBuilderCache.release(sb));
        a(this.f171a).a((u) hdVar, ge.Notification, false, (gr) null);
        return true;
    }

    private void g() {
        this.f170a = SystemClock.elapsedRealtime();
    }

    /* renamed from: b, reason: collision with other method in class */
    public final void m1195b() {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        c(intentM1181a);
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m1197c() {
        if (this.f172a != null) {
            g();
            c(this.f172a);
            this.f172a = null;
        }
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f171a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private Intent c() {
        if (m1193a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui china channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f171a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m1184a());
        intent.putExtra("mipush_app_package", packageName);
        h();
        return intent;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f171a.getPackageName();
        i();
        intent.setComponent(new ComponentName(this.f171a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    private void h() {
        try {
            PackageManager packageManager = this.f171a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f171a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void i() {
        try {
            PackageManager packageManager = this.f171a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f171a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1189a() {
        return this.f170a;
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m1186c() {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f171a.getPackageManager(), "com.xiaomi.xmsf", 4);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                return false;
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode < 105) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m1187d() {
        if (m1193a()) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f171a.getPackageManager(), "com.xiaomi.xmsf", 4).versionCode >= 108) {
                    return true;
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: e, reason: collision with other method in class */
    private boolean m1188e() {
        String packageName = this.f171a.getPackageName();
        if (packageName.contains("miui") || packageName.contains("xiaomi") || (this.f171a.getApplicationInfo().flags & 1) != 0) {
            return true;
        }
        return false;
    }

    public void f() {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM1181a.putExtra(an.F, this.f171a.getPackageName());
        intentM1181a.putExtra(an.K, az.b(this.f171a.getPackageName()));
        c(intentM1181a);
    }

    /* renamed from: com.xiaomi.mipush.sdk.u$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[v.values().length];
            a = iArr;
            try {
                iArr[v.DISABLE_PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[v.ENABLE_PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[v.UPLOAD_HUAWEI_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[v.UPLOAD_FCM_TOKEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[v.UPLOAD_COS_TOKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[v.UPLOAD_FTOS_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1196b() {
        if (!m1193a() || !m1188e()) {
            return true;
        }
        if (this.f175a == null) {
            Integer numValueOf = Integer.valueOf(ap.a(this.f171a).a());
            this.f175a = numValueOf;
            if (numValueOf.intValue() == 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "u_b");
                android_content_ContentResolver_fork_by_transmit_registerContentObserver(this.f171a.getContentResolver(), ap.a(this.f171a).m1779a(), false, new ContentObserver(transmitHandler) { // from class: com.xiaomi.mipush.sdk.u.3
                    public AsyncContext _async_context;

                    /* renamed from: com_xiaomi_mipush_sdk_u$3_-668118677_android_content_ContentResolver_unregisterContentObserver, reason: not valid java name */
                    public static void m1200xacbbca4a(ContentResolver contentResolver, ContentObserver contentObserver) {
                        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
                            contentResolver.unregisterContentObserver(contentObserver);
                            return;
                        }
                        Object[] objArr = {contentObserver};
                        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                            contentResolver.unregisterContentObserver(contentObserver);
                            return;
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                        extraInfo.setHashTokenValue(-668118677);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                        contentResolver.unregisterContentObserver(contentObserver);
                    }

                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_xiaomi_mipush_sdk_u$3_fork_by_transmit_onChange(z);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public void com_xiaomi_mipush_sdk_u$3_fork_by_transmit_onChange(boolean z) {
                        u uVar = u.this;
                        uVar.f175a = Integer.valueOf(ap.a(uVar.f171a).a());
                        if (u.this.f175a.intValue() != 0) {
                            m1200xacbbca4a(u.this.f171a.getContentResolver(), this);
                            if (at.m1225a(u.this.f171a)) {
                                u.this.m1197c();
                            }
                        }
                    }
                });
            }
        }
        if (this.f175a.intValue() != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m1198d() {
        boolean z;
        ArrayList<a> arrayList = f169a;
        synchronized (arrayList) {
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                z = true;
            } else {
                z = false;
            }
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                a next = it.next();
                a(next.f180a, next.a, next.f181a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f169a.clear();
        }
    }

    /* renamed from: e, reason: collision with other method in class */
    public void m1199e() {
        String packageName;
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.CLEAR_HEADSUPNOTIFICATION");
        ContextWrapper contextWrapper = (ContextWrapper) av.a("android.app.ActivityThread", "currentApplication", new Object[0]);
        if (contextWrapper != null && contextWrapper.getApplicationContext() != null) {
            packageName = contextWrapper.getApplicationContext().getPackageName();
        } else {
            packageName = null;
        }
        String packageName2 = this.f171a.getPackageName();
        if (!TextUtils.isEmpty(packageName) && !packageName.equals(packageName2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("application package name: ");
            sb.append(packageName);
            sb.append(", not equals context package name: ");
            sb.append(packageName2);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        } else {
            packageName = packageName2;
        }
        intentM1181a.putExtra(an.F, packageName);
        c(intentM1181a);
    }

    private void b(Intent intent) {
        try {
            if (!com.xiaomi.push.j.m1702a() && Build.VERSION.SDK_INT >= 26) {
                d(intent);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.f171a, intent);
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public u(Context context) {
        this.f171a = context.getApplicationContext();
        b = m1187d();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.xiaomi.mipush.sdk.u.1
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_xiaomi_mipush_sdk_u$1_fork_by_async_dispatchMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_xiaomi_mipush_sdk_u$1_fork_by_async_dispatchMessage(Message message) {
                if (message.what == 19) {
                    String str = (String) message.obj;
                    int i = message.arg1;
                    synchronized (p.class) {
                        if (p.a(u.this.f171a).m1177a(str)) {
                            if (p.a(u.this.f171a).a(str) < 10) {
                                String string = "";
                                if (message.getData() != null) {
                                    string = message.getData().getString("third_sync_reason");
                                }
                                v vVar = v.DISABLE_PUSH;
                                if (vVar.ordinal() != i || !"syncing".equals(p.a(u.this.f171a).a(vVar))) {
                                    v vVar2 = v.ENABLE_PUSH;
                                    if (vVar2.ordinal() != i || !"syncing".equals(p.a(u.this.f171a).a(vVar2))) {
                                        v vVar3 = v.UPLOAD_HUAWEI_TOKEN;
                                        if (vVar3.ordinal() == i && "syncing".equals(p.a(u.this.f171a).a(vVar3))) {
                                            HashMap<String, String> mapM1166a = f.m1166a(u.this.f171a, d.ASSEMBLE_PUSH_HUAWEI);
                                            mapM1166a.put("third_sync_reason", string);
                                            u.this.a(str, vVar3, false, mapM1166a);
                                        } else {
                                            v vVar4 = v.UPLOAD_FCM_TOKEN;
                                            if (vVar4.ordinal() == i && "syncing".equals(p.a(u.this.f171a).a(vVar4))) {
                                                u uVar = u.this;
                                                uVar.a(str, vVar4, false, f.m1166a(uVar.f171a, d.ASSEMBLE_PUSH_FCM));
                                            } else {
                                                v vVar5 = v.UPLOAD_COS_TOKEN;
                                                if (vVar5.ordinal() == i && "syncing".equals(p.a(u.this.f171a).a(vVar5))) {
                                                    HashMap<String, String> mapM1166a2 = f.m1166a(u.this.f171a, d.ASSEMBLE_PUSH_COS);
                                                    mapM1166a2.put("third_sync_reason", string);
                                                    u.this.a(str, vVar5, false, mapM1166a2);
                                                } else {
                                                    v vVar6 = v.UPLOAD_FTOS_TOKEN;
                                                    if (vVar6.ordinal() == i && "syncing".equals(p.a(u.this.f171a).a(vVar6))) {
                                                        HashMap<String, String> mapM1166a3 = f.m1166a(u.this.f171a, d.ASSEMBLE_PUSH_FTOS);
                                                        mapM1166a3.put("third_sync_reason", string);
                                                        u.this.a(str, vVar6, false, mapM1166a3);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        u.this.a(str, vVar2, true, (HashMap<String, String>) null);
                                    }
                                } else {
                                    u.this.a(str, vVar, true, (HashMap<String, String>) null);
                                }
                                p.a(u.this.f171a).b(str);
                            } else {
                                p.a(u.this.f171a).c(str);
                            }
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "u_<init>_a");
        this.f173a = transmitHandler;
        if (com.xiaomi.push.j.m1703a(context)) {
            com.xiaomi.push.service.g.a(new g.b() { // from class: com.xiaomi.mipush.sdk.u.2
            });
        }
        Intent intentB = b();
        if (intentB != null) {
            b(intentB);
        }
    }

    private void c(Intent intent) {
        boolean z;
        int iA;
        ah ahVarA = ah.a(this.f171a);
        int iA2 = gj.ServiceBootMode.a();
        gf gfVar = gf.START;
        int iA3 = ahVarA.a(iA2, gfVar.a());
        int iA4 = a();
        gf gfVar2 = gf.BIND;
        if (iA3 == gfVar2.a() && b) {
            z = true;
            iA = gfVar2.a();
        } else {
            z = false;
            iA = gfVar.a();
        }
        if (iA != iA4) {
            m1194a(iA);
        }
        if (z) {
            d(intent);
        } else {
            b(intent);
        }
    }

    private synchronized void c(int i) {
        KevaSpAopHook.getSharedPreferences(this.f171a, "mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private synchronized void d(Intent intent) {
        if (this.c) {
            Message messageA = a(intent);
            if (this.f177a.size() >= 50) {
                this.f177a.remove(0);
            }
            this.f177a.add(messageA);
            return;
        }
        if (this.f174a == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.f171a, intent, new ServiceConnection() { // from class: com.xiaomi.mipush.sdk.u.4
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_xiaomi_mipush_sdk_u$4_fork_by_transmit_onServiceConnected(componentName, iBinder);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    u.this.f174a = null;
                    u.this.c = false;
                }

                public void com_xiaomi_mipush_sdk_u$4_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    synchronized (u.this) {
                        u.this.f174a = new Messenger(iBinder);
                        u.this.c = false;
                        Iterator it = u.this.f177a.iterator();
                        while (it.hasNext()) {
                            try {
                                AsyncStackHandler.send(u.this.f174a, (Message) it.next());
                            } catch (RemoteException e) {
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                            }
                        }
                        u.this.f177a.clear();
                    }
                }
            }, 1);
            this.c = true;
            this.f177a.clear();
            this.f177a.add(a(intent));
        } else {
            try {
                AsyncStackHandler.send(this.f174a, a(intent));
            } catch (RemoteException unused) {
                this.f174a = null;
                this.c = false;
            }
        }
    }

    public void b(int i) {
        Intent intentM1181a = m1181a();
        intentM1181a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM1181a.putExtra(an.F, this.f171a.getPackageName());
        intentM1181a.putExtra(an.I, i);
        String str = an.K;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f171a.getPackageName());
        sb.append(i);
        intentM1181a.putExtra(str, az.b(StringBuilderCache.release(sb)));
        c(intentM1181a);
    }

    public final <T extends hp<T, ?>> void a(T t2, ge geVar, boolean z, gr grVar) {
        a(t2, geVar, z, true, grVar, true);
    }
}

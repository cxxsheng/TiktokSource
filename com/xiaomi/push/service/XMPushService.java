package com.xiaomi.push.service;

import O.O;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.bg;
import com.xiaomi.push.cf;
import com.xiaomi.push.cm;
import com.xiaomi.push.cs;
import com.xiaomi.push.cw;
import com.xiaomi.push.da;
import com.xiaomi.push.ds;
import com.xiaomi.push.dy;
import com.xiaomi.push.en;
import com.xiaomi.push.eo;
import com.xiaomi.push.eq;
import com.xiaomi.push.ex;
import com.xiaomi.push.ez;
import com.xiaomi.push.fa;
import com.xiaomi.push.fc;
import com.xiaomi.push.fe;
import com.xiaomi.push.ff;
import com.xiaomi.push.fh;
import com.xiaomi.push.fj;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fy;
import com.xiaomi.push.fz;
import com.xiaomi.push.gc;
import com.xiaomi.push.ge;
import com.xiaomi.push.gj;
import com.xiaomi.push.ha;
import com.xiaomi.push.he;
import com.xiaomi.push.ho;
import com.xiaomi.push.ht;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.n;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class XMPushService extends Service implements fc {
    public static boolean b;
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public long f969a;

    /* renamed from: a, reason: collision with other field name */
    public ContentObserver f970a;

    /* renamed from: a, reason: collision with other field name */
    public Messenger f971a;

    /* renamed from: a, reason: collision with other field name */
    public ex f972a;

    /* renamed from: a, reason: collision with other field name */
    public ez f973a;

    /* renamed from: a, reason: collision with other field name */
    public fa f974a;

    /* renamed from: a, reason: collision with other field name */
    public a f976a;

    /* renamed from: a, reason: collision with other field name */
    public f f977a;

    /* renamed from: a, reason: collision with other field name */
    public k f978a;

    /* renamed from: a, reason: collision with other field name */
    public r f979a;

    /* renamed from: a, reason: collision with other field name */
    public t f980a;

    /* renamed from: a, reason: collision with other field name */
    public ak f981a;

    /* renamed from: a, reason: collision with other field name */
    public as f982a;

    /* renamed from: a, reason: collision with other field name */
    public com.xiaomi.push.service.h f983a;

    /* renamed from: a, reason: collision with other field name */
    public com.xiaomi.push.service.n f984a;

    /* renamed from: a, reason: collision with other field name */
    public Object f986a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f989a;

    /* renamed from: b, reason: collision with other field name */
    public int f990b;

    /* renamed from: a, reason: collision with other field name */
    public Class f985a = XMJobService.class;
    public int c = -1;

    /* renamed from: a, reason: collision with other field name */
    public Collection<aa> f988a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a, reason: collision with other field name */
    public ArrayList<n> f987a = new ArrayList<>();

    /* renamed from: a, reason: collision with other field name */
    public fe f975a = new fe() { // from class: com.xiaomi.push.service.XMPushService.1
        @Override // com.xiaomi.push.fe
        public void a(fn fnVar) {
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(xMPushService.new m(fnVar));
        }

        @Override // com.xiaomi.push.fe
        public void a(eq eqVar) {
            if (com.xiaomi.push.service.e.a(eqVar)) {
                at.a().a(eqVar.e(), SystemClock.elapsedRealtime(), XMPushService.this.m1738a());
            }
            XMPushService xMPushService = XMPushService.this;
            xMPushService.a(xMPushService.new d(eqVar));
        }
    };

    public interface n {
        /* renamed from: a */
        void mo1523a();
    }

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        m1724x94404c1a(contentResolver, uri, z, contentObserver);
    }

    /* renamed from: com_xiaomi_push_service_XMPushService_-1039407533_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m1722x4912434f(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1039407533);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* renamed from: com_xiaomi_push_service_XMPushService_-2091397555_android_content_ContentResolver_unregisterContentObserver, reason: not valid java name */
    public static void m1723x1709f8c3(ContentResolver contentResolver, ContentObserver contentObserver) {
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
        extraInfo.setHashTokenValue(-2091397555);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    /* renamed from: com_xiaomi_push_service_XMPushService_-423348385_android_content_ContentResolver_registerContentObserver, reason: not valid java name */
    public static void m1724x94404c1a(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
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
        extraInfo.setHashTokenValue(-423348385);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    private void h() {
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_xiaomi_push_service_XMPushService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_xiaomi_push_service_XMPushService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        ServiceLifecycleHook.onStartCommand(this, intent, i2, i3);
        return com_xiaomi_push_service_XMPushService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i2, i3);
    }

    /* renamed from: e, reason: collision with other method in class */
    public static boolean m1733e() {
        return b;
    }

    /* renamed from: b, reason: collision with other method in class */
    public com.xiaomi.push.service.h m1744b() {
        return this.f983a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m1738a() {
        if (this.c < 0) {
            this.c = com.xiaomi.push.g.a((Context) this, "com.xiaomi.xmsf");
        }
        return this.c;
    }

    /* renamed from: a, reason: collision with other method in class */
    private int[] m1731a() {
        String[] strArrSplit;
        String strA = ah.a(getApplicationContext()).a(gj.FallDownTimeRange.a(), "");
        if (!TextUtils.isEmpty(strA) && (strArrSplit = strA.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                iArr[1] = iIntValue;
                int i2 = iArr[0];
                if (i2 >= 0 && i2 <= 23 && iIntValue >= 0 && iIntValue <= 23 && i2 != iIntValue) {
                    return iArr;
                }
            } catch (NumberFormatException e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse falldown time range failure: ");
                sb.append(e2);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    private String a() {
        String strM1700a = com.xiaomi.push.j.m1700a("ro.miui.region");
        return TextUtils.isEmpty(strM1700a) ? com.xiaomi.push.j.m1700a("ro.product.locale.region") : strM1700a;
    }

    public static void a(String str) {
        if (com.xiaomi.push.m.China.name().equals(str)) {
            cf.a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            cf.a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            cf.a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            cf.a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            cf.a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            cf.a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            cf.a("resolver.msg.xiaomi.net", "111.202.1.252:443");
        }
    }

    private void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("digest");
        com.xiaomi.push.service.m.a(getApplicationContext()).m1804a(string);
        cm.a(this, string);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1741a() {
        if (SystemClock.elapsedRealtime() - this.f969a >= ff.a() && com.xiaomi.push.at.c(this)) {
            b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:387:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(android.content.Intent r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.XMPushService.d(android.content.Intent):void");
    }

    public void a(final String str, final byte[] bArr, boolean z) {
        Collection<am.b> collectionM1772a = am.a().m1772a("5");
        if (collectionM1772a.isEmpty()) {
            if (z) {
                com.xiaomi.push.service.t.b(str, bArr);
            }
        } else if (collectionM1772a.iterator().next().f1032a == am.c.binded) {
            a(new j(4) { // from class: com.xiaomi.push.service.XMPushService.3
                public CallbackRunnable _d_p;

                @Override // com.xiaomi.push.service.XMPushService.j
                public String a() {
                    return "send mi push message";
                }

                @Override // com.xiaomi.push.service.XMPushService.j
                /* renamed from: a */
                public void mo1453a() {
                    try {
                        w.a(XMPushService.this, str, bArr);
                    } catch (fh e2) {
                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                        XMPushService.this.a(10, e2);
                    }
                }
            });
        } else if (z) {
            com.xiaomi.push.service.t.b(str, bArr);
        }
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m1119a("register request without payload");
            return;
        }
        ha haVar = new ha();
        try {
            ho.a(haVar, bArr);
            if (haVar.f750a == ge.Registration) {
                he heVar = new he();
                try {
                    ho.a(heVar, haVar.m1610a());
                    a(new com.xiaomi.push.service.s(this, haVar.b(), heVar.b(), heVar.c(), bArr));
                    ds.a(getApplicationContext()).a(haVar.b(), "E100003", heVar.a(), 6002, null);
                    return;
                } catch (ht e2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("app register error. ");
                    sb.append(e2);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                    com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                    return;
                }
            }
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
            com.xiaomi.channel.commonutils.logger.b.m1119a("register request with invalid payload");
        } catch (ht e3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("app register fail. ");
            sb2.append(e3);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
            com.xiaomi.push.service.t.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    private fn a(fn fnVar, String str, String str2) {
        am amVarA = am.a();
        List<String> listM1773a = amVarA.m1773a(str);
        if (listM1773a.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open channel should be called first before sending a packet, pkg=");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return null;
        }
        fnVar.o(str);
        String strK = fnVar.k();
        if (TextUtils.isEmpty(strK)) {
            strK = listM1773a.get(0);
            fnVar.l(strK);
        }
        am.b bVarA = amVarA.a(strK, fnVar.m());
        if (!m1747c()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("drop a packet as the channel is not connected, chid=");
            sb2.append(strK);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            return null;
        }
        if (bVarA == null || bVarA.f1032a != am.c.binded) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("drop a packet as the channel is not opened, chid=");
            sb3.append(strK);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
            return null;
        }
        if (!TextUtils.equals(str2, bVarA.i)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("invalid session. ");
            sb4.append(str2);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb4));
            return null;
        }
        return fnVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1730a(String str, Intent intent) {
        am.b bVarA = am.a().a(str, intent.getStringExtra(an.s));
        boolean z = false;
        if (bVarA == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(an.f14250J);
        String stringExtra2 = intent.getStringExtra(an.B);
        if (!TextUtils.isEmpty(bVarA.i) && !TextUtils.equals(stringExtra, bVarA.i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("session changed. old session=");
            sb.append(bVarA.i);
            sb.append(", new session=");
            sb.append(stringExtra);
            sb.append(" chid = ");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            z = true;
        }
        if (stringExtra2.equals(bVarA.h)) {
            return z;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("security changed. chid = ");
        sb2.append(str);
        sb2.append(" sechash = ");
        sb2.append(com.xiaomi.push.az.a(stringExtra2));
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
        return true;
    }

    private am.b a(String str, Intent intent) {
        am.b bVarA = am.a().a(str, intent.getStringExtra(an.s));
        if (bVarA == null) {
            bVarA = new am.b(this);
        }
        bVarA.g = intent.getStringExtra(an.v);
        bVarA.f1037b = intent.getStringExtra(an.s);
        bVarA.c = intent.getStringExtra(an.z);
        bVarA.f1034a = intent.getStringExtra(an.F);
        bVarA.e = intent.getStringExtra(an.D);
        bVarA.f = intent.getStringExtra(an.E);
        bVarA.f1036a = intent.getBooleanExtra(an.C, false);
        bVarA.h = intent.getStringExtra(an.B);
        bVarA.i = intent.getStringExtra(an.f14250J);
        bVarA.d = intent.getStringExtra(an.A);
        bVarA.f1033a = this.f983a;
        bVarA.a((Messenger) intent.getParcelableExtra(an.N));
        bVarA.f1026a = getApplicationContext();
        am.a().a(bVarA);
        return bVarA;
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        am.b bVarA = am.a().a(str, str2);
        if (bVarA != null) {
            a(new s(bVarA, i2, str4, str3));
        }
        am.a().m1776a(str, str2);
    }

    private void a(String str, int i2) {
        Collection<am.b> collectionM1772a = am.a().m1772a(str);
        if (collectionM1772a != null) {
            for (am.b bVar : collectionM1772a) {
                if (bVar != null) {
                    a(new s(bVar, i2, null, null));
                }
            }
        }
        am.a().m1775a(str);
    }

    public void a(j jVar, long j2) {
        try {
            this.f984a.a(jVar, j2);
        } catch (IllegalStateException e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't execute job err = ");
            sb.append(e2.getMessage());
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    public void a(eq eqVar) throws fh {
        ez ezVar = this.f973a;
        if (ezVar != null) {
            ezVar.b(eqVar);
            return;
        }
        throw new fh("try send msg while connection is null.");
    }

    public void a(eq[] eqVarArr) throws fh {
        ez ezVar = this.f973a;
        if (ezVar != null) {
            ezVar.a(eqVarArr);
            return;
        }
        throw new fh("try send msg while connection is null.");
    }

    public void a(boolean z) {
        this.f982a.a(z);
    }

    public void a(am.b bVar) {
        if (bVar != null) {
            long jA = bVar.a();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule rebind job in ");
            sb.append(jA / 1000);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            a(new b(bVar), jA);
        }
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        ez ezVar = this.f973a;
        sb.append(ezVar == null ? null : Integer.valueOf(ezVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        ez ezVar2 = this.f973a;
        if (ezVar2 != null) {
            ezVar2.b(i2, exc);
            this.f973a = null;
        }
        a(7);
        a(4);
        am.a().a(this, i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1742a() {
        boolean zM1225a = com.xiaomi.push.at.m1225a((Context) this);
        boolean z = am.a().m1770a() > 0;
        boolean z2 = !m1746b();
        boolean zM1736h = m1736h();
        boolean z3 = !m1735g();
        if (zM1225a && z && z2 && zM1736h && z3) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;", Boolean.valueOf(zM1225a), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(zM1736h), Boolean.valueOf(z3)));
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.h m1740a() {
        return new com.xiaomi.push.service.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) throws InterruptedException {
        try {
            com.xiaomi.push.af.a();
            int i2 = 100;
            while (!com.xiaomi.push.at.b(context)) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
                i2--;
                if (i2 <= 0) {
                    return false;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("network connectivity ok.");
        } catch (Exception unused2) {
        }
        return true;
    }

    public void a(int i2) {
        this.f984a.a(i2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1743a(int i2) {
        return this.f984a.m1811a(i2);
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
        en.a().a(ezVar);
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar, int i2, Exception exc) {
        en.a().a(ezVar, i2, exc);
        if (m1737i()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.fc
    public void a(ez ezVar, Exception exc) {
        en.a().a(ezVar, exc);
        c(false);
        if (m1737i()) {
            return;
        }
        a(false);
    }

    public void a(n nVar) {
        synchronized (this.f987a) {
            this.f987a.add(nVar);
        }
    }

    public class h extends j {
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.c();
        }

        public h() {
            super(65535);
        }
    }

    public class i extends j {
        public CallbackRunnable _d_p;
        public Intent a;

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() throws NumberFormatException {
            XMPushService.this.d(this.a);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Handle intent action = ");
            sb.append(this.a.getAction());
            return StringBuilderCache.release(sb);
        }

        public i(Intent intent) {
            super(15);
            this.a = intent;
        }
    }

    public static class c extends j {
        public CallbackRunnable _d_p;
        public final am.b a;

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            this.a.a(am.c.unbind, 1, 21, (String) null, (String) null);
        }

        public int hashCode() {
            return this.a.g.hashCode();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind time out. chid=");
            sb.append(this.a.g);
            return StringBuilderCache.release(sb);
        }

        public c(am.b bVar) {
            super(12);
            this.a = bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            return TextUtils.equals(((c) obj).a.g, this.a.g);
        }
    }

    public class g extends j {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public Exception f999a;
        public int b;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.a(this.b, this.f999a);
        }

        public g(int i, Exception exc) {
            super(2);
            this.b = i;
            this.f999a = exc;
        }
    }

    public class l extends j {
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.f984a.m1809a();
        }

        public l() {
            super(5);
        }
    }

    public class m extends j {
        public CallbackRunnable _d_p;
        public fn a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.f981a.a(this.a);
        }

        public m(fn fnVar) {
            super(8);
            this.a = fnVar;
        }
    }

    private void i() {
        synchronized (this.f987a) {
            this.f987a.clear();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public ez m1739a() {
        return this.f973a;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1747c() {
        ez ezVar = this.f973a;
        if (ezVar != null && ezVar.m1493c()) {
            return true;
        }
        return false;
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1748d() {
        ez ezVar = this.f973a;
        if (ezVar != null && ezVar.m1492b()) {
            return true;
        }
        return false;
    }

    public class b extends j {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public am.b f997a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind the client. ");
            sb.append(this.f997a.g);
            return StringBuilderCache.release(sb);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            try {
                if (!XMPushService.this.m1747c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                am amVarA = am.a();
                am.b bVar = this.f997a;
                am.b bVarA = amVarA.a(bVar.g, bVar.f1037b);
                if (bVarA == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ignore bind because the channel ");
                    sb.append(this.f997a.g);
                    sb.append(" is removed ");
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    return;
                }
                if (bVarA.f1032a == am.c.unbind) {
                    bVarA.a(am.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f973a.a(bVarA);
                    eo.a(XMPushService.this, bVarA);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("trying duplicate bind, ingore! ");
                    sb2.append(bVarA.f1032a);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                }
            } catch (Exception e) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Meet error when trying to bind. ");
                sb3.append(e);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb3));
                XMPushService.this.a(10, e);
            } catch (Throwable unused) {
            }
        }

        public b(am.b bVar) {
            super(9);
            this.f997a = bVar;
        }
    }

    public class d extends j {
        public CallbackRunnable _d_p;
        public eq a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.f981a.a(this.a);
            if (com.xiaomi.push.service.e.a(this.a)) {
                XMPushService.this.a(new at.a(), 15000L);
            }
        }

        public d(eq eqVar) {
            super(8);
            this.a = eqVar;
        }
    }

    public static abstract class j extends n.b {
        public CallbackRunnable _d_p;

        public abstract String a();

        /* renamed from: a */
        public abstract void mo1453a();

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i != 4 && i != 8) {
                com.xiaomi.channel.commonutils.logger.b.m1120a(com.xiaomi.channel.commonutils.logger.a.a, a());
            }
            mo1453a();
        }

        public j(int i) {
            super(i);
        }
    }

    public class p extends j {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public am.b f1003a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rebind the client. ");
            sb.append(this.f1003a.g);
            return StringBuilderCache.release(sb);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            try {
                this.f1003a.a(am.c.unbind, 1, 16, (String) null, (String) null);
                ez ezVar = XMPushService.this.f973a;
                am.b bVar = this.f1003a;
                ezVar.a(bVar.g, bVar.f1037b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.a(xMPushService.new b(this.f1003a), 300L);
            } catch (fh e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                XMPushService.this.a(10, e);
            }
        }

        public p(am.b bVar) {
            super(4);
            this.f1003a = bVar;
        }
    }

    public class s extends j {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public am.b f1004a;

        /* renamed from: a, reason: collision with other field name */
        public String f1005a;
        public int b;

        /* renamed from: b, reason: collision with other field name */
        public String f1006b;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbind the channel. ");
            sb.append(this.f1004a.g);
            return StringBuilderCache.release(sb);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            if (this.f1004a.f1032a != am.c.unbind && XMPushService.this.f973a != null) {
                try {
                    ez ezVar = XMPushService.this.f973a;
                    am.b bVar = this.f1004a;
                    ezVar.a(bVar.g, bVar.f1037b);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
            this.f1004a.a(am.c.unbind, this.b, 0, this.f1006b, this.f1005a);
        }

        public s(am.b bVar, int i, String str, String str2) {
            super(9);
            this.f1004a = bVar;
            this.b = i;
            this.f1005a = str;
            this.f1006b = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (m1742a()) {
            if (!dy.m1445a()) {
                dy.a(true);
                return;
            }
            return;
        }
        dy.a();
    }

    /* renamed from: f, reason: collision with other method in class */
    private boolean m1734f() {
        if (SystemClock.elapsedRealtime() - this.f969a < 30000) {
            return false;
        }
        return com.xiaomi.push.at.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g, reason: collision with other method in class */
    public boolean m1735g() {
        if (!"com.xiaomi.xmsf".equals(getPackageName()) || Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) != 1) {
            return false;
        }
        return true;
    }

    private boolean k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return ah.a(this).a(gj.ForegroundServiceSwitch.a(), false);
    }

    public class a extends BroadcastReceiver {
        public AsyncContext _async_context;

        /* renamed from: a, reason: collision with other field name */
        public final Object f996a;

        public void com_xiaomi_push_service_XMPushService$a_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_XMPushService$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_XMPushService$a_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f996a) {
                try {
                    this.f996a.notifyAll();
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Alarm] notify lock. ");
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        }

        public a() {
            this.f996a = new Object();
        }

        private void a(long j) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f996a) {
                try {
                    this.f996a.wait(j);
                } catch (InterruptedException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Alarm] interrupt from waiting state. ");
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        }

        public void com_xiaomi_push_service_XMPushService$a__onReceive$___twin___(Context context, Intent intent) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (an.q.equals(intent.getAction())) {
                if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                    com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
                    try {
                        Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                        intent2.putExtra("time_stamp", System.currentTimeMillis());
                        intent2.setAction("com.xiaomi.push.timer");
                        ServiceClient.getInstance(context).startServiceSafely(intent2);
                        a(PageSessionHandleDelay.DEFAULT);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Alarm] heartbeat alarm finish in ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("[Alarm] cancel the old ping timer");
            dy.a();
        }

        public static void com_xiaomi_push_service_XMPushService$a_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(a aVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_XMPushService$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(aVar, context, intent);
        }

        public static void com_xiaomi_push_service_XMPushService$a_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(a aVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            aVar.com_xiaomi_push_service_XMPushService$a__onReceive$___twin___(context, intent);
        }
    }

    public class e extends j {
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            if (XMPushService.this.m1742a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("should not connect. quit the job.");
        }

        public e() {
            super(1);
        }
    }

    public class o extends j {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public boolean f1002a;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            if (XMPushService.this.m1747c()) {
                try {
                    if (!this.f1002a) {
                        eo.a();
                    }
                    XMPushService.this.f973a.b(this.f1002a);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    XMPushService.this.a(10, e);
                }
            }
        }

        public o(boolean z) {
            super(4);
            this.f1002a = z;
        }
    }

    public class q extends j {
        public CallbackRunnable _d_p;

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* renamed from: a */
        public void mo1453a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m1742a()) {
                XMPushService xMPushService = XMPushService.this;
                if (!xMPushService.a(xMPushService.getApplicationContext())) {
                    return;
                }
                XMPushService.this.f();
            }
        }

        public q() {
            super(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        ez ezVar = this.f973a;
        if (ezVar != null && ezVar.m1492b()) {
            com.xiaomi.channel.commonutils.logger.b.d("try to connect while connecting.");
            return;
        }
        ez ezVar2 = this.f973a;
        if (ezVar2 != null && ezVar2.m1493c()) {
            com.xiaomi.channel.commonutils.logger.b.d("try to connect while is connected.");
            return;
        }
        this.f974a.b(com.xiaomi.push.at.m1221a((Context) this));
        g();
        if (this.f973a == null) {
            am.a().a(this);
            c(false);
        }
    }

    private void g() {
        try {
            this.f972a.a(this.f975a, new fj() { // from class: com.xiaomi.push.service.XMPushService.5
                @Override // com.xiaomi.push.fj
                /* renamed from: a */
                public boolean mo1314a(fn fnVar) {
                    return true;
                }
            });
            this.f972a.e();
            this.f973a = this.f972a;
        } catch (fh e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f972a.b(3, e2);
        }
    }

    /* renamed from: i, reason: collision with other method in class */
    private boolean m1737i() {
        if (getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && j() && !com.xiaomi.push.i.m1696b((Context) this) && !com.xiaomi.push.i.m1693a(getApplicationContext())) {
            return true;
        }
        return false;
    }

    private boolean j() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.a;
        int i3 = this.f990b;
        if (i2 > i3) {
            if (iIntValue >= i2 || iIntValue < i3) {
                return true;
            }
            return false;
        }
        if (i2 < i3 && iIntValue >= i2 && iIntValue < i3) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1745b() {
        com.xiaomi.push.service.m.a(getApplicationContext()).m1808d();
        Iterator it = new ArrayList(this.f987a).iterator();
        while (it.hasNext()) {
            ((n) it.next()).mo1523a();
        }
    }

    /* renamed from: h, reason: collision with other method in class */
    private boolean m1736h() {
        boolean zEquals;
        String packageName = getPackageName();
        if ("com.xiaomi.xmsf".equals(packageName)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("current sdk expect region is cn");
            zEquals = com.xiaomi.push.m.China.name().equals(com.xiaomi.push.service.b.a(getApplicationContext()).a());
        } else {
            zEquals = !com.xiaomi.push.service.r.a(this).m1825b(packageName);
        }
        if (!zEquals) {
            com.xiaomi.channel.commonutils.logger.b.m1121a("XMPushService", "-->isPushEnabled(): isEnabled=", Boolean.valueOf(zEquals), ", package=", packageName, ", region=", com.xiaomi.push.service.b.a(getApplicationContext()).a());
        }
        return zEquals;
    }

    private String b() {
        String strA;
        com.xiaomi.push.af.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        int i2 = 0;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            ap apVarA = ap.a(this);
            String strA2 = null;
            while (true) {
                if (!TextUtils.isEmpty(strA2) && apVarA.a() != 0) {
                    strA = a();
                    break;
                }
                if (TextUtils.isEmpty(strA2)) {
                    strA2 = a();
                }
                try {
                    synchronized (obj) {
                        if (i2 < 30) {
                            obj.wait(1000L);
                        } else {
                            obj.wait(30000L);
                        }
                    }
                } catch (InterruptedException unused) {
                }
                i2++;
            }
        } else {
            strA = "CN";
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wait coutrycode :");
        sb.append(strA);
        sb.append(" cost = ");
        sb.append(jElapsedRealtime2);
        sb.append(" , count = ");
        sb.append(i2);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        return strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:4)(1:25)|5|(2:17|(3:19|(1:21)(1:23)|22)(10:24|11|(1:13)|14|(1:16)|35|26|(1:28)|31|(2:33|34)(1:37)))(1:9)|10|11|(0)|14|(0)|35|26|(0)|31|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e4, code lost:
    
        com.xiaomi.channel.commonutils.logger.b.a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd A[Catch: Exception -> 0x00e3, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e3, blocks: (B:26:0x00d7, B:28:0x00dd), top: B:35:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r9 = this;
            com.xiaomi.push.cf r0 = com.xiaomi.push.cf.a()
            r0.m1311d()
            android.content.Context r0 = r9.getApplicationContext()
            com.xiaomi.push.service.m r0 = com.xiaomi.push.service.m.a(r0)
            r0.m1803a()
            android.content.Context r0 = r9.getApplicationContext()
            com.xiaomi.push.service.b r5 = com.xiaomi.push.service.b.a(r0)
            java.lang.String r6 = r5.a()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "region of cache is "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XMPushService"
            com.xiaomi.channel.commonutils.logger.b.m1120a(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r7 = ""
            if (r0 == 0) goto Ld4
            java.lang.String r8 = r9.b()
            com.xiaomi.push.m r0 = com.xiaomi.push.j.a(r8)
            java.lang.String r6 = r0.name()
        L48:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r4 = "CN"
            java.lang.String r3 = "com.xiaomi.xmsf"
            r2 = 1
            if (r0 != 0) goto Lad
            com.xiaomi.push.m r0 = com.xiaomi.push.m.China
            java.lang.String r0 = r0.name()
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto Lad
            r5.a(r6, r2)
            r5.b(r4, r2)
        L65:
            r8 = r4
        L66:
            r0 = 4
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r4 = 0
            java.lang.String r0 = "after check, appRegion is "
            r5[r4] = r0
            r5[r2] = r6
            r4 = 2
            java.lang.String r0 = ", countryCode="
            r5[r4] = r0
            r0 = 3
            r5[r0] = r8
            com.xiaomi.channel.commonutils.logger.b.m1121a(r1, r5)
            com.xiaomi.push.m r0 = com.xiaomi.push.m.China
            java.lang.String r0 = r0.name()
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L8c
            java.lang.String r0 = "cn.app.chat.xiaomi.net"
            com.xiaomi.push.fa.a(r0)
        L8c:
            a(r6)
            boolean r0 = r9.m1736h()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = "-->postOnCreate(): try trigger connect now"
            com.xiaomi.channel.commonutils.logger.b.m1120a(r1, r0)
            com.xiaomi.push.service.XMPushService$13 r1 = new com.xiaomi.push.service.XMPushService$13
            r0 = 11
            r1.<init>(r0)
            r9.a(r1)
            com.xiaomi.push.service.XMPushService$14 r0 = new com.xiaomi.push.service.XMPushService$14
            r0.<init>()
            com.xiaomi.push.service.q.a(r0)
            goto Ld7
        Lad:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto Lcd
            java.lang.String r0 = r9.getPackageName()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lc6
            r4 = r7
        Lbe:
            r5.a(r7, r2)
            r5.b(r4, r2)
            r6 = r7
            goto L65
        Lc6:
            com.xiaomi.push.m r0 = com.xiaomi.push.m.China
            java.lang.String r7 = r0.name()
            goto Lbe
        Lcd:
            com.xiaomi.push.m r0 = com.xiaomi.push.m.China
            java.lang.String r6 = r0.name()
            goto L66
        Ld4:
            r8 = r7
            goto L48
        Ld7:
            boolean r0 = com.xiaomi.push.q.m1714a()     // Catch: java.lang.Exception -> Le3
            if (r0 == 0) goto Le7
            com.xiaomi.push.service.h r0 = r9.f983a     // Catch: java.lang.Exception -> Le3
            r0.a(r9)     // Catch: java.lang.Exception -> Le3
            goto Le7
        Le3:
            r0 = move-exception
            com.xiaomi.channel.commonutils.logger.b.a(r0)
        Le7:
            java.lang.String r0 = r9.getPackageName()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lf8
            android.content.pm.ApplicationInfo r0 = r9.getApplicationInfo()
            com.xiaomi.push.g.a(r9, r0, r2)
        Lf8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.XMPushService.c():void");
    }

    private void d() {
        com.xiaomi.push.au auVarM1218a = com.xiaomi.push.at.m1218a();
        com.xiaomi.push.service.m.a(getApplicationContext()).a(auVarM1218a);
        if (auVarM1218a != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network changed,");
            sb.append("[type: " + auVarM1218a.m1228a() + "[" + auVarM1218a.m1230b() + "], state: " + auVarM1218a.m1227a() + "/" + auVarM1218a.m1226a());
            com.xiaomi.channel.commonutils.logger.b.m1120a("XMPushService", StringBuilderCache.release(sb));
            NetworkInfo.State stateM1227a = auVarM1218a.m1227a();
            if (stateM1227a == NetworkInfo.State.SUSPENDED || stateM1227a == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1120a("XMPushService", "network changed, no active network");
        }
        if (en.a() != null) {
            en.a().m1455a();
        }
        fy.m1521a((Context) this);
        this.f972a.d();
        if (com.xiaomi.push.at.m1225a((Context) this)) {
            if (m1747c() && m1734f()) {
                b(false);
            }
            if (!m1747c() && !m1748d()) {
                this.f984a.a(1);
                a(new e());
            }
            da.a(this).a();
        } else {
            a(new g(2, null));
        }
        e();
    }

    @Override // android.app.Service
    public void onDestroy() {
        f fVar = this.f977a;
        if (fVar != null) {
            a(fVar);
            this.f977a = null;
        }
        Object obj = this.f986a;
        if (obj != null) {
            com.xiaomi.push.at.a(this, obj);
            this.f986a = null;
        }
        t tVar = this.f980a;
        if (tVar != null) {
            a(tVar);
            this.f980a = null;
        }
        k kVar = this.f978a;
        if (kVar != null) {
            a(kVar);
            this.f978a = null;
        }
        r rVar = this.f979a;
        if (rVar != null) {
            a(rVar);
            this.f979a = null;
        }
        a aVar = this.f976a;
        if (aVar != null) {
            a(aVar);
            this.f976a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f970a != null) {
            try {
                m1723x1709f8c3(getContentResolver(), this.f970a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d(O.C("unregister super-power-mode err:", th.getMessage()));
            }
        }
        this.f988a.clear();
        this.f984a.m1812b();
        a(new j(2) { // from class: com.xiaomi.push.service.XMPushService.4
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "disconnect for service destroy.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                if (XMPushService.this.f973a != null) {
                    XMPushService.this.f973a.b(15, (Exception) null);
                    XMPushService.this.f973a = null;
                }
            }
        });
        a(new l());
        am.a().b();
        am.a().a(this, 15);
        am.a().m1774a();
        this.f972a.b(this);
        ax.a().m1789a();
        dy.a();
        i();
        cm.b(this, this.f972a);
        cs.b(this, this.f972a);
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m1119a("Service destroyed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        XMPushService xMPushService = this;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(xMPushService.getApplicationContext());
        com.xiaomi.push.q.a((Context) xMPushService);
        com.xiaomi.push.service.p pVarM1820a = com.xiaomi.push.service.q.m1820a((Context) xMPushService);
        if (pVarM1820a != null) {
            com.xiaomi.push.w.a(pVarM1820a.a);
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (com.xiaomi.push.j.m1703a(xMPushService.getApplicationContext())) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("hb-alarm");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
            QmiHandler.setName2(transmitHandler, "XMPushService_onCreate");
            xMPushService.f976a = new a();
            com.xiaomi.push.l.a(xMPushService, xMPushService.f976a, new IntentFilter(an.q), "com.xiaomi.xmsf.permission.MIPUSH_RECEIVE", transmitHandler, 4);
            b = true;
            transmitHandler.post(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        PackageManager packageManager = XMPushService.this.getApplicationContext().getPackageManager();
                        ComponentName componentName = new ComponentName(XMPushService.this.getApplicationContext(), "com.xiaomi.push.service.receivers.PingReceiver");
                        if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                            packageManager.setComponentEnabledSetting(componentName, 2, 1);
                        }
                    } catch (Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Alarm] disable ping receiver may be failure. ");
                        sb.append(th);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    }
                }
            });
        }
        TransmitHandler transmitHandler2 = new TransmitHandler() { // from class: com.xiaomi.push.service.XMPushService.8
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_xiaomi_push_service_XMPushService$8_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_xiaomi_push_service_XMPushService$8_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                if (message != null) {
                    try {
                        int i2 = message.what;
                        if (i2 != 17) {
                            if (i2 == 18) {
                                Message messageObtain = Message.obtain((Handler) null, 0);
                                messageObtain.what = 18;
                                Bundle bundle = new Bundle();
                                bundle.putString("xmsf_region", com.xiaomi.push.service.b.a(XMPushService.this.getApplicationContext()).a());
                                messageObtain.setData(bundle);
                                AsyncStackHandler.send(message.replyTo, messageObtain);
                                return;
                            }
                            return;
                        }
                        Object obj = message.obj;
                        if (obj != null) {
                            XMPushService.this.onStart((Intent) obj, 1);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler2, "XMPushService_onCreate");
        xMPushService.f971a = new Messenger(transmitHandler2);
        ao.a(xMPushService);
        fa faVar = new fa(objArr2 == true ? 1 : 0, 5222, "xiaomi.com", objArr == true ? 1 : 0) { // from class: com.xiaomi.push.service.XMPushService.9
            @Override // com.xiaomi.push.fa
            /* renamed from: a */
            public byte[] mo1496a() {
                try {
                    Cdo.b bVar = new Cdo.b();
                    bVar.a(ax.a().m1787a());
                    return bVar.m1448a();
                } catch (Exception e2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getOBBString err: ");
                    sb.append(e2.toString());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                    return null;
                }
            }
        };
        xMPushService.f974a = faVar;
        faVar.a(true);
        xMPushService.f972a = new ex(xMPushService, xMPushService.f974a);
        xMPushService.f983a = xMPushService.m1740a();
        dy.a(xMPushService);
        xMPushService.f972a.a(xMPushService);
        xMPushService.f981a = new ak(xMPushService);
        xMPushService.f982a = new as(xMPushService);
        new com.xiaomi.push.service.i().a();
        en.m1456a().a(xMPushService);
        xMPushService.f984a = new com.xiaomi.push.service.n("Connection Controller Thread");
        am amVarA = am.a();
        amVarA.b();
        amVarA.a(new am.a() { // from class: com.xiaomi.push.service.XMPushService.10
            @Override // com.xiaomi.push.service.am.a
            public void a() {
                XMPushService.this.e();
                if (am.a().m1770a() <= 0) {
                    XMPushService xMPushService2 = XMPushService.this;
                    xMPushService2.a(xMPushService2.new g(12, null));
                }
            }
        });
        if (xMPushService.k()) {
            xMPushService.h();
        }
        gc.a(xMPushService).a(new com.xiaomi.push.service.o(xMPushService), "UPLOADER_PUSH_CHANNEL");
        xMPushService.a(new fz(xMPushService));
        xMPushService.a(new bd(xMPushService));
        if (com.xiaomi.push.j.m1703a((Context) xMPushService)) {
            xMPushService.a(new al());
            if (com.xiaomi.push.i.m1692a()) {
                xMPushService.a(new n() { // from class: com.xiaomi.push.service.XMPushService.11
                    @Override // com.xiaomi.push.service.XMPushService.n
                    /* renamed from: a */
                    public void mo1523a() {
                        bg.a(XMPushService.this.getApplicationContext());
                    }
                });
            }
        }
        xMPushService.a(xMPushService.new h());
        xMPushService.f988a.add(ay.a(xMPushService));
        if (xMPushService.m1736h()) {
            xMPushService.f977a = xMPushService.new f();
            com.xiaomi.push.l.a(xMPushService, xMPushService.f977a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), (String) null, (Handler) null);
            xMPushService.f986a = com.xiaomi.push.at.m1220a((Context) xMPushService);
        }
        if (com.xiaomi.push.j.m1703a(xMPushService.getApplicationContext())) {
            xMPushService.f980a = xMPushService.new t();
            com.xiaomi.push.l.a(xMPushService, xMPushService.f980a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null, 2);
            k kVar = xMPushService.new k();
            xMPushService.f978a = kVar;
            xMPushService = xMPushService;
            com.xiaomi.push.l.a(xMPushService, kVar, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null, 2);
        }
        if ("com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
            Uri uriFor = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor != null) {
                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler3, "XMPushService_onCreate");
                xMPushService.f970a = new ContentObserver(transmitHandler3) { // from class: com.xiaomi.push.service.XMPushService.12
                    public AsyncContext _async_context;

                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            com_xiaomi_push_service_XMPushService$12_fork_by_transmit_onChange(z);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public void com_xiaomi_push_service_XMPushService$12_fork_by_transmit_onChange(boolean z) {
                        super.onChange(z);
                        boolean zM1735g = XMPushService.this.m1735g();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SuperPowerMode:");
                        sb.append(zM1735g);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                        XMPushService.this.e();
                        if (zM1735g) {
                            XMPushService xMPushService2 = XMPushService.this;
                            xMPushService2.a(xMPushService2.new g(24, null));
                        } else {
                            XMPushService.this.a(true);
                        }
                    }
                };
                try {
                    android_content_ContentResolver_fork_by_transmit_registerContentObserver(xMPushService.getContentResolver(), uriFor, false, xMPushService.f970a);
                } catch (Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register super-power-mode observer err:");
                    sb.append(th.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                }
            }
            int[] iArrM1731a = xMPushService.m1731a();
            if (iArrM1731a != null) {
                xMPushService.f979a = xMPushService.new r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                com.xiaomi.push.l.a(xMPushService, xMPushService.f979a, intentFilter, (String) null, (Handler) null);
                xMPushService.a = iArrM1731a[0];
                xMPushService.f990b = iArrM1731a[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("falldown initialized: ");
                sb2.append(xMPushService.a);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb2.append(xMPushService.f990b);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            }
        }
        cm.a(xMPushService, xMPushService.f972a);
        cs.a(xMPushService, xMPushService.f972a);
        String str = "";
        if (pVarM1820a != null) {
            try {
                if (!TextUtils.isEmpty(pVarM1820a.f1103a) && (strArrSplit = pVarM1820a.f1103a.split("@")) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        cw.a(xMPushService);
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.push.g.a(xMPushService.getApplicationContext(), xMPushService.getPackageName()) + ", uuid=" + str);
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1746b() {
        try {
            Class<?> clsA = com.xiaomi.push.q.a(this, "miui.os.Build");
            Field field = clsA.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = clsA.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = clsA.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public class f extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_xiaomi_push_service_XMPushService$f_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_XMPushService$f_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_XMPushService$f_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public f() {
        }

        public void com_xiaomi_push_service_XMPushService$f__onReceive$___twin___(Context context, Intent intent) {
            com.xiaomi.push.at.m1224a();
            XMPushService.this.onStart(intent, 1);
        }

        public static void com_xiaomi_push_service_XMPushService$f_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(f fVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_XMPushService$f_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(fVar, context, intent);
        }

        public static void com_xiaomi_push_service_XMPushService$f_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(f fVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            fVar.com_xiaomi_push_service_XMPushService$f__onReceive$___twin___(context, intent);
        }
    }

    public class k extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_xiaomi_push_service_XMPushService$k_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_XMPushService$k_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_XMPushService$k_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public k() {
        }

        public void com_xiaomi_push_service_XMPushService$k__onReceive$___twin___(Context context, Intent intent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[HB] hold short heartbeat, ");
            sb.append(com.xiaomi.push.j.a(intent));
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            if (intent != null && intent.getExtras() != null) {
                XMPushService.this.onStart(intent, 1);
            }
        }

        public static void com_xiaomi_push_service_XMPushService$k_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(k kVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_XMPushService$k_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(kVar, context, intent);
        }

        public static void com_xiaomi_push_service_XMPushService$k_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(k kVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            kVar.com_xiaomi_push_service_XMPushService$k__onReceive$___twin___(context, intent);
        }
    }

    public class r extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_xiaomi_push_service_XMPushService$r_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_XMPushService$r_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_XMPushService$r_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public r() {
        }

        public void com_xiaomi_push_service_XMPushService$r__onReceive$___twin___(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }

        public static void com_xiaomi_push_service_XMPushService$r_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(r rVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_XMPushService$r_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(rVar, context, intent);
        }

        public static void com_xiaomi_push_service_XMPushService$r_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(r rVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            rVar.com_xiaomi_push_service_XMPushService$r__onReceive$___twin___(context, intent);
        }
    }

    public class t extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_xiaomi_push_service_XMPushService$t_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_XMPushService$t_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_XMPushService$t_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public t() {
        }

        public void com_xiaomi_push_service_XMPushService$t__onReceive$___twin___(Context context, Intent intent) {
            if (!XMPushService.this.f989a) {
                XMPushService.this.f989a = true;
            }
            XMPushService.this.onStart(intent, 1);
        }

        public static void com_xiaomi_push_service_XMPushService$t_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(t tVar, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_XMPushService$t_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(tVar, context, intent);
        }

        public static void com_xiaomi_push_service_XMPushService$t_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(t tVar, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            tVar.com_xiaomi_push_service_XMPushService$t__onReceive$___twin___(context, intent);
        }
    }

    private void c(j jVar) {
        this.f984a.a(jVar);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f971a.getBinder();
    }

    public void b(j jVar) {
        this.f984a.a(jVar.a, jVar);
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.q.m1714a()) {
                if (z) {
                    if (com.xiaomi.push.j.m1703a((Context) this)) {
                        Intent intent = new Intent("miui.intent.action.NETWORK_CONNECTED");
                        intent.addFlags(1073741824);
                        sendBroadcast(intent);
                    }
                    for (aa aaVar : (aa[]) this.f988a.toArray(new aa[0])) {
                        aaVar.mo1791a();
                    }
                    return;
                }
                if (com.xiaomi.push.j.m1703a((Context) this)) {
                    Intent intent2 = new Intent("miui.intent.action.NETWORK_BLOCKED");
                    intent2.addFlags(1073741824);
                    sendBroadcast(intent2);
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    @Override // com.xiaomi.push.fc
    public void b(ez ezVar) {
        en.a().b(ezVar);
        c(true);
        this.f982a.m1782a();
        if (!dy.m1445a() && !m1737i()) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("reconnection successful, reactivate alarm.");
            dy.a(true);
        }
        Iterator<am.b> it = am.a().m1771a().iterator();
        while (it.hasNext()) {
            a(new b(it.next()));
        }
        if (!this.f989a && com.xiaomi.push.j.m1703a(getApplicationContext())) {
            com.xiaomi.push.ad.a(getApplicationContext()).a(new Runnable() { // from class: com.xiaomi.push.service.XMPushService.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    XMPushService.this.f989a = true;
                    try {
                        com.xiaomi.channel.commonutils.logger.b.m1119a("try to trigger the wifi digest broadcast.");
                        Object systemService = XMPushService.this.getApplicationContext().getSystemService("MiuiWifiService");
                        if (systemService != null) {
                            com.xiaomi.push.av.b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void b(Intent intent) throws NumberFormatException {
        long j2;
        eq eqVar;
        String stringExtra = intent.getStringExtra(an.F);
        String stringExtra2 = intent.getStringExtra(an.f14250J);
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "ext_packet");
        am amVarA = am.a();
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            fn fnVarA = a(new fm(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra), stringExtra, stringExtra2);
            if (fnVarA == null || (eqVar = eq.a(fnVarA, amVarA.a(fnVarA.k(), fnVarA.m()).h)) == null) {
                return;
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j2 = Long.parseLong(intent.getStringExtra(an.s));
                } catch (NumberFormatException unused) {
                    j2 = 0;
                }
                String stringExtra3 = intent.getStringExtra(an.f14253t);
                String stringExtra4 = intent.getStringExtra(an.u);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                am.b bVarA = amVarA.a(stringExtra5, String.valueOf(j2));
                if (bVarA != null) {
                    eqVar = new eq();
                    try {
                        eqVar.a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    eqVar.a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    eqVar.a(j2, stringExtra3, stringExtra4);
                    eqVar.a(intent.getStringExtra("ext_pkt_id"));
                    eqVar.a(byteArrayExtra, bVarA.h);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("send a message: chid=", stringExtra5, ", packetId=", intent.getStringExtra("ext_pkt_id")));
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        c(new aw(this, eqVar));
    }

    private void c(Intent intent) {
        String stringExtra = intent.getStringExtra(an.F);
        String stringExtra2 = intent.getStringExtra(an.f14250J);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        fn[] fnVarArr = new fm[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            fm fmVar = new fm((Bundle) parcelableArrayExtra[i2]);
            fnVarArr[i2] = fmVar;
            fn fnVarA = a(fmVar, stringExtra, stringExtra2);
            fnVarArr[i2] = fnVarA;
            if (fnVarA == null) {
                return;
            }
        }
        am amVarA = am.a();
        eq[] eqVarArr = new eq[length];
        for (int i3 = 0; i3 < length; i3++) {
            fn fnVar = fnVarArr[i3];
            eqVarArr[i3] = eq.a(fnVar, amVarA.a(fnVar.k(), fnVar.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, eqVarArr));
    }

    private void b(boolean z) {
        this.f969a = SystemClock.elapsedRealtime();
        if (!m1747c()) {
            a(true);
        } else if (com.xiaomi.push.at.m1225a((Context) this)) {
            c(new o(z));
        } else {
            c(new g(17, null));
            a(true);
        }
    }

    public void a(j jVar) {
        a(jVar, 0L);
    }

    public static void com_xiaomi_push_service_XMPushService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(XMPushService xMPushService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        xMPushService.com_xiaomi_push_service_XMPushService__attachBaseContext$___twin___(context);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            try {
                String stringExtra = intent.getStringExtra(an.v);
                String stringExtra2 = intent.getStringExtra(an.F);
                String stringExtra3 = intent.getStringExtra("mipush_app_package");
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) && !"miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                    com.xiaomi.channel.commonutils.logger.b.m1120a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), stringExtra, stringExtra2, stringExtra3));
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m1120a("XMPushService", String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s, intent = %s", intent.getAction(), stringExtra, stringExtra2, stringExtra3, com.xiaomi.push.j.a(intent)));
                }
                if (intent.getAction() != null) {
                    if (!"com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) && !"com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                        if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                            a(new i(intent));
                        }
                    } else if (this.f984a.m1810a()) {
                        com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                        am.a().a(this, 14);
                        stopSelf();
                    } else {
                        a(new i(intent));
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart() cause error: ");
                sb.append(th.getMessage());
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                return;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    public int com_xiaomi_push_service_XMPushService__onStartCommand$___twin___(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        if (com.xiaomi.push.j.m1703a((Context) this)) {
            return 1;
        }
        return 2;
    }

    public static int com_xiaomi_push_service_XMPushService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(XMPushService xMPushService, Intent intent, int i2, int i3) {
        int iCom_xiaomi_push_service_XMPushService__onStartCommand$___twin___ = xMPushService.com_xiaomi_push_service_XMPushService__onStartCommand$___twin___(intent, i2, i3);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(xMPushService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(xMPushService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(xMPushService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_xiaomi_push_service_XMPushService__onStartCommand$___twin___;
    }
}

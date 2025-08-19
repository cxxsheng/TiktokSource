package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.ds;
import com.xiaomi.push.eq;
import com.xiaomi.push.fh;
import com.xiaomi.push.fk;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fy;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.gu;
import com.xiaomi.push.gv;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class u {
    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        p pVarM1820a;
        if (z || (pVarM1820a = q.m1820a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        q.a(context, pVarM1820a.f, pVarM1820a.d, pVarM1820a.e);
    }

    public void a(XMPushService xMPushService, fn fnVar, am.b bVar) {
        if (fnVar instanceof fm) {
            fk fkVarA = fnVar.a("s");
            if (fkVarA != null) {
                try {
                    a(xMPushService, ar.a(ar.a(bVar.h, fnVar.j()), fkVarA.c()), fy.a(fnVar.mo1505a()));
                    return;
                } catch (IllegalArgumentException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    return;
                }
            }
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("not a mipush message");
    }

    public static void a(XMPushService xMPushService, byte[] bArr, long j, Map<String, String> map) throws NumberFormatException {
        Map<String, String> mapM1571a;
        Map<String, String> mapM1571a2;
        byte[] bArrA;
        byte[] bArr2 = bArr;
        ha haVarA = a(bArr2);
        if (haVarA == null) {
            return;
        }
        if (TextUtils.isEmpty(haVarA.f757b)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("receive a mipush message without package name");
            return;
        }
        gr grVarM1604a = haVarA.m1604a();
        if (grVarM1604a != null && map != null && !map.isEmpty() && (mapM1571a2 = grVarM1604a.m1571a()) != null && !mapM1571a2.isEmpty()) {
            boolean z = false;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (mapM1571a2.containsKey(entry.getKey())) {
                    mapM1571a2.put(entry.getKey(), entry.getValue());
                    z = true;
                }
            }
            if (z && (bArrA = ho.a(haVarA)) != null && bArrA.length > 0) {
                bArr2 = bArrA;
            }
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Intent intentA = a(bArr2, lValueOf.longValue());
        String strA = x.a(haVarA);
        fy.a(xMPushService, strA, j, true, true, System.currentTimeMillis());
        if (grVarM1604a != null) {
            if (grVarM1604a.m1570a() != null) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", haVarA.m1605a(), aj.a(grVarM1604a.m1570a()), haVarA.a()));
            }
            grVarM1604a.a("mrt", Long.toString(lValueOf.longValue()));
        }
        ge geVar = ge.SendMessage;
        String strM1570a = "";
        if (geVar == haVarA.a() && r.a(xMPushService).m1824a(haVarA.f757b) && !x.m1836a(haVarA)) {
            if (grVarM1604a != null) {
                strM1570a = grVarM1604a.m1570a();
                if (x.e(haVarA)) {
                    ds.a(xMPushService.getApplicationContext()).a(haVarA.b(), x.b(haVarA), strM1570a, ProfileManager.VERSION);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Drop a message for unregistered, msgid=");
            sb.append(strM1570a);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            a(xMPushService, haVarA, haVarA.f757b);
            return;
        }
        if (geVar == haVarA.a() && r.a(xMPushService).m1826c(haVarA.f757b) && !x.m1836a(haVarA)) {
            if (grVarM1604a != null) {
                strM1570a = grVarM1604a.m1570a();
                if (x.e(haVarA)) {
                    ds.a(xMPushService.getApplicationContext()).a(haVarA.b(), x.b(haVarA), strM1570a, "2");
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Drop a message for push closed, msgid=");
            sb2.append(strM1570a);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            a(xMPushService, haVarA, haVarA.f757b);
            return;
        }
        if (geVar == haVarA.a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), haVarA.f757b)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Receive a message with wrong package name, expect ");
            sb3.append(xMPushService.getPackageName());
            sb3.append(", received ");
            sb3.append(haVarA.f757b);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("package should be ");
            sb4.append(xMPushService.getPackageName());
            sb4.append(", but got ");
            sb4.append(haVarA.f757b);
            a(xMPushService, haVarA, "unmatched_package", StringBuilderCache.release(sb4));
            if (grVarM1604a == null || !x.e(haVarA)) {
                return;
            }
            ds.a(xMPushService.getApplicationContext()).a(haVarA.b(), x.b(haVarA), grVarM1604a.m1570a(), "3");
            return;
        }
        if (geVar == haVarA.a() && com.xiaomi.push.i.a() == 999 && com.xiaomi.push.i.m1694a((Context) xMPushService, strA)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("Receive the uninstalled dual app message");
            try {
                w.a(xMPushService, w.a(strA, haVarA.m1605a()));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("uninstall ");
                sb5.append(strA);
                sb5.append(" msg sent");
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb5));
            } catch (fh e) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Fail to send Message: ");
                sb6.append(e.getMessage());
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb6));
                xMPushService.a(10, e);
            }
            x.m1833a((Context) xMPushService, strA);
            return;
        }
        if (grVarM1604a != null && (mapM1571a = grVarM1604a.m1571a()) != null && mapM1571a.containsKey("hide") && "true".equalsIgnoreCase(mapM1571a.get("hide"))) {
            b(xMPushService, haVarA);
        } else {
            a(xMPushService, strA, bArr2, intentA);
        }
    }

    public static Intent a(byte[] bArr, long j) {
        ha haVarA = a(bArr);
        if (haVarA == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(haVarA.f757b);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0409  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.xiaomi.push.service.XMPushService r16, java.lang.String r17, byte[] r18, android.content.Intent r19) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.u.a(com.xiaomi.push.service.XMPushService, java.lang.String, byte[], android.content.Intent):void");
    }

    public static void a(Context context, ha haVar, byte[] bArr) {
        try {
            x.c cVarM1832a = x.m1832a(context, haVar, bArr);
            if (cVarM1832a.a > 0 && !TextUtils.isEmpty(cVarM1832a.f1131a)) {
                fy.a(context, cVarM1832a.f1131a, cVarM1832a.a, true, false, System.currentTimeMillis());
            }
            if (com.xiaomi.push.j.m1703a(context) && v.a(context, haVar, cVarM1832a.f1132a)) {
                v.m1827a(context, haVar);
                com.xiaomi.channel.commonutils.logger.b.m1119a("consume this broadcast by tts");
            } else {
                b(context, haVar, bArr);
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify push msg error ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean a(Context context, String str, byte[] bArr) {
        if (!com.xiaomi.push.g.m1530a(context, str)) {
            return false;
        }
        Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        intent.putExtra("mipush_payload", bArr);
        intent.setPackage(str);
        try {
            if (context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty()) {
                return false;
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("broadcast message arrived.");
            context.sendBroadcast(intent, w.a(str));
            return true;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meet error when broadcast message arrived. ");
            sb.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return false;
        }
    }

    public static boolean a(XMPushService xMPushService, String str, ha haVar, gr grVar) {
        boolean z = true;
        if (grVar != null && grVar.m1571a() != null && grVar.m1571a().containsKey("__check_alive") && grVar.m1571a().containsKey("__awake")) {
            hd hdVar = new hd();
            hdVar.b(haVar.m1605a());
            hdVar.d(str);
            hdVar.c(go.AwakeSystemApp.f630a);
            hdVar.a(grVar.m1570a());
            hdVar.f769a = new HashMap();
            boolean zM1530a = com.xiaomi.push.g.m1530a(xMPushService.getApplicationContext(), str);
            hdVar.f769a.put("app_running", Boolean.toString(zM1530a));
            if (!zM1530a) {
                boolean z2 = Boolean.parseBoolean(grVar.m1571a().get("__awake"));
                hdVar.f769a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                w.a(xMPushService, w.a(haVar.b(), haVar.m1605a(), hdVar, ge.Notification));
                return z;
            } catch (fh e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }

    public static boolean a(ha haVar) {
        return "com.xiaomi.xmsf".equals(haVar.f757b) && haVar.m1604a() != null && haVar.m1604a().m1571a() != null && haVar.m1604a().m1571a().containsKey("miui_package_name");
    }

    public static ha a(Context context, ha haVar, Map<String, String> map) {
        gu guVar = new gu();
        guVar.b(haVar.m1605a());
        gr grVarM1604a = haVar.m1604a();
        if (grVarM1604a != null) {
            guVar.a(grVarM1604a.m1570a());
            guVar.a(grVarM1604a.m1568a());
            if (!TextUtils.isEmpty(grVarM1604a.m1575b())) {
                guVar.c(grVarM1604a.m1575b());
            }
        }
        guVar.a(ho.a(context, haVar));
        ha haVarA = w.a(haVar.b(), haVar.m1605a(), guVar, ge.AckMessage);
        gr grVarM1604a2 = haVar.m1604a();
        if (grVarM1604a2 != null) {
            grVarM1604a2 = grVarM1604a2.m1569a();
            au.a(grVarM1604a2);
            Map<String, String> mapM1571a = grVarM1604a2.m1571a();
            String str = mapM1571a != null ? mapM1571a.get("channel_id") : null;
            grVarM1604a2.a("mat", Long.toString(System.currentTimeMillis()));
            grVarM1604a2.a("cs", String.valueOf(f.a(context, haVar.f757b, str)));
        }
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        grVarM1604a2.a(str2, map.get(str2));
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error adding params to ack message :");
                sb.append(th);
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            }
        }
        haVarA.a(grVarM1604a2);
        return haVarA;
    }

    public static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean b(ha haVar) {
        Map<String, String> mapM1571a = haVar.m1604a().m1571a();
        if (mapM1571a != null && mapM1571a.containsKey("notify_effect")) {
            return true;
        }
        return false;
    }

    public static boolean c(ha haVar) {
        if (haVar.m1604a() != null && haVar.m1604a().m1571a() != null) {
            return ProfileManager.VERSION.equals(haVar.m1604a().m1571a().get("obslete_ads_message"));
        }
        return false;
    }

    public static ha a(byte[] bArr) {
        ha haVar = new ha();
        try {
            ho.a(haVar, bArr);
            return haVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    public static ha a(Context context, ha haVar) {
        return a(context, haVar, (Map<String, String>) null);
    }

    public static void b(final XMPushService xMPushService, final ha haVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.2
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for message.";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                Map map;
                String strA = "error creating params for ack message :";
                try {
                    if (com.xiaomi.push.j.m1703a((Context) xMPushService)) {
                        try {
                            strA = v.a((Context) xMPushService, haVar);
                            map = strA;
                        } catch (Throwable th) {
                            com.xiaomi.channel.commonutils.logger.b.d(strA + th);
                        }
                    } else {
                        map = null;
                    }
                    w.a(xMPushService, u.a(xMPushService, haVar, (Map<String, String>) map));
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.d("error sending ack message :" + e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void c(final XMPushService xMPushService, final ha haVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.3
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for obsleted message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    ha haVarA = u.a((Context) xMPushService, haVar);
                    haVarA.m1604a().a("message_obsleted", ProfileManager.VERSION);
                    w.a(xMPushService, haVarA);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void d(final XMPushService xMPushService, final ha haVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.4
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for unrecognized new miui message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    ha haVarA = u.a((Context) xMPushService, haVar);
                    haVarA.m1604a().a("miui_message_unrecognized", ProfileManager.VERSION);
                    w.a(xMPushService, haVarA);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void a(final XMPushService xMPushService, final ha haVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send app absent message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    w.a(xMPushService, w.a(haVar.b(), haVar.m1605a()));
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (listQueryBroadcastReceivers.isEmpty()) {
                if (listQueryIntentServices.isEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public static void a(XMPushService xMPushService, byte[] bArr, long j) throws NumberFormatException {
        a(xMPushService, bArr, j, (Map<String, String>) null);
    }

    public static void a(final XMPushService xMPushService, final ha haVar, final String str) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.5
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send app absent ack message for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    ha haVarA = u.a((Context) xMPushService, haVar);
                    haVarA.m1604a().a("absent_target_package", str);
                    w.a(xMPushService, haVarA);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void a(final XMPushService xMPushService, final ha haVar, final hd hdVar) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.7
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send ack message for clear push message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    gv gvVar = new gv();
                    gvVar.c(go.CancelPushMessageACK.f630a);
                    gvVar.a(hdVar.m1619a());
                    gvVar.a(hdVar.a());
                    gvVar.b(hdVar.b());
                    gvVar.e(hdVar.d());
                    gvVar.a(0L);
                    gvVar.d("success clear push message.");
                    w.a(xMPushService, w.b(haVar.b(), haVar.m1605a(), gvVar, ge.Notification));
                } catch (fh e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clear push message. ");
                    sb.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
                    xMPushService.a(10, e);
                }
            }
        });
    }

    public static void b(Context context, ha haVar, byte[] bArr) {
        if (x.m1836a(haVar)) {
            return;
        }
        String strA = x.a(haVar);
        if (!TextUtils.isEmpty(strA) && !a(context, strA, bArr)) {
            ds.a(context).b(strA, x.b(haVar), haVar.m1604a().m1570a(), ProfileManager.VERSION);
        }
    }

    public void a(XMPushService xMPushService, eq eqVar, am.b bVar) {
        HashMap map;
        try {
            byte[] bArrM1469a = eqVar.m1469a(bVar.h);
            if (e.b(eqVar)) {
                map = new HashMap();
                map.put("t_im", String.valueOf(eqVar.m1470b()));
                map.put("t_rt", String.valueOf(eqVar.m1463a()));
            } else {
                map = null;
            }
            a(xMPushService, bArrM1469a, eqVar.c(), map);
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public static void a(final XMPushService xMPushService, final ha haVar, final String str, final String str2) {
        xMPushService.a(new XMPushService.j(4) { // from class: com.xiaomi.push.service.u.6
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "send wrong message ack for message.";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* renamed from: a */
            public void mo1453a() {
                try {
                    ha haVarA = u.a((Context) xMPushService, haVar);
                    haVarA.f751a.a("error", str);
                    haVarA.f751a.a(MiPushCommandMessage.KEY_REASON, str2);
                    w.a(xMPushService, haVarA);
                } catch (fh e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    xMPushService.a(10, e);
                }
            }
        });
    }
}

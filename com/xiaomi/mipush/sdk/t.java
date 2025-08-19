package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.ba;
import com.xiaomi.push.bm;
import com.xiaomi.push.ds;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.gq;
import com.xiaomi.push.gr;
import com.xiaomi.push.gs;
import com.xiaomi.push.gu;
import com.xiaomi.push.gv;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.hh;
import com.xiaomi.push.ho;
import com.xiaomi.push.hp;
import com.xiaomi.push.ht;
import com.xiaomi.push.service.ag;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public class t {
    public static t a;

    /* renamed from: a, reason: collision with other field name */
    public static Object f166a = new Object();

    /* renamed from: a, reason: collision with other field name */
    public static Queue<String> f167a;

    /* renamed from: a, reason: collision with other field name */
    public Context f168a;

    private PushMessageHandler.a a(ha haVar, byte[] bArr) {
        String str = null;
        try {
            hp hpVarA = r.a(this.f168a, haVar);
            if (hpVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + haVar.f750a);
                return null;
            }
            ge geVarA = haVar.a();
            com.xiaomi.channel.commonutils.logger.b.m1119a("message arrived: processing an arrived message, action=" + geVarA);
            if (AnonymousClass1.a[geVarA.ordinal()] != 1) {
                return null;
            }
            if (!haVar.m1612b()) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-encrypt message(SendMessage).");
                return null;
            }
            hh hhVar = (hh) hpVarA;
            gq gqVarA = hhVar.a();
            if (gqVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive an empty message without push content, drop it");
                return null;
            }
            gr grVar = haVar.f751a;
            if (grVar != null && grVar.m1571a() != null) {
                str = haVar.f751a.f665a.get("jobkey");
            }
            MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(hhVar, haVar.m1604a(), false);
            miPushMessageGenerateMessage.setArrivedMessage(true);
            com.xiaomi.channel.commonutils.logger.b.m1119a("message arrived: receive a message, msgid=" + gqVarA.m1562a() + ", jobkey=" + str);
            return miPushMessageGenerateMessage;
        } catch (l e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive a message but decrypt failed. report when click.");
            return null;
        } catch (ht e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive a message which action string is not valid. is the reg expired?");
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0a43  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.xiaomi.mipush.sdk.PushMessageHandler.a a(com.xiaomi.push.ha r18, boolean r19, byte[] r20, java.lang.String r21, int r22, android.content.Intent r23) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.t.a(com.xiaomi.push.ha, boolean, byte[], java.lang.String, int, android.content.Intent):com.xiaomi.mipush.sdk.PushMessageHandler$a");
    }

    private void a(gv gvVar) {
        String strA = gvVar.a();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive ack ");
        sb.append(strA);
        com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
        Map<String, String> mapM1585a = gvVar.m1585a();
        if (mapM1585a != null) {
            String str = mapM1585a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive ack : messageId = ");
            sb2.append(strA);
            sb2.append("  realSource = ");
            sb2.append(str);
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
            bm.a(this.f168a).a(strA, str, Boolean.valueOf(gvVar.f708a == 0));
        }
    }

    private void a() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.f168a, "mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f168a, gs.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    private void a(hh hhVar, ha haVar) {
        gr grVarM1604a = haVar.m1604a();
        if (grVarM1604a != null) {
            grVarM1604a = grVarM1604a.m1569a();
            au.a(grVarM1604a);
        }
        gu guVar = new gu();
        guVar.b(hhVar.b());
        guVar.a(hhVar.m1643a());
        guVar.a(hhVar.a().a());
        if (!TextUtils.isEmpty(hhVar.c())) {
            guVar.c(hhVar.c());
        }
        if (!TextUtils.isEmpty(hhVar.d())) {
            guVar.d(hhVar.d());
        }
        guVar.a(ho.a(this.f168a, haVar));
        u.a(this.f168a).a((u) guVar, ge.AckMessage, grVarM1604a);
    }

    private void a(hd hdVar) {
        gv gvVar = new gv();
        gvVar.c(go.CancelPushMessageACK.f630a);
        gvVar.a(hdVar.m1619a());
        gvVar.a(hdVar.a());
        gvVar.b(hdVar.b());
        gvVar.e(hdVar.d());
        gvVar.a(0L);
        gvVar.d("success clear push message.");
        u.a(this.f168a).a(gvVar, ge.Notification, false, true, null, false, this.f168a.getPackageName(), b.m1147a(this.f168a).m1148a(), false);
    }

    public static void a(Context context, String str) {
        synchronized (f166a) {
            f167a.remove(str);
            b.m1147a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            String strA = ba.a(f167a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.o.a(editorEdit);
        }
    }

    /* renamed from: com.xiaomi.mipush.sdk.t$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ge.values().length];
            a = iArr;
            try {
                iArr[ge.SendMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ge.Registration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ge.UnRegistration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ge.Subscription.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ge.UnSubscription.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ge.Command.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ge.Notification.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public t(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f168a = applicationContext;
        if (applicationContext == null) {
            this.f168a = context;
        }
    }

    public static t a(Context context) {
        if (a == null) {
            a = new t(context);
        }
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1179a(ha haVar) {
        Map<String, String> mapM1571a;
        if (haVar.m1604a() == null) {
            mapM1571a = null;
        } else {
            mapM1571a = haVar.m1604a().m1571a();
        }
        if (mapM1571a == null) {
            return false;
        }
        String str = mapM1571a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        if (!TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) && !TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE)) {
            return false;
        }
        return true;
    }

    private void b(ha haVar) {
        gr grVarM1604a = haVar.m1604a();
        if (grVarM1604a != null) {
            grVarM1604a = grVarM1604a.m1569a();
            au.a(grVarM1604a);
        }
        gu guVar = new gu();
        guVar.b(haVar.m1605a());
        guVar.a(grVarM1604a.m1570a());
        guVar.a(grVarM1604a.m1568a());
        if (!TextUtils.isEmpty(grVarM1604a.m1575b())) {
            guVar.c(grVarM1604a.m1575b());
        }
        guVar.a(ho.a(this.f168a, haVar));
        u.a(this.f168a).a((u) guVar, ge.AckMessage, false, grVarM1604a);
    }

    private void b(hd hdVar) {
        Map<String, String> mapM1620a = hdVar.m1620a();
        if (mapM1620a == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("detect failed because null");
            return;
        }
        String str = (String) ag.a(mapM1620a, "pkgList", (Object) null);
        if (TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("detect failed because empty");
            return;
        }
        Map<String, String> mapM1528a = com.xiaomi.push.g.m1528a(this.f168a, str);
        if (mapM1528a != null) {
            String str2 = mapM1528a.get("alive");
            String str3 = mapM1528a.get("notAlive");
            if (!TextUtils.isEmpty(str2)) {
                hd hdVar2 = new hd();
                hdVar2.a(hdVar.m1619a());
                hdVar2.b(hdVar.b());
                hdVar2.d(hdVar.d());
                hdVar2.c(go.DetectAppAliveResult.f630a);
                HashMap map = new HashMap();
                hdVar2.f769a = map;
                map.put("alive", str2);
                if (Boolean.parseBoolean((String) ag.a(mapM1620a, "reportNotAliveApp", "false")) && !TextUtils.isEmpty(str3)) {
                    hdVar2.f769a.put("notAlive", str3);
                }
                u.a(this.f168a).a((u) hdVar2, ge.Notification, false, (gr) null);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("detect failed because no alive process");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("detect failed because get status illegal");
    }

    private void a(ha haVar) {
        com.xiaomi.channel.commonutils.logger.b.m1119a("receive a message but decrypt failed. report now.");
        hd hdVar = new hd(haVar.m1604a().f663a, false);
        hdVar.c(go.DecryptMessageFail.f630a);
        hdVar.b(haVar.m1605a());
        hdVar.d(haVar.f757b);
        HashMap map = new HashMap();
        hdVar.f769a = map;
        map.put("regid", MiPushClient.getRegId(this.f168a));
        u.a(this.f168a).a((u) hdVar, ge.Notification, false, (gr) null);
    }

    private void b(gv gvVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ASSEMBLE_PUSH : ");
        sb.append(gvVar.toString());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        String strA = gvVar.a();
        Map<String, String> mapM1585a = gvVar.m1585a();
        if (mapM1585a != null) {
            String str = mapM1585a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("brand:");
                sb2.append(q.FCM.name());
                if (str.contains(StringBuilderCache.release(sb2))) {
                    com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive fcm token sync ack");
                    Context context = this.f168a;
                    d dVar = d.ASSEMBLE_PUSH_FCM;
                    f.b(context, dVar, str);
                    a(strA, gvVar.f708a, dVar);
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("brand:");
                q qVar = q.HUAWEI;
                sb3.append(qVar.name());
                if (!str.contains(StringBuilderCache.release(sb3))) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("channel:");
                    sb4.append(qVar.name());
                    if (!str.contains(StringBuilderCache.release(sb4))) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("brand:");
                        q qVar2 = q.OPPO;
                        sb5.append(qVar2.name());
                        if (!str.contains(StringBuilderCache.release(sb5))) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("channel:");
                            sb6.append(qVar2.name());
                            if (!str.contains(StringBuilderCache.release(sb6))) {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("brand:");
                                q qVar3 = q.VIVO;
                                sb7.append(qVar3.name());
                                if (!str.contains(StringBuilderCache.release(sb7))) {
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("channel:");
                                    sb8.append(qVar3.name());
                                    if (!str.contains(StringBuilderCache.release(sb8))) {
                                        return;
                                    }
                                }
                                com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                                Context context2 = this.f168a;
                                d dVar2 = d.ASSEMBLE_PUSH_FTOS;
                                f.b(context2, dVar2, str);
                                a(strA, gvVar.f708a, dVar2);
                                return;
                            }
                        }
                        com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive COS token sync ack");
                        Context context3 = this.f168a;
                        d dVar3 = d.ASSEMBLE_PUSH_COS;
                        f.b(context3, dVar3, str);
                        a(strA, gvVar.f708a, dVar3);
                        return;
                    }
                }
                com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive hw token sync ack");
                Context context4 = this.f168a;
                d dVar4 = d.ASSEMBLE_PUSH_HUAWEI;
                f.b(context4, dVar4, str);
                a(strA, gvVar.f708a, dVar4);
            }
        }
    }

    public PushMessageHandler.a a(Intent intent) {
        String action = intent.getAction();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive an intent from server, action=");
        sb.append(action);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra(MiPushMessage.KEY_MESSAGE_ID);
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
                ds.a(this.f168a).a(this.f168a.getPackageName(), intent, "12");
                return null;
            }
            ha haVar = new ha();
            try {
                ho.a(haVar, byteArrayExtra);
                b bVarM1147a = b.m1147a(this.f168a);
                gr grVarM1604a = haVar.m1604a();
                ge geVarA = haVar.a();
                ge geVar = ge.SendMessage;
                if (geVarA == geVar && grVarM1604a != null && !bVarM1147a.m1158e() && !booleanExtra) {
                    grVarM1604a.a("mrt", stringExtra);
                    grVarM1604a.a("mat", Long.toString(System.currentTimeMillis()));
                    if (!m1179a(haVar)) {
                        b(haVar);
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                        grVarM1604a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(grVarM1604a.m1568a()));
                        grVarM1604a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) ho.a(this.f168a, haVar)));
                    }
                }
                String strM1570a = "";
                if (haVar.a() == geVar && !haVar.m1612b()) {
                    if (x.m1836a(haVar)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = haVar.b();
                        if (grVarM1604a != null) {
                            strM1570a = grVarM1604a.m1570a();
                        }
                        objArr[1] = strM1570a;
                        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr));
                        ds.a(this.f168a).a(this.f168a.getPackageName(), intent, String.format("13: %1$s", haVar.b()));
                    } else {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = haVar.b();
                        if (grVarM1604a != null) {
                            strM1570a = grVarM1604a.m1570a();
                        }
                        objArr2[1] = strM1570a;
                        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2));
                        ds.a(this.f168a).a(this.f168a.getPackageName(), intent, String.format("14: %1$s", haVar.b()));
                    }
                    j.a(this.f168a, haVar, booleanExtra);
                    return null;
                }
                if (haVar.a() != geVar || !haVar.m1612b() || !x.m1836a(haVar) || (booleanExtra && grVarM1604a != null && grVarM1604a.m1571a() != null && grVarM1604a.m1571a().containsKey("notify_effect"))) {
                    if (!bVarM1147a.m1156c() && haVar.f750a != ge.Registration) {
                        if (x.m1836a(haVar)) {
                            return a(haVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                        }
                        j.e(this.f168a, haVar, booleanExtra);
                        boolean zM1157d = bVarM1147a.m1157d();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("receive message without registration. need re-register!registered?");
                        sb2.append(zM1157d);
                        com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
                        ds.a(this.f168a).a(this.f168a.getPackageName(), intent, "15");
                        if (zM1157d) {
                            a();
                            return null;
                        }
                    } else {
                        if (bVarM1147a.m1156c() && bVarM1147a.m1159f()) {
                            if (haVar.f750a == ge.UnRegistration) {
                                if (haVar.m1612b()) {
                                    bVarM1147a.m1149a();
                                    MiPushClient.clearExtras(this.f168a);
                                    PushMessageHandler.a();
                                    return null;
                                }
                                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt unregistration message");
                                return null;
                            }
                            j.e(this.f168a, haVar, booleanExtra);
                            MiPushClient.unregisterPush(this.f168a);
                            return null;
                        }
                        return a(haVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                } else {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = haVar.b();
                    if (grVarM1604a != null) {
                        strM1570a = grVarM1604a.m1570a();
                    }
                    objArr3[1] = strM1570a;
                    com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr3));
                    ds.a(this.f168a).a(this.f168a.getPackageName(), intent, String.format("25: %1$s", haVar.b()));
                    j.b(this.f168a, haVar, booleanExtra);
                    return null;
                }
            } catch (ht e) {
                ds.a(this.f168a).a(this.f168a.getPackageName(), intent, "16");
                com.xiaomi.channel.commonutils.logger.b.a(e);
                return null;
            } catch (Exception e2) {
                ds.a(this.f168a).a(this.f168a.getPackageName(), intent, "17");
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                ha haVar2 = new ha();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        ho.a(haVar2, byteArrayExtra2);
                    }
                } catch (ht unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(haVar2.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("receive a error message. code = ");
                sb3.append(intent.getIntExtra("mipush_error_code", 0));
                sb3.append(", msg= ");
                sb3.append(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb3));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                    return null;
                }
                ha haVar3 = new ha();
                try {
                    ho.a(haVar3, byteArrayExtra3);
                    b bVarM1147a2 = b.m1147a(this.f168a);
                    if (x.m1836a(haVar3)) {
                        com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive ignore reg message, ignore!");
                        return null;
                    }
                    if (!bVarM1147a2.m1156c()) {
                        com.xiaomi.channel.commonutils.logger.b.d("message arrived: receive message without registration. need unregister or re-register!");
                        return null;
                    }
                    if (bVarM1147a2.m1156c() && bVarM1147a2.m1159f()) {
                        com.xiaomi.channel.commonutils.logger.b.d("message arrived: app info is invalidated");
                        return null;
                    }
                    return a(haVar3, byteArrayExtra3);
                } catch (Exception e3) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("fail to deal with arrived message. ");
                    sb4.append(e3);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb4));
                    return null;
                }
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1178a(Context context, String str) {
        synchronized (f166a) {
            b.m1147a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            if (f167a == null) {
                String[] strArrSplit = sharedPreferencesA.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f167a = new LinkedList();
                for (String str2 : strArrSplit) {
                    f167a.add(str2);
                }
            }
            if (f167a.contains(str)) {
                return true;
            }
            f167a.add(str);
            if (f167a.size() > 25) {
                f167a.poll();
            }
            String strA = ba.a(f167a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.o.a(editorEdit);
            return false;
        }
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) throws NumberFormatException {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        return arrayList;
    }

    private void a(String str, long j, d dVar) {
        v vVarM1173a = g.m1173a(dVar);
        if (vVarM1173a == null) {
            return;
        }
        if (j == 0) {
            synchronized (p.class) {
                if (p.a(this.f168a).m1177a(str)) {
                    p.a(this.f168a).c(str);
                    if ("syncing".equals(p.a(this.f168a).a(vVarM1173a))) {
                        p.a(this.f168a).a(vVarM1173a, "synced");
                    }
                }
            }
            return;
        }
        if ("syncing".equals(p.a(this.f168a).a(vVarM1173a))) {
            synchronized (p.class) {
                if (p.a(this.f168a).m1177a(str)) {
                    if (p.a(this.f168a).a(str) < 10) {
                        p.a(this.f168a).b(str);
                        u.a(this.f168a).a(str, vVarM1173a, dVar, "retry");
                    } else {
                        p.a(this.f168a).c(str);
                    }
                }
            }
            return;
        }
        p.a(this.f168a).c(str);
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        return x.b(context, str, map, i);
    }
}

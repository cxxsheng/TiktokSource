package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.cr;
import com.xiaomi.push.eq;
import com.xiaomi.push.ez;
import com.xiaomi.push.fh;
import com.xiaomi.push.fn;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.gt;
import com.xiaomi.push.ha;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import com.xiaomi.push.hp;
import com.xiaomi.push.ht;
import com.xiaomi.push.service.am;
import com.xiaomi.push.service.ay;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class w {
    public static eq a(XMPushService xMPushService, byte[] bArr) {
        ha haVar = new ha();
        try {
            ho.a(haVar, bArr);
            return a(q.m1820a((Context) xMPushService), xMPushService, haVar);
        } catch (ht e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    public static void a(XMPushService xMPushService, String str, byte[] bArr) {
        cr.a(str, xMPushService.getApplicationContext(), bArr);
        ez ezVarM1739a = xMPushService.m1739a();
        if (ezVarM1739a != null) {
            if (ezVarM1739a.mo1481a()) {
                eq eqVarA = a(xMPushService, bArr);
                if (eqVarA != null) {
                    ezVarM1739a.b(eqVarA);
                    return;
                } else {
                    t.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
                    return;
                }
            }
            throw new fh("Don't support XMPP connection.");
        }
        throw new fh("try send msg while connection is null.");
    }

    public static void a(XMPushService xMPushService, ha haVar) {
        cr.a(haVar.b(), xMPushService.getApplicationContext(), haVar, -1);
        ez ezVarM1739a = xMPushService.m1739a();
        if (ezVarM1739a != null) {
            if (ezVarM1739a.mo1481a()) {
                eq eqVarA = a(q.m1820a((Context) xMPushService), xMPushService, haVar);
                if (eqVarA != null) {
                    ezVarM1739a.b(eqVarA);
                    return;
                }
                return;
            }
            throw new fh("Don't support XMPP connection.");
        }
        throw new fh("try send msg while connection is null.");
    }

    public static String a(ha haVar) {
        Map<String, String> map;
        gr grVar = haVar.f751a;
        if (grVar != null && (map = grVar.f669b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return haVar.f757b;
    }

    public static void a(XMPushService xMPushService) {
        p pVarM1820a = q.m1820a(xMPushService.getApplicationContext());
        if (pVarM1820a != null) {
            am.b bVarA = q.m1820a(xMPushService.getApplicationContext()).a(xMPushService);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare account. ");
            sb.append(bVarA.f1034a);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            a(xMPushService, bVarA);
            am.a().a(bVarA);
            a(xMPushService, pVarM1820a, 172800);
        }
    }

    public static String a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".permission.MIPUSH_RECEIVE");
        return StringBuilderCache.release(sb);
    }

    public static void a(final XMPushService xMPushService, am.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new am.b.a() { // from class: com.xiaomi.push.service.w.2
            @Override // com.xiaomi.push.service.am.b.a
            public void a(am.c cVar, am.c cVar2, int i) throws InterruptedException {
                if (cVar2 == am.c.binded) {
                    t.a(xMPushService, true);
                    t.a(xMPushService);
                } else {
                    if (cVar2 != am.c.unbind) {
                        return;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m1119a("onChange unbind");
                    t.a(xMPushService, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
                }
            }
        });
    }

    public static ha b(String str, String str2) {
        hd hdVar = new hd();
        hdVar.b(str2);
        hdVar.c(go.AppDataCleared.f630a);
        hdVar.a(aj.a());
        hdVar.a(false);
        return a(str, str2, hdVar, ge.Notification);
    }

    public static ha a(String str, String str2) {
        hd hdVar = new hd();
        hdVar.b(str2);
        hdVar.c("package uninstalled");
        hdVar.a(fn.i());
        hdVar.a(false);
        return a(str, str2, hdVar, ge.Notification);
    }

    public static void a(final XMPushService xMPushService, final p pVar, int i) {
        ay.a(xMPushService).a(new ay.a("MSAID", i) { // from class: com.xiaomi.push.service.w.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.ay.a
            public void a(ay ayVar) {
                com.xiaomi.push.am amVarA = com.xiaomi.push.am.a(xMPushService);
                String strA = ayVar.a("MSAID", "msaid");
                String strMo1210a = amVarA.mo1210a();
                if (!TextUtils.isEmpty(strMo1210a) && !TextUtils.equals(strA, strMo1210a)) {
                    ayVar.a("MSAID", "msaid", strMo1210a);
                    hd hdVar = new hd();
                    hdVar.b(pVar.d);
                    hdVar.c(go.ClientInfoUpdate.f630a);
                    hdVar.a(aj.a());
                    hdVar.a(new HashMap());
                    amVarA.a(hdVar.m1620a());
                    byte[] bArrA = ho.a(w.a(xMPushService.getPackageName(), pVar.d, hdVar, ge.Notification));
                    XMPushService xMPushService2 = xMPushService;
                    xMPushService2.a(xMPushService2.getPackageName(), bArrA, true);
                }
            }
        });
    }

    public static eq a(p pVar, Context context, ha haVar) throws NumberFormatException {
        try {
            eq eqVar = new eq();
            eqVar.a(5);
            eqVar.c(pVar.f1103a);
            eqVar.b(a(haVar));
            eqVar.a("SECMSG", "message");
            String str = pVar.f1103a;
            haVar.f752a.f679a = str.substring(0, str.indexOf("@"));
            haVar.f752a.f683c = str.substring(str.indexOf("/") + 1);
            eqVar.a(ho.a(haVar), pVar.c);
            eqVar.a((short) 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try send mi push message. packagename:");
            sb.append(haVar.f757b);
            sb.append(" action:");
            sb.append(haVar.f750a);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return eqVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    public static <T extends hp<T, ?>> ha a(String str, String str2, T t2, ge geVar) {
        return a(str, str2, t2, geVar, true);
    }

    public static <T extends hp<T, ?>> ha b(String str, String str2, T t2, ge geVar) {
        return a(str, str2, t2, geVar, false);
    }

    public static <T extends hp<T, ?>> ha a(String str, String str2, T t2, ge geVar, boolean z) {
        byte[] bArrA = ho.a(t2);
        ha haVar = new ha();
        gt gtVar = new gt();
        gtVar.f678a = 5L;
        gtVar.f679a = "fakeid";
        haVar.a(gtVar);
        haVar.a(ByteBuffer.wrap(bArrA));
        haVar.a(geVar);
        haVar.b(z);
        haVar.b(str);
        haVar.a(false);
        haVar.a(str2);
        return haVar;
    }
}

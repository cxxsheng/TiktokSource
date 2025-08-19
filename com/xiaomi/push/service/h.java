package com.xiaomi.push.service;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.xiaomi.push.eq;
import com.xiaomi.push.fl;
import com.xiaomi.push.fm;
import com.xiaomi.push.fn;
import com.xiaomi.push.fp;
import com.xiaomi.push.service.am;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class h {
    public u a = new u();

    public void a(XMPushService xMPushService, String str, fn fnVar) {
        String str2;
        am.b bVarA = a(fnVar);
        if (bVarA == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error while notify channel closed! channel ");
            sb.append(str);
            sb.append(" not registered");
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, fnVar, bVarA);
            return;
        }
        String str3 = bVarA.f1034a;
        if (fnVar instanceof fm) {
            str2 = "com.xiaomi.push.new_msg";
        } else if (fnVar instanceof fl) {
            str2 = "com.xiaomi.push.new_iq";
        } else {
            if (!(fnVar instanceof fp)) {
                com.xiaomi.channel.commonutils.logger.b.d("unknown packet type, drop it");
                return;
            }
            str2 = "com.xiaomi.push.new_pres";
        }
        Intent intent = new Intent();
        intent.setAction(str2);
        intent.setPackage(str3);
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_packet", fnVar.a());
        intent.putExtra(an.f14250J, bVarA.i);
        intent.putExtra(an.B, bVarA.h);
        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[Bcst] notify packet arrival. %s,%s,%s", bVarA.g, bVarA.f1034a, fnVar.j()));
        if ("3".equalsIgnoreCase(str)) {
            intent.putExtra(an.w, fnVar.f562a);
            intent.putExtra(an.x, System.currentTimeMillis());
        }
        a(xMPushService, intent, bVarA);
    }

    public void a(XMPushService xMPushService, String str, eq eqVar) {
        am.b bVarA = a(eqVar);
        if (bVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d(O.C("error while notify channel closed! channel ", str, " not registered"));
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, eqVar, bVarA);
            return;
        }
        String str2 = bVarA.f1034a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", eqVar.m1469a(bVarA.h));
        intent.putExtra(an.f14250J, bVarA.i);
        intent.putExtra(an.B, bVarA.h);
        if (e.a(eqVar)) {
            intent.putExtra("ext_downward_pkt_id", eqVar.e());
        }
        if (bVarA.f1028a != null) {
            try {
                AsyncStackHandler.send(bVarA.f1028a, Message.obtain(null, 17, intent));
                com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("message was sent by messenger for chid=", str));
                return;
            } catch (RemoteException unused) {
                bVarA.f1028a = null;
                String str3 = bVarA.f1037b;
                com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("peer may died: ", str3.substring(str3.lastIndexOf(64))));
            }
        }
        if (!"com.xiaomi.xmsf".equals(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVarA.g, bVarA.f1034a, eqVar.e()));
            if (e.a(eqVar)) {
                at.a().a(eqVar.e(), SystemClock.elapsedRealtime());
            }
            a(xMPushService, intent, bVarA);
        }
    }

    public static String a(am.b bVar) {
        if (!GeckoXAdapter.DEFAULT_BUCKET_ID.equals(bVar.g)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bVar.f1034a);
            sb.append(".permission.MIPUSH_RECEIVE");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bVar.f1034a);
        sb2.append(".permission.MIMC_RECEIVE");
        return StringBuilderCache.release(sb2);
    }

    public void a(Context context) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.service_started");
            if (com.xiaomi.push.j.m1707c()) {
                intent.addFlags(ViewCompat.MEASURED_STATE_TOO_SMALL);
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
            intent.setPackage("com.android.mms");
            context.sendBroadcast(intent);
        }
    }

    public am.b a(fn fnVar) {
        Collection<am.b> collectionM1772a = am.a().m1772a(fnVar.k());
        if (collectionM1772a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = collectionM1772a.iterator();
        if (collectionM1772a.size() == 1) {
            return it.next();
        }
        String strM = fnVar.m();
        String strL = fnVar.l();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(strM, next.f1037b) || TextUtils.equals(strL, next.f1037b)) {
                return next;
            }
        }
        return null;
    }

    public am.b a(eq eqVar) {
        Collection<am.b> collectionM1772a = am.a().m1772a(Integer.toString(eqVar.a()));
        if (collectionM1772a.isEmpty()) {
            return null;
        }
        Iterator<am.b> it = collectionM1772a.iterator();
        if (collectionM1772a.size() == 1) {
            return it.next();
        }
        String strG = eqVar.g();
        while (it.hasNext()) {
            am.b next = it.next();
            if (TextUtils.equals(strG, next.f1037b)) {
                return next;
            }
        }
        return null;
    }

    public static void a(Context context, Intent intent, am.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    public void a(Context context, am.b bVar, int i) {
        if (!"5".equalsIgnoreCase(bVar.g)) {
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.push.channel_closed");
            intent.setPackage(bVar.f1034a);
            intent.putExtra(an.v, bVar.g);
            intent.putExtra("ext_reason", i);
            intent.putExtra(an.s, bVar.f1037b);
            intent.putExtra(an.f14250J, bVar.i);
            if (bVar.f1028a != null && GeckoXAdapter.DEFAULT_BUCKET_ID.equals(bVar.g)) {
                try {
                    AsyncStackHandler.send(bVar.f1028a, Message.obtain(null, 17, intent));
                    return;
                } catch (RemoteException unused) {
                    bVar.f1028a = null;
                    String str = bVar.f1037b;
                    com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("peer may died: ", str.substring(str.lastIndexOf(64))));
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[Bcst] notify channel closed. %s,%s,%d", bVar.g, bVar.f1034a, Integer.valueOf(i)));
            a(context, intent, bVar);
        }
    }

    public void a(Context context, am.b bVar, String str, String str2) {
        if (bVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify kick by server!");
            return;
        }
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f1034a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(an.s, bVar.f1037b);
        intent.putExtra(an.f14250J, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVar.g, bVar.f1034a, str2));
        a(context, intent, bVar);
    }

    public void a(Context context, am.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f1034a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(an.s, bVar.f1037b);
        intent.putExtra(an.f14250J, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", bVar.g, bVar.f1034a, Boolean.valueOf(z), Integer.valueOf(i)));
        a(context, intent, bVar);
    }
}

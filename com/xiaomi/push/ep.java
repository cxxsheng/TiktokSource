package com.xiaomi.push;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.service.am;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ep {
    public static void a(String str, String str2, ez ezVar) throws NumberFormatException {
        eq eqVar = new eq();
        eqVar.c(str2);
        eqVar.a(Integer.parseInt(str));
        eqVar.a("UBND", (String) null);
        ezVar.b(eqVar);
    }

    public static void a(am.b bVar, String str, ez ezVar) throws NumberFormatException {
        String str2;
        String strA;
        Cdo.c cVar = new Cdo.c();
        if (!TextUtils.isEmpty(bVar.c)) {
            cVar.a(bVar.c);
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            cVar.d(bVar.e);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.e(bVar.f);
        }
        if (!bVar.f1036a) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        cVar.b(str2);
        if (!TextUtils.isEmpty(bVar.d)) {
            cVar.c(bVar.d);
        } else {
            cVar.c("XIAOMI-SASL");
        }
        eq eqVar = new eq();
        eqVar.c(bVar.f1037b);
        eqVar.a(Integer.parseInt(bVar.g));
        eqVar.b(bVar.f1034a);
        eqVar.a("BIND", (String) null);
        eqVar.a(eqVar.e());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Slim]: bind id=");
        sb.append(eqVar.e());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.c);
        map.put("chid", bVar.g);
        map.put("from", bVar.f1037b);
        map.put("id", eqVar.e());
        map.put("to", "xiaomi.com");
        if (bVar.f1036a) {
            map.put("kick", ProfileManager.VERSION);
        } else {
            map.put("kick", "0");
        }
        if (!TextUtils.isEmpty(bVar.e)) {
            map.put("client_attrs", bVar.e);
        } else {
            map.put("client_attrs", "");
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            map.put("cloud_attrs", bVar.f);
        } else {
            map.put("cloud_attrs", "");
        }
        if (!bVar.d.equals("XIAOMI-PASS") && !bVar.d.equals("XMPUSH-PASS")) {
            bVar.d.equals("XIAOMI-SASL");
            strA = null;
        } else {
            strA = ay.a(bVar.d, null, map, bVar.h);
        }
        cVar.f(strA);
        eqVar.a(cVar.m1448a(), (String) null);
        ezVar.b(eqVar);
    }
}

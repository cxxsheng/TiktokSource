package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.r;
import com.xiaomi.push.service.am;
import java.util.Locale;

/* loaded from: classes3.dex */
public class p {
    public final int a;

    /* renamed from: a, reason: collision with other field name */
    public final String f1103a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public static boolean a() {
        try {
            return com.xiaomi.push.q.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public am.b a(XMPushService xMPushService) {
        am.b bVar = new am.b(xMPushService);
        a(bVar, xMPushService, xMPushService.m1744b(), "c");
        return bVar;
    }

    public static String a(Context context) {
        if ("com.xiaomi.xmsf".equals(context)) {
            if (!TextUtils.isEmpty(null)) {
                return null;
            }
            String strM1700a = com.xiaomi.push.j.m1700a("ro.miui.region");
            if (TextUtils.isEmpty(strM1700a)) {
                return com.xiaomi.push.j.m1700a("ro.product.locale.region");
            }
            return strM1700a;
        }
        return com.xiaomi.push.j.b();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1819a(Context context) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName()) && a()) {
            return true;
        }
        return false;
    }

    public am.b a(am.b bVar, Context context, h hVar, String str) {
        String str2;
        bVar.f1034a = context.getPackageName();
        bVar.f1037b = this.f1103a;
        bVar.h = this.c;
        bVar.c = this.b;
        bVar.g = "5";
        bVar.d = "XMPUSH-PASS";
        bVar.f1036a = false;
        r.a aVar = new r.a();
        aVar.a("sdk_ver", 48);
        aVar.a("cpvn", BuildConfig.VERSION_NAME);
        aVar.a("cpvc", Integer.valueOf(BuildConfig.VERSION_CODE));
        aVar.a("country_code", b.a(context).b());
        aVar.a("region", b.a(context).a());
        aVar.a("miui_vn", com.xiaomi.push.j.c());
        aVar.a("miui_vc", Integer.valueOf(com.xiaomi.push.j.a(context)));
        aVar.a("xmsf_vc", Integer.valueOf(com.xiaomi.push.g.a(context, "com.xiaomi.xmsf")));
        aVar.a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT));
        aVar.a("n_belong_to_app", Boolean.valueOf(af.m1758a(context)));
        aVar.a("systemui_vc", Integer.valueOf(com.xiaomi.push.g.a(context)));
        String strA = a(context);
        if (!TextUtils.isEmpty(strA)) {
            aVar.a("latest_country_code", strA);
        }
        String strD = com.xiaomi.push.j.d();
        if (!TextUtils.isEmpty(strD)) {
            aVar.a("device_ch", strD);
        }
        String strE = com.xiaomi.push.j.e();
        if (!TextUtils.isEmpty(strE)) {
            aVar.a("device_mfr", strE);
        }
        bVar.e = aVar.toString();
        if (b(context)) {
            str2 = "1000271";
        } else {
            str2 = this.d;
        }
        r.a aVar2 = new r.a();
        aVar2.a("appid", str2);
        aVar2.a("locale", Locale.getDefault().toString());
        aVar2.a(SyncSampleEntry.TYPE, 1);
        if (m1819a(context)) {
            aVar2.a("ab", str);
        }
        bVar.f = aVar2.toString();
        bVar.f1033a = hVar;
        return bVar;
    }

    public p(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f1103a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.a = i;
    }
}

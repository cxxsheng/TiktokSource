package com.taobao.agoo.a.a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.e;
import com.taobao.accs.utl.f;
import com.xiaomi.mipush.sdk.MiPushClient;

/* loaded from: classes3.dex */
public class b extends a {
    public String b;
    public String c;
    public String d;
    public String e = String.valueOf(221);
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f14192m;
    public String n;
    public String o;
    public String p;

    public byte[] a() {
        try {
            f.a aVar = new f.a();
            aVar.a("cmd", this.a);
            aVar.a("appKey", this.b);
            aVar.a("utdid", this.c);
            aVar.a("appVersion", this.d);
            aVar.a("sdkVersion", this.e);
            aVar.a("ttid", this.f);
            aVar.a("packageName", this.g);
            aVar.a("notifyEnable", this.h);
            aVar.a("romInfo", this.i);
            aVar.a("c0", this.j);
            aVar.a("c1", this.k);
            aVar.a("c2", this.l);
            aVar.a("c3", this.f14192m);
            aVar.a("c4", this.n);
            aVar.a("c5", this.o);
            aVar.a("c6", this.p);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(aVar.a());
            ALog.i("RegisterDO", "buildData", "data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes("utf-8");
        } catch (Throwable th) {
            ALog.e("RegisterDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] a(Context context, String str, String str2) {
        b bVar;
        String strG;
        String packageName;
        String str3;
        try {
            strG = UtilityImpl.g(context);
            packageName = context.getPackageName();
            str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
        } catch (Throwable th) {
            th = th;
            bVar = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strG) && !TextUtils.isEmpty(str3)) {
            bVar = new b();
            try {
                bVar.a = MiPushClient.COMMAND_REGISTER;
                bVar.b = str;
                bVar.c = strG;
                bVar.d = str3;
                bVar.f = str2;
                bVar.g = packageName;
                bVar.j = Build.BRAND;
                bVar.k = Build.MODEL;
                String strA = e.a(context);
                bVar.h = strA;
                UtilityImpl.a(context, "ACCS_SDK_CHANNEL", strA);
                bVar.i = UtilityImpl.h();
            } catch (Throwable th2) {
                th = th2;
                try {
                    ALog.w("RegisterDO", "buildRegister", th.getMessage());
                    if (bVar == null) {
                        return null;
                    }
                    return bVar.a();
                } finally {
                    if (bVar != null) {
                        bVar.a();
                    }
                }
            }
            return bVar.a();
        }
        ALog.e("RegisterDO", "buildRegister param null", "appKey", str, "utdid", strG, "appVersion", str3);
        return null;
    }
}

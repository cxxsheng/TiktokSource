package com.taobao.agoo.a.a;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.f;

/* loaded from: classes3.dex */
public class c extends a {
    public String b;
    public String c;
    public String d;

    public byte[] a() {
        try {
            f.a aVar = new f.a();
            aVar.a("cmd", this.a);
            aVar.a("appKey", this.b);
            if (TextUtils.isEmpty(this.c)) {
                aVar.a("utdid", this.d);
            } else {
                aVar.a("deviceId", this.c);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(aVar.a());
            ALog.i("SwitchDO", "buildData", "data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes("utf-8");
        } catch (Throwable th) {
            ALog.e("SwitchDO", "buildData", th, new Object[0]);
            return null;
        }
    }

    public static byte[] a(String str, String str2, String str3, boolean z) {
        c cVar = new c();
        cVar.b = str;
        cVar.c = str2;
        cVar.d = str3;
        if (z) {
            cVar.a = "enablePush";
        } else {
            cVar.a = "disablePush";
        }
        return cVar.a();
    }
}

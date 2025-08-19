package com.umeng.ut.b.a.a;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.taobao.accs.utl.UtilityImpl;
import java.util.Random;

/* loaded from: classes3.dex */
public class c {
    public static String a() {
        String strC = c();
        if (d.a(strC)) {
            return b();
        }
        return strC;
    }

    public static String d() {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", new Class[0]), null, new Object[0]);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String c() {
        String strA = UtilityImpl.a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(strA)) {
            strA = UtilityImpl.a("ro.sys.aliyun.clouduuid", "");
        }
        if (TextUtils.isEmpty(strA)) {
            return d();
        }
        return strA;
    }

    public static String b() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bArrA = b.a(iCurrentTimeMillis);
        byte[] bArrA2 = b.a(iNanoTime);
        byte[] bArrA3 = b.a(iNextInt);
        byte[] bArrA4 = b.a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, 4);
        System.arraycopy(bArrA2, 0, bArr, 4, 4);
        System.arraycopy(bArrA3, 0, bArr, 8, 4);
        System.arraycopy(bArrA4, 0, bArr, 12, 4);
        return a.a(bArr, 2);
    }
}

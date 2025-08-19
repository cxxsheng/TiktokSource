package com.umeng.mc;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.mc.e;
import com.umeng.umzid.Spy;
import com.umeng.ut.device.UTDevice;

/* loaded from: classes3.dex */
public class f implements e.a {

    public static class a {
        public static final f a = new f();
    }

    public static f a() {
        return a.a;
    }

    public static void b() {
        Util.g = Build.BRAND;
        Util.h = Build.MODEL;
        Util.i = Build.BOARD;
        Util.j = Build.TIME;
        Util.k = Build.VERSION.RELEASE;
        Util.l = Build.VERSION.SDK_INT;
        String[] strArrD = Util.d(Util.a);
        Util.o = strArrD[0];
        Util.f14195m = strArrD[1];
        Util.n = Util.e(Util.a);
        String[] strArrF = Util.f(Util.a);
        Util.p = strArrF[0];
        Util.e = strArrF[1];
        String[] strArrG = Util.g(Util.a);
        if ("Wi-Fi".equals(strArrG[0])) {
            Util.r = "wifi";
        } else if ("2G/3G".equals(strArrG[0])) {
            Util.r = "2G/3G";
        } else {
            Util.r = "unknow";
        }
        if (!TextUtils.isEmpty(strArrG[1])) {
            Util.s = strArrG[1];
        }
        try {
            if (TextUtils.isEmpty(Util.v)) {
                SharedPreferences sharedPreferencesC = Util.c();
                if (sharedPreferencesC != null) {
                    String string = sharedPreferencesC.getString("cache", "");
                    if (!TextUtils.isEmpty(string)) {
                        byte[] bArrDecode = Base64.decode(string, 0);
                        com.umeng.mc.p.f.a(bArrDecode, Util.b.getBytes());
                        String str = new String(bArrDecode);
                        if (!TextUtils.isEmpty(str)) {
                            Util.v = str;
                        }
                    }
                }
            } else {
                byte[] bytes = Util.v.getBytes();
                com.umeng.mc.p.f.a(bytes, Util.b.getBytes());
                String strEncodeToString = Base64.encodeToString(bytes, 0);
                SharedPreferences sharedPreferencesC2 = Util.c();
                if (sharedPreferencesC2 != null) {
                    sharedPreferencesC2.edit().putString("cache", strEncodeToString).commit();
                }
            }
        } catch (Throwable unused) {
        }
        Util.f14196t = b.a(Util.a);
        Util.w = "";
        Util.q = Spy.a();
        Util.x = UTDevice.getUtdid(Util.a);
        Util.y = Util.h(Util.a);
        c.a().b();
    }

    @Override // com.umeng.mc.e.a
    public void a(Object obj, int i) {
        if (i == 201) {
            b();
        }
    }
}

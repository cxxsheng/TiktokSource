package com.loc;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.loc.bu;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes41.dex */
public final class fq {
    public static fq b;
    public bp a;
    public Context c;
    public int d = fv.i;
    public boolean e;
    public int f;

    public fq(Context context) {
        try {
            r.a().a(context);
        } catch (Throwable unused) {
        }
        this.c = context;
        this.a = bp.a();
    }

    public static fq a(Context context) {
        if (b == null) {
            b = new fq(context);
        }
        return b;
    }

    public final bv a(fr frVar) {
        if (this.e) {
            frVar.a(bu.c.HTTPS);
        }
        return bp.a(frVar);
    }

    public final fr a(Context context, byte[] bArr, String str, String str2, boolean z) {
        String str3;
        try {
            HashMap map = new HashMap(16);
            fr frVar = new fr(context, fv.c());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", ProfileManager.VERSION);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
                map.put("KEY", m.f(context));
                map.put("enginever", fv.a);
                String strA = o.a();
                String strA2 = o.a(context, strA, O.C("key=", m.f(context)));
                map.put("ts", strA);
                map.put("scode", strA2);
                if (Double.valueOf(fv.a).doubleValue() >= 5.3d) {
                    map.put("aps_s_src", "openapi");
                }
                map.put("encr", ProfileManager.VERSION);
                frVar.b(map);
                String str4 = z ? "loc" : "locf";
                frVar.c(true);
                frVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", str4, 3));
                frVar.b(z);
                frVar.c(str);
                frVar.d(str2);
                frVar.c(gd.a(bArr));
                frVar.a(w.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i = this.f;
                if (i == 0) {
                    map2.remove("custom");
                } else {
                    if (i != 1) {
                        str3 = i == 2 ? "language:en" : "language:cn";
                        map2.remove("custom");
                    }
                    map2.put("custom", str3);
                }
                frVar.a((Map<String, String>) map2);
                frVar.a(this.d);
                frVar.b(this.d);
                if (!this.e) {
                    return frVar;
                }
                frVar.a(bu.c.HTTPS);
                return frVar;
            } catch (Throwable unused) {
                return frVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final String a(Context context, double d, double d2) {
        String str;
        try {
            HashMap map = new HashMap(16);
            fr frVar = new fr(context, fv.c());
            map.clear();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
            HashMap map2 = new HashMap(16);
            map2.put("custom", "26260A1F00020002");
            map2.put("key", m.f(context));
            int i = this.f;
            if (i == 0) {
                map2.remove("language");
            } else {
                if (i != 1) {
                    str = i == 2 ? "en" : "zh-CN";
                    map2.remove("language");
                }
                map2.put("language", str);
            }
            map2.put("curLocationType", gd.m(this.c) ? "coarseLoc" : "fineLoc");
            String strA = o.a();
            String strA2 = o.a(context, strA, y.b(map2));
            map2.put("ts", strA);
            map2.put("scode", strA2);
            frVar.b(("output=json&radius=1000&extensions=all&location=" + d2 + Constants.ACCEPT_TIME_SEPARATOR_SP + d).getBytes("UTF-8"));
            frVar.c(false);
            frVar.b(true);
            frVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", "loc", 3));
            frVar.a((Map<String, String>) map2);
            frVar.b(map);
            frVar.a(w.a(context));
            frVar.a(fv.i);
            frVar.b(fv.i);
            try {
                frVar.d("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                frVar.c("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.e) {
                    frVar.a(bu.c.HTTPS);
                }
                return new String(bp.a(frVar).a, "utf-8");
            } catch (Throwable th) {
                fv.a(th, "LocNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(long j, boolean z, int i) {
        try {
            this.e = z;
            this.d = Long.valueOf(j).intValue();
            this.f = i;
        } catch (Throwable th) {
            fv.a(th, "LocNetManager", "setOption");
        }
    }
}

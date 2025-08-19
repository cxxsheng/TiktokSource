package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public final class b {
    public bp a;

    public b(Context context) {
        try {
            r.a().a(context);
        } catch (Throwable unused) {
        }
        this.a = bp.a();
    }

    private String a(Context context, String str, Map<String, String> map) {
        try {
            HashMap map2 = new HashMap(16);
            fp fpVar = new fp();
            map2.clear();
            map2.put("Content-Type", "application/x-www-form-urlencoded");
            map2.put("Connection", "Keep-Alive");
            map2.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
            String strA = o.a();
            String strA2 = o.a(context, strA, y.b(map));
            map.put("ts", strA);
            map.put("scode", strA2);
            fpVar.b(map);
            fpVar.a((Map<String, String>) map2);
            fpVar.b(str);
            fpVar.a(w.a(context));
            fpVar.a(fv.i);
            fpVar.b(fv.i);
            try {
                return new String(bp.a(fpVar).a, "utf-8");
            } catch (Throwable th) {
                fv.a(th, "GeoFenceNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Map<String, String> b(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap map = new HashMap(16);
        map.put("key", m.f(context));
        if (!TextUtils.isEmpty(str)) {
            map.put("keywords", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("types", str2);
        }
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str6);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str5);
            map.put("location", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("city", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put("offset", str4);
        }
        if (!TextUtils.isEmpty(str7)) {
            map.put("radius", str7);
        }
        return map;
    }

    public final String a(Context context, String str, String str2) {
        Map<String, String> mapB = b(context, str2, null, null, null, null, null, null);
        mapB.put("extensions", "all");
        mapB.put("subdistrict", "0");
        return a(context, str, mapB);
    }

    public final String a(Context context, String str, String str2, String str3, String str4, String str5) {
        Map<String, String> mapB = b(context, str2, str3, str4, str5, null, null, null);
        mapB.put("children", ProfileManager.VERSION);
        mapB.put("page", ProfileManager.VERSION);
        mapB.put("extensions", "base");
        return a(context, str, mapB);
    }

    public final String a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Map<String, String> mapB = b(context, str2, str3, null, str4, str5, str6, str7);
        mapB.put("children", ProfileManager.VERSION);
        mapB.put("page", ProfileManager.VERSION);
        mapB.put("extensions", "base");
        return a(context, str, mapB);
    }
}

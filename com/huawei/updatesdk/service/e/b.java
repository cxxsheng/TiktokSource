package com.huawei.updatesdk.service.e;

import android.text.TextUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class b {
    public static final Map<Integer, String> a;
    public static b b;
    public int c;

    static {
        HashMap map = new HashMap();
        a = map;
        b = new b();
        map.put(1, "1.0");
        map.put(2, "1.5");
        map.put(3, "1.6");
        map.put(4, "2.0");
        map.put(5, "2.0");
        map.put(6, "2.3");
        map.put(7, UPnP.VERSION);
        map.put(8, "3.0.5");
        map.put(8, "3.1");
        map.put(9, "4.0");
        map.put(10, "4.1");
        map.put(11, "5.0");
        map.put(12, "5.1");
    }

    public b() {
        int iC = c();
        this.c = iC;
        if (iC == 0) {
            this.c = d();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emuiVersion:");
        sb.append(this.c);
        com.huawei.updatesdk.a.a.b.a.a.a.a("EMUISupportUtil", StringBuilderCache.release(sb));
    }

    public static b a() {
        return b;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("_");
        return strArrSplit.length == 2 ? strArrSplit[1] : "";
    }

    private int c() {
        return com.huawei.updatesdk.a.a.c.a.b.a("ro.build.hw_emui_api_level", 0);
    }

    private int d() {
        String strA = a(com.huawei.updatesdk.a.a.c.a.b.a("ro.build.version.emui", ""));
        if (TextUtils.isEmpty(strA)) {
            return 0;
        }
        for (Map.Entry<Integer, String> entry : a.entrySet()) {
            if (strA.equals(entry.getValue())) {
                return entry.getKey().intValue();
            }
        }
        return 0;
    }

    public int b() {
        return this.c;
    }
}

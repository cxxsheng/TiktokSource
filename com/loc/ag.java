package com.loc;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class ag extends s {
    public Context k;

    public ag(Context context) {
        this.k = context;
        a(5000);
        b(5000);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.3.13");
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.13", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.loc.bu
    public final String b() {
        return r.a().b() ? "https://restapi.amap.com/rest/aaid/get" : "http://restapi.amap.com/rest/aaid/get";
    }

    @Override // com.loc.bu
    public final String c_() {
        return "core";
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        HashMap map = new HashMap();
        map.put("key", m.f(this.k));
        String strA = o.a();
        String strA2 = o.a(this.k, strA, y.b(map));
        map.put("ts", strA);
        map.put("scode", strA2);
        return map;
    }
}

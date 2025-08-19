package com.ta.a.a;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ta.utdid2.a.a.d;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    public static String a(String str) {
        Context context = com.ta.a.a.a().getContext();
        if (context == null) {
            return "";
        }
        return d.e(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", com.ta.a.a.a().m1040a(), a(str, "", "", context.getPackageName())));
    }

    public static String a(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("audid", str2);
        map.put("utdid", str);
        map.put("appkey", str3);
        map.put("appName", str4);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(d.a(map)));
    }
}

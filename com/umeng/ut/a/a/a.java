package com.umeng.ut.a.a;

import android.content.Context;
import com.GlobalProxyLancet;
import com.umeng.message.PushAgent;
import com.umeng.ut.b.a.a.d;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class a {
    public static String a(String str) {
        String messageAppkey;
        Context contextB = com.umeng.ut.a.a.a().b();
        if (contextB == null) {
            return "";
        }
        try {
            messageAppkey = PushAgent.getInstance(contextB).getMessageAppkey();
        } catch (Throwable unused) {
            messageAppkey = "";
        }
        return d.c(String.format("{\"type\":\"%s\",\"timestamp\":%s,\"data\":%s}", "audid", com.umeng.ut.a.a.a().d(), a(str, "", messageAppkey, contextB.getPackageName())));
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

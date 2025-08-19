package com.loc;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class ay extends s {
    public JSONObject a;
    public Context b;

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.3.13");
        map.put("X-INFO", o.a(this.b));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.3.13", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.loc.bu
    public final String b() {
        return r.a().b() ? "https://restsdk.amap.com/sdk/compliance/params" : "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // com.loc.bu
    public final String c_() {
        return "core";
    }

    @Override // com.loc.bu
    public final byte[] d() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = this.a.get(next).toString();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append("=");
                    sb.append(URLEncoder.encode(string, "utf-8"));
                    sb.append("&");
                    stringBuffer.append(StringBuilderCache.release(sb));
                }
            }
            stringBuffer.append("output=json");
            String strF = m.f(this.b);
            stringBuffer.append("&key=".concat(String.valueOf(strF)));
            String strA = o.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + o.a(this.b, strA, "key=".concat(String.valueOf(strF))));
            return stringBuffer.toString().getBytes("utf-8");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return null;
    }
}

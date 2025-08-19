package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.loc.p;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class am {
    public static final String a = y.c("SRFZHZUVZT3BOa0ZiemZRQQ");
    public static final String b = y.c("FbGJzX3Nkaw");
    public static final String c = y.c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    public static final String d = y.c("FQU5EU0RLMTA");
    public static final String e = y.c("FMTAw");
    public static boolean f = false;
    public String g = "";

    public static p.a a() {
        return new p.a() { // from class: com.loc.am.1
            public am a = new am();

            @Override // com.loc.p.a
            public final bu a(byte[] bArr, Map<String, String> map) {
                return new bo(bArr, map);
            }

            @Override // com.loc.p.a
            public final String a() {
                return am.c();
            }

            @Override // com.loc.p.a
            public final String a(Context context, String str) {
                return am.a(context, str);
            }

            @Override // com.loc.p.a
            public final String a(String str, String str2, String str3, String str4) {
                return this.a.a(str, str2, str3, str4);
            }

            @Override // com.loc.p.a
            public final Map<String, String> b() {
                return this.a.b();
            }
        };
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(y.c("UY29kZQ")) != 1) {
                return "";
            }
            String strOptString = new JSONObject(jSONObject.optString(y.c("FZGF0YQ"))).optString(y.c("FYWRpdQ"));
            if (TextUtils.isEmpty(strOptString)) {
                return "";
            }
            an.a(strOptString);
            ai.a(context).a(strOptString);
            return strOptString;
        } catch (JSONException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        }
    }

    public static String c() {
        return an.a();
    }

    private String d() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        String strA = q.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strA.length(); i++) {
            stringBuffer.append((char) (strA.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.g = string2;
        return string2;
    }

    public final String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(y.c("LdGlk"), str);
            jSONObject.put(y.c("FZGl1"), str2);
            jSONObject.put(y.c("AZGl1Mg"), str3);
            jSONObject.put(y.c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return null;
        }
        String strA = ap.a();
        if (!TextUtils.isEmpty(strA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append("\u0000");
            String strA2 = ak.a(bl.a(StringBuilderCache.release(sb).getBytes(), strA.getBytes()));
            if (!TextUtils.isEmpty(strA2)) {
                try {
                    String strA3 = ak.a(ao.a(strA.getBytes("utf-8"), ao.a(d())));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(y.c("Fa2V5PQ"));
                    sb2.append(URLEncoder.encode(strA3));
                    sb2.append(y.c("SJmRhdGE9"));
                    sb2.append(URLEncoder.encode(strA2));
                    return StringBuilderCache.release(sb2);
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        }
        return null;
    }

    public final synchronized Map<String, String> b() {
        if (f) {
            return null;
        }
        f = true;
        HashMap map = new HashMap();
        map.put(y.c("FZW50"), y.c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(y.c("SY2hhbm5lbD0"));
        String str = b;
        sb.append(str);
        sb.append(y.c("SJmRpdj0"));
        String str2 = d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(y.c("FQA"));
        stringBuffer.append(c);
        String strA = ap.a(stringBuffer.toString());
        sb.append(y.c("FJnNpZ249"));
        sb.append(strA.toUpperCase(Locale.US));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(y.c("SJm91dHB1dD1qc29u"));
        sb2.append("\u0000");
        sb.append(StringBuilderCache.release(sb2));
        map.put(y.c("FaW4"), ak.a(bl.a(sb.toString().getBytes(), a.getBytes())));
        map.put(y.c("Sa2V5dA"), e);
        return map;
    }
}

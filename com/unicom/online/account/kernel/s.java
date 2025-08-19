package com.unicom.online.account.kernel;

import O.O;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class s {
    public static boolean a;
    public static final HostnameVerifier c = new HostnameVerifier() { // from class: com.unicom.online.account.kernel.s.1
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };
    public boolean b;

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0190: MOVE (r3 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:65:0x0190 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x0156, Exception -> 0x0158, TryCatch #7 {Exception -> 0x0158, all -> 0x0156, blocks: (B:18:0x004d, B:20:0x0054, B:22:0x0060, B:21:0x005c), top: B:76:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[Catch: all -> 0x0156, Exception -> 0x0158, TryCatch #7 {Exception -> 0x0158, all -> 0x0156, blocks: (B:18:0x004d, B:20:0x0054, B:22:0x0060, B:21:0x005c), top: B:76:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0 A[Catch: Exception -> 0x0154, all -> 0x018f, TryCatch #5 {Exception -> 0x0154, blocks: (B:23:0x0063, B:25:0x00c0, B:27:0x00ce, B:34:0x00f1, B:36:0x00fd, B:38:0x0105, B:41:0x010d, B:44:0x0115, B:47:0x0131), top: B:75:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(android.content.Context r13, java.lang.String r14, java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.lang.Object):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #1 {Exception -> 0x003c, blocks: (B:20:0x0034, B:22:0x0039), top: B:33:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.io.InputStream r5) throws java.lang.Throwable {
        /*
            r4 = 0
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            r3.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2b
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
        La:
            int r1 = r5.read(r2)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
            r0 = -1
            if (r1 == r0) goto L16
            r0 = 0
            r3.write(r2, r0, r1)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
            goto La
        L16:
            byte[] r1 = r3.toByteArray()     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
            r0.<init>(r1)     // Catch: java.lang.Exception -> L26 java.lang.Throwable -> L31
            r3.close()     // Catch: java.lang.Exception -> L25
            r5.close()     // Catch: java.lang.Exception -> L25
        L25:
            return r0
        L26:
            r0 = move-exception
            goto L2d
        L28:
            r0 = move-exception
            r3 = r4
            goto L32
        L2b:
            r0 = move-exception
            r3 = r4
        L2d:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L31
            goto L3d
        L31:
            r0 = move-exception
        L32:
            if (r3 == 0) goto L37
            r3.close()     // Catch: java.lang.Exception -> L3c
        L37:
            if (r5 == 0) goto L3c
            r5.close()     // Catch: java.lang.Exception -> L3c
        L3c:
            throw r0
        L3d:
            if (r3 == 0) goto L42
            r3.close()     // Catch: java.lang.Exception -> L47
        L42:
            if (r5 == 0) goto L47
            r5.close()     // Catch: java.lang.Exception -> L47
        L47:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unicom.online.account.kernel.s.a(java.io.InputStream):java.lang.String");
    }

    public static String a(String str) {
        return str.contains(Constants.COLON_SEPARATOR) ? O.C("[", str, "]") : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0241: INVOKE (r0 I:java.lang.String) = 
      (r9v2 ?? I:com.unicom.online.account.kernel.s)
      (r8v2 ?? I:android.content.Context)
      (r3v2 ?? I:java.lang.String)
      (r7v2 ?? I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:56:0x0241 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0265: INVOKE (r0 I:java.lang.String) = 
      (r9v1 ?? I:com.unicom.online.account.kernel.s)
      (r8v1 ?? I:android.content.Context)
      (r3v1 ?? I:java.lang.String)
      (r7v1 ?? I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:60:0x024e */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0282: INVOKE (r0 I:java.lang.String) = 
      (r9v0 ?? I:com.unicom.online.account.kernel.s)
      (r8v0 ?? I:android.content.Context)
      (r3v1 ?? I:java.lang.String)
      (r7v0 ?? I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:62:0x026a */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0241: INVOKE (r0 I:java.lang.String) = 
      (r9v2 ?? I:com.unicom.online.account.kernel.s)
      (r8v2 ?? I:android.content.Context)
      (r3v2 ?? I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:56:0x0241 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0265: INVOKE (r0 I:java.lang.String) = 
      (r9v1 ?? I:com.unicom.online.account.kernel.s)
      (r8v1 ?? I:android.content.Context)
      (r3v1 ?? I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:60:0x024e */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0282: INVOKE (r0 I:java.lang.String) = 
      (r9v0 ?? I:com.unicom.online.account.kernel.s)
      (r8v0 ?? I:android.content.Context)
      (r3v1 ?? I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:62:0x026a */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0241: INVOKE (r0 I:java.lang.String) = 
      (r9v2 ?? I:com.unicom.online.account.kernel.s)
      (r8 I:android.content.Context)
      (r3 I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:56:0x0241 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0265: INVOKE (r0 I:java.lang.String) = 
      (r9v1 ?? I:com.unicom.online.account.kernel.s)
      (r8 I:android.content.Context)
      (r3 I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:60:0x024e */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0282: INVOKE (r0 I:java.lang.String) = 
      (r9v0 ?? I:com.unicom.online.account.kernel.s)
      (r8 I:android.content.Context)
      (r3 I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:62:0x026a */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0229: IPUT (r0v37 ?? I:boolean), (r9 I:com.unicom.online.account.kernel.s) A[Catch: all -> 0x02bd] com.unicom.online.account.kernel.s.b boolean, block:B:53:0x0210 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0265: INVOKE (r0 I:java.lang.String) = 
      (r9 I:com.unicom.online.account.kernel.s)
      (r8 I:android.content.Context)
      (r3 I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:60:0x024e */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0282: INVOKE (r0 I:java.lang.String) = 
      (r9 I:com.unicom.online.account.kernel.s)
      (r8 I:android.content.Context)
      (r3 I:java.lang.String)
      (r7 I:java.util.HashMap)
      (r2 I:java.lang.Object)
     VIRTUAL call: com.unicom.online.account.kernel.s.a(android.content.Context, java.lang.String, java.util.HashMap, java.lang.Object):java.lang.String A[Catch: all -> 0x02bd, MD:(android.content.Context, java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Object):java.lang.String (m)], block:B:62:0x026a */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.unicom.online.account.kernel.s] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.unicom.online.account.kernel.s] */
    public final String a(Context context, String str, HashMap<String, String> map, Object obj) {
        String host;
        ?? A;
        ?? A2;
        ?? A3;
        String strA;
        ?? A4;
        ?? A5;
        ?? A6;
        String strA2;
        s sVar;
        ?? A7;
        ?? A8;
        String strA3;
        String strReplaceFirst = str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            host = new URL(strReplaceFirst).getHost();
        } catch (MalformedURLException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            host = "";
        }
        if (host.contains(f.e()) && a && !TextUtils.isEmpty(ab.a)) {
            strReplaceFirst = strReplaceFirst.replaceFirst(f.e(), a(ab.a));
        }
        aa.b("\n■★■★■★■★■★■★■★■★■★■\n requestGetHttps() requestUrl - >" + strReplaceFirst.substring(0, 25) + "...\n ...\n iRetry = " + ac.e() + "■★■★■★■★■★■★■★■★■★■\n");
        try {
            URL url = new URL(strReplaceFirst);
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) (obj != null ? ((Network) obj).openConnection(url) : GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(url));
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(false);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setInstanceFollowRedirects(false);
            httpsURLConnection.setReadTimeout(10000);
            httpsURLConnection.setConnectTimeout(10000);
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setHostnameVerifier(c);
            httpsURLConnection.setInstanceFollowRedirects(true);
            HttpURLConnection.setFollowRedirects(true);
            if (map != null) {
                for (String str2 : map.keySet()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpsURLConnection, str2, map.get(str2));
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_addRequestProperty(httpsURLConnection, "Connection", "close");
            aa.b("TAG\thttpsURLConnection.connect();\n");
            httpsURLConnection.connect();
            aa.b("connect cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            int iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpsURLConnection);
            aa.b("\n■★■★■★■★■★■★■★■★■★■\n requestGetHttps() statusCode - >" + iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode + "\n ■★■★■★■★■★■★■★■★■★■\n");
            StringBuilder sb = new StringBuilder("response cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            aa.b(sb.toString());
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode == 200) {
                String strA4 = a(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpsURLConnection));
                if (!TextUtils.isEmpty(strA4)) {
                    return strA4;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 410012);
                jSONObject.put("msg", "410012");
                jSONObject.put("data", host);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            if (iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode != 302) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 410010);
                jSONObject2.put("msg", "https ".concat(String.valueOf(iCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode)));
                jSONObject2.put("data", host);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            String headerField = httpsURLConnection.getHeaderField("Location");
            aa.b("redirectUrl is ".concat(String.valueOf(headerField)));
            aa.b("System.currentTimeMillis() is " + System.currentTimeMillis());
            if (!TextUtils.isEmpty(headerField)) {
                return headerField.startsWith("https") ? a(context, headerField, null, obj) : a(context, headerField, obj);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 410013);
            jSONObject3.put("msg", "无跳转地址");
            jSONObject3.put("data", host);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        } catch (Exception e2) {
            int iF = ac.f();
            aa.b("\n■★■★■★■★■★■★■★■★■★■\n iRetry = >" + iF + " \n   e-->" + e2 + "\n ■★■★■★■★■★■★■★■★■★■\n");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            String message = e2.getMessage();
            if (message == null || iF <= 0) {
                try {
                    aa.b("catch (Exception e) is  ".concat(String.valueOf(e2)));
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("code", 410011);
                    jSONObject4.put("msg", "https异常 : ".concat(String.valueOf(message)));
                    jSONObject4.put("data", "requestUrl->".concat(strReplaceFirst));
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                } catch (Exception unused) {
                    return null;
                }
            }
            if (message.contains("resolve host") && host.contains(f.e())) {
                aa.b("resolve host error: retry->" + iF + "e_getMessage=" + message);
                sVar.b = true;
                if (!TextUtils.isEmpty(ab.a)) {
                    strReplaceFirst = strReplaceFirst.replaceFirst(f.e(), a(ab.a));
                }
                return sVar.a(A7, strReplaceFirst, A8, strA3);
            }
            if (message.contains("Failed to connect")) {
                aa.b("Failed to connect error: retry->" + iF + "e_getMessage=" + message);
                return A4.a(A5, strReplaceFirst, A6, strA2);
            }
            aa.b("other  error: retry->" + iF + "e_getMessage=" + message);
            return A.a(A2, strReplaceFirst, A3, strA);
        }
    }
}

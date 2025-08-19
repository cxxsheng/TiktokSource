package com.unicom.online.account.kernel;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class p {
    public q b;
    public ExecutorService c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public ScheduledExecutorService a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);

    public static String a(Context context) throws JSONException, InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String str;
        String strA;
        String strA2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        try {
            String strC = ab.c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            String strA3 = u.a();
            String packageName = context.getPackageName();
            String strB = ac.b(1);
            String strB2 = ac.b();
            String strSubstring = strB2.substring(0, 16);
            String strSubstring2 = strB2.substring(16, 32);
            aa.b("privateIp is ".concat(String.valueOf(strB)));
            if (u.a) {
                str = "3.1";
                strA = h.a(k.a(strB.getBytes("Utf-8"), strSubstring.getBytes(), strSubstring2.getBytes()));
                strA2 = h.a(k.a(strB2.getBytes(), i.a("045C5DD4890819CEB16B0A66ED62B2FFA29B08F3CBF344A52A3A100ECB271BBEF3A9BC3743E753CA16EF238A1E55B72E95659A70425064D506B48F8EE3442786F7")));
            } else {
                str = "2.1";
                strA = ac.a(strB, strSubstring, strSubstring2);
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(h.b("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCVc1ecjpc5k7TkabF935iQONDZ0/E5XWPVv9FEsI59XTRW0+BCMK1MODRSWMvHFrPMh9ZilnRr7qXuAKCBEynQEghmpIVvMYhFu48FAI9bKfkI5lKuQK+tc4X0+zTbNrpedNoKXK4C7dDjTETBH6prwWE9j5WsAf0gbjUbIs3FxwIDAQAB")));
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, publicKeyGeneratePublic);
                strA2 = h.a(cipher.doFinal(strB2.getBytes()));
            }
            String strA4 = u.c.equalsIgnoreCase("sm3") ? ac.a(context, context.getPackageName()) : ac.a(context, context.getPackageName(), u.c);
            String strB3 = ab.b();
            if (!TextUtils.isEmpty(strB3)) {
                strB3 = "0";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strA4);
            sb2.append("\n");
            sb2.append(strC);
            sb2.append("\n");
            sb2.append(str);
            sb2.append("\n");
            sb2.append("json");
            sb2.append("\n");
            sb2.append(strB3);
            sb2.append("\n");
            sb2.append(packageName);
            sb2.append("\n");
            sb2.append(strA);
            sb2.append("\n");
            sb2.append(strA3);
            sb2.append("\n");
            sb2.append(strA2);
            sb2.append("\n");
            sb2.append(strRelease);
            String strReplaceAll = StringBuilderCache.release(sb2).replaceAll("\n", "");
            String strC2 = u.a ? ac.c(strReplaceAll) : ac.a(strReplaceAll);
            String strA5 = h.a(strA);
            String strA6 = h.a(strA2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("androidMd5", strA4);
            jSONObject.put("apiKey", strC);
            jSONObject.put("apiVersion", str);
            jSONObject.put("format", "json");
            jSONObject.put("operator", strB3);
            jSONObject.put("packName", packageName);
            jSONObject.put("privateIp", strA5);
            jSONObject.put("sdkVersion", strA3);
            jSONObject.put("secretKey", strA6);
            jSONObject.put("timeStamp", strRelease);
            jSONObject.put("sign", strC2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            aa.b("getPreCheckParam_CU_Oath: param ok  \n");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
    }

    public static /* synthetic */ void a(p pVar) {
        try {
            ScheduledExecutorService scheduledExecutorService = pVar.a;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
                pVar.a = null;
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void a(final Context context, final int i, final Object obj, final r rVar) {
        synchronized (this) {
            try {
                this.c.submit(new Runnable() { // from class: com.unicom.online.account.kernel.p.4
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0082 A[Catch: Exception -> 0x0094, TryCatch #1 {Exception -> 0x0094, blocks: (B:2:0x0000, B:13:0x0035, B:18:0x007c, B:20:0x0082, B:22:0x008e, B:17:0x0079, B:12:0x0017, B:11:0x0015, B:15:0x006b), top: B:29:0x0000, inners: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[Catch: Exception -> 0x0094, TryCatch #1 {Exception -> 0x0094, blocks: (B:2:0x0000, B:13:0x0035, B:18:0x007c, B:20:0x0082, B:22:0x008e, B:17:0x0079, B:12:0x0017, B:11:0x0015, B:15:0x006b), top: B:29:0x0000, inners: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r7 = this;
                            java.lang.String r6 = ""
                            r0 = 0
                            com.unicom.online.account.kernel.u.a = r0     // Catch: java.lang.Exception -> L94
                            int r1 = r2     // Catch: java.lang.Exception -> L94
                            r0 = 2
                            r2 = 1
                            if (r1 == r0) goto L15
                            r0 = 3
                            if (r1 == r0) goto L15
                            r0 = 4
                            if (r1 == r0) goto L17
                            r0 = 5
                            if (r1 == r0) goto L17
                            goto L35
                        L15:
                            com.unicom.online.account.kernel.u.a = r2     // Catch: java.lang.Exception -> L94
                        L17:
                            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L94
                            java.lang.String r0 = com.unicom.online.account.kernel.ab.a()     // Catch: java.lang.Exception -> L94
                            r3.append(r0)     // Catch: java.lang.Exception -> L94
                            android.content.Context r0 = r3     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = com.unicom.online.account.kernel.p.a(r0)     // Catch: java.lang.Exception -> L94
                            java.lang.String r0 = "&"
                            java.lang.String r0 = com.unicom.online.account.kernel.y.a(r1, r0)     // Catch: java.lang.Exception -> L94
                            r3.append(r0)     // Catch: java.lang.Exception -> L94
                            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Exception -> L94
                        L35:
                            com.unicom.online.account.kernel.s r5 = new com.unicom.online.account.kernel.s     // Catch: java.lang.Exception -> L94
                            r5.<init>()     // Catch: java.lang.Exception -> L94
                            android.content.Context r4 = r3     // Catch: java.lang.Exception -> L94
                            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> L94
                            r3.<init>()     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = "Mozilla/5.0 (Linux; U; Android %s) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 %sSafari/533.1"
                            java.lang.String r0 = "user-agent"
                            r3.put(r0, r1)     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = "netType"
                            java.lang.String r0 = "2"
                            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = "os"
                            java.lang.String r0 = "android"
                            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = "Accept"
                        */
                        //  java.lang.String r0 = "*/*"
                        /*
                            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
                            java.lang.Object r0 = r4     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = r5.a(r4, r6, r3, r0)     // Catch: java.lang.Exception -> L94
                            int r0 = com.unicom.online.account.kernel.ab.g()     // Catch: java.lang.Exception -> L94
                            if (r0 != r2) goto L7c
                            com.unicom.online.account.kernel.w r0 = com.unicom.online.account.kernel.w.a()     // Catch: java.lang.Exception -> L78
                            r0.b()     // Catch: java.lang.Exception -> L78
                            java.lang.String r0 = "\n  WIFI + 流量 \n call releaseNetwork() \n"
                            com.unicom.online.account.kernel.aa.b(r0)     // Catch: java.lang.Exception -> L78
                            goto L7c
                        L78:
                            r0 = move-exception
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L94
                        L7c:
                            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L94
                            if (r0 == 0) goto L8e
                            com.unicom.online.account.kernel.r r2 = r5     // Catch: java.lang.Exception -> L94
                            java.lang.String r1 = "网络请求响应为空"
                            r0 = 410022(0x641a6, float:5.74563E-40)
                            r2.a(r0, r1)     // Catch: java.lang.Exception -> L94
                            return
                        L8e:
                            com.unicom.online.account.kernel.r r0 = r5     // Catch: java.lang.Exception -> L94
                            r0.a(r2, r1)     // Catch: java.lang.Exception -> L94
                            return
                        L94:
                            r0 = move-exception
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.unicom.online.account.kernel.p.AnonymousClass4.run():void");
                    }
                });
            } catch (Exception e) {
                rVar.a(410009, O.C("410009", e.getMessage()));
            }
        }
    }
}

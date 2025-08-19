package com.cmic.sso.sdk.auth;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.cmic.sso.sdk.e.e;
import com.cmic.sso.sdk.e.h;
import com.cmic.sso.sdk.e.j;
import com.cmic.sso.sdk.e.k;
import com.cmic.sso.sdk.e.m;
import com.cmic.sso.sdk.e.n;
import com.cmic.sso.sdk.e.o;
import com.cmic.sso.sdk.e.q;
import com.cmic.sso.sdk.e.r;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AuthnHelper {
    public static AuthnHelper c;
    public final com.cmic.sso.sdk.auth.a a;
    public final Context b;
    public long d;
    public final Handler e;
    public String f;
    public final Object g;

    public class a implements Runnable {
        public CallbackRunnable _d_p;
        public final com.cmic.sso.sdk.a b;

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectA = c.a("200023", "登录超时");
            AuthnHelper.this.callBackResult(jSONObjectA.optString(MiPushCommandMessage.KEY_RESULT_CODE, "200023"), jSONObjectA.optString("desc", "登录超时"), this.b, jSONObjectA);
        }

        public a(com.cmic.sso.sdk.a aVar) {
            this.b = aVar;
        }
    }

    public void delScrip() {
        try {
            h.a(true, true);
            com.cmic.sso.sdk.e.c.b("AuthnHelper", "删除scrip");
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("%");
        sb.append(q.b());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("generate aid = ");
        sb2.append(strRelease);
        com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb2));
        k.a("AID", strRelease);
    }

    public static void setDebugMode(boolean z) {
        com.cmic.sso.sdk.e.c.a(z);
    }

    public void setOverTime(long j) {
        this.d = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.cmic.sso.sdk.a aVar) {
        final a aVar2 = new a(aVar);
        this.e.postDelayed(aVar2, this.d);
        this.a.a(aVar, new b() { // from class: com.cmic.sso.sdk.auth.AuthnHelper.5
            @Override // com.cmic.sso.sdk.auth.b
            public void a(String str, String str2, com.cmic.sso.sdk.a aVar3, JSONObject jSONObject) {
                QmiHandler.removeCallbacks2(AuthnHelper.this.e, aVar2);
                AuthnHelper.this.callBackResult(str, str2, aVar3, jSONObject);
            }
        });
    }

    public AuthnHelper(Context context) {
        this.d = 8000L;
        this.g = new Object();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        TransmitHandler transmitHandler = new TransmitHandler(applicationContext.getMainLooper());
        QmiHandler.setName2(transmitHandler, "AuthnHelper_<init>_e");
        this.e = transmitHandler;
        this.a = com.cmic.sso.sdk.auth.a.a(applicationContext);
        r.a(applicationContext);
        k.a(applicationContext);
        j.a(applicationContext);
        n.a(new n.a() { // from class: com.cmic.sso.sdk.auth.AuthnHelper.1
            public CallbackRunnable _d_p;

            @Override // com.cmic.sso.sdk.e.n.a
            public void a() {
                String strB = k.b("AID", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aid = ");
                sb.append(strB);
                com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(strB)) {
                    AuthnHelper.this.a();
                }
                if (com.cmic.sso.sdk.e.b.a(AuthnHelper.this.b, true)) {
                    com.cmic.sso.sdk.e.c.b("AuthnHelper", "生成androidkeystore成功");
                } else {
                    com.cmic.sso.sdk.e.c.b("AuthnHelper", "生成androidkeystore失败");
                }
            }
        });
    }

    public static AuthnHelper getInstance(Context context) {
        if (c == null) {
            synchronized (AuthnHelper.class) {
                if (c == null) {
                    c = new AuthnHelper(context);
                }
            }
        }
        return c;
    }

    public JSONObject getNetworkType(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                boolean zA = m.a(this.b);
                com.cmic.sso.sdk.b.a.a().a(context, zA);
                String strA = j.a().a((String) null);
                int iA = m.a(context, zA, new com.cmic.sso.sdk.a(1));
                jSONObject.put("operatortype", strA);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iA);
                sb.append("");
                jSONObject.put("networktype", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("网络类型: ");
                sb2.append(iA);
                com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("运营商类型: ");
                sb3.append(strA);
                com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb3));
                return jSONObject;
            } catch (Exception unused) {
                jSONObject.put("errorDes", "发生未知错误");
                return jSONObject;
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    private com.cmic.sso.sdk.a a(TokenListener tokenListener) {
        com.cmic.sso.sdk.a aVar = new com.cmic.sso.sdk.a(64);
        String strC = q.c();
        aVar.a(new com.cmic.sso.sdk.d.a());
        aVar.a("traceId", strC);
        com.cmic.sso.sdk.e.c.a("traceId", strC);
        if (tokenListener != null) {
            e.a(strC, tokenListener);
        }
        return aVar;
    }

    public AuthnHelper(Context context, String str) {
        this(context);
        this.f = str;
    }

    public static AuthnHelper getInstance(Context context, String str) {
        if (c == null) {
            synchronized (AuthnHelper.class) {
                if (c == null) {
                    c = new AuthnHelper(context, str);
                }
            }
        }
        return c;
    }

    public void getPhoneInfo(final String str, final String str2, final TokenListener tokenListener) {
        final com.cmic.sso.sdk.a aVarA = a(tokenListener);
        n.a(new n.a(this.b, aVarA) { // from class: com.cmic.sso.sdk.auth.AuthnHelper.4
            public CallbackRunnable _d_p;

            @Override // com.cmic.sso.sdk.e.n.a
            public void a() {
                if (!AuthnHelper.this.a(aVarA, str, str2, "preGetMobile", 3, tokenListener)) {
                    return;
                }
                AuthnHelper.this.a(aVarA);
            }
        });
    }

    public void loginAuth(final String str, final String str2, final TokenListener tokenListener) {
        final com.cmic.sso.sdk.a aVarA = a(tokenListener);
        n.a(new n.a(this.b, aVarA) { // from class: com.cmic.sso.sdk.auth.AuthnHelper.2
            public CallbackRunnable _d_p;

            @Override // com.cmic.sso.sdk.e.n.a
            public void a() {
                if (!AuthnHelper.this.a(aVarA, str, str2, "loginAuth", 1, tokenListener)) {
                    return;
                }
                AuthnHelper.this.a(aVarA);
            }
        });
    }

    public void mobileAuth(final String str, final String str2, final TokenListener tokenListener) {
        final com.cmic.sso.sdk.a aVarA = a(tokenListener);
        n.a(new n.a(this.b, aVarA) { // from class: com.cmic.sso.sdk.auth.AuthnHelper.3
            public CallbackRunnable _d_p;

            @Override // com.cmic.sso.sdk.e.n.a
            public void a() {
                if (!AuthnHelper.this.a(aVarA, str, str2, "mobileAuth", 0, tokenListener)) {
                    return;
                }
                AuthnHelper.this.a(aVarA);
            }
        });
    }

    private void a(final Context context, final String str, final com.cmic.sso.sdk.a aVar) {
        n.a(new n.a() { // from class: com.cmic.sso.sdk.auth.AuthnHelper.7
            public CallbackRunnable _d_p;

            @Override // com.cmic.sso.sdk.e.n.a
            public void a() {
                if ("200023".equals(str)) {
                    SystemClock.sleep(8000L);
                }
                new com.cmic.sso.sdk.d.b().a(context, str, aVar);
            }
        });
    }

    public void callBackResult(String str, String str2, com.cmic.sso.sdk.a aVar, final JSONObject jSONObject) {
        try {
            String strB = aVar.b("traceId");
            if (!e.a(strB)) {
                synchronized (this) {
                    final TokenListener tokenListenerC = e.c(strB);
                    e.b(strB);
                    if (tokenListenerC == null) {
                        return;
                    }
                    aVar.a("systemEndTime", SystemClock.elapsedRealtime());
                    aVar.a("endtime", o.a());
                    int iC = aVar.c("logintype");
                    if (jSONObject == null) {
                        jSONObject = c.a(str, str2);
                    }
                    if (iC == 3) {
                        c.a(str, aVar, jSONObject);
                    } else {
                        jSONObject = c.a(str, str2, aVar, jSONObject);
                    }
                    jSONObject.put("scripExpiresIn", String.valueOf(h.a()));
                    this.e.post(new Runnable() { // from class: com.cmic.sso.sdk.auth.AuthnHelper.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            tokenListenerC.onGetTokenComplete(jSONObject);
                        }
                    });
                    com.cmic.sso.sdk.a.c.a(this.b).a(aVar);
                    if (!aVar.b().j() && !q.a(aVar.b())) {
                        a(this.b, str, aVar);
                    }
                }
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(com.cmic.sso.sdk.a aVar, String str, String str2, String str3, int i, TokenListener tokenListener) {
        String strTrim;
        String strTrim2;
        boolean zA;
        boolean z;
        com.cmic.sso.sdk.a.a aVarA = com.cmic.sso.sdk.a.c.a(this.b).a();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("umcConfigBean = ");
        sb.append(aVarA.toString());
        com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb));
        aVar.a(aVarA);
        aVar.a("use2048PublicKey", "rsa2048".equals(this.f));
        aVar.a("systemStartTime", SystemClock.elapsedRealtime());
        aVar.a("starttime", o.a());
        aVar.a("loginMethod", str3);
        aVar.a("appkey", str2);
        aVar.a("appid", str);
        aVar.a("timeOut", String.valueOf(this.d));
        boolean zA2 = m.a(this.b);
        com.cmic.sso.sdk.b.a.a().a(this.b, zA2);
        String strB = j.a().b();
        String strC = j.a().c();
        String strA = j.a().a(strC);
        aVar.a("operator", strC);
        aVar.a("operatortype", strA);
        aVar.a("logintype", i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subId = ");
        sb2.append(strB);
        com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(strB)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("使用subId作为缓存key = ");
            sb3.append(strB);
            com.cmic.sso.sdk.e.c.a("AuthnHelper", StringBuilderCache.release(sb3));
            aVar.a("scripType", "subid");
            aVar.a("scripKey", strB);
        } else if (!TextUtils.isEmpty(strC)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("使用operator作为缓存key = ");
            sb4.append(strC);
            com.cmic.sso.sdk.e.c.a("AuthnHelper", StringBuilderCache.release(sb4));
            aVar.a("scripType", "operator");
            aVar.a("scripKey", strC);
        }
        int iA = m.a(this.b, zA2, aVar);
        aVar.a("networktype", iA);
        if (!zA2) {
            aVar.a("authType", String.valueOf(0));
            callBackResult("200010", "无法识别sim卡或没有sim卡", aVar, null);
            return false;
        }
        if (tokenListener == null) {
            callBackResult("102203", "listener不能为空", aVar, null);
            return false;
        }
        if (aVarA.g()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", aVar, null);
            return false;
        }
        if (str == null) {
            strTrim = "";
        } else {
            strTrim = str.trim();
        }
        if (TextUtils.isEmpty(strTrim)) {
            callBackResult("102203", "appId 不能为空", aVar, null);
            return false;
        }
        if (str2 == null) {
            strTrim2 = "";
        } else {
            strTrim2 = str2.trim();
        }
        if (TextUtils.isEmpty(strTrim2)) {
            callBackResult("102203", "appkey不能为空", aVar, null);
            return false;
        }
        if (iA == 0) {
            callBackResult("102101", "未检测到网络", aVar, null);
            return false;
        }
        if ("2".equals(strA) && aVarA.f()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", aVar, null);
            return false;
        }
        if ("3".equals(strA) && aVarA.e()) {
            callBackResult("200082", "服务器繁忙，请稍后重试", aVar, null);
            return false;
        }
        synchronized (this.g) {
            zA = h.a(aVar);
            if (zA) {
                aVar.a("securityphone", k.b("securityphone", ""));
                if (3 != i) {
                    String strA2 = h.a(this.b);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("解密phoneScript ");
                    if (!TextUtils.isEmpty(strA2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb5.append(z);
                    com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb5));
                    if (!TextUtils.isEmpty(strA2)) {
                        aVar.a("phonescrip", strA2);
                    } else {
                        zA = false;
                    }
                    h.a(true, false);
                }
            }
            aVar.a("isCacheScrip", zA);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("isCachePhoneScrip = ");
            sb6.append(zA);
            com.cmic.sso.sdk.e.c.b("AuthnHelper", StringBuilderCache.release(sb6));
        }
        if (iA != 2 || zA) {
            return true;
        }
        callBackResult("102103", "无数据网络", aVar, null);
        return false;
    }
}

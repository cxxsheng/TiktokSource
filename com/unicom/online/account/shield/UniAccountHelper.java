package com.unicom.online.account.shield;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.unicom.online.account.kernel.a;
import com.unicom.online.account.kernel.aa;
import com.unicom.online.account.kernel.ab;
import com.unicom.online.account.kernel.ac;
import com.unicom.online.account.kernel.ae;
import com.unicom.online.account.kernel.b;
import com.unicom.online.account.kernel.c;
import com.unicom.online.account.kernel.e;
import com.unicom.online.account.kernel.f;
import com.unicom.online.account.kernel.p;
import com.unicom.online.account.kernel.q;
import com.unicom.online.account.kernel.r;
import com.unicom.online.account.kernel.u;
import com.unicom.online.account.kernel.w;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.URLDecoder;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class UniAccountHelper {
    public static volatile UniAccountHelper s_instance;
    public Context mContext;

    public enum Language {
        SIMPLECHINESE(0),
        ENGLISH(1);

        public int value;

        Language(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    private boolean checkActivity(Context context) {
        return false;
    }

    private void cuPreGetToken(int i, final int i2, String str, final ResultListener resultListener) throws JSONException {
        String str2;
        if (this.mContext == null) {
            initFail(resultListener, "sdk未初始化");
            return;
        }
        f.a();
        if (!f.a(this.mContext)) {
            str2 = "操作频繁,请稍后再试";
        } else if (!str.equals("cuPreGetToken")) {
            str2 = "sdk参数错误";
        } else {
            if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                f fVarA = f.a();
                e eVar = new e() { // from class: com.unicom.online.account.shield.UniAccountHelper.1
                    @Override // com.unicom.online.account.kernel.e
                    public void onResult(String str3) throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            c.d(jSONObject.optString("seq"));
                            if (JSONObjectProtectorUtils.getInt(jSONObject, MiPushCommandMessage.KEY_RESULT_CODE) == 100) {
                                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "resultData");
                                c.b(jSONObject2.optString("fakeMobile"));
                                c.c(jSONObject2.optString("accessCode"));
                                c.b(JSONObjectProtectorUtils.getLong(jSONObject2, "exp"));
                                c.a(System.currentTimeMillis());
                                String strOptString = jSONObject.optString("operator");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    c.a(strOptString);
                                }
                                int i3 = i2;
                                if (4 == i3 || 2 == i3) {
                                    jSONObject2.put("fakeMobile", (Object) null);
                                }
                                f.a();
                                f.b(UniAccountHelper.this.mContext);
                            } else {
                                f.a();
                                f.c(UniAccountHelper.this.mContext);
                            }
                            resultListener.onResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        } catch (JSONException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                };
                if (fVarA.a == null || TextUtils.isEmpty(ab.c()) || TextUtils.isEmpty(ab.d())) {
                    f.a(eVar, "sdk未初始化");
                    return;
                }
                ac.c();
                ac.e("cuPreGetToken");
                ac.d();
                ab.a(i);
                final p pVar = new p();
                final Context context = fVarA.a;
                q qVar = new q();
                pVar.b = qVar;
                qVar.a = eVar;
                try {
                    pVar.a.schedule(new Runnable() { // from class: com.unicom.online.account.kernel.p.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            synchronized (p.this) {
                                q qVar2 = p.this.b;
                                if (qVar2 != null) {
                                    qVar2.a(410000, "请求超时");
                                    p pVar2 = p.this;
                                    pVar2.b = null;
                                    p.a(pVar2);
                                }
                            }
                        }
                    }, i, TimeUnit.MILLISECONDS);
                    final r rVar = new r() { // from class: com.unicom.online.account.kernel.p.2
                        @Override // com.unicom.online.account.kernel.r
                        public final void a(int i3, String str3) {
                            synchronized (p.this) {
                                q qVar2 = p.this.b;
                                if (qVar2 == null) {
                                    return;
                                }
                                if (i3 == 1) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str3);
                                        int iOptInt = jSONObject.optInt("code");
                                        String strOptString = jSONObject.optString("msg");
                                        String strOptString2 = jSONObject.optString("data");
                                        String strOptString3 = jSONObject.optString("seq");
                                        if (iOptInt == 100) {
                                            String strA = ac.a();
                                            String strSubstring = strA.substring(0, 16);
                                            String strSubstring2 = strA.substring(16, 32);
                                            String str4 = u.a ? new String(k.b(h.b(strOptString2), strSubstring.getBytes(), strSubstring2.getBytes())) : URLDecoder.decode(ac.b(strOptString2, strSubstring, strSubstring2), "UTF-8");
                                            if (TextUtils.isEmpty(str4)) {
                                                p.this.b.a(410002, "数据异常", strOptString2, strOptString3);
                                            } else {
                                                q qVar3 = p.this.b;
                                                try {
                                                    if (qVar3.a != null) {
                                                        JSONObject jSONObject2 = new JSONObject();
                                                        jSONObject2.put(MiPushCommandMessage.KEY_RESULT_CODE, 100);
                                                        jSONObject2.put("resultMsg", strOptString);
                                                        jSONObject2.put("seq", strOptString3);
                                                        if (TextUtils.isEmpty(str4)) {
                                                            jSONObject2.put("resultData", "");
                                                        } else {
                                                            jSONObject2.put("resultData", new JSONObject(str4));
                                                        }
                                                        qVar3.a.onResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                                        qVar3.a = null;
                                                    }
                                                } catch (Exception e) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                        } else {
                                            if (iOptInt == -2 && !TextUtils.isEmpty(ab.e())) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(strOptString);
                                                sb.append("apn is ");
                                                sb.append(ab.e());
                                                strOptString = StringBuilderCache.release(sb);
                                            }
                                            p.this.b.a(i3, strOptString, strOptString2, strOptString3);
                                        }
                                    } catch (Exception e2) {
                                        p.this.b.a(410002, "异常" + e2.getMessage(), str3, "");
                                    }
                                } else {
                                    qVar2.a(i3, str3);
                                }
                                p pVar2 = p.this;
                                pVar2.b = null;
                                p.a(pVar2);
                            }
                        }
                    };
                    aa.b("\n■★■★■★■★■★■★■★■★■★■\nrequestPreCheck()\n■★■★■★■★■★■★■★■★■★■\n");
                    try {
                        int iA = ac.a(context.getApplicationContext());
                        ab.b(iA);
                        aa.b("-1=NULL; 0=流量; 1=双开; 2=WIFI; networkType = ".concat(String.valueOf(iA)));
                        if (iA == 1) {
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            w.a().a(context, new w.a() { // from class: com.unicom.online.account.kernel.p.3
                                @Override // com.unicom.online.account.kernel.w.a
                                public final void a(boolean z, Object obj) {
                                    if (!z) {
                                        rVar.a(410003, "无法切换至数据网络");
                                        return;
                                    }
                                    aa.b("selectDataChannel:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                    p.this.a(context, i2, obj, rVar);
                                }
                            });
                            return;
                        } else if (iA == 0) {
                            pVar.a(context, i2, null, rVar);
                            return;
                        } else {
                            rVar.a(410004, "数据网络未开启");
                            return;
                        }
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        rVar.a(410005, O.C("网络判断异常", e.getMessage()));
                        return;
                    }
                } catch (Exception e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
            str2 = "sdk type 参数错误";
        }
        initFail(resultListener, str2);
    }

    public static String getCertFingerType() {
        return u.c;
    }

    public static UniAccountHelper getInstance() {
        if (s_instance == null) {
            synchronized (UniAccountHelper.class) {
                if (s_instance == null) {
                    s_instance = new UniAccountHelper();
                }
            }
        }
        return s_instance;
    }

    private void initFail(ResultListener resultListener, String str) throws JSONException {
        b.a(str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 410021);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("seq", "");
            jSONObject.put("operatorType", "CU");
            if (resultListener != null) {
                resultListener.onResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void sendFail(ResultListener resultListener, int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("seq", "");
            jSONObject.put("operatorType", c.a());
            resultListener.onResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static UniAccountHelper setCertFingerType(String str) {
        if (!str.equalsIgnoreCase("MD5") && !str.equalsIgnoreCase("SHA1") && !str.equalsIgnoreCase("SHA256") && !str.equalsIgnoreCase("sm3")) {
            return null;
        }
        u.c = str.toLowerCase();
        return s_instance;
    }

    public void clearCache() {
        c.b();
    }

    public String cuDebugInfo(String str) {
        if (this.mContext == null) {
            return "sdk 未初始化, context 为空";
        }
        f fVarA = f.a();
        if (fVarA.a == null) {
            return "sdk 未初始化, context 为空";
        }
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1831168304:
                return lowerCase.equals("debuginfo1") ? ac.a(1) : "no info";
            case -1705644026:
                return lowerCase.equals("testversion") ? f.c() : "no info";
            case -903629273:
                if (!lowerCase.equals("sha256")) {
                    return "no info";
                }
                break;
            case -197617279:
                return lowerCase.equals("debuginfo") ? ac.a(0) : "no info";
            case 107902:
                if (!lowerCase.equals("md5")) {
                    return "no info";
                }
                break;
            case 113945:
                if (!lowerCase.equals("sm3")) {
                    return "no info";
                }
                Context context = fVarA.a;
                return ac.a(context, context.getPackageName());
            case 3528965:
                if (!lowerCase.equals("sha1")) {
                    return "no info";
                }
                break;
            case 93029116:
                return lowerCase.equals("appid") ? ab.c() : "no info";
            case 667683678:
                return lowerCase.equals("sdkversion") ? f.b() : "no info";
            case 909712337:
                return lowerCase.equals("packagename") ? fVarA.a.getApplicationContext().getPackageName() : "no info";
            case 1285324646:
                return lowerCase.equals("bcproviderversion") ? f.d() : "no info";
            default:
                return "no info";
        }
        Context context2 = fVarA.a;
        return ac.a(context2, context2.getPackageName(), str.toLowerCase());
    }

    public void cuGetToken(int i, ResultListener resultListener) throws JSONException {
        cuPreGetToken(i, u.a ? 3 : 5, "cuPreGetToken", resultListener);
    }

    public void cuMobileAuth(int i, ResultListener resultListener) throws JSONException {
        cuPreGetToken(i, u.a ? 2 : 4, "cuPreGetToken", resultListener);
    }

    public UniAccountHelper enableDNS2IP(boolean z) {
        f.a();
        f.a(z);
        return s_instance;
    }

    public String getHostName() {
        f.a();
        return f.e();
    }

    public String getSdkVersion() {
        f.a();
        return f.b();
    }

    public String getUnicomProtocolTitle() {
        return "联通统一认证服务条款";
    }

    public UniAccountHelper init(Context context, String str) {
        return init(context, str, false);
    }

    public UniAccountHelper init(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty("a4bbdcc6f89912460651407946a9f90a")) {
            b.a("初始化参数不能为空");
            return null;
        }
        if (this.mContext != null) {
            b.a("重复初始化");
            return null;
        }
        this.mContext = context.getApplicationContext();
        a.a(context);
        f fVarA = f.a();
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty("a4bbdcc6f89912460651407946a9f90a")) {
                aa.d("初始化参数不能为空");
            } else if (TextUtils.isEmpty(ab.c())) {
                u.b = true;
                u.a = z;
                if (z) {
                    aa.b(" MyApplication.enableGuoMi  ");
                }
                fVarA.a = context.getApplicationContext();
                ab.b(str);
                ab.c("a4bbdcc6f89912460651407946a9f90a");
                ab.f(ac.b(fVarA.a));
                Context context2 = fVarA.a;
                String strA = ae.a(context2, "auth02");
                if (TextUtils.isEmpty(strA)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, ""));
                    sb.append(System.currentTimeMillis());
                    strA = ac.b(StringBuilderCache.release(sb));
                    ae.a(context2, "auth02", strA);
                }
                ab.g(strA);
                fVarA.g();
            } else {
                aa.d("不可重复初始化");
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c.a = str;
        return s_instance;
    }

    public UniAccountHelper initDNS2IP() {
        f.a().g();
        return s_instance;
    }

    public UniAccountHelper initHostName(String str) {
        f.a();
        if (f.a(str)) {
            return s_instance;
        }
        b.a("初始化参数错误");
        return null;
    }

    public void releaseNetwork() {
        f.a();
        f.h();
    }

    public UniAccountHelper setCryptoGM(boolean z) {
        u.a = z;
        return s_instance;
    }

    public void setDefaultLanguage(Language language) {
        c.b = language;
    }

    public void setLogEnable(boolean z) {
        b.a(z);
        f.a();
        f.b(z);
    }
}

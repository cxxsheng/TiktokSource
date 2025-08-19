package com.unicom.online.account.kernel;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.Security;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f {
    public static volatile f b;
    public Context a;
    public ExecutorService c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static /* synthetic */ int a(int i) {
        return Math.abs(new Random().nextInt() % i);
    }

    public static f a() {
        if (b == null) {
            synchronized (f.class) {
                if (b == null) {
                    b = new f();
                }
            }
        }
        return b;
    }

    public static void a(e eVar, String str) throws JSONException {
        aa.d(str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, 1);
            jSONObject.put("resultMsg", str);
            jSONObject.put("resultData", "");
            jSONObject.put("seq", "");
            jSONObject.put("operatorType", "CU");
            eVar.onResult(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean a(Context context) {
        return v.a(context) && v.c(context);
    }

    public static boolean a(String str) {
        if (!str.equalsIgnoreCase("ali.wosms.cn") && !str.equalsIgnoreCase("msv6.wosms.cn") && !str.equalsIgnoreCase("m.zzx.cnklog.com")) {
            return false;
        }
        u.d = str;
        return true;
    }

    public static boolean a(boolean z) {
        s.a = z;
        return z;
    }

    public static String b() {
        return u.a();
    }

    public static void b(Context context) {
        v.b(context);
    }

    public static void b(boolean z) {
        aa.a(z);
    }

    public static String c() {
        return u.b();
    }

    public static void c(Context context) {
        v.d(context);
    }

    public static String d() {
        if (Security.getProvider("BC") == null) {
            return "Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) is null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Security.getProvider("BC").getVersion());
        return StringBuilderCache.release(sb);
    }

    public static String e() {
        return u.d;
    }

    public static String f() {
        u.d = "msv6.wosms.cn";
        return "msv6.wosms.cn";
    }

    public static void h() {
        w.a().b();
    }

    public final void g() {
        this.c.submit(new Runnable() { // from class: com.unicom.online.account.kernel.f.1
            public CallbackRunnable _d_p;

            /* renamed from: com_unicom_online_account_kernel_f$1_-1533493297_java_net_InetAddress_getHostAddress, reason: not valid java name */
            public static String m1101x9e2e48c8(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-1533493297);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            @Override // java.lang.Runnable
            public final void run() throws UnknownHostException {
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(f.e());
                    if (allByName != null && allByName.length > 0) {
                        ab.a = m1101x9e2e48c8(allByName[f.a(allByName.length)]);
                        ae.a(f.this.a, "auth400", h.a(ab.a.getBytes()));
                        s.a = true;
                    } else {
                        String strA = ae.a(f.this.a);
                        if (TextUtils.isEmpty(strA)) {
                            return;
                        }
                        ab.a = strA;
                    }
                } catch (Exception e) {
                    s.a = false;
                    f.f();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }
}

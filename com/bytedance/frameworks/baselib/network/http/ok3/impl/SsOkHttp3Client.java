package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import X.AbstractC2177321A3b;
import X.AbstractC443550HKs;
import X.C0HHD;
import X.C0HHF;
import X.C1280900jKP;
import X.C1894690zIO;
import X.C1A3U;
import X.C1A3Y;
import X.C1A5N;
import X.C2177971A5o;
import X.InterfaceC2177311A3a;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsRecord;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.ttnet.ITTNetDepend;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.util.Locale;
import okhttp3.internal.Version;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class SsOkHttp3Client extends AbstractC2177321A3b {
    public static volatile SsOkHttp3Client LIZ = null;
    public static volatile int LIZIZ = -1;
    public static volatile String LIZJ = "";
    public static volatile Proxy LIZLLL;
    public static final Object LJ = new Object();
    public static int LJFF = 0;
    public static volatile String LJI = "";
    public static String LJII = "tt-ok/3.10.0.2";
    public static volatile C1A3Y LJIIIIZZ;
    public static Context LJIIIZ;
    public static C1280900jKP LJIIJ;
    public static Ok3TncBridge LJIIJJI;

    public static Ok3TncBridge LIZJ() {
        return LJIIJJI;
    }

    public static C1A3Y LIZLLL() {
        return LJIIIIZZ;
    }

    public static String LJ() {
        return LJII;
    }

    public static String LIZ() {
        int i;
        if (TextUtils.isEmpty(LJI)) {
            StringBuilder sb = new StringBuilder();
            sb.append(LJIIIZ.getPackageName());
            sb.append('/');
            Context context = LJIIIZ;
            synchronized (LJ) {
                if (LJFF == 0) {
                    try {
                        LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionCode;
                    } catch (PackageManager.NameNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.SsOkHttp3Client", "versionFromContext", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                    }
                }
                i = LJFF;
            }
            sb.append(i);
            sb.append(" (Linux; U; Android ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("; ");
            sb.append(Locale.getDefault().toString());
            String str = Build.MODEL;
            if (str.length() > 0) {
                sb.append("; ");
                sb.append(str);
            }
            String str2 = Build.ID;
            if (str2.length() > 0) {
                sb.append("; Build/");
                sb.append(str2);
            }
            sb.append(";");
            sb.append(LJII);
            sb.append(')');
            LJI = sb.toString();
        }
        return LJI;
    }

    public void setOk3TncBridge(Ok3TncBridge ok3TncBridge) {
        LJIIJJI = ok3TncBridge;
    }

    public static SsOkHttp3Client inst(Context context) {
        if (LIZ == null) {
            synchronized (SsOkHttp3Client.class) {
                if (LIZ == null) {
                    LIZ = new SsOkHttp3Client(context);
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.retrofit2.client.Client
    public SsCall newSsCall(Request request) {
        try {
            Request requestLIZ = StoreRegionManager.inst().LIZ(request);
            if (requestLIZ != null) {
                request = requestLIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.SsOkHttp3Client", "newSsCall", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Request requestFilterQuery = QueryFilterEngine.inst().filterQuery(request);
        if (requestFilterQuery != null) {
            request = requestFilterQuery;
        }
        return new C2177971A5o(request);
    }

    public static String LIZIZ(Request request) {
        if (request != null && request.getMetrics() != null) {
            return "fallback_reason=" + LIZIZ + ",fallback-message=" + Base64.encodeToString(LIZJ.getBytes(), 2) + ",request-fallback-reason=" + request.getMetrics().requestFallbackReason + ",request-fallback-message=" + Base64.encodeToString(request.getMetrics().requestFallbackMessage.getBytes(), 2);
        }
        return "null-metrics";
    }

    public SsOkHttp3Client(Context context) {
        String strUserAgent;
        String str;
        Application application;
        ITTNetDepend iTTNetDepend;
        ITTNetDepend iTTNetDepend2;
        JSONObject jSONObjectOptJSONObject;
        String strConcat;
        String str2 = null;
        try {
            strUserAgent = Version.userAgent();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.SsOkHttp3Client", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("okhttp3.internal.Util").getDeclaredField("userAgent");
                declaredField.setAccessible(true);
                strUserAgent = (String) declaredField.get(null);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.ok3.im.SsOkHttp3Client", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                strUserAgent = null;
            }
        }
        if (!TextUtils.isEmpty(strUserAgent)) {
            if (strUserAgent.startsWith("okhttp/")) {
                strConcat = strUserAgent.replaceFirst("okhttp/", "tt-ok/");
            } else {
                strConcat = "tt-ok/".concat(strUserAgent);
            }
            LJII = strConcat;
        }
        LJIIIZ = context.getApplicationContext();
        LJIIJ = new C1280900jKP();
        C1894690zIO c1894690zIOLJI = C1894690zIO.LJI();
        Context context2 = LJIIIZ;
        c1894690zIOLJI.getClass();
        if (ProcessUtils.LIZJ(context2) && !C1894690zIO.LJIILIIL.get()) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "ttnet_tnc_config", 0);
            boolean z = sharedPreferences.getBoolean("is_full_config", false);
            String string = sharedPreferences.getString("tnc_config_str", null);
            String string2 = sharedPreferences.getString("ttnet_tnc_etag", null);
            String string3 = sharedPreferences.getString("ttnet_tnc_abtest", null);
            try {
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    C1894690zIO.LJI().LJII(System.currentTimeMillis(), string2, string3, (!z || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) ? jSONObject : jSONObjectOptJSONObject, 0);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.URLDispatcher", "loadLocalConfig", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C1894690zIO.LJIILIIL.set(true);
        }
        C1A3U c1a3uLJ = C1A3U.LJ();
        InterfaceC2177311A3a interfaceC2177311A3a = new InterfaceC2177311A3a() { // from class: X.1A3X
        };
        if (c1a3uLJ.p) {
            Logger.debug();
            return;
        }
        if (LJIIIZ != null) {
            if (LJIIIIZZ != null && (iTTNetDepend2 = ((C1A5N) LJIIIIZZ).LIZIZ) != null) {
                str = iTTNetDepend2.getTTNetServiceDomainMap().get("httpdns");
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && LJIIIIZZ != null) {
                ITTNetDepend iTTNetDepend3 = ((C1A5N) LJIIIIZZ).LIZIZ;
                if (String.valueOf(iTTNetDepend3 != null ? iTTNetDepend3.getAppId() : 0) != null) {
                    c1a3uLJ.o = interfaceC2177311A3a;
                    if (TextUtils.isEmpty(c1a3uLJ.c)) {
                        if (LJIIIIZZ != null && (iTTNetDepend = ((C1A5N) LJIIIIZZ).LIZIZ) != null) {
                            str2 = iTTNetDepend.getTTNetServiceDomainMap().get("httpdns");
                        }
                        c1a3uLJ.c = str2;
                    }
                    c1a3uLJ.p = true;
                    C1A3U.LJIIJ();
                    C0HHF c0hhf = c1a3uLJ.n;
                    Context context3 = LJIIIZ;
                    c0hhf.getClass();
                    if (context3 != null) {
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context3, c0hhf.LIZIZ, intentFilter);
                        Logger.debug();
                    }
                    Logger.debug();
                    if ((context3 instanceof Application) && (application = (Application) context3) != null) {
                        C0HHD c0hhd = c0hhf.LIZ;
                        c0hhd.a = c0hhf;
                        application.registerActivityLifecycleCallbacks(c0hhd);
                    }
                    if (c1a3uLJ.f.size() < 1) {
                        c1a3uLJ.o.getClass();
                        if (LJIIIIZZ != null) {
                            ITTNetDepend iTTNetDepend4 = ((C1A5N) LJIIIIZZ).LIZIZ;
                            if (iTTNetDepend4 instanceof AbstractC443550HKs) {
                                iTTNetDepend4.getClass();
                            }
                        }
                        Logger.debug();
                    } else {
                        c1a3uLJ.LIZIZ(DnsRecord.CacheStaleReason.PRELOAD_BATCH);
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 5;
                    messageObtain.obj = c1a3uLJ;
                    C1A3U.v.sendMessage(messageObtain);
                    return;
                }
            }
        }
        c1a3uLJ.o = null;
        throw new IllegalArgumentException("you must set correct httpdns depend");
    }
}

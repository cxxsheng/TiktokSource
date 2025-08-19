package com.bytedance.ttnet.config;

import O.O;
import X.C120C;
import X.C1280570jJs;
import X.C1280820jKH;
import X.C1280900jKP;
import X.C1281140jKn;
import X.C1882730yz6;
import X.C1894690zIO;
import X.C1A4R;
import X.C1A5E;
import X.C1A5G;
import X.C2177181A2n;
import X.C2177591A4c;
import X.C2178041A5v;
import X.C443340HJx;
import X.InterfaceC1280520jJn;
import X.InterfaceC2177701A4n;
import X.InterfaceC2177711A4o;
import X.InterfaceC2177721A4p;
import X.InterfaceC2177731A4q;
import X.InterfaceC2177751A4s;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.frameworks.baselib.network.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.exception.NotAllowApiHttpException;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.tnc.TNCManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AppConfig implements NetworkParams.ApiRequestInterceptor, WeakHandler.IHandler, RequestEncryptUtils.IEncryptConfig, C1A4R, InterfaceC2177731A4q, InterfaceC2177721A4p, InterfaceC2177701A4n, InterfaceC2177711A4o, InterfaceC2177751A4s, NetworkParams.CdnConnectionQualitySamplerHook, InterfaceC1280520jJn {
    public static AppConfig D = null;
    public static String E = null;
    public static String F = "";
    public static int G = -1;
    public static int H = -1;
    public static boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public static boolean f8121J;
    public static final ArrayList<String> K;
    public static boolean L;
    public final WeakHandler C;
    public final boolean a;
    public final Context e;
    public volatile int w;
    public JSONObject y;
    public String z;
    public final AtomicLong b = new AtomicLong(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final Object d = new Object();
    public volatile boolean f = false;
    public int g = 0;
    public int h = 0;
    public volatile int i = -1;
    public long j = 0;
    public final AtomicBoolean k = new AtomicBoolean(false);
    public int l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f8122m = 0;
    public int n = 0;
    public int o = 1;
    public int p = 1;
    public int q = 1;
    public int r = 1;
    public int s = 1;

    /* renamed from: t, reason: collision with root package name */
    public String f8123t = "";
    public final List<String> u = new CopyOnWriteArrayList();
    public final List<String> v = new CopyOnWriteArrayList();
    public String x = "";
    public final AtomicInteger A = new AtomicInteger(10800);
    public final List<String> B = new CopyOnWriteArrayList();

    public void handleConfigUpdate(String str) {
    }

    public void setForceUseCronet(boolean z) {
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final String tryDnsMapping(String str, String[] strArr) {
        return str;
    }

    @Override // X.InterfaceC2177701A4n
    public final void LIZ() {
        Logger.debug();
    }

    @Override // X.InterfaceC2177731A4q
    public final boolean LIZIZ() {
        if (this.l > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final boolean isOkHttpOpen() {
        if (this.g > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesHeaderOpen() {
        if (this.n > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesOpen() {
        if (this.f8122m > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesPlaintextOpen() {
        if (this.o > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final boolean isOkHttp3Open() {
        if (Logger.debug() || this.h > 0) {
            return true;
        }
        return false;
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        K = arrayList;
        L = false;
        arrayList.add("MI PAD 2");
        arrayList.add("YT3-X90L");
        arrayList.add("YT3-X90F");
        arrayList.add("GT-810");
    }

    public static String[] LJII() {
        String[] configServers = TTNetInit.getTTNetDepend().getConfigServers();
        if (configServers == null || configServers.length <= 0) {
            return new String[0];
        }
        return configServers;
    }

    public static List<String> getFrontierUrls() {
        if (TextUtils.isEmpty(F)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(F);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "getFrontierUrls", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final List<String> LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.u).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // X.C1A4R
    public final boolean LJ() {
        if (I && this.k.compareAndSet(false, true)) {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.e, "ss_app_config", 0);
            if (this.i < 0) {
                this.i = sharedPreferences.getInt("chromium_boot_failures", 0);
            }
            Logger.debug();
            this.j = sharedPreferences.getLong("chromium_boot_failures_timestamp", 0L);
            if (this.i > 5 && System.currentTimeMillis() - this.j > TimeUnit.HOURS.toMillis(1L)) {
                this.i = 5;
            }
        }
        if (f8121J) {
            SsOkHttp3Client.LIZIZ = 0;
            return false;
        }
        if (L) {
            SsOkHttp3Client.LIZIZ = 8;
            return false;
        }
        if (this.i > 5) {
            SsOkHttp3Client.LIZIZ = 3;
            return false;
        }
        if (TTNetInit.getTTNetDepend().isCronetPluginInstalled()) {
            return true;
        }
        SsOkHttp3Client.LIZIZ = 6;
        return false;
    }

    public final void LJIIL() {
        try {
            Logger.debug();
            if (this.i == 0) {
                return;
            }
            this.i = 0;
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.e, "ss_app_config", 0).edit();
            editorEdit.putInt("chromium_boot_failures", 0);
            SharedPrefsEditorCompat.apply(editorEdit);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("chromium_boot_failures", 0);
            TTNetInit.getTTNetDepend().saveMapToProvider(this.e, linkedHashMap);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "resetCronetBootSucceed", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final synchronized void LJIILJJIL() {
        if (System.currentTimeMillis() - this.b.get() > this.A.get() * 1000) {
            this.b.set(System.currentTimeMillis());
            try {
                int providerInt = TTNetInit.getTTNetDepend().getProviderInt(this.e, "disable_framed_transport", 0);
                if (providerInt > 0) {
                    try {
                        if (C1280900jKP.LIZJ == 0) {
                            C1280900jKP.LIZJ = providerInt;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "tryLoadDomainConfig4OtherProcess", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                if (TNCManager.getInstance().LJIILIIL != null) {
                    TNCManager.getInstance().LJIILIIL.LIZJ(this.b.get());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "tryLoadDomainConfig4OtherProcess", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC2177721A4p
    public final boolean isCronetBootFailureExpected() {
        Logger.debug();
        boolean z = false;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.e, "ss_app_config", 0);
        if (!I) {
            if (this.i < 0) {
                this.i = sharedPreferences.getInt("chromium_boot_failures", 0);
            }
            this.j = sharedPreferences.getLong("chromium_boot_failures_timestamp", 0L);
            if (this.i > 5 && System.currentTimeMillis() - this.j > TimeUnit.HOURS.toMillis(1L)) {
                this.i = 5;
            }
        }
        if (LJ()) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            z = true;
            editorEdit.putInt("chromium_boot_failures", this.i + 1);
            editorEdit.putLong("chromium_boot_failures_timestamp", System.currentTimeMillis());
            Logger.debug();
            SharedPrefsEditorCompat.apply(editorEdit);
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("chromium_boot_failures", Integer.valueOf(this.i + 1));
            if (TTNetInit.getCronetProvider().getOptInit()) {
                new ThreadPlus() { // from class: X.1A4j
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() {
                        TTNetInit.getTTNetDepend().saveMapToProvider(this.b.e, linkedHashMap);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("SaveMapToProvider-Thread");
                    }
                }.start();
            } else {
                TTNetInit.getTTNetDepend().saveMapToProvider(this.e, linkedHashMap);
                return true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0282 A[Catch: all -> 0x02aa, TryCatch #2 {all -> 0x02aa, blocks: (B:73:0x025e, B:75:0x0265, B:78:0x026e, B:80:0x0282, B:81:0x0284, B:83:0x028a, B:88:0x029f, B:86:0x0298), top: B:115:0x025e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028a A[Catch: all -> 0x02aa, TryCatch #2 {all -> 0x02aa, blocks: (B:73:0x025e, B:75:0x0265, B:78:0x026e, B:80:0x0282, B:81:0x0284, B:83:0x028a, B:88:0x029f, B:86:0x0298), top: B:115:0x025e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.config.AppConfig.LJIILL():void");
    }

    public void setForceNotUseCronet(boolean z) {
        f8121J = z;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final List<InetAddress> resolveInetAddresses(String str) {
        StringUtils.isEmpty(str);
        return null;
    }

    @Override // X.InterfaceC1280520jJn
    public final List<String> LIZJ(String str) {
        if (C1280820jKH.LIZ(str, this.u)) {
            return this.u;
        }
        return null;
    }

    public static String LJI(String str) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            TNCManager.getInstance().getClass();
            str = C1894690zIO.LJI().LJFF(str);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "filurouith", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return str;
        }
    }

    public final boolean LJIILIIL(String str) {
        URI uriLIZIZ;
        if (StringUtils.isEmpty(str) || this.q <= 0) {
            return false;
        }
        try {
            uriLIZIZ = C443340HJx.LIZIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "shouldSampling", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (uriLIZIZ == null) {
            return false;
        }
        String host = uriLIZIZ.getHost();
        if (StringUtils.isEmpty(host)) {
            return false;
        }
        if (!host.endsWith(C1882730yz6.LIZ())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        switch (message.what) {
            case 101:
                this.b.set(System.currentTimeMillis());
                Logger.debug();
                this.c.set(false);
                break;
            case 102:
                Logger.debug();
                this.c.set(false);
                break;
            case 103:
                Logger.debug();
                LJIILLIIL(TNCManager.TNCUpdateSource.TTPOLL, false);
                break;
            case 104:
                Logger.debug();
                LJIILLIIL(TNCManager.TNCUpdateSource.TTSERVER, false);
                break;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.CdnConnectionQualitySamplerHook
    public final boolean cdnShouldSampling(String str) {
        URI uriLIZIZ;
        if (StringUtils.isEmpty(str) || this.r <= 0) {
            return false;
        }
        try {
            uriLIZIZ = C443340HJx.LIZIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "cdnShouldSampling", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (uriLIZIZ == null) {
            return false;
        }
        String host = uriLIZIZ.getHost();
        if (StringUtils.isEmpty(host)) {
            return false;
        }
        String cdnHostSuffix = TTNetInit.getTTNetDepend().getCdnHostSuffix();
        if (cdnHostSuffix != null && !TextUtils.isEmpty(cdnHostSuffix)) {
            if (!host.endsWith(cdnHostSuffix)) {
                return false;
            }
            return true;
        }
        throw new IllegalArgumentException("cdnHostSuffix is not init !!!");
    }

    public static AppConfig getInstance(Context context) {
        AppConfig appConfig;
        synchronized (AppConfig.class) {
            if (D == null) {
                boolean zLIZJ = ProcessUtils.LIZJ(context);
                D = new AppConfig(context.getApplicationContext(), zLIZJ);
                if (K.contains(Build.MODEL)) {
                    L = true;
                }
                E = context.getPackageName();
                if (zLIZJ) {
                    RequestEncryptUtils.setEncryptConfig(D);
                    C1A5E.LJIIJJI = D;
                    C1A5E.LJIIJ = D;
                    C1A5E.LJIILIIL = D;
                    HttpClient.setHttpClientConfig(D);
                    C2178041A5v c2178041A5v = C120C.LIZ;
                    AppConfig appConfig2 = D;
                    if (appConfig2 != null) {
                        c2178041A5v.LJ.add(appConfig2);
                    }
                    c2178041A5v.LIZJ.get();
                    NetworkParams.setConnectionQualitySamplerHook(D);
                    NetworkParams.setCdnConnectionQualitySamplerHook(D);
                    if (NetworkParams.getCookieShareInterceptor() == null) {
                        NetworkParams.setCookieShareInterceptor(D);
                    }
                } else {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.bytedance.ttnet.config.appconfig.SYNC_MAIN_PROCESS_CONFIG");
                    try {
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0H1R
                            public AsyncContext _async_context;

                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context2, Intent intent) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ(intent);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public static void LIZ(Intent intent) {
                                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                if (!AppMonitor.INSTANCE.isAppBackground()) {
                                    if (intent != null) {
                                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                            PlayerJatoHelper.onReceiverReceive();
                                        }
                                    } else {
                                        return;
                                    }
                                } else if (intent == null) {
                                    return;
                                }
                                if ("com.bytedance.ttnet.config.appconfig.SYNC_MAIN_PROCESS_CONFIG".equals(intent.getAction())) {
                                    new ThreadPlus() { // from class: X.0H1S
                                        public CallbackRunnable _d_p;

                                        @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                                        public final void run() {
                                            C2177591A4c.LJI().LIZ();
                                        }
                                    }.start();
                                }
                            }
                        };
                        if (Build.VERSION.SDK_INT >= 26) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, null, null, 4);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, null, null);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "gins1", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    C2177591A4c c2177591A4cLJI = C2177591A4c.LJI();
                    RequestEncryptUtils.setEncryptConfig(c2177591A4cLJI);
                    C1A5E.LJIIJJI = c2177591A4cLJI;
                    C1A5E.LJIIJ = c2177591A4cLJI;
                    HttpClient.setHttpClientConfig(c2177591A4cLJI);
                    if (NetworkParams.getCookieShareInterceptor() == null) {
                        NetworkParams.setCookieShareInterceptor(c2177591A4cLJI);
                    }
                }
                TTNetInitMetrics.LJ().LJIIJ = System.nanoTime();
                C1A5E.LJIIL = C1A5G.LIZIZ(context);
                TTNetInitMetrics.LJ().LJIIJJI = System.nanoTime();
                NetworkParams.setApiRequestInterceptor(D);
                C2177181A2n.LIZ(context);
                appConfig = D;
            } else {
                appConfig = D;
            }
        }
        return appConfig;
    }

    public final void LJFF(final TNCManager.TNCUpdateSource tNCUpdateSource, final boolean z) {
        Logger.debug();
        if (!this.c.compareAndSet(false, true) && tNCUpdateSource != TNCManager.TNCUpdateSource.TTCRONETFAILED) {
            Logger.debug();
        } else {
            new ThreadPlus() { // from class: X.1A4X
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() {
                    int i;
                    List list;
                    AppConfig appConfig = this.c;
                    TNCManager.TNCUpdateSource tNCUpdateSource2 = tNCUpdateSource;
                    boolean z2 = z;
                    Logger.debug();
                    if (NetworkUtils.isNetworkAvailable(appConfig.e)) {
                        appConfig.LJIILL();
                        if (appConfig.LJ() && tNCUpdateSource2 != TNCManager.TNCUpdateSource.TTCRONETFAILED) {
                            appConfig.c.set(false);
                            return;
                        }
                        if (z2) {
                            AppConfig.LJII();
                            if (AppConfig.LJII().length >= 1) {
                                String str = AppConfig.LJII()[0];
                                if (!TextUtils.isEmpty(str)) {
                                    String strC = O.C("https://", str, "/get_domains/v5/");
                                    String strAddCommonParams = NetworkParams.addCommonParams(strC, true, null);
                                    if (!strC.equals(strAddCommonParams)) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        try {
                                            UrlUtils.parseUrlWithValueList(strAddCommonParams, linkedHashMap);
                                            if (linkedHashMap.containsKey("device_id") && (list = (List) linkedHashMap.get("device_id")) != null) {
                                                Iterator it = list.iterator();
                                                while (it.hasNext()) {
                                                    if (!((String) it.next()).equals("0")) {
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "isDidEmpty", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            }
                            Logger.debug();
                            appConfig.C.sendEmptyMessageDelayed(104, 5000L);
                            appConfig.c.set(false);
                            return;
                        }
                        if (!TNCManager.getInstance().LJFF(appConfig.e, true, tNCUpdateSource2, appConfig.z) && !TNCManager.getInstance().LJFF(appConfig.e, false, TNCManager.TNCUpdateSource.PORTRETRY, appConfig.z)) {
                            i = 102;
                        } else {
                            i = 101;
                        }
                        appConfig.C.sendEmptyMessage(i);
                        QmiHandler.removeMessages2(appConfig.C, 103);
                        appConfig.C.sendEmptyMessageDelayed(103, appConfig.A.get() * 1000);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("AppConfigThread");
                }
            }.start();
        }
    }

    public final void LJIIJJI(String str, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put("return", str);
            jSONObject.put("CurrentShareCookieHostList", this.u.toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "reportShareCookieLog", "org/json/JSONException", ProfileManager.VERSION);
        }
        TTNetInit.getTTNetDepend().mobOnEvent(TTNetInit.getTTNetDepend().getContext(), "handleResponse", "shareCookieHostList", jSONObject);
    }

    public final void LJIILLIIL(TNCManager.TNCUpdateSource tNCUpdateSource, boolean z) {
        if (this.a) {
            LJFF(tNCUpdateSource, z);
        } else {
            if (this.b.get() > 0) {
                return;
            }
            try {
                new ThreadPlus() { // from class: X.1A4l
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                    public final void run() {
                        this.a.LJIILJJIL();
                    }

                    {
                        super("LoadDomainConfig4Other-Thread");
                    }
                }.start();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "tryRefreshConfigInternal", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final String filterUrl(String str, BaseRequestContext baseRequestContext) {
        if (StringUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (this.a) {
                LJIILL();
                return str;
            }
            LJIILJJIL();
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "filur", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return str;
        }
    }

    public AppConfig(Context context, boolean z) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AppConfig_<init>_mHandler");
        this.C = weakHandler;
        this.e = context;
        this.a = z;
    }

    public final void LJIIIZ(Object obj, String str) {
        int i;
        if (!C1281140jKn.LIZ(obj)) {
            return;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "handleConfigUpdate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (LJIIJ(obj, TNCManager.TNCUpdateSource.TTCRONET, System.currentTimeMillis(), false)) {
            i = 101;
        } else {
            i = 102;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "cronet");
            TTNetInit.getTTNetDepend().onAppConfigUpdated(this.e, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "handleConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            handleConfigUpdate(str);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ttn.con1.AppConfig", "handleConfigUpdate", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.C.sendEmptyMessage(i);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.ApiRequestInterceptor
    public final void monitorApiHttp(String str, String str2, boolean z) throws NotAllowApiHttpException {
        if (((CopyOnWriteArrayList) this.v).isEmpty()) {
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) this.v).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!StringUtils.isEmpty(str3) && str.endsWith(str3)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    new StringBuilder();
                    jSONObject.put("url", O.C(str, str2));
                    jSONObject.put("replace", z);
                    TTNetInit.monitorLogSend("api_http", jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "monitorApiHttp", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (TTNetInit.apiHttpInterceptEnabled() && !z) {
                    throw new NotAllowApiHttpException("Api http request is not allowed to be executed");
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList, java.util.List, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // X.InterfaceC1280520jJn
    public final List<String> LIZLLL(CookieManager cookieManager, C1280570jJs c1280570jJs, URI uri) {
        String host;
        List<String> list = null;
        list = null;
        list = null;
        list = null;
        if (uri != null && (cookieManager != null || c1280570jJs != null)) {
            try {
                host = uri.getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.con1.AppConfig", "getShareCookie", "java/lang/Exception", ProfileManager.VERSION);
                host = null;
            }
            if (!StringUtils.isEmpty(host) && C1280820jKH.LIZ(host, this.u)) {
                if (StringUtils.isEmpty(TTNetInit.getTTNetDepend().getShareCookieMainDomain())) {
                    return null;
                }
                ?? arrayList = new ArrayList();
                if (cookieManager != null) {
                    new StringBuilder();
                    String cookie = cookieManager.getCookie(O.C(uri.getScheme(), "://", TTNetInit.getTTNetDepend().getShareCookieMainDomain()));
                    if (!StringUtils.isEmpty(cookie)) {
                        arrayList.add(cookie);
                        return arrayList;
                    }
                }
                boolean zIsEmpty = Lists.isEmpty(arrayList);
                list = arrayList;
                list = arrayList;
                if (zIsEmpty && c1280570jJs != null) {
                    try {
                        new StringBuilder();
                        Map<String, List<String>> map = c1280570jJs.get(URI.create(O.C(uri.getScheme(), "://", TTNetInit.getTTNetDepend().getShareCookieMainDomain())), new LinkedHashMap());
                        list = arrayList;
                        if (map != null) {
                            list = arrayList;
                            if (!map.isEmpty()) {
                                List<String> list2 = map.get("Cookie");
                                if (list2 != null) {
                                    try {
                                        list2.add("x-tt-cookie-backup-source=1");
                                        return list2;
                                    } catch (Throwable th) {
                                        th = th;
                                        arrayList = list2;
                                        CatcherTrace.reportThrowable(th, "c.b.ttn.con1.AppConfig", "getShareCookie", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                        return arrayList;
                                    }
                                }
                                return list2;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 == null) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(java.lang.Object r40, com.bytedance.ttnet.tnc.TNCManager.TNCUpdateSource r41, long r42, boolean r44) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.config.AppConfig.LJIIJ(java.lang.Object, com.bytedance.ttnet.tnc.TNCManager$TNCUpdateSource, long, boolean):boolean");
    }
}

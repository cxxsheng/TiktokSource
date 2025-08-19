package com.bytedance.ttnet.tnc;

import O.O;
import X.AbstractC443550HKs;
import X.C1894690zIO;
import X.C1A4G;
import X.C1A4H;
import X.C1A4T;
import X.C1A4U;
import X.C2177581A4b;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.clientkey.ClientKeyManager;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.tnc.TNCManager;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.HttpUrl;
import okhttp3.Request;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TNCManager implements Ok3TncBridge {
    public static TNCManager LJJIFFI;
    public static String LJJII;
    public long LIZ;
    public volatile long LIZIZ;
    public volatile long LIZJ;
    public volatile long LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public volatile long LJIIIZ;
    public Context LJIIL;
    public C2177581A4b LJIILIIL;
    public final C1A4U LJJI;
    public TNCUpdateSource LIZLLL = TNCUpdateSource.TTCACHE;
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public boolean LJIIJJI = false;
    public volatile int LJIILJJIL = 0;
    public volatile long LJIILL = 0;
    public volatile long LJIILLIIL = 0;
    public int LJIIZILJ = 0;
    public final HashMap<String, Integer> LJIJ = new HashMap<>();
    public final HashMap<String, Integer> LJIJI = new HashMap<>();
    public int LJIJJ = 0;
    public final HashMap<String, Integer> LJIJJLI = new HashMap<>();
    public final HashMap<String, Integer> LJIL = new HashMap<>();
    public boolean LJJ = true;

    public final C1A4T LJI() {
        C2177581A4b c2177581A4b = this.LJIILIIL;
        if (c2177581A4b != null) {
            return c2177581A4b.LIZIZ;
        }
        return null;
    }

    public static synchronized TNCManager getInstance() {
        if (LJJIFFI == null) {
            LJJIFFI = new TNCManager();
        }
        return LJJIFFI;
    }

    public final void LJII() {
        if (LJI() != null && ProcessUtils.LIZJ(this.LJIIL) && this.LJIIJ.compareAndSet(false, true)) {
            LJIIJJI(true, 0L, TNCUpdateSource.TTCRONETFAILED);
        }
    }

    public final void LJIIJ() {
        Logger.debug();
        this.LJIIZILJ = 0;
        this.LJIJ.clear();
        this.LJIJI.clear();
        this.LJIJJ = 0;
        this.LJIJJLI.clear();
        this.LJIL.clear();
    }

    public TNCManager() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1A4U
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                boolean z;
                TNCManager.TNCUpdateSource tNCUpdateSource;
                if (message.what == 10000) {
                    if (message.arg1 == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    TNCManager tNCManager = this.r;
                    int i = message.arg2;
                    tNCManager.getClass();
                    if (i != 7) {
                        if (i != 10) {
                            if (i != 20) {
                                if (i != 30) {
                                    switch (i) {
                                        case -2:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTRESUME;
                                            break;
                                        case -1:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTHardCode;
                                            break;
                                        case 0:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTCACHE;
                                            break;
                                        case 1:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTSERVER;
                                            break;
                                        case 2:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTERROR;
                                            break;
                                        case 3:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTPOLL;
                                            break;
                                        case 4:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTTNC;
                                            break;
                                        default:
                                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTSERVER;
                                            break;
                                    }
                                } else {
                                    tNCUpdateSource = TNCManager.TNCUpdateSource.TTCRONETFAILED;
                                }
                            } else {
                                tNCUpdateSource = TNCManager.TNCUpdateSource.TTCRONET;
                            }
                        } else {
                            tNCUpdateSource = TNCManager.TNCUpdateSource.TTREGION;
                        }
                    } else {
                        tNCUpdateSource = TNCManager.TNCUpdateSource.PORTRETRY;
                    }
                    tNCManager.LJ(tNCUpdateSource, z);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TNCManager_<init>_mHandler");
        this.LJJI = (C1A4U) transmitHandler;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge
    public final JSONObject LIZJ() throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("update_time", this.LJ);
            jSONObject2.put("source", this.LIZLLL.mValue);
            int i2 = 1;
            if (this.LJFF) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject2.put("cold_start", i);
            if (!this.LJI) {
                i2 = 0;
            }
            jSONObject2.put("config_updated", i2);
            if (!TextUtils.isEmpty(this.LJII)) {
                jSONObject2.put("config", this.LJII);
            }
            if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
                jSONObject2.put("canary", this.LJIIIIZZ);
            }
            jSONObject2.put("local_probe_version", this.LJIILLIIL);
            String str = AppConfig.getInstance(this.LJIIL).z;
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("rules", str);
            }
            C2177581A4b c2177581A4b = this.LJIILIIL;
            if (c2177581A4b != null) {
                c2177581A4b.getClass();
                if (!TextUtils.isEmpty("")) {
                    this.LJIILIIL.getClass();
                    if (!TextUtils.isEmpty("")) {
                        this.LJIILIIL.getClass();
                        jSONObject2.put("region", "");
                        this.LJIILIIL.getClass();
                        jSONObject2.put("region_source", "");
                    }
                }
            }
            jSONObject.put("data", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("version", this.LJIILL);
            jSONObject3.put("cmd", this.LJIILJJIL);
            jSONObject3.put("send_time", this.LIZIZ);
            jSONObject3.put("get_time", this.LIZJ);
            jSONObject.put("probe", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("probe_version", this.LJIILLIIL);
            jSONObject4.put("source", this.LIZLLL.mValue);
            jSONObject4.put("start_time", this.LJIIIZ);
            jSONObject.put("request", jSONObject4);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.tnc.TNCManager", "getTNCInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static void LIZLLL(UrlBuilder urlBuilder) {
        Map<String, String> mapLIZ;
        Object tTNetDepend = TTNetInit.getTTNetDepend();
        if (tTNetDepend != null && (tTNetDepend instanceof AbstractC443550HKs) && (mapLIZ = ((AbstractC443550HKs) tTNetDepend).LIZ()) != null && !mapLIZ.isEmpty()) {
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                urlBuilder.addParam(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(okhttp3.Response r11) {
        /*
            r10 = this;
            if (r11 != 0) goto L3
            return
        L3:
            boolean r0 = r10.LJJ
            if (r0 != 0) goto L8
            return
        L8:
            java.lang.String r1 = "tt-idc-switch"
            r0 = 0
            java.lang.String r1 = r11.header(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L19
            com.bytedance.common.utility.Logger.debug()
            return
        L19:
            java.lang.String r0 = "@"
            java.lang.String[] r4 = r1.split(r0)
            if (r4 == 0) goto La7
            int r1 = r4.length
            r0 = 2
            if (r1 != r0) goto La7
            r6 = 1
            r2 = 0
            r9 = 0
            r0 = r4[r9]     // Catch: java.lang.Throwable -> L36
            int r7 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L36
            r0 = r4[r6]     // Catch: java.lang.Throwable -> L39
            long r4 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L39
            goto L4d
        L36:
            r8 = move-exception
            r7 = 0
            goto L3a
        L39:
            r8 = move-exception
        L3a:
            java.lang.String r5 = "c.b.ttn.tnc.TNCManager"
            java.lang.String r4 = "handleTncProbe"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r5, r4, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r8)
            com.bytedance.common.utility.Logger.debug()
            r4 = 0
        L4d:
            com.bytedance.common.utility.Logger.debug()
            long r0 = r10.LJIILL
            int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r8 > 0) goto L57
            return
        L57:
            r10.LJIILJJIL = r7
            r10.LJIILL = r4
            long r0 = java.lang.System.currentTimeMillis()
            r10.LIZJ = r0
            android.content.Context r1 = r10.LJIIL
            java.lang.String r0 = "ttnet_tnc_config"
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r1, r0, r9)
            android.content.SharedPreferences$Editor r1 = r0.edit()
            java.lang.String r0 = "tnc_probe_cmd"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r7)
            java.lang.String r0 = "tnc_probe_version"
            android.content.SharedPreferences$Editor r0 = r1.putLong(r0, r4)
            r0.apply()
            int r1 = r10.LJIILJJIL
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r1 != r0) goto La6
            X.1A4T r5 = r10.LJI()
            if (r5 != 0) goto L89
            return
        L89:
            java.util.Random r4 = new java.util.Random
            long r0 = java.lang.System.currentTimeMillis()
            r4.<init>(r0)
            int r0 = r5.LJIIJ
            if (r0 <= 0) goto L9e
            int r0 = r4.nextInt(r0)
            long r2 = (long) r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
        L9e:
            com.bytedance.common.utility.Logger.debug()
            com.bytedance.ttnet.tnc.TNCManager$TNCUpdateSource r0 = com.bytedance.ttnet.tnc.TNCManager.TNCUpdateSource.TTTNC
            r10.LJIIJJI(r6, r2, r0)
        La6:
            return
        La7:
            com.bytedance.common.utility.Logger.debug()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.tnc.TNCManager.LJIIIIZZ(okhttp3.Response):void");
    }

    public final void LJ(TNCUpdateSource tNCUpdateSource, boolean z) {
        if (LJI() == null) {
            return;
        }
        Logger.debug();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && this.LIZ + (r0.LJIIIZ * 1000) > jElapsedRealtime) {
            Logger.debug();
            return;
        }
        this.LIZ = jElapsedRealtime;
        if (tNCUpdateSource == TNCUpdateSource.TTTNC) {
            this.LIZIZ = System.currentTimeMillis();
        }
        AppConfig.getInstance(this.LJIIL).LJFF(tNCUpdateSource, false);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge
    public final synchronized void LIZ(Request request, Exception exc) {
        if (request != null) {
            if (!this.LJJ) {
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(this.LJIIL)) {
                return;
            }
            HttpUrl httpUrlUrl = request.url();
            String strScheme = httpUrlUrl.scheme();
            String strHost = httpUrlUrl.host();
            String strEncodedPath = httpUrlUrl.encodedPath();
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            String lowerCase = stringWriter.toString().toLowerCase();
            if (!"http".equals(strScheme) && !"https".equals(strScheme)) {
                return;
            }
            if (TextUtils.isEmpty(strHost)) {
                return;
            }
            if (!TextUtils.isEmpty(lowerCase) && lowerCase.contains("timeout") && lowerCase.contains("time out") && !lowerCase.contains("unreachable")) {
                C1A4T c1a4tLJI = LJI();
                if (c1a4tLJI != null && c1a4tLJI.LIZ) {
                    Map<String, Integer> map = c1a4tLJI.LIZJ;
                    if (map != null && ((HashMap) map).size() > 0 && ((HashMap) c1a4tLJI.LIZJ).containsKey(strHost)) {
                        Logger.debug();
                        this.LJIIZILJ++;
                        this.LJIJ.put(strEncodedPath, 0);
                        this.LJIJI.put(strHost, 0);
                        if (this.LJIIZILJ >= c1a4tLJI.LIZLLL && this.LJIJ.size() >= c1a4tLJI.LJ && this.LJIJI.size() >= c1a4tLJI.LJFF) {
                            Logger.debug();
                            LJIIJJI(false, 0L, TNCUpdateSource.TTERROR);
                            LJIIJ();
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be A[Catch: all -> 0x0103, TryCatch #0 {, blocks: (B:5:0x0005, B:9:0x000b, B:13:0x0015, B:15:0x0031, B:19:0x003b, B:23:0x0043, B:27:0x004b, B:29:0x0054, B:31:0x0058, B:32:0x005b, B:34:0x005f, B:36:0x0063, B:38:0x006b, B:40:0x0075, B:46:0x0083, B:48:0x0087, B:50:0x008b, B:55:0x0097, B:57:0x009d, B:59:0x00a5, B:62:0x00be, B:64:0x00dc, B:66:0x00e6, B:68:0x00f0), top: B:80:0x0005 }] */
    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.Ok3TncBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(okhttp3.Request r9, okhttp3.Response r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.tnc.TNCManager.LIZIZ(okhttp3.Request, okhttp3.Response):void");
    }

    public enum TNCUpdateSource {
        TTRESUME(-2),
        TTHardCode(-1),
        TTCACHE(0),
        TTSERVER(1),
        TTERROR(2),
        TTPOLL(3),
        TTTNC(4),
        PORTRETRY(7),
        TTREGION(10),
        TTCRONET(20),
        TTCRONETFAILED(30);

        public final int mValue;

        TNCUpdateSource(int i) {
            this.mValue = i;
        }
    }

    public final void LJIIJJI(boolean z, long j, TNCUpdateSource tNCUpdateSource) {
        if (QmiHandler.hasMessages2(this.LJJI, 10000)) {
            return;
        }
        Message messageObtainMessage = obtainMessage();
        messageObtainMessage.what = 10000;
        messageObtainMessage.arg1 = z ? 1 : 0;
        messageObtainMessage.arg2 = tNCUpdateSource.mValue;
        if (j > 0) {
            sendMessageDelayed(messageObtainMessage, j);
        } else {
            sendMessage(messageObtainMessage);
        }
    }

    public final boolean LJFF(Context context, boolean z, TNCUpdateSource tNCUpdateSource, String str) {
        Logger.debug();
        ArrayList arrayList = new ArrayList();
        if (AppConfig.getInstance(context).B != null && ((CopyOnWriteArrayList) AppConfig.getInstance(context).B).size() != 0) {
            arrayList.addAll(AppConfig.getInstance(context).B);
            AppConfig.getInstance(context);
            for (String str2 : AppConfig.LJII()) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
        } else {
            AppConfig.getInstance(context);
            arrayList.addAll(Arrays.asList(AppConfig.LJII()));
        }
        this.LIZLLL = tNCUpdateSource;
        this.LJIIIZ = System.currentTimeMillis();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UrlBuilder urlBuilder = new UrlBuilder(O.C("https://", (String) it.next(), "/get_domains/v5/"));
            try {
                urlBuilder.addParam("abi", Build.SUPPORTED_ABIS[0]);
                urlBuilder.addParam("tnc_src", tNCUpdateSource.mValue);
                urlBuilder.addParam("okhttp_version", "4.2.243.8-douyin");
                if (StoreRegionManager.inst().LJIIJJI) {
                    urlBuilder.addParam("use_store_region_cookie", ProfileManager.VERSION);
                }
                LIZLLL(urlBuilder);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.tnc.TNCManager", "getDomainInternal", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            HashMap map = new HashMap();
            StoreRegionManager storeRegionManagerInst = StoreRegionManager.inst();
            if (storeRegionManagerInst.LJIIJJI && !storeRegionManagerInst.LJII && !TextUtils.isEmpty(storeRegionManagerInst.LJI)) {
                map.put("x-tt-app-init-region", storeRegionManagerInst.LJI);
            }
            boolean z2 = !TextUtils.isEmpty(StoreRegionManager.inst().getStoreRegion());
            if (!TextUtils.isEmpty(str)) {
                map.put("x-tt-tnc-summary", str);
            }
            if (!z) {
                C1A4H c1a4h = new C1A4H();
                c1a4h.LIZ = urlBuilder.toString();
                c1a4h.LIZIZ = true;
                System.currentTimeMillis();
                try {
                    String strLIZ = C1A4G.LIZ(c1a4h.LIZ, map, new HashMap(), c1a4h);
                    System.currentTimeMillis();
                    this.LJIIIIZZ = c1a4h.LJII;
                    this.LJII = c1a4h.LJI;
                    if (getInstance().LJIIIZ(context, tNCUpdateSource, strLIZ, c1a4h.LJFF, c1a4h.LIZLLL, c1a4h.LJ, z2)) {
                        return true;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ttn.tnc.TNCManager", "getDomainInternal", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            } else {
                urlBuilder.addParam("aid", TTNetInit.getTTNetDepend().getAppId());
                urlBuilder.addParam("device_platform", "android");
                if (TTNetInit.getCronetProvider() != null) {
                    urlBuilder.addParam("version_code", TTNetInit.getCronetProvider().getVersionCode());
                    urlBuilder.addParam("channel", TTNetInit.getCronetProvider().getChannel());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        arrayList2.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
                String string = urlBuilder.toString();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    Pair<String, String> url = UrlUtils.parseUrl(string, linkedHashMap);
                    String str3 = (String) url.first;
                    String str4 = (String) url.second;
                    INetworkApi iNetworkApi = (INetworkApi) RetrofitUtils.createSsService(str3, INetworkApi.class);
                    if (iNetworkApi != null) {
                        Call<String> callDoGet = iNetworkApi.doGet(true, -1, str4, linkedHashMap, arrayList2, null);
                        try {
                            SsResponse<String> ssResponseExecute = callDoGet.execute();
                            List<Header> listHeaders = ssResponseExecute.headers();
                            String strBody = ssResponseExecute.body();
                            String headerValueIgnoreCase = RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-ss-etag");
                            String headerValueIgnoreCase2 = RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-tt-tnc-abtest");
                            String headerValueIgnoreCase3 = RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-tt-tnc-control");
                            this.LJII = RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-tt-tnc-config");
                            this.LJIIIIZZ = RetrofitUtils.getHeaderValueIgnoreCase(listHeaders, "x-ss-canary");
                            if (getInstance().LJIIIZ(context, tNCUpdateSource, strBody, headerValueIgnoreCase3, headerValueIgnoreCase, headerValueIgnoreCase2, z2)) {
                                callDoGet.cancel();
                                return true;
                            }
                        } finally {
                            try {
                                if (callDoGet != null) {
                                    callDoGet.cancel();
                                }
                            } catch (Throwable th3) {
                            }
                        }
                        callDoGet.cancel();
                    } else {
                        continue;
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ttn.tnc.TNCManager", "getDomainInternal", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return false;
    }

    public final boolean LJIIIZ(Context context, TNCUpdateSource tNCUpdateSource, String str, String str2, String str3, String str4, boolean z) {
        try {
            Logger.debug();
            if (!TextUtils.isEmpty(str3)) {
                AppConfig.getInstance(context).x = str3;
            }
            getInstance().LJIILIIL.LIZLLL = str4;
            C1894690zIO.LJI().LJIIJJI = str4;
            if (!TextUtils.isEmpty(str2) && str2.equals(ProfileManager.VERSION)) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            ClientKeyManager.LJI().LIZ(str);
            boolean zLJIIJ = AppConfig.getInstance(context).LJIIJ(jSONObject, tNCUpdateSource, System.currentTimeMillis(), z);
            if (zLJIIJ) {
                this.LJ = System.currentTimeMillis();
                if (!this.LJFF) {
                    this.LJFF = true;
                }
                this.LJI = true;
                if (tNCUpdateSource == TNCUpdateSource.TTTNC) {
                    this.LJIILLIIL = this.LJIILL;
                }
            }
            return zLJIIJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.tnc.TNCManager", "handleTncResponse", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}

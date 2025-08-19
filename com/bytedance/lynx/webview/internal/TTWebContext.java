package com.bytedance.lynx.webview.internal;

import X.C1281250jKy;
import X.C21699319pM;
import X.C21700119pU;
import X.C21701419ph;
import X.C21701619pj;
import X.C21702119po;
import X.C21702319pq;
import X.C21702719pu;
import X.C21702819pv;
import X.C21703319q0;
import X.C21704019q7;
import X.C21704119q8;
import X.C21704219q9;
import X.C21705219qJ;
import X.C21705319qK;
import X.C21706919qa;
import X.C21707419qf;
import X.C439990H7a;
import X.InterfaceC1281260jKz;
import X.InterfaceC1281270jL0;
import X.InterfaceC21699519pO;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Trace;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.TTWebProviderWrapper;
import com.bytedance.lynx.webview.internal.HotReloadManager;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.lynx.webview.preparation.PrepareInfoNG;
import com.bytedance.lynx.webview.util.DeleteReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class TTWebContext {
    public static TTWebContext LJIILJJIL;
    public static String LJIIZILJ;
    public static int LJJJJ;
    public final Context LIZ;
    public volatile SdkSharedPrefs LIZJ;
    public volatile PthreadHandlerThreadV2 LIZLLL;
    public volatile TransmitHandler LJ;
    public C21705319qK LJFF;
    public volatile String LJIIJ;
    public static final AtomicInteger LJIILIIL = new AtomicInteger(0);
    public static TransmitHandler LJIILL = null;
    public static final AtomicBoolean LJIILLIIL = new AtomicBoolean(false);
    public static boolean LJIJ = false;
    public static InterfaceC21699519pO LJIJI = null;
    public static String LJIJJ = null;
    public static boolean LJIJJLI = false;
    public static int LJIL = 0;
    public static boolean LJJ = false;
    public static InterfaceC1281270jL0 LJJI = null;
    public static final KernelLoadListener LJJIFFI = new KernelLoadListener();
    public static TTWebSdk.QuickAppHandler LJJII = new C21707419qf();
    public static InterfaceC1281260jKz LJJIII = null;
    public static TTWebSdk.LoadPolicy LJJIIJ = TTWebSdk.LoadPolicy.online_only;
    public static boolean LJJIIJZLJL = false;
    public static String LJJIIZ = null;
    public static final AtomicBoolean LJJIIZI = new AtomicBoolean(false);
    public static int LJJIJ = -1;
    public static int LJJIJIIJI = -1;
    public static String LJJIJIIJIL = null;
    public static String LJJIJIL = null;
    public static boolean LJJIJL = false;
    public static boolean LJJIJLIJ = true;
    public static long LJJIL = -1;
    public static boolean LJJIZ = false;
    public static double LJJJ = 0.0d;
    public static boolean LJJJI = false;
    public static long LJJJIL = -1;
    public static final AtomicBoolean LJJJJI = new AtomicBoolean(true);
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public long LJIIIZ = 0;
    public final AtomicInteger LJIIJJI = new AtomicInteger(-1120);
    public final Map<String, List<TTWebSdk.SpecificEventListener>> LJIIL = new HashMap();
    public final LibraryLoader LIZIZ = new LibraryLoader();
    public final TTAdblockContext LJI = new TTAdblockContext();

    public static boolean LJI() {
        return LJIILLIIL.get();
    }

    public static boolean LJIILL() {
        return LibraryLoader.LJIILL.LJIIIZ();
    }

    public static class KernelLoadListener {
        public TTWebSdk.LoadListener LIZ;
        public int LIZIZ;
        public Type LIZJ = Type.normal;
        public long LIZLLL;
        public long LJ;

        public enum Type {
            normal,
            download,
            dex2oat,
            decompress
        }

        public final void LIZ() {
            this.LIZJ = Type.decompress;
            TTWebSdk.LoadListener loadListener = this.LIZ;
            if (loadListener != null) {
                loadListener.onDecompress();
            }
        }

        public final void LIZIZ() {
            this.LIZJ = Type.dex2oat;
            TTWebSdk.LoadListener loadListener = this.LIZ;
            if (loadListener != null) {
                loadListener.onDex2Oat();
            }
        }

        public final void LJ() {
            TTWebContext.LJJ = false;
            this.LIZJ = Type.normal;
            if (this.LIZ != null) {
                HotReloadManager.LIZIZ(TTWebContext.getInstance().LIZ, false);
                this.LIZ.onSuccess();
                this.LIZ = null;
            }
        }

        public final void LIZLLL(int i) {
            TTWebContext.LJJ = false;
            this.LIZJ = Type.normal;
            TTWebSdk.LoadListener loadListener = this.LIZ;
            if (loadListener != null) {
                loadListener.onFail(i, TTWebSdk.FailMessage.getMessage(i));
                this.LIZ = null;
            }
        }

        public final void LJFF(TTWebSdk.LoadListener loadListener) {
            this.LIZ = loadListener;
            if (loadListener == null) {
                return;
            }
            int i = C21703319q0.LIZ[this.LIZJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        loadListener.onDecompress();
                        return;
                    }
                    return;
                }
                loadListener.onDex2Oat();
                return;
            }
            loadListener.onDownloadProgress(this.LIZLLL, this.LJ);
        }

        public final void LIZJ(long j, long j2) {
            this.LIZJ = Type.download;
            this.LIZLLL = j;
            this.LJ = j2;
            TTWebSdk.LoadListener loadListener = this.LIZ;
            if (loadListener != null) {
                loadListener.onDownloadProgress(j, j2);
            }
        }
    }

    public static InterfaceC21699519pO LJ() {
        InterfaceC21699519pO interfaceC21699519pO;
        synchronized (TTWebContext.class) {
            interfaceC21699519pO = LJIJI;
        }
        return interfaceC21699519pO;
    }

    public static InterfaceC1281270jL0 LJFF() {
        InterfaceC1281270jL0 interfaceC1281270jL0;
        synchronized (TTWebContext.class) {
            interfaceC1281270jL0 = LJJI;
        }
        return interfaceC1281270jL0;
    }

    public static String LJII() {
        String str = LJJIIZ;
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("Before initttwebview, must set hostabi !");
    }

    public static KernelLoadListener LJIIIZ() {
        KernelLoadListener kernelLoadListener;
        synchronized (TTWebContext.class) {
            kernelLoadListener = LJJIFFI;
        }
        return kernelLoadListener;
    }

    public static TTWebSdk.QuickAppHandler LJIILIIL() {
        TTWebSdk.QuickAppHandler quickAppHandler;
        synchronized (TTWebContext.class) {
            quickAppHandler = LJJII;
        }
        return quickAppHandler;
    }

    public static boolean LJIIZILJ() {
        if (LJJIIJ != TTWebSdk.LoadPolicy.builtin_and_online && LJJIIJ != TTWebSdk.LoadPolicy.builtin_only) {
            return false;
        }
        return true;
    }

    public static TTWebContext getInstance() {
        TTWebContext tTWebContext = LJIILJJIL;
        if (tTWebContext != null) {
            return tTWebContext;
        }
        throw new NullPointerException("must call initialize first!");
    }

    public static String LJIIIIZZ() {
        String str = LJIIZILJ;
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttwebview_bytedance_");
            sb.append(LJIIZILJ);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public SdkSharedPrefs getSdkSharedPrefs() {
        if (this.LIZJ == null) {
            synchronized (this) {
                if (this.LIZJ == null) {
                    C21704119q8.LIZLLL("create TTWebContext SdkSharedPrefs");
                    this.LIZJ = new SdkSharedPrefs(this.LIZ);
                }
            }
        }
        return this.LIZJ;
    }

    public static boolean LIZLLL() {
        boolean z;
        if (!LJJIZ) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SdkSharedPrefs sdkSharedPrefs = getInstance().getSdkSharedPrefs();
        long jCurrentTimeMillis2 = sdkSharedPrefs.LIZIZ.getLong("webview_last_used_time", 0L);
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            sdkSharedPrefs.LIZIZ.edit().putLong("webview_last_used_time", jCurrentTimeMillis2).apply();
        }
        int iLJ = Setting.LIZLLL().LJ(7, "sdk_auto_clear_threshold");
        int iLJ2 = Setting.LIZLLL().LJ(iLJ, "sdk_auto_clear_sensitive_threshold");
        if (Environment.getDataDirectory().getFreeSpace() / Environment.getDataDirectory().getTotalSpace() < LJJJ) {
            z = true;
        } else {
            z = false;
        }
        long j = jCurrentTimeMillis - jCurrentTimeMillis2;
        if (z) {
            if (j <= iLJ2 * 24 * 60 * 60 * 1000) {
                return false;
            }
        } else if (j <= iLJ * 24 * 60 * 60 * 1000) {
            return false;
        }
        return true;
    }

    public final Handler LJIILJJIL() {
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null) {
                    this.LIZLLL = new PthreadHandlerThreadV2("library-prepare", 1);
                    ThreadMethodProxy.start(this.LIZLLL);
                }
            }
        }
        if (this.LJ == null) {
            synchronized (this) {
                if (this.LJ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(this.LIZLLL.getLooper());
                    QmiHandler.setName2(transmitHandler, "TTWebContext_getTTHandler_mHandler");
                    this.LJ = transmitHandler;
                }
            }
        }
        return this.LJ;
    }

    public final void LJJIII() {
        C21704119q8.LIZLLL("TTWebContext prepareBuiltin check.");
        if (LJIJI()) {
            this.LIZIZ.LJIIIIZZ.getSystemProvider();
            Setting settingLIZLLL = Setting.LIZLLL();
            settingLIZLLL.getClass();
            C21704119q8.LIZLLL("Setting initBuiltin begin");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C21699319pM.LJFF());
            if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                C21704119q8.LIZLLL("Setting initBuiltin begin setSettingListener");
                settingLIZLLL.LJIILL(null);
                C21701619pj.LJ().LJII(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            C21704119q8.LIZIZ("Setting initBuiltin null local setting.");
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.19qC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTWebProviderWrapper tTWebProviderWrapperLJIIIZ = TTWebContext.getInstance().LIZIZ.LJIIIZ();
                if (tTWebProviderWrapperLJIIIZ != null) {
                    tTWebProviderWrapperLJIIIZ.ensureFactoryProviderCreated(false);
                }
            }
        };
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZIZ(runnable, TTWebSdk.TaskType.Background);
            } else {
                getInstance().LJIILJJIL().post(runnable);
            }
        }
    }

    public final int LJIIJ() throws IOException {
        BufferedReader bufferedReader;
        int iOptInt;
        if (this.LJIIJJI.get() != -1120) {
            return this.LJIIJJI.get();
        }
        String strLIZJ = getSdkSharedPrefs().LIZJ();
        AtomicInteger atomicInteger = this.LJIIJJI;
        try {
            bufferedReader = new BufferedReader(new FileReader(C21702719pu.LJ(strLIZJ)));
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.SoFeatureUtil", "getSoFeatureJsonFromFile", "java/io/IOException", ProfileManager.VERSION);
                        C21704119q8.LIZIZ(e.toString());
                    }
                    iOptInt = jSONObject.optInt("kernel_scc_version", -1);
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.SoFeatureUtil", "getSoFeatureJsonFromFile", "java/lang/Exception", ProfileManager.VERSION);
                    C21704119q8.LIZIZ(e.toString());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ly.we.uti.SoFeatureUtil", "getSoFeatureJsonFromFile", "java/io/IOException", ProfileManager.VERSION);
                            C21704119q8.LIZIZ(e3.toString());
                        }
                    }
                    iOptInt = -2;
                    atomicInteger.set(iOptInt);
                    return this.LJIIJJI.get();
                }
            } catch (Throwable th) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ly.we.uti.SoFeatureUtil", "getSoFeatureJsonFromFile", "java/io/IOException", ProfileManager.VERSION);
                        C21704119q8.LIZIZ(e4.toString());
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            throw th2;
        }
        atomicInteger.set(iOptInt);
        return this.LJIIJJI.get();
    }

    public final boolean LJIJI() {
        boolean z;
        Context context = this.LIZ;
        String[] strArr = new String[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needsPrepareBuiltin isBuiltin ");
        sb.append(LJIIZILJ());
        sb.append(" systemwebview ");
        C21702819pv c21702819pv = LibraryLoader.LJIILL;
        sb.append(c21702819pv.LJIIIIZZ());
        sb.append(" files exists ");
        if (C21699319pM.LJI(context, "libbytedanceweb.so") && C21699319pM.LJI(context, "ttwebview.json")) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        strArr[0] = StringBuilderCache.release(sb);
        C21704119q8.LIZLLL(strArr);
        if (LJIIZILJ() && c21702819pv.LJIIIIZZ() && C21699319pM.LJI(context, "libbytedanceweb.so") && C21699319pM.LJI(context, "ttwebview.json")) {
            String strLIZJ = getSdkSharedPrefs().LIZJ();
            boolean z2 = getSdkSharedPrefs().LIZIZ.getBoolean("isBuiltin", false);
            String strOptString = C21699319pM.LJFF().optString("sdk_upto_so_md5", "");
            if (strLIZJ.isEmpty() || (z2 && !strLIZJ.equals(strOptString))) {
                C21704119q8.LIZLLL("needsPrepareBuiltin isBuiltin return True");
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("needsPrepareBuiltin sdk sharepref ");
            sb2.append(z2);
            sb2.append(" builtinMd5 ");
            sb2.append(strOptString);
            sb2.append(" sdk sharepref decompressfulMd5 ");
            sb2.append(strLIZJ);
            C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.internal.TTWebContext.LJJIIJZLJL():void");
    }

    public static String LJIIJJI(boolean z) {
        String str = LibraryLoader.LJIILL.a;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLoadSoVersionCode: ");
            sb.append(str);
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        }
        return str;
    }

    public static boolean LJIILLIIL(WebView webView) {
        if (webView == null) {
            return LJIILL();
        }
        return new TTWebViewExtension(webView).isTTWebView();
    }

    public static void LJJ(Runnable runnable) {
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZIZ(runnable, TTWebSdk.TaskType.IO);
            } else {
                getInstance().LJIILJJIL().post(runnable);
            }
        }
    }

    public static void LJJI(Runnable runnable) {
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZ(runnable, TTWebSdk.ScheduleTaskType.PreInit);
            } else {
                getInstance().LJIILJJIL().post(runnable);
            }
        }
    }

    public static void LJJIFFI(Runnable runnable) {
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZIZ(runnable, TTWebSdk.TaskType.Normal);
            } else {
                getInstance().LJIILJJIL().post(runnable);
            }
        }
    }

    public static void LJJII(Runnable runnable) {
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZIZ(runnable, TTWebSdk.TaskType.Single);
            } else {
                getInstance().LJIILJJIL().post(runnable);
            }
        }
    }

    public TTWebContext(Context context) {
        this.LIZ = context;
    }

    public final String LJIIL(boolean z) {
        String strLJI = getSdkSharedPrefs().LJI("uptoSoVersioncode", "0620010001");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLocalSoVersionCode: ");
            sb.append(strLJI);
            C21704119q8.LIZLLL(StringBuilderCache.release(sb));
        }
        return strLJI;
    }

    public final boolean LJIJ(int i) {
        if (C439990H7a.LIZIZ(this.LIZ) || C439990H7a.LIZJ(this.LIZ)) {
            return true;
        }
        Setting settingLIZLLL = Setting.LIZLLL();
        String strLIZ = C439990H7a.LIZ(this.LIZ);
        settingLIZLLL.getClass();
        return Setting.LJI(strLIZ, i, true);
    }

    public static boolean LIZ(DeleteReason deleteReason) {
        C21699319pM.LIZJ();
        boolean zLIZLLL = C21699319pM.LIZLLL(null);
        if (zLIZLLL) {
            getInstance().getSdkSharedPrefs().LIZIZ.edit().putString("last_delete_reason", deleteReason.getDescription()).apply();
            if (deleteReason == DeleteReason.DELETE_BY_ACTIVE) {
                SdkSharedPrefs sdkSharedPrefs = getInstance().getSdkSharedPrefs();
                sdkSharedPrefs.LIZIZ.edit().putLong("last_delete_time", System.currentTimeMillis()).apply();
            }
            if (Setting.LIZLLL().LIZJ("sdk_pre_download", false)) {
                C21701419ph c21701419ph = new C21701419ph();
                C21705219qJ.LIZ().LIZ.edit().putBoolean("download_task_incomplete", true).apply();
                c21701419ph.LJ(10L, false, PrepareInfoNG.PreparePhase.DOWNLOADED);
            }
        }
        return zLIZLLL;
    }

    public static synchronized TTWebContext LIZJ(Context context) {
        if (context != null) {
            C21704119q8.LIZLLL("call TTWebContext ensureCreateInstance");
            if (LJIILJJIL == null) {
                boolean z = C21702319pq.LIZ;
                C21702319pq.LIZJ = System.currentTimeMillis();
                LJIILJJIL = new TTWebContext(context.getApplicationContext());
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TTWebContext_ensureCreateInstance_sUIHandler");
                LJIILL = transmitHandler;
                if (C21702319pq.LIZ) {
                    EventStatistics.LJ(EventType.LOAD_TRACE_EVENT_INIT, Long.valueOf(System.currentTimeMillis() - C21702319pq.LIZJ));
                }
            }
        } else {
            throw new NullPointerException("context must not be null!");
        }
        return LJIILJJIL;
    }

    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            C21704119q8.LIZIZ("TTWebContext:enableTTWebView return false due to Empty_ProcessName");
            C21702119po.LIZLLL(EventType.LOAD_SWITCH_NULL_PROCESS);
            return false;
        }
        if (C439990H7a.LIZIZ(getInstance().LIZ)) {
            if (LJJJI) {
                C21704019q7.LIZIZ("[Load] Disable TTWebView because of actively deletion.");
                C21702119po.LIZLLL(EventType.LOAD_SWITCH_OFF_BY_ACTIVELY_DELETE);
                return false;
            }
            if (LIZLLL()) {
                C21704019q7.LIZIZ("[Load] Disable TTWebView because of exceeding the clear threshold.");
                C21702119po.LIZLLL(EventType.LOAD_SWITCH_OFF_BY_USER_NOT_USE);
                return false;
            }
        }
        boolean zLIZJ = Setting.LIZLLL().LIZJ("sdk_enable_ttwebview", false);
        if (!zLIZJ) {
            C21702119po.LIZLLL(EventType.LOAD_SWITCH_SETTING_OFF);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] TTWebView disable by settings.");
            sb.append(C21700119pU.LIZIZ());
            C21704019q7.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
        Setting settingLIZLLL = Setting.LIZLLL();
        int iValue = ProcessFeatureIndex.ENABLE_USE_TTWEBVIEW.value();
        settingLIZLLL.getClass();
        boolean zLJI = zLIZJ & Setting.LJI(str, iValue, true);
        if (!zLJI) {
            C21702119po.LIZLLL(EventType.LOAD_SWITCH_OFF_PROCESS);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Load] TTWebView disable by process-feature. process_name:");
            sb2.append(str);
            C21704019q7.LIZIZ(StringBuilderCache.release(sb2));
        }
        return zLJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.19q4] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.19q3] */
    public final void LJJIIJ(C21705319qK c21705319qK) {
        String str;
        if (this.LJIIIZ == 0) {
            this.LJIIIZ = System.currentTimeMillis();
        }
        if (C439990H7a.LIZLLL(this.LIZ)) {
            C21704119q8.LIZLLL("call TTWebContext start begin (renderprocess)");
            C21704219q9.LIZLLL();
            this.LIZIZ.LJJI(this.LIZ);
            return;
        }
        String strLIZ = C439990H7a.LIZ(this.LIZ);
        if (strLIZ != null && strLIZ.contains("privileged_process")) {
            C21704119q8.LIZLLL("call TTWebContext start begin (gpu process)");
            C21704219q9.LIZLLL();
            this.LIZIZ.LJJI(this.LIZ);
            return;
        }
        C21704119q8.LIZ("call TTWebContext start begin");
        this.LJFF = c21705319qK;
        Context context = this.LIZ;
        if (C439990H7a.LIZJ(context)) {
            C21704119q8.LIZLLL("Register Receiver");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C21706919qa.LIZ);
            if (Build.VERSION.SDK_INT >= 26) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0jLD
                    public static final /* synthetic */ int LIZ = 0;
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Context context2, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        String string = intent.getExtras().getString("info", "");
                        if (string.equals("on_config_loaded")) {
                            TTWebContext.LJJ(new Runnable() { // from class: X.19pt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        JSONObject jSONObject = new JSONObject(KevaSpAopHook.getSharedPreferences(TTWebContext.getInstance().LIZ, "TTWebViewHotReloadSettingPrefs", 0).getString("json_config", ""));
                                        C21701619pj.LJ().LIZJ(jSONObject);
                                        Setting.LIZLLL().LJIILLIIL(jSONObject);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[HotReload] Success updateSettingConfig enableHotreload:");
                                        sb.append(TTWebSdk.isSettingSupportHotReload());
                                        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.HotReloadManager", "updateSettingConfig", "java/lang/Exception", ProfileManager.VERSION);
                                        C21704019q7.LIZJ("[HotReload] Failed to sync hotreload config.", e);
                                    }
                                }
                            });
                            return;
                        }
                        if (!string.equals("decompress_successed")) {
                            return;
                        }
                        Runnable runnable = new Runnable() { // from class: X.0jLE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                HotReloadManager.LIZ(TTWebContext.getInstance().LIZ);
                            }
                        };
                        if (C439990H7a.LIZJ(context2)) {
                            TTWebContext.LJIILL.post(runnable);
                        } else {
                            TTWebContext.LJJ(runnable);
                        }
                    }
                }, intentFilter, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0jLD
                    public static final /* synthetic */ int LIZ = 0;
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Context context2, Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        String string = intent.getExtras().getString("info", "");
                        if (string.equals("on_config_loaded")) {
                            TTWebContext.LJJ(new Runnable() { // from class: X.19pt
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        JSONObject jSONObject = new JSONObject(KevaSpAopHook.getSharedPreferences(TTWebContext.getInstance().LIZ, "TTWebViewHotReloadSettingPrefs", 0).getString("json_config", ""));
                                        C21701619pj.LJ().LIZJ(jSONObject);
                                        Setting.LIZLLL().LJIILLIIL(jSONObject);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[HotReload] Success updateSettingConfig enableHotreload:");
                                        sb.append(TTWebSdk.isSettingSupportHotReload());
                                        C21704019q7.LIZLLL(StringBuilderCache.release(sb));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ly.we.in.HotReloadManager", "updateSettingConfig", "java/lang/Exception", ProfileManager.VERSION);
                                        C21704019q7.LIZJ("[HotReload] Failed to sync hotreload config.", e);
                                    }
                                }
                            });
                            return;
                        }
                        if (!string.equals("decompress_successed")) {
                            return;
                        }
                        Runnable runnable = new Runnable() { // from class: X.0jLE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                HotReloadManager.LIZ(TTWebContext.getInstance().LIZ);
                            }
                        };
                        if (C439990H7a.LIZJ(context2)) {
                            TTWebContext.LJIILL.post(runnable);
                        } else {
                            TTWebContext.LJJ(runnable);
                        }
                    }
                }, intentFilter);
            }
        }
        LibraryLoader libraryLoader = this.LIZIZ;
        ?? r2 = new Runnable() { // from class: X.19q3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.LJIIIZ() != null) {
                    try {
                        Trace.beginSection("prepareBuiltin");
                        this.a.LJJIII();
                    } finally {
                        Trace.endSection();
                    }
                }
            }
        };
        ?? r1 = new Runnable() { // from class: X.19q4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Build.VERSION.SDK_INT >= 26) {
                    C21704219q9.LIZLLL();
                }
                try {
                    Trace.beginSection("startImpl");
                    this.a.LJJIIJZLJL();
                } finally {
                    Trace.endSection();
                }
            }
        };
        libraryLoader.getClass();
        try {
            Trace.beginSection("LibraryLoader.tryLoadEarly");
            C21704019q7.LIZLLL("call TTWebContext start tryLoadEarly => hookProviderWrapper begin");
            boolean zLJIIL = libraryLoader.LJIIL(r2, r1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Load] HookProviderWrapper finish. result:");
            if (!zLJIIL) {
                str = "failed";
            } else {
                str = "success";
            }
            sb.append(str);
            C21704019q7.LIZLLL(StringBuilderCache.release(sb));
            Trace.endSection();
            C21704119q8.LIZLLL("call TTWebContext start end");
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static void LJIL(long j, final Runnable runnable) {
        LJIJJ(new Runnable() { // from class: X.19qW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TTWebContext.LJJ(runnable);
            }
        }, j);
    }

    public static void LJIJJLI(long j, Runnable runnable) {
        synchronized (TTWebContext.class) {
            InterfaceC1281260jKz interfaceC1281260jKz = LJJIII;
            if (interfaceC1281260jKz != null) {
                ((C1281250jKy) interfaceC1281260jKz).LIZ(runnable, TTWebSdk.ScheduleTaskType.Download);
            } else {
                getInstance().LJIILJJIL().postDelayed(runnable, j);
            }
        }
    }

    public static void LJIJJ(final Runnable runnable, long j) {
        synchronized (TTWebContext.class) {
            if (LJJIII != null) {
                try {
                    ThreadPoolHelper.getScheduledExecutor().schedule(new TransmitTimerTask() { // from class: X.02hg
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                runnable.run();
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }
                    }, j, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.TTWebViewInitTask$5", "postDelayedTask", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return;
            }
            getInstance().LJIILJJIL().postDelayed(runnable, j);
        }
    }
}

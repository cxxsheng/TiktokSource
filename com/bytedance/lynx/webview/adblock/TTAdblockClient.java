package com.bytedance.lynx.webview.adblock;

import X.C21698119pA;
import X.C21698219pB;
import X.C21698519pE;
import X.C21699019pJ;
import X.C21704119q8;
import X.C21732619uj;
import X.C439990H7a;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventStatistics;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;

/* loaded from: classes41.dex */
public final class TTAdblockClient {
    public final AtomicBoolean LIZ;
    public final AtomicBoolean LIZIZ;
    public final Object LIZJ;
    public final AtomicBoolean LIZLLL;
    public volatile C21699019pJ LJ;
    public final AtomicReference<C21698119pA> LJFF;
    public final AtomicReference<ValueCallback<Boolean>> LJI;
    public volatile LoadLibraryStatus LJII;

    /* loaded from: classes24.dex */
    public enum DownloadLibraryStatus {
        NOT_DOWNLOAD,
        DOWNLOAD_START,
        DOWNLOAD_SUCCESS,
        DOWNLOAD_FAIL
    }

    /* loaded from: classes13.dex */
    public enum LoadLibraryStatus {
        NOT_LOAD,
        HAVE_TRY_LOAD,
        LOAD_SUCCESS,
        LOAD_FAIL
    }

    /* loaded from: classes4.dex */
    public enum ParseRulesStatus {
        NOT_PARSE,
        PARSE_SUCCESS,
        PARSE_FAIL
    }

    public static void LJII() {
    }

    public final boolean LIZLLL() {
        if (this.LIZ.get() && this.LIZIZ.get() && this.LJ != null) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() throws JSONException {
        C21698119pA andSet = this.LJFF.getAndSet(null);
        if (andSet != null && andSet.LIZ != null && andSet.LIZIZ != null && this.LJ != null) {
            boolean zLIZIZ = LIZIZ(andSet.LIZ, andSet.LIZIZ);
            ValueCallback<Boolean> valueCallback = andSet.LIZJ;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(Boolean.valueOf(zLIZIZ));
            }
        }
    }

    public final void LIZJ() {
        synchronized (this.LIZJ) {
            if (!LIZ(true)) {
                C21704119q8.LIZLLL("adblock engine switch is false. Not init");
                EventStatistics.LIZ("disable", "scc_load_sys_adblock_engine_result");
            } else if (!C439990H7a.LIZIZ(TTWebContext.getInstance().LIZ)) {
                C21704119q8.LIZLLL("adblock engine only init in main process.");
                EventStatistics.LIZ("notMainProcess", "scc_load_sys_adblock_engine_result");
            } else {
                if (LJIIIIZZ()) {
                    C21704119q8.LIZLLL("ensureCreateLoadEngine create adblock engine");
                    this.LJ = C21698519pE.LIZ;
                    LJIIIZ();
                }
            }
        }
    }

    public TTAdblockClient() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.LIZ = atomicBoolean;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        this.LIZIZ = atomicBoolean2;
        this.LIZJ = new Object();
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        this.LIZLLL = new AtomicBoolean(false);
        this.LJFF = new AtomicReference<>(null);
        this.LJI = new AtomicReference<>(null);
        this.LJII = LoadLibraryStatus.NOT_LOAD;
        EventStatistics.LIZ("init", "scc_adblock_status");
        boolean zLIZ = LIZ(true);
        if (Setting.LIZLLL().LIZJ("sdk_enable_prev_adblock_enable", false)) {
            TTWebContext.getInstance().LJI.getClass();
            atomicBoolean.set(TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("host_adblock_enable", true));
        }
        atomicBoolean2.set(zLIZ);
        EventStatistics.LIZ(Boolean.valueOf(zLIZ), "scc_adblock_switch");
        if (atomicBoolean3.compareAndSet(false, true)) {
            C21704119q8.LIZLLL("initWhenConstruct");
            LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[PHI: r2
      0x0084: PHI (r2v1 boolean) = (r2v0 boolean), (r2v0 boolean), (r2v0 boolean), (r2v0 boolean), (r2v0 boolean), (r2v3 boolean) binds: [B:10:0x0056, B:18:0x007f, B:16:0x0078, B:13:0x0074, B:21:0x0095, B:23:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ() throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r8 = "1"
            java.lang.String r7 = "c.b.ly.we.adblock.TTAdblockClient"
            java.lang.String r6 = "tryLoadAdblockLibrary"
            java.lang.String[] r0 = new java.lang.String[]{r6}
            X.C21704119q8.LIZLLL(r0)
            com.bytedance.lynx.webview.adblock.TTAdblockClient$LoadLibraryStatus r1 = r10.LJII
            com.bytedance.lynx.webview.adblock.TTAdblockClient$LoadLibraryStatus r0 = com.bytedance.lynx.webview.adblock.TTAdblockClient.LoadLibraryStatus.LOAD_SUCCESS
            r2 = 0
            if (r1 != r0) goto L15
            return r2
        L15:
            java.lang.String r0 = "notLoad"
            java.lang.String r5 = "scc_load_sys_adblock_engine_result"
            com.bytedance.lynx.webview.internal.EventStatistics.LIZ(r0, r5)
            com.bytedance.lynx.webview.adblock.TTAdblockClient$LoadLibraryStatus r0 = com.bytedance.lynx.webview.adblock.TTAdblockClient.LoadLibraryStatus.HAVE_TRY_LOAD
            r10.LJII = r0
            X.19p3 r0 = X.C21697419p3.LIZLLL()
            X.19p4 r0 = r0.LIZJ()
            java.lang.String r4 = r0.LIZ
            java.lang.String r3 = r0.LIZJ
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L3c
            java.lang.String r0 = "adblock engine library library not exist."
            java.lang.String[] r0 = new java.lang.String[]{r0}
            X.C21704119q8.LIZLLL(r0)
            return r2
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = java.io.File.separator
            java.lang.String r0 = "libadblock_component.so"
            java.lang.String r9 = O.O.C(r4, r1, r0)
            com.bytedance.lynx.webview.adblock.TTAdblockClient$LoadLibraryStatus r0 = com.bytedance.lynx.webview.adblock.TTAdblockClient.LoadLibraryStatus.LOAD_FAIL
            r10.LJII = r0
            java.io.File r0 = new java.io.File
            r0.<init>(r9)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L84
            X.C21699319pM.LJII(r9)
            com.bytedance.lynx.webview.internal.Setting r4 = com.bytedance.lynx.webview.internal.Setting.LIZLLL()     // Catch: java.lang.NumberFormatException -> L77 java.lang.Exception -> L7e
            java.lang.String r1 = "adblock_engine_version"
            java.lang.String r0 = "0"
            java.lang.String r0 = r4.LJIIIIZZ(r1, r0)     // Catch: java.lang.NumberFormatException -> L77 java.lang.Exception -> L7e
            int r4 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L77 java.lang.Exception -> L7e
            com.bytedance.lynx.webview.internal.TTWebContext r0 = com.bytedance.lynx.webview.internal.TTWebContext.getInstance()     // Catch: java.lang.NumberFormatException -> L77 java.lang.Exception -> L7e
            int r1 = r0.LJIIJ()     // Catch: java.lang.NumberFormatException -> L77 java.lang.Exception -> L7e
            r0 = 6
            if (r4 < r0) goto L84
            goto L93
        L77:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r6, r0, r8)
            goto L84
        L7e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r6, r0, r8)
        L84:
            java.lang.String r0 = "loadFail"
            com.bytedance.lynx.webview.internal.EventStatistics.LIZ(r0, r5)
            java.lang.String r0 = "adblock engine library load fail."
            java.lang.String[] r0 = new java.lang.String[]{r0}
            X.C21704119q8.LIZLLL(r0)
            goto Lab
        L93:
            r0 = 30
            if (r1 < r0) goto L84
            boolean r2 = r10.LJ(r9)
            if (r2 == 0) goto L84
            java.lang.String r0 = "loadSuccess"
            com.bytedance.lynx.webview.internal.EventStatistics.LIZ(r0, r5)
            java.lang.String r0 = "adblock engine library load success."
            java.lang.String[] r0 = new java.lang.String[]{r0}
            X.C21704119q8.LIZLLL(r0)
        Lab:
            java.lang.String r0 = "scc_load_sys_adblock_engine_version"
            com.bytedance.lynx.webview.internal.EventStatistics.LIZ(r3, r0)
            com.bytedance.lynx.webview.internal.EventType r1 = com.bytedance.lynx.webview.internal.EventType.ADBLOCK_ENGINE_LOAD_RESULT
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            com.bytedance.lynx.webview.internal.EventStatistics.LJ(r1, r0)
            r10.LJFF(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.webview.adblock.TTAdblockClient.LJIIIIZZ():boolean");
    }

    public final void LJI(boolean z) {
        if (!z) {
            LJFF(false);
        }
    }

    public final void LJFF(boolean z) {
        C21704119q8.LIZLLL("runSetAdblockEnableCallBack call");
        ValueCallback<Boolean> andSet = this.LJI.getAndSet(null);
        if (andSet != null) {
            andSet.onReceiveValue(Boolean.valueOf(z));
        }
    }

    public static boolean LIZ(boolean z) {
        if (Setting.LIZLLL().LIZJ("sdk_enable_scc_system_adblock", z) && TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getBoolean("sys_adblock_enabled", true)) {
            return true;
        }
        return false;
    }

    public final boolean LJ(String str) {
        LoadLibraryStatus loadLibraryStatus;
        boolean z = true;
        if (this.LJII == LoadLibraryStatus.LOAD_SUCCESS) {
            return true;
        }
        this.LJII = LoadLibraryStatus.HAVE_TRY_LOAD;
        try {
            if (TextUtils.isEmpty(str)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("adblock_component");
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(str);
            }
            loadLibraryStatus = LoadLibraryStatus.LOAD_SUCCESS;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.adblock.TTAdblockClient", "loadSysAdblockLibrary", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load system adblock engine error: ");
            sb.append(th);
            z = false;
            C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            loadLibraryStatus = LoadLibraryStatus.LOAD_FAIL;
        }
        this.LJII = loadLibraryStatus;
        return z;
    }

    public final boolean LIZIZ(String[] strArr, String[] strArr2) throws JSONException {
        char c;
        boolean z = false;
        if (this.LJ != null) {
            EventStatistics.LIZ("parsing_rule", "scc_adblock_status");
            C21699019pJ c21699019pJ = this.LJ;
            c21699019pJ.getClass();
            if (strArr != null && strArr2 != null && strArr.length > 0 && strArr2.length > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = strArr[0];
                String str2 = strArr2[0];
                Context context = TTWebContext.getInstance().LIZ;
                C21698219pB c21698219pB = new C21698219pB(context, "sys_adblock_");
                synchronized (c21698219pB.LIZIZ) {
                    TTWebViewAdblockWrapper tTWebViewAdblockWrapper = c21698219pB.LIZ;
                    if (tTWebViewAdblockWrapper != null) {
                        C21732619uj c21732619uj = tTWebViewAdblockWrapper.LIZIZ;
                        if (c21732619uj != null) {
                            tTWebViewAdblockWrapper.LIZ = 0L;
                            c21732619uj.LIZ(2);
                            tTWebViewAdblockWrapper.LIZIZ = null;
                        }
                        c21698219pB.LIZ = null;
                    }
                    TTWebViewAdblockWrapper tTWebViewAdblockWrapper2 = new TTWebViewAdblockWrapper(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath(), "sys_adblock_");
                    z = true;
                    if (tTWebViewAdblockWrapper2.LIZIZ(str, str2)) {
                        c21698219pB.LIZ = tTWebViewAdblockWrapper2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TTAdblockEngine ");
                        sb.append("sys_adblock_");
                        sb.append(" parse success");
                        c = 0;
                        C21704119q8.LIZLLL(StringBuilderCache.release(sb));
                    } else {
                        c = 0;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("TTAdblockEngine ");
                        sb2.append("sys_adblock_");
                        sb2.append(" parse fail");
                        C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
                        c21698219pB = null;
                    }
                }
                c21699019pJ.LIZ = c21698219pB;
                EventStatistics.LJ(EventType.ADBLOCK_PARSE_RUST_RULES_FILES, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (c21699019pJ.LIZ != null) {
                    EventStatistics.LIZ(strArr2[c], "scc_rust_rule_md5");
                } else {
                    z = false;
                    EventStatistics.LIZ("", "scc_rust_rule_md5");
                }
                EventStatistics.LJ(EventType.ADBLOCK_PARSE_RUST_RULES, Boolean.valueOf(z));
                if (z) {
                    EventStatistics.LIZ("parse_success", "scc_adblock_status");
                    return z;
                }
            }
            EventStatistics.LIZ("parse_fail", "scc_adblock_status");
        }
        return z;
    }
}

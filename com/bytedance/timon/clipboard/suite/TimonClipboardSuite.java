package com.bytedance.timon.clipboard.suite;

import O.O;
import X.C1243720iMR;
import X.C1243770iMW;
import X.C1244690iO0;
import X.C1244720iO3;
import X.C1244730iO4;
import X.C1244740iO5;
import X.C1244760iO7;
import X.C1245150iOk;
import X.C822790W9i;
import X.C833590WgE;
import X.InterfaceC832770Weu;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.clipboard.suite.TimonClipboardSuite;
import com.bytedance.timon.clipboard.suite.report.ReportHelper;
import com.bytedance.timon.clipboard.suite.storage.ClipboardSuiteStorageHelper;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TMClipboardSuiteConfigImpl;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS440S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TimonClipboardSuite {
    public static volatile ClipboardManager LIZIZ;
    public static Function0<Boolean> LIZJ;
    public static ClipDescription LIZLLL;
    public static ClipData LJ;
    public static ClipData LJFF;
    public static int LJI;
    public static boolean LJII;
    public static Application LJIIIIZZ;
    public static final TimonClipboardSuite LJIIL = new TimonClipboardSuite();
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"email", "phone", "address", "url", "date", "datetime", "flight"});
    public static List<String> LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
    public static Function2<? super String, ? super String, String> LJIIJ = AFLambdaS440S0000000_27.get$arr$(3);
    public static Function0<? extends Map<String, String>> LJIIJJI = AFLambdaS325S0000000_27.get$arr$(288);

    public static boolean LJ() {
        if (LJIIIIZZ != null) {
            return true;
        }
        return false;
    }

    public static boolean LJIILJJIL() {
        if (LJ == null && LIZLLL == null) {
            return true;
        }
        return false;
    }

    public static ClipDescription LJII() {
        C1243720iMR.LJ("ClipboardSuite", "invoke getSystemDescription");
        ClipboardManager clipboardManager = LIZIZ;
        if (clipboardManager != null) {
            return clipboardManager.getPrimaryClipDescription();
        }
        return null;
    }

    public static String LJIJI() {
        String packageName;
        Application application = LJIIIIZZ;
        if (application != null) {
            packageName = application.getPackageName();
        } else {
            packageName = null;
        }
        return Intrinsics.stringPlus(packageName, "timon_written_flag");
    }

    public static boolean LJIIL() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        StackTraceElement[] stack = threadCurrentThread.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stack, "stack");
        for (StackTraceElement it : stack) {
            try {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(it.getClassName());
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.TimonClipboardSuite", "isFromViewAutoPaste", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && TextView.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                C1243720iMR.LJ("ClipboardSuite", "paste from TextView");
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ() {
        Pair pair;
        ClipData clipData;
        if (LJIILJJIL() || Build.VERSION.SDK_INT < 29 || !LJII) {
            return;
        }
        LJII = false;
        C1243720iMR.LJ("ClipboardSuite", "前台进后台");
        if (LJIILJJIL()) {
            pair = new Pair(Boolean.FALSE, null);
        } else {
            ClipDescription description = LIZLLL;
            if (description != null || ((clipData = LJ) != null && (description = clipData.getDescription()) != null)) {
                ClipDescription clipDescriptionLJII = LJII();
                if (clipDescriptionLJII != null) {
                    if (clipDescriptionLJII.getTimestamp() != description.getTimestamp()) {
                        C1243720iMR.LJ("ClipboardSuite", "content changed: description.timestamp != preDescription.timestamp");
                        pair = new Pair(Boolean.TRUE, clipDescriptionLJII);
                    } else {
                        C1243720iMR.LJ("ClipboardSuite", "content is same.");
                        pair = new Pair(Boolean.FALSE, null);
                    }
                } else {
                    pair = new Pair(Boolean.TRUE, null);
                    C1243720iMR.LJ("ClipboardSuite", "content changed: getSystemDescription() == null");
                }
            } else {
                pair = new Pair(Boolean.TRUE, null);
                C1243720iMR.LJ("ClipboardSuite", "content changed: cachedClipData?.description == null");
            }
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            LIZJ((ClipDescription) pair.getSecond());
            C1243720iMR.LJ("ClipboardSuite", "clear cache because other app copied something");
        }
    }

    public final void LJIIJ() {
        ITMClipboardSuiteInitService iTMClipboardSuiteInitServiceLIZIZ;
        Object systemService;
        Object systemService2;
        if (LIZIZ != null) {
            return;
        }
        synchronized (this) {
            if (LIZIZ != null) {
                return;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITMClipboardSuiteInitService.class, false);
            if (serviceFromMap != null) {
                iTMClipboardSuiteInitServiceLIZIZ = (ITMClipboardSuiteInitService) serviceFromMap;
            } else {
                iTMClipboardSuiteInitServiceLIZIZ = TMClipboardSuiteConfigImpl.LIZIZ();
            }
            if (!iTMClipboardSuiteInitServiceLIZIZ.LIZ()) {
                return;
            }
            Object obj = null;
            try {
                Application application = LJIIIIZZ;
                if (application != null) {
                    systemService2 = application.getSystemService("clipboard");
                } else {
                    systemService2 = null;
                }
                if (!(systemService2 instanceof ClipboardManager)) {
                    systemService2 = null;
                }
                LIZIZ = (ClipboardManager) systemService2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.TimonClipboardSuite", "initClipboardManager", "java/lang/Exception", ProfileManager.VERSION);
                if (Looper.myLooper() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                    Application application2 = LJIIIIZZ;
                    if (application2 != null) {
                        systemService = application2.getSystemService("clipboard");
                    } else {
                        systemService = null;
                    }
                    if (systemService instanceof ClipboardManager) {
                        obj = systemService;
                    }
                    LIZIZ = (ClipboardManager) obj;
                }
            }
            try {
                ClipboardManager clipboardManager = LIZIZ;
                if (clipboardManager != null) {
                    clipboardManager.addPrimaryClipChangedListener(new ClipboardManager.OnPrimaryClipChangedListener() { // from class: X.0iO6
                        @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
                        public final void onPrimaryClipChanged() {
                            ClipDescription description;
                            Long lValueOf;
                            Long lValueOf2;
                            TimonClipboardSuite.LJIIL.getClass();
                            if (!TimonClipboardSuite.LJIILJJIL()) {
                                if (Build.VERSION.SDK_INT < 26) {
                                    TimonClipboardSuite.LIZJ(null);
                                } else {
                                    ClipDescription clipDescriptionLJII = TimonClipboardSuite.LJII();
                                    ClipData clipData = TimonClipboardSuite.LJ;
                                    if (clipData != null) {
                                        description = clipData.getDescription();
                                    } else {
                                        description = null;
                                    }
                                    if (clipDescriptionLJII != null) {
                                        lValueOf = Long.valueOf(clipDescriptionLJII.getTimestamp());
                                    } else {
                                        lValueOf = null;
                                    }
                                    if (description != null) {
                                        lValueOf2 = Long.valueOf(description.getTimestamp());
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                                        TimonClipboardSuite.LIZJ(null);
                                    }
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cache isCleared=");
                            sb.append(TimonClipboardSuite.LJIILJJIL());
                            C1243720iMR.LJ("ClipboardSuite", StringBuilderCache.release(sb));
                        }
                    });
                }
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.tim.cli7.suite.TimonClipboardSuite", "initClipboardManager", "java/lang/NullPointerException", ProfileManager.VERSION);
                C1243720iMR.LIZJ("ClipboardSuite", O.C("addPrimaryClipChangedListener NPE ", e2.getMessage()));
            }
        }
    }

    public static void LIZJ(ClipDescription clipDescription) {
        LIZLLL = null;
        LJ = null;
        if (clipDescription != null) {
            LIZLLL = clipDescription;
        }
        C1244740iO5.LJFF.clear();
    }

    public final Long LJIIIIZZ(String str) {
        ClipDescription clipDescriptionLIZLLL;
        if (Build.VERSION.SDK_INT < 26 || (clipDescriptionLIZLLL = LIZLLL(str)) == null) {
            return null;
        }
        return Long.valueOf(clipDescriptionLIZLLL.getTimestamp());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.content.ClipDescription LIZLLL(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            X.0iO4 r0 = X.C1244740iO5.LIZJ     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L18
            int r1 = r0.LIZJ()     // Catch: java.lang.Throwable -> L37
            X.0b45 r0 = X.C1244740iO5.LIZJ(r3)     // Catch: java.lang.Throwable -> L37
            int r0 = r0.LJ()     // Catch: java.lang.Throwable -> L37
            r0 = r0 | r1
            r0 = r0 & 8
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 == 0) goto L21
            android.content.ClipDescription r0 = LJII()     // Catch: java.lang.Throwable -> L37
            monitor-exit(r2)
            return r0
        L21:
            android.content.ClipDescription r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZLLL     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L33
            android.content.ClipboardManager r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZIZ     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L2e
            android.content.ClipDescription r0 = r0.getPrimaryClipDescription()     // Catch: java.lang.Throwable -> L37
            goto L2f
        L2e:
            r0 = 0
        L2f:
            if (r0 == 0) goto L33
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZLLL = r0     // Catch: java.lang.Throwable -> L37
        L33:
            android.content.ClipDescription r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZLLL     // Catch: java.lang.Throwable -> L37
            monitor-exit(r2)
            return r0
        L37:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZLLL(java.lang.String):android.content.ClipDescription");
    }

    public final void LJIIZILJ(String str) {
        Long lLJIIIIZZ = LJIIIIZZ(str);
        if (lLJIIIIZZ != null) {
            long jLongValue = lLJIIIIZZ.longValue();
            if (C1244740iO5.LJ(str)) {
                Lazy lazy = ClipboardSuiteStorageHelper.LIZ;
                if (str == null) {
                    C1243720iMR.LIZ("ClipboardSuite", "writeReadTimestamp token is null ");
                } else {
                    ((InterfaceC832770Weu) ClipboardSuiteStorageHelper.LIZ.getValue()).putLong(str, jLongValue);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(android.app.Application r2) {
        /*
            boolean r0 = LJ()
            if (r0 == 0) goto L7
            return
        L7:
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIIIZZ = r2
            X.0iO4 r0 = X.C1244740iO5.LIZJ
            if (r0 != 0) goto L3c
            com.google.gson.JsonObject r0 = X.C1244740iO5.LIZ()
            X.0iO4 r0 = X.C1244740iO5.LJFF(r0)
            if (r0 != 0) goto L3a
            com.google.gson.JsonObject r0 = X.C1244740iO5.LIZIZ()
            X.0iO4 r0 = X.C1244740iO5.LJFF(r0)
            if (r0 != 0) goto L3a
            kotlin.jvm.functions.Function0<com.google.gson.JsonObject> r0 = X.C1244740iO5.LJ
            if (r0 == 0) goto L51
            java.lang.Object r1 = r0.invoke()
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
            if (r1 == 0) goto L52
            java.lang.String r0 = "从 defaultConfigProvider 中获取配置成功"
            X.C1243720iMR.LJFF(r0)
        L32:
            X.0iO4 r0 = X.C1244740iO5.LJFF(r1)
            if (r0 != 0) goto L3a
            X.0iO4 r0 = X.C1244740iO5.LIZIZ
        L3a:
            X.C1244740iO5.LIZJ = r0
        L3c:
            com.bytedance.timonbase.scene.ScenesDetector r0 = com.bytedance.timonbase.scene.ScenesDetector.LJIILJJIL
            r0.LJIIL(r2)
            X.0WgD r1 = com.bytedance.timonbase.scene.ScenesDetector.LJI
            if (r1 == 0) goto L50
            r0 = 13
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r0 = kotlin.jvm.internal.AFLambdaS385S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r0 = (kotlin.jvm.internal.AFLambdaS385S0000000_27) r0
            r1.LIZ(r0)
        L50:
            return
        L51:
            r1 = 0
        L52:
            java.lang.String r0 = "从 defaultConfigProvider 中获取配置失败"
            X.C1243720iMR.LJFF(r0)
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIIZ(android.app.Application):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.bytedance.bpea.basics.Cert] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.ClipDescription LJI(com.bytedance.bpea.cert.token.TokenCert r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJI(com.bytedance.bpea.cert.token.TokenCert):android.content.ClipDescription");
    }

    public static void LJIIJJI(String str, Function1 function1) {
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    public static void LJIILL(String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_effective_read", z);
        jSONObject.put("bpea_cert_token", str);
        TMDataCollector.INSTANCE.reportAppLog("timon_effective_read_pasteboard_feedback", jSONObject, false, null);
    }

    public static boolean LJIILLIIL(ClipData clipData, ClipData clipData2) {
        String string;
        String string2;
        String htmlText;
        CharSequence text;
        if (clipData2 == null || clipData.getItemCount() != clipData2.getItemCount()) {
            return false;
        }
        int itemCount = clipData.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            ClipData.Item itemAt2 = clipData2.getItemAt(i);
            if (itemAt != null) {
                CharSequence text2 = itemAt.getText();
                Uri uri = null;
                if (text2 != null) {
                    string = text2.toString();
                } else {
                    string = null;
                }
                if (itemAt2 != null && (text = itemAt2.getText()) != null) {
                    string2 = text.toString();
                } else {
                    string2 = null;
                }
                if (Intrinsics.areEqual(string, string2)) {
                    String htmlText2 = itemAt.getHtmlText();
                    if (itemAt2 != null) {
                        htmlText = itemAt2.getHtmlText();
                    } else {
                        htmlText = null;
                    }
                    if (Intrinsics.areEqual(htmlText2, htmlText)) {
                        Uri uri2 = itemAt.getUri();
                        if (itemAt2 != null) {
                            uri = itemAt2.getUri();
                        }
                        if (!Intrinsics.areEqual(uri2, uri) || ((itemAt.getIntent() == null && itemAt2 != null && itemAt2.getIntent() != null) || (itemAt.getIntent() != null && (itemAt2 == null || itemAt2.getIntent() == null)))) {
                            return false;
                        }
                        if (itemAt.getIntent() != null && itemAt2 != null && itemAt2.getIntent() != null) {
                            Intent intent = itemAt.getIntent();
                            Intrinsics.checkExpressionValueIsNotNull(intent, "this.intent");
                            if (intent.getExtras() == null) {
                                Intent intent2 = itemAt2.getIntent();
                                Intrinsics.checkExpressionValueIsNotNull(intent2, "other.intent");
                                if (intent2.getExtras() != null || !itemAt.getIntent().filterEquals(itemAt2.getIntent())) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.ClipData LJFF(com.bytedance.bpea.basics.Cert r19, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJFF(com.bytedance.bpea.basics.Cert, kotlin.jvm.functions.Function1):android.content.ClipData");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.ClipData] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.content.ClipData] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.ClipData LIZ(boolean r11, com.bytedance.bpea.basics.Cert r12, X.C1244690iO0 r13) {
        /*
            java.lang.String r5 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "safeGetPrimaryClip"
            java.lang.String r1 = "c.b.tim.cli7.suite.TimonClipboardSuite"
            r10 = 0
            r9 = 1
            r4 = 0
            if (r11 == 0) goto L51
            android.content.ClipboardManager r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZIZ
            if (r0 == 0) goto L1d
            android.content.ClipData r3 = r0.getPrimaryClip()     // Catch: java.lang.Exception -> L16
            goto L1e
        L16:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L1d:
            r3 = r4
        L1e:
            android.content.ClipData r1 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ
            if (r1 == 0) goto L62
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJIIL
            r0.getClass()
            boolean r2 = LJIILLIIL(r1, r3)
            X.0iO1 r1 = r13.LIZIZ
            if (r2 == 0) goto L4c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
        L33:
            r1.LJI(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "content is same:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ClipboardSuite"
            X.C1243720iMR.LJ(r0, r1)
            goto L62
        L4c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            goto L33
        L51:
            android.content.ClipboardManager r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZIZ
            if (r0 == 0) goto L61
            android.content.ClipData r3 = r0.getPrimaryClip()     // Catch: java.lang.Exception -> L5a
            goto L62
        L5a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L61:
            r3 = r4
        L62:
            if (r3 == 0) goto L68
            android.content.ClipDescription r4 = r3.getDescription()
        L68:
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZLLL = r4
            com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ = r3
            kotlin.Lazy r0 = com.bytedance.timonbase.sensitive.detect.cacher.TMSensitiveContentCacheManager.LIZ
            com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache$Type r0 = com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache.Type.CLIPBOARD
            com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache r8 = com.bytedance.timonbase.sensitive.detect.cacher.TMSensitiveContentCacheManager.LIZIZ(r0)
            if (r8 == 0) goto Lbb
            android.content.ClipData r7 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ
            if (r7 == 0) goto Lbb
            int r6 = r7.getItemCount()
            r5 = 0
        L7f:
            if (r5 >= r6) goto Lbb
            android.content.ClipData$Item r0 = r7.getItemAt(r5)
            if (r0 == 0) goto Lb8
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto Lb8
            X.0axU r4 = new X.0axU
            java.lang.String r3 = r0.toString()
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = r12.certToken()
            java.lang.String r0 = "bpea_cert_token"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r10] = r0
            java.lang.String r1 = "disable_cache"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r9] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            r4.<init>(r3, r0)
            r8.LIZJ(r4)
        Lb8:
            int r5 = r5 + 1
            goto L7f
        Lbb:
            android.content.ClipData r0 = com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LJ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.clipboard.suite.TimonClipboardSuite.LIZ(boolean, com.bytedance.bpea.basics.Cert, X.0iO0):android.content.ClipData");
    }

    public static void LJIILIIL(C1244690iO0 c1244690iO0, Function1 function1, String str, Cert cert, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error: ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("content contains intercept mime type, type: ");
        sb2.append(str);
        sb2.append(", reason: ");
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        String strCertToken = cert.certToken();
        if (strCertToken == null) {
            strCertToken = "";
        }
        sb.append(new C1244760iO7(true, strRelease, strCertToken, -6014));
        LJIIJJI(StringBuilderCache.release(sb), function1);
        c1244690iO0.LIZIZ.LJIIIIZZ(-6014);
        ReportHelper.LIZIZ(c1244690iO0);
    }

    public final void LJIJ(Cert cert, ClipData clipData, Function1<? super String, Unit> function1, int i, String str) {
        PersistableBundle extras;
        ClipDescription clipDescriptionLJII;
        PersistableBundle extras2;
        if (cert == null) {
            cert = C1245150iOk.LIZ();
        }
        String str2 = C822790W9i.LIZ.get(Integer.valueOf(i));
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        C1244690iO0 c1244690iO0 = new C1244690iO0(str2, cert, i, 14911);
        boolean z = TMEnv.LIZ;
        LIZJ(null);
        LJIIJ();
        C1244760iO7 c1244760iO7LIZ = C1244720iO3.LIZ(cert);
        if (c1244760iO7LIZ.LIZ) {
            c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ.LIZLLL);
            c1244690iO0.LIZIZ.LJIIJ();
            ReportHelper.LIZIZ(c1244690iO0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error: ");
            sb.append(c1244760iO7LIZ);
            LJIIJJI(StringBuilderCache.release(sb), function1);
            return;
        }
        C1244760iO7 c1244760iO7LIZ2 = C833590WgE.LIZ(i, str, cert);
        if (!c1244760iO7LIZ2.LIZ) {
            C1244760iO7 c1244760iO7LIZ3 = C1243770iMW.LIZ(i, cert);
            if (c1244760iO7LIZ3.LIZ) {
                c1244690iO0.LJIILLIIL = c1244760iO7LIZ3;
                c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ3.LIZLLL);
                ReportHelper.LIZIZ(c1244690iO0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error: ");
                sb2.append(c1244760iO7LIZ3);
                LJIIJJI(StringBuilderCache.release(sb2), function1);
                return;
            }
            if (LJFF != null && Build.VERSION.SDK_INT >= 24) {
                String strCertToken = cert.certToken();
                if (strCertToken != null) {
                    str3 = strCertToken;
                }
                C1244730iO4 c1244730iO4 = C1244740iO5.LIZJ;
                if ((c1244730iO4 != null && ((c1244730iO4.LIZJ() | C1244740iO5.LIZJ(str3).LJ()) & 128) != 0) || (clipDescriptionLJII = LJII()) == null || (extras2 = clipDescriptionLJII.getExtras()) == null || !extras2.getBoolean(LJIJI())) {
                    LJFF = null;
                    C1243720iMR.LJ("ClipboardSuite", "clear cache");
                }
            }
            if (LJIILLIIL(clipData, LJFF)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cert=");
                sb3.append(cert);
                sb3.append(" set same clip");
                C1243720iMR.LIZJ("ClipboardSuite", StringBuilderCache.release(sb3));
                c1244690iO0.LIZIZ.LJFF();
                c1244690iO0.LIZIZ.LJIIIIZZ(-6010);
                ReportHelper.LIZIZ(c1244690iO0);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("cert=");
                sb4.append(cert.certToken());
                sb4.append(" error, because of set same clip");
                LJIIJJI(StringBuilderCache.release(sb4), function1);
                return;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                ClipDescription description = clipData.getDescription();
                if (description != null && description.getExtras() != null) {
                    ClipDescription description2 = clipData.getDescription();
                    if (description2 != null && (extras = description2.getExtras()) != null) {
                        extras.putBoolean(LJIJI(), true);
                    }
                } else {
                    PersistableBundle persistableBundle = new PersistableBundle();
                    LJIIL.getClass();
                    persistableBundle.putBoolean(LJIJI(), true);
                    ClipDescription description3 = clipData.getDescription();
                    if (description3 != null) {
                        description3.setExtras(persistableBundle);
                    }
                }
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkExpressionValueIsNotNull(parcelObtain, "Parcel.obtain()");
                clipData.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                LJFF = (ClipData) ClipData.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
            ClipboardManager clipboardManager = LIZIZ;
            if (clipboardManager != null) {
                try {
                    clipboardManager.setPrimaryClip(clipData);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.tim.cli7.suite.TimonClipboardSuite", "safeSetPrimaryClip", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            ReportHelper.LIZIZ(c1244690iO0);
            LJIIJJI("cert=" + cert.certToken() + "  set clip success", function1);
            return;
        }
        c1244690iO0.LIZIZ.LJIIIIZZ(c1244760iO7LIZ2.LIZLLL);
        ReportHelper.LIZIZ(c1244690iO0);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("cert=");
        sb5.append(cert.certToken());
        sb5.append(" is not valid, because of ");
        sb5.append(c1244760iO7LIZ2.LIZIZ);
        LJIIJJI(StringBuilderCache.release(sb5), function1);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("cert=");
        sb6.append(cert);
        sb6.append(" is not valid, because of ");
        sb6.append(c1244760iO7LIZ2.LIZIZ);
        C1243720iMR.LIZJ("ClipboardSuite", StringBuilderCache.release(sb6));
    }
}

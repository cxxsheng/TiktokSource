package com.bytedance.android.monitor;

import X.C1555100qSf;
import X.C1905130zZE;
import X.C1GWB;
import X.C1GWC;
import X.C1GWE;
import X.C2214831Bfa;
import X.C2338241GXz;
import X.C966130b8i;
import X.InterfaceC2337591GVm;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.base.IReportInterceptor;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class HybridMonitor {
    public static volatile HybridMonitor instance;
    public Application application;
    public InterfaceC2337591GVm exceptionHandler;
    public List<IReportInterceptor> interceptorList;
    public boolean isInitialized;
    public boolean isRegisterTouchCallback;
    public C1GWC settingManager;
    public C1905130zZE touchTraceCallback;
    public C1555100qSf normalCustomMonitor = new C1555100qSf();
    public boolean AB_TEST = false;

    public InterfaceC2337591GVm getExceptionHandler() {
        return null;
    }

    public void setExceptionHandler(InterfaceC2337591GVm interfaceC2337591GVm) {
    }

    public static boolean isDebuggable() {
        return C1GWE.LIZ;
    }

    public static boolean isOutputFile() {
        return C1GWE.LIZIZ;
    }

    public Application getApplication() {
        return this.application;
    }

    public boolean isAbTestEnable() {
        return this.AB_TEST;
    }

    private void initComponent() {
        injectWebOffline();
        injectFalconX();
    }

    public ITTLiveWebViewMonitor getCustomReportMonitor() {
        return this.normalCustomMonitor.LIZ;
    }

    private void initDebugEnvir() {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.1GWD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application = this.a.getApplication();
                if (application != null) {
                    try {
                        File fileLIZ = C1901290zT2.LIZ(application, "monitor_data_switch");
                        File file = new File(fileLIZ, "is_debug");
                        if (file.isFile() && file.exists()) {
                            C1GWE.LIZ(true, false);
                        }
                        File file2 = new File(fileLIZ, "is_output_file");
                        if (file2.isFile() && file2.exists()) {
                            C1GWE.LIZIZ(true, false);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon.deb.mon28", "in", "java/lang/Throwable", ProfileManager.VERSION);
                        C2337581GVl.LIZ();
                    }
                }
            }
        });
    }

    private void initFileRecord() {
        registerReportInterceptor(new IReportInterceptor() { // from class: X.1GWF
            @Override // com.bytedance.android.monitor.base.IReportInterceptor
            public final void onReport(String str, String str2, String str3, JSONObject jSONObject) {
                boolean z;
                if (HybridMonitor.isOutputFile()) {
                    if (!Intrinsics.areEqual("samplecustom", str2) && !Intrinsics.areEqual("newcustom", str2) && !Intrinsics.areEqual("custom", str2)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        try {
                            String strOptString = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_EXTRA).optString("url", "");
                            HybridMonitor hybridMonitor = HybridMonitor.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(hybridMonitor, "HybridMonitor.getInstance()");
                            File fileLIZ = C1901290zT2.LIZ(hybridMonitor.getApplication(), "monitor_data_debug");
                            if (fileLIZ != null && fileLIZ.exists()) {
                                String queryParameter = Uri.parse(strOptString).getQueryParameter("bytest_case_id");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("custom_with_");
                                sb.append(queryParameter);
                                String absolutePath = new File(fileLIZ, StringBuilderCache.release(sb)).getAbsolutePath();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("\n     ");
                                sb2.append(jSONObject);
                                sb2.append("\n     \n     ");
                                C1901290zT2.LIZJ(absolutePath, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.mon12", "outputFile", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    try {
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_EXTRA), "nativeBase");
                        String string = JSONObjectProtectorUtils.getString(jSONObject2, "navigation_id");
                        String strOptString2 = jSONObject2.optString("url", "");
                        HybridMonitor hybridMonitor2 = HybridMonitor.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(hybridMonitor2, "HybridMonitor.getInstance()");
                        File fileLIZ2 = C1901290zT2.LIZ(hybridMonitor2.getApplication(), "monitor_data_debug");
                        if (fileLIZ2 != null && fileLIZ2.exists()) {
                            String queryParameter2 = Uri.parse(strOptString2).getQueryParameter("bytest_case_id");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(string);
                            sb3.append("_with_");
                            sb3.append(queryParameter2);
                            String absolutePath2 = new File(fileLIZ2, StringBuilderCache.release(sb3)).getAbsolutePath();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("\n     ");
                            sb4.append(jSONObject);
                            sb4.append("\n     \n     ");
                            C1901290zT2.LIZJ(absolutePath2, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4)));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.mon.uti.mon12", "outputFile", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        });
    }

    private void injectFalconX() {
        C2214831Bfa.LIZ().execute(new Runnable() { // from class: X.14SJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.webx.monitor.falconx.FalconXMonitor");
                    C02P8.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "beginMonitor", C02P8.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", new Object[0]));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.HybridMonitor$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    private void injectWebOffline() {
        C2214831Bfa.LIZ().execute(new Runnable() { // from class: X.14SI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.webx.monitor.weboffline.WebOfflineMonitor");
                    C02P8.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "beginMonitor", C02P8.LIZIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getInstance", new Object[0]));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.HybridMonitor$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    public void DisableReportInfo() {
        ((ConcurrentHashMap) C966130b8i.LIZ().LIZ).clear();
    }

    public void clearSetting() {
        C1GWC c1gwc = this.settingManager;
        if (c1gwc != null) {
            c1gwc.getClass();
            this.settingManager = null;
        }
    }

    public static HybridMonitor getInstance() {
        if (instance == null) {
            synchronized (HybridMonitor.class) {
                if (instance == null) {
                    instance = new HybridMonitor();
                }
            }
        }
        return instance;
    }

    public C1GWC getSettingManager() {
        C1GWC c1gwc = this.settingManager;
        if (c1gwc != null) {
            return c1gwc;
        }
        if (C1GWB.LIZJ == null) {
            synchronized (C1GWB.class) {
                if (C1GWB.LIZJ == null) {
                    C1GWB.LIZJ = new C1GWB();
                }
            }
        }
        return C1GWB.LIZJ;
    }

    public void registerTouchCallback() {
        if (this.application != null && !this.isRegisterTouchCallback) {
            C1905130zZE c1905130zZE = new C1905130zZE();
            this.touchTraceCallback = c1905130zZE;
            this.application.registerActivityLifecycleCallbacks(c1905130zZE);
            this.isRegisterTouchCallback = true;
        }
    }

    public void setAbTestEnable(boolean z) {
        this.AB_TEST = z;
    }

    public static void setDebuggable(boolean z) {
        C1GWE.LIZ(z, false);
    }

    public static void setOutputFile(boolean z) {
        C1GWE.LIZIZ(z, false);
    }

    public void init(Application application) {
        init(application, true);
    }

    public void initSetting(C1GWC c1gwc) {
        if (c1gwc != null) {
            this.settingManager = c1gwc;
        }
    }

    public void setCustomReportMonitor(ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        this.normalCustomMonitor.LIZ = iTTLiveWebViewMonitor;
    }

    public void customReport(C2338241GXz c2338241GXz) {
        this.normalCustomMonitor.getClass();
        C1555100qSf.LIZ(c2338241GXz);
    }

    public void wrapTouchTraceCallback(Activity activity) {
        C1905130zZE c1905130zZE;
        if (activity != null && this.isRegisterTouchCallback && (c1905130zZE = this.touchTraceCallback) != null) {
            c1905130zZE.LIZ(activity);
        }
    }

    public void clearDisableReportInfo(String str) {
        C966130b8i c966130b8iLIZ = C966130b8i.LIZ();
        c966130b8iLIZ.getClass();
        if (!TextUtils.isEmpty(str)) {
            ((ConcurrentHashMap) c966130b8iLIZ.LIZ).remove(str);
        }
    }

    public void registerReportInterceptor(IReportInterceptor iReportInterceptor) {
        if (iReportInterceptor == null) {
            return;
        }
        if (this.interceptorList == null) {
            this.interceptorList = new CopyOnWriteArrayList();
        }
        this.interceptorList.add(iReportInterceptor);
    }

    public void unregisterReportInterceptor(IReportInterceptor iReportInterceptor) {
        List<IReportInterceptor> list;
        if (iReportInterceptor != null && (list = this.interceptorList) != null && list.size() != 0) {
            this.interceptorList.remove(iReportInterceptor);
        }
    }

    public static void setDebuggable(boolean z, boolean z2) {
        C1GWE.LIZ(z, z2);
    }

    public static void setOutputFile(boolean z, boolean z2) {
        C1GWE.LIZIZ(z, z2);
    }

    public void init(Application application, boolean z) {
        if (application != null && !this.isInitialized) {
            this.isInitialized = true;
            this.application = application;
            if (z) {
                registerTouchCallback();
            }
            initComponent();
            initFileRecord();
            initDebugEnvir();
        }
    }

    public void registerDisableReportInfo(String str, List<String> list) {
        C966130b8i c966130b8iLIZ = C966130b8i.LIZ();
        c966130b8iLIZ.getClass();
        if (!TextUtils.isEmpty(str) && list != null && list.size() != 0) {
            Set setSynchronizedSet = (Set) ((ConcurrentHashMap) c966130b8iLIZ.LIZ).get(str);
            if (setSynchronizedSet == null) {
                setSynchronizedSet = Collections.synchronizedSet(new HashSet());
                ((ConcurrentHashMap) c966130b8iLIZ.LIZ).put(str, setSynchronizedSet);
            }
            synchronized (c966130b8iLIZ) {
                setSynchronizedSet.addAll(list);
            }
        }
    }

    public void notifyReportInterceptor(String str, String str2, String str3, JSONObject jSONObject) {
        List<IReportInterceptor> list = this.interceptorList;
        if (list != null && list.size() > 0) {
            for (IReportInterceptor iReportInterceptor : this.interceptorList) {
                if (iReportInterceptor != null) {
                    iReportInterceptor.onReport(str, str2, str3, jSONObject);
                }
            }
        }
    }

    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        C1555100qSf.LIZIZ(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z, this.normalCustomMonitor.LIZ);
    }

    public void customReport(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z, ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        this.normalCustomMonitor.getClass();
        C1555100qSf.LIZIZ(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z, iTTLiveWebViewMonitor);
    }
}

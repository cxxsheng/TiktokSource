package com.bytedance.pangle;

import O.O;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.apm.ApmUtils;
import com.bytedance.pangle.log.IZeusReporter;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.servermanager.MainServerManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class j {
    public static volatile j d;
    public boolean a;
    public final List<ZeusPluginStateListener> b = new CopyOnWriteArrayList();
    public final List<ZeusPluginEventCallback> c = new ArrayList();
    public final Handler e;

    public static j a() {
        if (d == null) {
            synchronized (j.class) {
                if (d == null) {
                    d = new j();
                }
            }
        }
        return d;
    }

    private Object[] c() {
        Object[] array;
        synchronized (this.c) {
            if (!this.c.isEmpty()) {
                array = this.c.toArray();
            } else {
                array = null;
            }
        }
        if (array == null) {
            return new Object[0];
        }
        return array;
    }

    public j() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "j_<init>_e");
        this.e = transmitHandler;
    }

    public static void b() {
        ProviderInfo[] providerInfoArr;
        String str;
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Zeus.getAppApplication().getPackageManager(), Zeus.getAppApplication().getPackageName(), 8);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && (providerInfoArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.providers) != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    if (!TextUtils.isEmpty(providerInfo.authority)) {
                        String str2 = providerInfo.authority;
                        new StringBuilder();
                        if (str2.contains(O.C(Zeus.getAppApplication().getPackageName(), ".pangle.servermanager."))) {
                            if (TextUtils.isEmpty(providerInfo.processName) || !providerInfo.processName.contains(Constants.COLON_SEPARATOR)) {
                                str = "main";
                            } else {
                                str = providerInfo.processName.split(Constants.COLON_SEPARATOR)[1];
                            }
                            if (Zeus.getServerManagerHashMap().get(str) == null || !TextUtils.equals(str, "main") || !TextUtils.equals(providerInfo.name, MainServerManager.class.getName())) {
                                Zeus.getServerManagerHashMap().put(str, providerInfo);
                            }
                        }
                    }
                }
                return;
            }
            ZeusLogger.errReport("Zeus/init_pangle", "initServerManager failed. packageInfo:".concat(String.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.j", "b", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public final synchronized void a(Application application, boolean z) {
        if (this.a) {
            ZeusLogger.w("Zeus/init_pangle", "ZeusManager zeus has been inited!");
            return;
        }
        a(3000, 0, null, -1, null);
        Zeus.setAppContext(application);
        GlobalParam globalParam = GlobalParam.getInstance();
        globalParam.init();
        if (application != null) {
            ZeusLogger.setDebug(globalParam.isDebug());
            ZeusLogger.i("Zeus/init_pangle", "ZeusManager init, context = " + application + ", hParam = " + globalParam);
            com.bytedance.pangle.d.e.a(new Runnable() { // from class: com.bytedance.pangle.j.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    com.bytedance.pangle.util.j.b();
                }
            });
            if (GlobalParam.getInstance().isPostBgDexOptByInit()) {
                com.bytedance.pangle.e.f.a();
            }
            if (z) {
                Zeus.onPrivacyAgreed();
            }
            com.bytedance.pangle.c.b bVarA = com.bytedance.pangle.c.b.a();
            com.bytedance.pangle.c.a aVar = new com.bytedance.pangle.c.a() { // from class: com.bytedance.pangle.j.2
                @Override // com.bytedance.pangle.c.a
                public final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
                    String strA;
                    String packageName;
                    int apiVersionCode;
                    JSONObject jSONObject4 = jSONObject;
                    JSONObject jSONObject5 = jSONObject3;
                    JSONObject jSONObject6 = jSONObject2;
                    if (jSONObject4 == null) {
                        jSONObject4 = new JSONObject();
                    }
                    if (jSONObject6 == null) {
                        jSONObject6 = new JSONObject();
                    }
                    if (jSONObject5 == null) {
                        jSONObject5 = new JSONObject();
                    }
                    if (Zeus.getAppApplication() != null) {
                        Zeus.getAppApplication();
                        strA = com.bytedance.pangle.d.d.a(com.bytedance.pangle.d.d.a());
                    } else {
                        strA = null;
                    }
                    if (Zeus.getAppApplication() == null) {
                        packageName = "";
                    } else {
                        packageName = Zeus.getAppApplication().getPackageName();
                    }
                    if (strA == null) {
                        strA = "unknown";
                    }
                    try {
                        jSONObject4.putOpt("process_name", com.bytedance.pangle.log.b.a(strA));
                        jSONObject4.putOpt("host_package_name", packageName);
                        Plugin plugin = Zeus.getPlugin(jSONObject4.optString("plugin_package_name", ""), false);
                        if (plugin != null) {
                            apiVersionCode = plugin.getApiVersionCode();
                        } else {
                            apiVersionCode = -1;
                        }
                        jSONObject4.putOpt("plugin_api_version", com.bytedance.pangle.log.b.a(Integer.valueOf(apiVersionCode)));
                        jSONObject4.putOpt("zeus_sdk_version", com.bytedance.pangle.log.b.a("0.0.1-beta.4200.126-dy.3-pangle"));
                        ZeusLogger.v("Zeus/reporter_pangle", O.C("eventName: ", str, "\ncategoryData:", jSONObject4.toString(1), "\nmetricData:", jSONObject6.toString(1), "\nlogExtrData:", jSONObject5.toString(1)));
                        IZeusReporter reporter = GlobalParam.getInstance().getReporter();
                        if (reporter != null) {
                            JSONObject jSONObject7 = new JSONObject();
                            Iterator<String> itKeys = jSONObject4.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                jSONObject7.putOpt(next, jSONObject4.opt(next));
                            }
                            Iterator<String> itKeys2 = jSONObject6.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                jSONObject7.putOpt(next2, jSONObject6.opt(next2));
                            }
                            Iterator<String> itKeys3 = jSONObject5.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                jSONObject7.putOpt(next3, jSONObject5.opt(next3));
                            }
                            reporter.report(str, jSONObject7);
                        }
                        ApmUtils.getApmInstance().monitorEvent(str, jSONObject4, jSONObject6, jSONObject5);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pan24.j$2", "a", "org/json/JSONException", ProfileManager.VERSION);
                        ZeusLogger.w("Zeus/reporter_pangle", e.getMessage(), e);
                    }
                }
            };
            synchronized (bVarA.a) {
                bVarA.a.add(aVar);
            }
            if (!globalParam.isCloseFlipped()) {
                c.a();
            }
            if (Build.VERSION.SDK_INT == 29) {
                com.bytedance.pangle.d.e.a(new Runnable() { // from class: com.bytedance.pangle.j.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            MethodUtils.invokeStaticMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.server.SystemConfig"), "getInstance", new Object[0]);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
            if (com.bytedance.pangle.util.i.j()) {
                try {
                    FieldUtils.writeField(com.bytedance.pangle.d.a.a(), "mHiddenApiWarningShown", Boolean.TRUE);
                    ZeusLogger.w("Zeus/init_pangle", "ZeusManager disableApiWarningShownForAndroidP, true");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.j", "a", "java/lang/Exception", ProfileManager.VERSION);
                    ZeusLogger.errReport("Zeus/init_pangle", "disableApiWarningShownForAndroidP failed", e);
                }
            }
            b();
            ContentProviderManager.getInstance().initSystemContentProviderInfo();
            if (!globalParam.closeHookHuaweiOnInit()) {
                Zeus.hookHuaWeiVerifier(application);
            }
            this.a = true;
            a(3100, 0, null, -1, null);
            return;
        }
        throw new IllegalArgumentException("context must be not null !!!");
    }

    public final void a(final int i, final int i2, final String str, final int i3, final Throwable th) {
        for (final Object obj : c()) {
            this.e.post(new Runnable() { // from class: com.bytedance.pangle.j.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ((ZeusPluginEventCallback) obj).onPluginEvent(i, i2, str, i3, th);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}

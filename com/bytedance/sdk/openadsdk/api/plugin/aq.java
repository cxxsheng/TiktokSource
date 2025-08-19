package com.bytedance.sdk.openadsdk.api.plugin;

import O.O;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.IZeusLogger;
import com.bytedance.pangle.log.IZeusReporter;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class aq {
    public static volatile BaseDexClassLoader b;
    public static volatile boolean dz;
    public static final HashMap<String, TTPluginListener> fo;
    public static volatile TTPluginListener o;
    public static volatile aq rh;
    public static final String yv;
    public static final HashMap<String, Handler> z;
    public final Context xu;
    public final CountDownLatch q = new CountDownLatch(1);
    public volatile boolean aq = false;
    public volatile String c = "none";
    public JSONObject i = new JSONObject();

    public JSONObject fo() {
        return this.i;
    }

    public Bundle yv(String str, Bundle bundle) {
        String strYv = yv(str);
        if (!TextUtils.isEmpty(strYv)) {
            bundle.putString("plugin_version", strYv);
        }
        c.yv(str, bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(str, bundle);
        Bundle bundle3 = new Bundle();
        bundle3.putBundle("_pl_config_info_", bundle2);
        return bundle3;
    }

    public static String yv(String str) {
        Plugin plugin;
        try {
            if (!Zeus.isPluginInstalled(str) || (plugin = Zeus.getPlugin(str)) == null) {
                return null;
            }
            return yv(plugin.getVersion());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.aq", "yv", "java/lang/Throwable", ProfileManager.VERSION);
            com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Get local version failed");
            return null;
        }
    }

    public void yv(final TTPluginListener tTPluginListener) {
        if (!this.aq) {
            com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Zeus init failed.");
            if (tTPluginListener != null) {
                tTPluginListener.onPluginListener(1002, null, null, null);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "aq_yv");
        transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.aq.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", "Load plugin failed, caused by timeout.");
                tTPluginListener.onPluginListener(1001, null, null, null);
            }
        }, 180000L);
        String strPackageName = tTPluginListener.packageName();
        Plugin plugin = (Zeus.isPluginInstalled(strPackageName) && (Zeus.isPluginLoaded(strPackageName) || Zeus.loadPlugin(strPackageName))) ? Zeus.getPlugin(strPackageName) : null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Find plugin:");
        sb.append(plugin != null);
        com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", StringBuilderCache.release(sb));
        if (plugin != null) {
            yv(plugin);
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
        } else {
            fo.put(strPackageName, tTPluginListener);
            z.put(strPackageName, transmitHandler);
        }
    }

    public static void yv(Plugin plugin) {
        if (plugin == null) {
            com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "plugin is null.");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("action", 0);
        bundle.putString("plugin_pkg_name", plugin.mPkgName);
        bundle.putString("plugin_version", yv(plugin.getVersion()));
        TTAdManager adManager = TTAdSdk.getAdManager();
        if (adManager != null) {
            adManager.getExtra(Bundle.class, bundle);
        }
    }

    public static String yv(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    public static void yv(boolean z2, String str) {
        HashMap<String, TTPluginListener> map = fo;
        TTPluginListener tTPluginListener = map.get(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Install dl plugin ");
        sb.append(str);
        sb.append(z2 ? " success" : " failed");
        sb.append(", need notify: ");
        sb.append(tTPluginListener != null);
        com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", StringBuilderCache.release(sb));
        HashMap<String, Handler> map2 = z;
        Handler handler = map2.get(str);
        if (z2) {
            TTPluginListener tTPluginListener2 = o;
            if (!yv(tTPluginListener2, str) && (tTPluginListener == null || handler == null)) {
                return;
            }
            if (Zeus.loadPlugin(str)) {
                Plugin plugin = Zeus.getPlugin(str);
                yv(plugin);
                if (handler != null) {
                    QmiHandler.removeCallbacksAndMessages2(handler, null);
                }
                if (tTPluginListener != null) {
                    tTPluginListener.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                }
                if (yv(tTPluginListener2, str)) {
                    tTPluginListener2.onPluginListener(1000, plugin.mClassLoader, plugin.mResources, null);
                    o = null;
                }
            } else {
                z(str, 1002);
            }
        } else {
            z(str, 1003);
        }
        map.remove(str);
        map2.remove(str);
    }

    private boolean b() {
        if (!rh() && !dz()) {
            return false;
        }
        return true;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("next");
        sb.append(File.separator);
        yv = StringBuilderCache.release(sb);
        fo = new HashMap<>();
        z = new HashMap<>();
        rh = null;
    }

    private boolean dz() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("honor")) {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("honor")) {
                return true;
            }
            return false;
        }
        return true;
    }

    private boolean rh() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("huawei")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void yv() {
        dz = true;
        rh.yv(new ArrayList());
    }

    public static boolean fo(com.bytedance.sdk.openadsdk.api.plugin.z zVar) {
        File file;
        if (zVar != null && (file = zVar.fo) != null) {
            boolean zSyncInstallPlugin = Zeus.syncInstallPlugin(zVar.mPackageName, file.getAbsolutePath());
            yv(zSyncInstallPlugin, zVar.mPackageName);
            return zSyncInstallPlugin;
        }
        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "plugin config is null");
        return false;
    }

    public static File z(Context context) {
        return new File(new File(context.getDir("tt_pangle_bykv_file", 0), "pangle_com.byted.pangle"), yv);
    }

    public aq(Context context) {
        this.xu = context.getApplicationContext();
        rh.yv(context);
        GlobalParam.getInstance().closeHookHuaweiOnInit(true);
        fo(context.getApplicationContext());
    }

    public static com.bytedance.sdk.openadsdk.api.plugin.z z(String str) {
        com.bytedance.sdk.openadsdk.api.plugin.z zVarYv = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            zVarYv = yv(new JSONObject(str));
            return zVarYv;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.aq", "z", "org/json/JSONException", ProfileManager.VERSION);
            com.bytedance.sdk.openadsdk.api.fo.rh("TTPluginManager", O.C("Invalid plugin info:", str));
            return zVarYv;
        }
    }

    private void fo(Context context) {
        try {
            IZeusReporter iZeusReporter = new IZeusReporter() { // from class: com.bytedance.sdk.openadsdk.api.plugin.aq.1
                @Override // com.bytedance.pangle.log.IZeusReporter
                public void report(String str, JSONObject jSONObject) throws JSONException {
                    if (str == "load_finish" && jSONObject != null && "com.byted.pangle".endsWith(jSONObject.optString("plugin_package_name"))) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("duration", jSONObject.opt("duration"));
                            jSONObject2.put("message", jSONObject.opt("message"));
                            aq.this.i.put("zeus", jSONObject2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.aq$1", "r", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    if (aq.dz) {
                        rh.yv(str, jSONObject);
                    } else {
                        rh.z(str, jSONObject);
                    }
                }
            };
            GlobalParam globalParam = GlobalParam.getInstance();
            globalParam.setReporter(iZeusReporter);
            globalParam.setCheckPermission(false);
            globalParam.setDownloadDir(z(context));
            globalParam.setLogger(new yv());
            globalParam.setEnableClassLoaderOpt(true);
            globalParam.setSignature("com.byted.pangle", "MIIDfTCCAmWgAwIBAgIEfRwYPjANBgkqhkiG9w0BAQsFADBvMQswCQYDVQQGEwJDTjEQMA4GA1UECBMHQmVpamluZzEQMA4GA1UEBxMHQmVpamluZzESMBAGA1UEChMJQnl0ZURhbmNlMQ8wDQYDVQQLEwZQYW5nbGUxFzAVBgNVBAMTDkNodWFuIFNoYW4gSmlhMB4XDTIxMTEwODA2MjQzOVoXDTQ2MTEwMjA2MjQzOVowbzELMAkGA1UEBhMCQ04xEDAOBgNVBAgTB0JlaWppbmcxEDAOBgNVBAcTB0JlaWppbmcxEjAQBgNVBAoTCUJ5dGVEYW5jZTEPMA0GA1UECxMGUGFuZ2xlMRcwFQYDVQQDEw5DaHVhbiBTaGFuIEppYTCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAIBKeRL+4mfCn1SLYv6OemfwwItkjlLPyqOEugkV6lanFTcZgLwEl5LIkL0y28UncPtMX1Mii6DzCdJ/plw7S9+RT/hYDneu339IKWojaU2qai/5FokHlQ0MMnYl5yry00ghVPsl1u+03cQA2ZnjIMiFhrBJpQzHt7IYvq2aEEMBcY8uT7iFoBI848e1mL1joVS2z02C3NliP7ZNARkXH+rTQAlCJulT5IZk+V/PTaKqzgNrkhsKh0/tBmU7m8u79x/xpgGsE19H18AgS4P/9/MDCRe2Z35boZeccaUy2MXCwv3djzUcDk3rRzQPYzdpyyRnrFMuhiKesc5VHgUMs9kCAwEAAaMhMB8wHQYDVR0OBBYEFENENrNWGzc2WhxdvhoMDs57U70zMA0GCSqGSIb3DQEBCwUAA4IBAQAHqDCrmvyBBmIGXwuL1rwS/Qv9ZJIZykBIaNMm+H1IfitCl4yXd9N2n+PjE0UZtxZ21UZOt9wAr+RFiSl5YRXqpt7WLARTy4YW3RiQ+wiL7bshzeSYBoSiC427Bfeq0WjwY0/jHlr8uouppyJOz++6U9hrYX2EW/6UjH5XlWiKQJ6b2ZzPcP8Xpg/TJn4tWvXJP6jw9kRRP2GmMttY78leWQst2QEZILmWJubXRLPj9O+qx2uP9oGTD4sc1vb9hzkOHBIHzGaalqLFbbGaeFpLFHoGTsnOfPTwUVKDZYmxbkcmR1bp7eYOW+nSQNMLn0FjDewZl5l37Sa/gz0WVHon");
            globalParam.setSignature("com.byted.csj.ext", "MIIDezCCAmOgAwIBAgIENkE1KDANBgkqhkiG9w0BAQsFADBtMQswCQYDVQQGEwI4NjEQMA4GA1UECBMHYmVpamluZzEQMA4GA1UEBxMHYmVpamluZzESMBAGA1UEChMJYnl0ZWRhbmNlMRIwEAYDVQQLEwlieXRlZGFuY2UxEjAQBgNVBAMTCWJ5dGVkYW5jZTAgFw0yMjExMDIwODI3MzlaGA8yMDUwMDMyMDA4MjczOVowbTELMAkGA1UEBhMCODYxEDAOBgNVBAgTB2JlaWppbmcxEDAOBgNVBAcTB2JlaWppbmcxEjAQBgNVBAoTCWJ5dGVkYW5jZTESMBAGA1UECxMJYnl0ZWRhbmNlMRIwEAYDVQQDEwlieXRlZGFuY2UwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCc9Z2F3xxOMX1qTXMy2aPmS9OSkqrp8C8bHwS1hkNVR4umKREuqOn73INNo+R706jaCVnlPwxDwWjtX6H74DE4CveivyM9f2wNC3yIyDW+5j7lW/keTQcOlGLDEJQv4O/6FbB/jNU6epjyNaNIZhgZcvTpgaSixbdyHzRTFmvMh+WovdVK/J9LnHOQ+pmPZj7NB6MQRGMUrPEotLHQca3cmnLrnPAaZQaVoaFE9lOt9syyqEuf361SprNIGDtbkJuX3EqV/QOKWFwZX94IS7ZGSvfyCojcD4kaUSbaSoZC7zEuBb7l69g+ZMrJ/v6wkm01wxsNNssUwF7k6Sp0zubbAgMBAAGjITAfMB0GA1UdDgQWBBSxk+gVdDco1dP65hP67qoKNlMEYDANBgkqhkiG9w0BAQsFAAOCAQEAfosExl/AYEbS2xqHBTHa28cvnp/SElUQuzW6aWLqkfk9cxmFSI/euUV3/eB8RN+U2X47Y05u6+XUxTv0tSSEtyXNawm0qWH8jkR4gZY38YqBChKjhea668oT5X3Uocrw7SYXO/BfI8SKPa0uI/U8Cyl3uctbmmq/pPUkd3mKAy+HgyJoThD6K0oyiADlygngUMVTv6Uvid4qPj/bBnxI+LvVeX4l1dxGqWkiafQW9sz+RbFdge3X2XsSH4eo01BsCwOYEv1lHO2FrbAtFNpnIsSqrERdFaAJZ3tlJmg9bA03png8A2AajEjkhaOhduJB8zkSlvHNpoQMIAS9WtkG/w==");
            Zeus.registerPluginStateListener(new ZeusPluginStateListener() { // from class: com.bytedance.sdk.openadsdk.api.plugin.aq.2
                @Override // com.bytedance.pangle.ZeusPluginStateListener
                public void onPluginStateChange(final String str, final int i, Object... objArr) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" state changed, ");
                    sb.append(i);
                    com.bytedance.sdk.openadsdk.api.fo.fo("TTPluginManager", StringBuilderCache.release(sb));
                    if (i == 7) {
                        aq.this.fo(str, i);
                    } else {
                        if (i != 6) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.fo.yv.yv().yv(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.plugin.aq.2.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                aq.this.fo(str, i);
                            }
                        });
                    }
                }
            });
            if (Build.VERSION.SDK_INT == 30) {
                globalParam.closeBgDex2oat(b());
            }
            Zeus.init((Application) context, true);
            this.aq = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.api.plu.aq", "fo", "java/lang/Throwable", ProfileManager.VERSION);
            com.bytedance.sdk.openadsdk.api.fo.yv("TTPluginManager", "Unexpected error for init zeus.", th);
            this.c = th.getMessage();
        }
    }

    public static void yv(Throwable th) {
        if (th instanceof AbstractMethodError) {
            Zeus.unInstallPlugin("com.byted.pangle");
            com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "AbstractMethodError, rollback to builtin version.");
        }
    }

    public static aq yv(Context context) {
        if (rh == null) {
            synchronized (aq.class) {
                if (rh == null) {
                    rh = new aq(context);
                }
            }
        }
        return rh;
    }

    public static com.bytedance.sdk.openadsdk.api.plugin.z yv(JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.api.plugin.z zVar = new com.bytedance.sdk.openadsdk.api.plugin.z();
        zVar.mPackageName = jSONObject.optString(Constants.PACKAGE_NAME);
        zVar.mVersionCode = jSONObject.optInt("version_code");
        zVar.mUrl = jSONObject.optString("download_url");
        zVar.mMd5 = jSONObject.optString("md5");
        zVar.mApiVersionMin = jSONObject.optInt("min_version");
        zVar.mApiVersionMax = jSONObject.optInt("max_version");
        zVar.yv = jSONObject.optString("sign");
        if (jSONObject.optBoolean("is_revert")) {
            i = 3;
        } else {
            i = 2;
        }
        zVar.mFlag = i;
        zVar.fo = new File(jSONObject.optString("plugin_file"));
        return zVar;
    }

    public BaseDexClassLoader yv(dz dzVar) throws InterruptedException, b {
        boolean z2;
        if (this.aq) {
            if (!Zeus.isPluginInstalled("com.byted.pangle")) {
                new q(this.xu).yv();
                try {
                    this.q.await(60000L, TimeUnit.MILLISECONDS);
                    dzVar.fo("wait_install_cost");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.aq", "yv", "java/lang/Exception", ProfileManager.VERSION);
                    com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Install wait time out");
                    throw new b(8, "install wait timeout");
                }
            }
            if (!Zeus.isPluginLoaded("com.byted.pangle") && !Zeus.loadPlugin("com.byted.pangle")) {
                z2 = false;
            } else {
                b = Zeus.getPlugin("com.byted.pangle").mClassLoader;
                z2 = true;
            }
            dzVar.fo("get_classloader_cost");
            Zeus.installFromDownloadDir();
            if (b == null) {
                if (this.q.getCount() == 0) {
                    if (z2) {
                        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Get null after load");
                        throw new b(9, "Get null after load");
                    }
                } else {
                    com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Install wait time out");
                    throw new b(8, "install wait timeout");
                }
            }
            dzVar.fo("get_classloader_done");
            return b;
        }
        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "Zeus init failed.");
        throw new b(4, this.c);
    }

    public static final class yv implements IZeusLogger {
        public yv() {
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void i(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.fo.z(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void v(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.fo.yv(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2) {
            com.bytedance.sdk.openadsdk.api.fo.yv(str, str2);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void e(String str, String str2, Throwable th) {
            com.bytedance.sdk.openadsdk.api.fo.fo(str, str2, th);
        }

        @Override // com.bytedance.pangle.log.IZeusLogger
        public void w(String str, String str2, Throwable th) {
            com.bytedance.sdk.openadsdk.api.fo.yv(str, str2, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fo(String str, int i) {
        boolean z2;
        if ("com.byted.pangle".equals(str) && i == 6) {
            this.q.countDown();
        } else {
            if (i != 6) {
                z2 = false;
            }
            yv(z2, str);
        }
        z2 = true;
        yv(z2, str);
    }

    public static boolean yv(TTPluginListener tTPluginListener, String str) {
        if (tTPluginListener != null && tTPluginListener.packageName() != null) {
            return tTPluginListener.packageName().equals(str);
        }
        return false;
    }

    public static final class fo implements TTAdEvent {
        @Override // com.bytedance.sdk.openadsdk.TTAdEvent
        public void onEvent(int i, Bundle bundle) {
            if (i == 1) {
                String string = bundle.getString("config");
                String string2 = bundle.getString("plugin_pkg_name");
                int i2 = bundle.getInt("code");
                if (i2 == 0) {
                    com.bytedance.sdk.openadsdk.api.plugin.z zVarZ = aq.z(string);
                    if (zVarZ != null && !TextUtils.isEmpty(zVarZ.mPackageName)) {
                        if (!bundle.getBoolean("success")) {
                            aq.z(zVarZ.mPackageName, 1004);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin update received: ");
                        sb.append(zVarZ.mPackageName);
                        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", StringBuilderCache.release(sb));
                        if (zVarZ.isRevert()) {
                            Zeus.unInstallPlugin(zVarZ.mPackageName);
                            return;
                        } else {
                            if (!aq.fo(zVarZ)) {
                                return;
                            }
                            bundle.putBoolean("installed", true);
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "plugin update received with invalid config");
                    return;
                }
                aq.z(string2, i2);
            }
        }
    }

    public static final class z implements EventListener, Serializable {
        @Override // com.bykv.vk.openvk.api.proto.EventListener
        public ValueSet onEvent(int i, Result result) {
            com.bytedance.sdk.openadsdk.api.b bVarYv = com.bytedance.sdk.openadsdk.api.b.yv();
            if (i == 1) {
                ValueSet valueSetValues = result.values();
                if (valueSetValues == null) {
                    return null;
                }
                String strStringValue = valueSetValues.stringValue(3);
                int iCode = result.code();
                if (result.isSuccess()) {
                    com.bytedance.sdk.openadsdk.api.plugin.z zVarZ = aq.z(valueSetValues.stringValue(2));
                    if (zVarZ != null && !TextUtils.isEmpty(zVarZ.mPackageName)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("plugin update received: ");
                        sb.append(zVarZ.mPackageName);
                        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", StringBuilderCache.release(sb));
                        if (zVarZ.isRevert()) {
                            Zeus.unInstallPlugin(zVarZ.mPackageName);
                        } else if (aq.fo(zVarZ)) {
                            bVarYv.yv(4, true);
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "plugin update received with invalid config");
                        return null;
                    }
                } else {
                    aq.z(strStringValue, iCode);
                    return null;
                }
            }
            return bVarYv.fo();
        }
    }

    public static void z(String str, int i) {
        com.bytedance.sdk.openadsdk.api.fo.b("TTPluginManager", "plugin update failed");
        Bundle bundle = new Bundle();
        bundle.putInt("code", i);
        TTPluginListener tTPluginListener = fo.get(str);
        if (tTPluginListener != null) {
            tTPluginListener.onPluginListener(1001, null, null, bundle);
        }
    }
}

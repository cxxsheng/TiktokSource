package com.bytedance.pangle.plugin;

import android.content.ComponentCallbacks;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pangle.ComponentManager;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusApplication;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.a.a;
import com.bytedance.pangle.c.b;
import com.bytedance.pangle.d.e;
import com.bytedance.pangle.j;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.pangle.res.PluginResources;
import com.bytedance.pangle.transform.ZeusTransformUtils;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.util.i;
import com.bytedance.pangle.util.l;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c {
    public static final j a = j.a();

    /* JADX INFO: Access modifiers changed from: private */
    public PackageInfo a(String str, final Plugin plugin, StringBuilder sb, String str2, File file) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(str2, 143);
        plugin.mHostApplication = (PluginApplicationWrapper) ZeusTransformUtils.wrapperContext2Application(Zeus.getAppApplication(), plugin.mPkgName);
        ApplicationInfo applicationInfo = new ApplicationInfo(Zeus.getAppApplication().getApplicationInfo());
        plugin.mHostApplicationInfoHookSomeField = applicationInfo;
        applicationInfo.nativeLibraryDir = file.getAbsolutePath();
        plugin.mHostApplicationInfoHookSomeField.dataDir = plugin.mHostApplication.getDataDir().getAbsolutePath();
        plugin.mHostApplicationInfoHookSomeField.sourceDir = str2;
        if (TextUtils.isEmpty(packageArchiveInfo.applicationInfo.sourceDir)) {
            packageArchiveInfo.applicationInfo.sourceDir = str2;
        }
        if (TextUtils.isEmpty(packageArchiveInfo.applicationInfo.publicSourceDir)) {
            packageArchiveInfo.applicationInfo.publicSourceDir = str2;
        }
        plugin.mResources = new PluginResources(Zeus.getAppApplication().getPackageManager().getResourcesForApplication(packageArchiveInfo.applicationInfo), str);
        Zeus.getAppApplication().registerComponentCallbacks(new ComponentCallbacks() { // from class: com.bytedance.pangle.plugin.c.3
            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(plugin.mResources, configuration, Zeus.getAppApplication().getResources().getDisplayMetrics());
            }
        });
        sb.append("makeResources cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(";");
        return packageArchiveInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Plugin plugin, String str, File file, File file2, StringBuilder sb) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        plugin.mClassLoader = com.bytedance.pangle.a.a(plugin, str, file2.getPath(), file.getAbsolutePath());
        sb.append("classLoader cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" ;");
        if (plugin.mOpenLoadClassOpt) {
            e.a(new Runnable() { // from class: com.bytedance.pangle.plugin.c.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        PluginClassLoader pluginClassLoader = plugin.mClassLoader;
                        pluginClassLoader.setAllPluginClasses((HashSet) MethodUtils.invokeStaticMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(pluginClassLoader, "com.volcengine.PluginClassHolder"), "getPluginClasses", new Object[0]));
                    } catch (Throwable unused) {
                    }
                }
            });
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            String str2 = (String) FieldUtils.readStaticField(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(plugin.mClassLoader, "com.volcengine.StubConfig"), "actStubV1");
            if (str2 != null) {
                a(plugin, str2);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            sb.append("actStubV1 cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb.append(";");
            throw th;
        }
        sb.append("actStubV1 cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb.append(";");
    }

    public final boolean a(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        if (plugin == null) {
            ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPlugin, plugin == null, pkg = ".concat(String.valueOf(str)));
            return false;
        }
        synchronized (plugin) {
            if (!plugin.isInstalled()) {
                ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPlugin, UN_INSTALLED, ".concat(String.valueOf(str)));
                return false;
            }
            if (plugin.isLoaded()) {
                return true;
            }
            j jVar = a;
            jVar.a(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, plugin.mPkgName, plugin.getVersion(), null);
            com.bytedance.pangle.log.a aVarA = com.bytedance.pangle.log.a.a("Zeus/load_pangle", "PluginLoader", "loadPlugin:".concat(String.valueOf(str)));
            a(com.bytedance.pangle.c.b.g, b.a.D, plugin.mPkgName, plugin.getVersion(), -1L, (String) null);
            ZeusPluginStateListener.postStateChange(str, 8, new Object[0]);
            StringBuilder sb = new StringBuilder();
            boolean zA = a(str, plugin, sb);
            aVarA.a("loadPluginInternal:".concat(String.valueOf(zA)));
            if (zA) {
                plugin.setLifeCycle(3);
                a(com.bytedance.pangle.c.b.h, b.a.E, plugin.mPkgName, plugin.getVersion(), aVarA.a(), sb.toString());
                ZeusPluginStateListener.postStateChange(str, 9, new Object[0]);
                jVar.a(2100, 0, plugin.mPkgName, plugin.getVersion(), null);
            } else {
                sb.append("plugin:");
                sb.append(plugin.mPkgName);
                sb.append(" versionCode:");
                sb.append(plugin.getVersion());
                sb.append("load failed;");
                a(com.bytedance.pangle.c.b.h, b.a.F, plugin.mPkgName, plugin.getVersion(), -1L, sb.toString());
                ZeusPluginStateListener.postStateChange(str, 10, new Object[0]);
                jVar.a(2100, -1, plugin.mPkgName, plugin.getVersion(), null);
            }
            ZeusLogger.i("Zeus/load_pangle", "PluginLoader loadFinished, ".concat(String.valueOf(plugin)));
            if (!plugin.isLoaded()) {
                return false;
            }
            ZeusLogger.d("Zeus/load_pangle", "PluginLoader postResult, LOADED " + plugin.mPkgName);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Plugin plugin, String str) {
        String strRelease;
        JSONObject jSONObjectOptJSONObject;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("mapping");
            HashMap map = new HashMap();
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject2, next));
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("forceMappings");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    int iOptInt = jSONObject2.optInt("minApi", 0);
                    int iOptInt2 = jSONObject2.optInt("maxApi", UserPublishActiveness.INVALID_VALUE);
                    int apiVersionCode = plugin.getApiVersionCode();
                    if (apiVersionCode <= iOptInt2 && apiVersionCode >= iOptInt && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("mapping")) != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            map.put(next2, JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, next2));
                        }
                    }
                }
            }
            for (Object obj : map.keySet()) {
                String str2 = (String) map.get(obj);
                String str3 = plugin.mPkgName;
                StringBuilder sb = StringBuilderCache.get();
                if (str2 != null && str2.contains(".")) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(plugin.mPkgName);
                    sb2.append(".");
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                sb.append((String) map.get(obj));
                ComponentManager.registerActivity(str3, StringBuilderCache.release(sb), obj);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v4 */
    private boolean a(final String str, final Plugin plugin, final StringBuilder sb) {
        boolean zA;
        int i;
        final PackageInfo[] packageInfoArr;
        char c;
        boolean z;
        try {
            if (plugin == null) {
                sb.append("loadPluginInternal, plugin == null;");
                ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPluginInternal, plugin[" + str + "] not exist !!!");
                return false;
            }
            try {
                if (!plugin.isInstalled()) {
                    sb.append("loadPluginInternal, !plugin.isInstalled();");
                    ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPluginInternal, plugin[" + str + "] not installed !!!");
                    return false;
                }
                final String strB = com.bytedance.pangle.d.c.b(plugin.mPkgName, plugin.getVersion());
                if (!new File(strB).exists()) {
                    sb.append("loadPluginInternal, sourceApk not exist;");
                    ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPluginInternal, plugin[" + str + "] file not exist !!!");
                    return false;
                }
                if (!i.b() && !i.f() && !i.k()) {
                    if ((l.a().b(plugin.mPkgName, plugin.getVersion()) & 1) != 0) {
                        boolean zA2 = com.bytedance.pangle.d.d.a(Zeus.getAppApplication());
                        boolean z2 = l.a().a.getBoolean("dex_opt_state_" + plugin.mPkgName + "_" + plugin.getVersion(), false);
                        if (zA2 && z2) {
                            if (!l.a().a.getBoolean("dex_remove_state_" + plugin.mPkgName + "_" + plugin.getVersion(), false)) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                i = 1;
                                zA = com.bytedance.pangle.util.b.b.a(strB, true, false, plugin.mPkgName, plugin.getVersion(), 2);
                                sb.append("removeEntry cost:");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb.append(";");
                                l.a().c(plugin.mPkgName, plugin.getVersion(), true);
                            } else {
                                z = true;
                                sb.append("removeEntry skip 3;");
                            }
                        } else {
                            z = true;
                            sb.append("removeEntry skip 4 ");
                            sb.append(zA2);
                            sb.append(" ");
                            sb.append(z2);
                            sb.append(";");
                        }
                        zA = false;
                        i = z;
                    } else {
                        sb.append("removeEntry skip 2;");
                        zA = false;
                        i = 1;
                    }
                } else {
                    i = 1;
                    sb.append("removeEntry skip 1;");
                    zA = false;
                }
                try {
                    final File file = new File(com.bytedance.pangle.d.c.d(plugin.mPkgName, plugin.getVersion()));
                    File file2 = new File(com.bytedance.pangle.d.c.c(plugin.mPkgName, plugin.getVersion()));
                    if (i.e()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(file2);
                        sb2.append(File.separator);
                        sb2.append(com.bytedance.pangle.e.b.a(strB));
                        String strRelease = StringBuilderCache.release(sb2);
                        String[] strArr = new String[i];
                        strArr[0] = strRelease;
                        if (!com.bytedance.pangle.e.b.a(strArr)) {
                            file2 = null;
                        }
                    }
                    if (file2 != null && !file2.exists()) {
                        file2.mkdirs();
                    }
                    PackageInfo[] packageInfoArr2 = new PackageInfo[i];
                    if (i.k()) {
                        a.InterfaceC0111a[] interfaceC0111aArr = new a.InterfaceC0111a[2];
                        final File file3 = file2;
                        interfaceC0111aArr[0] = new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.c.1
                            @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                            public final void a() {
                                c.this.a(plugin, strB, file, file3, sb);
                            }
                        };
                        packageInfoArr = packageInfoArr2;
                        interfaceC0111aArr[i] = new a.InterfaceC0111a() { // from class: com.bytedance.pangle.plugin.c.2
                            @Override // com.bytedance.pangle.a.a.InterfaceC0111a
                            public final void a() {
                                packageInfoArr[0] = c.this.a(str, plugin, sb, strB, file);
                            }
                        };
                        com.bytedance.pangle.a.a.a(interfaceC0111aArr);
                        c = 0;
                    } else {
                        packageInfoArr = packageInfoArr2;
                        a(plugin, strB, file, file2, sb);
                        c = 0;
                        packageInfoArr[0] = a(str, plugin, sb, strB, file);
                    }
                    a(plugin, sb, packageInfoArr[c]);
                    return i;
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.pan24.plu.c", "a", "java/lang/Throwable", ProfileManager.VERSION);
                    sb.append("loadPluginInternal ");
                    sb.append(th.getMessage());
                    sb.append(";");
                    ZeusLogger.w("Zeus/load_pangle", "PluginLoader loadPluginInternal, plugin[" + str + "] ", th);
                    if (zA) {
                        l.a().a(str, plugin.getVersion(), TrackLoadSettingsAtom.TYPE);
                        if (l.a().b(str, plugin.getVersion(), TrackLoadSettingsAtom.TYPE) > 3) {
                            Zeus.unInstallPlugin(str);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                zA = false;
            }
        } catch (Throwable th3) {
            th = th3;
            zA = false;
        }
    }

    public static void a(Plugin plugin, StringBuilder sb, PackageInfo packageInfo) {
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo : activityInfoArr) {
                if (!TextUtils.isEmpty(activityInfo.processName) && activityInfo.processName.contains(Constants.COLON_SEPARATOR)) {
                    activityInfo.processName = activityInfo.processName.split(Constants.COLON_SEPARATOR)[1];
                } else {
                    activityInfo.processName = "main";
                }
                plugin.pluginActivities.put(activityInfo.name, activityInfo);
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (!TextUtils.isEmpty(serviceInfo.processName) && serviceInfo.processName.contains(Constants.COLON_SEPARATOR)) {
                    serviceInfo.processName = serviceInfo.processName.split(Constants.COLON_SEPARATOR)[1];
                } else {
                    serviceInfo.processName = "main";
                }
                plugin.pluginServices.put(serviceInfo.name, serviceInfo);
            }
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
        if (activityInfoArr2 != null) {
            for (ActivityInfo activityInfo2 : activityInfoArr2) {
                if (!TextUtils.isEmpty(activityInfo2.processName) && activityInfo2.processName.contains(Constants.COLON_SEPARATOR)) {
                    activityInfo2.processName = activityInfo2.processName.split(Constants.COLON_SEPARATOR)[1];
                } else {
                    activityInfo2.processName = "main";
                }
                plugin.pluginReceiver.put(activityInfo2.name, activityInfo2);
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null) {
            for (ProviderInfo providerInfo : providerInfoArr) {
                if (!TextUtils.isEmpty(providerInfo.processName) && providerInfo.processName.contains(Constants.COLON_SEPARATOR)) {
                    providerInfo.processName = providerInfo.processName.split(Constants.COLON_SEPARATOR)[1];
                } else {
                    providerInfo.processName = "main";
                }
                plugin.pluginProvider.put(providerInfo.name, providerInfo);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, ProviderInfo> map = plugin.pluginProvider;
        if (map != null && map.size() > 0) {
            ContentProviderManager.getInstance().installContentProviders(plugin.pluginProvider.values(), plugin);
        }
        sb.append("installProvider cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(";");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!TextUtils.isEmpty(packageInfo.applicationInfo.className)) {
            ZeusApplication zeusApplication = (ZeusApplication) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(plugin.mClassLoader, packageInfo.applicationInfo.className).newInstance();
            plugin.mApplication = zeusApplication;
            zeusApplication.attach(plugin, Zeus.getAppApplication());
        }
        sb.append("makeApplication cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb.append(";");
    }

    public static void a(String str, int i, String str2, int i2, long j, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.bytedance.pangle.log.b.a(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.bytedance.pangle.log.b.a(str2));
            jSONObject.putOpt("version_code", com.bytedance.pangle.log.b.a(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.bytedance.pangle.log.b.b(Long.valueOf(j))));
            jSONObject2.putOpt("message", com.bytedance.pangle.log.b.a(str3));
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        com.bytedance.pangle.c.b.a().a(str, jSONObject, jSONObject3, jSONObject2);
    }
}

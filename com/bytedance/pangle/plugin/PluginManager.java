package com.bytedance.pangle.plugin;

import O.O;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.d.e;
import com.bytedance.pangle.i;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.l;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PluginManager {
    public static volatile PluginManager sInstance;
    public volatile boolean hasInstallFromDownloadDir;
    public ExecutorService mInstallThreadPool;
    public volatile boolean mIsParsePluginConfig;
    public volatile Map<String, Plugin> mPlugins = new ConcurrentHashMap();
    public final c pluginLoader = new c();

    public static PluginManager getInstance() {
        if (sInstance == null) {
            synchronized (PluginManager.class) {
                if (sInstance == null) {
                    sInstance = new PluginManager();
                }
            }
        }
        return sInstance;
    }

    public ExecutorService getInstallThreadPool() {
        if (this.mInstallThreadPool == null) {
            this.mInstallThreadPool = e.a(GlobalParam.getInstance().getInstallThreads());
        }
        return this.mInstallThreadPool;
    }

    public synchronized void installFromDownloadDir() {
        if (this.hasInstallFromDownloadDir) {
            ZeusLogger.w("Zeus/init_pangle", "PluginManager zeus has been installFromDownloadDir!");
            return;
        }
        if (com.bytedance.pangle.d.d.a(Zeus.getAppApplication())) {
            e.a(new d());
        }
        this.hasInstallFromDownloadDir = true;
    }

    private synchronized void parsePluginConfig() {
        if (this.mIsParsePluginConfig) {
            return;
        }
        ZeusLogger.v("Zeus/init_pangle", "PluginManager parsePluginsJson");
        ArrayList arrayList = new ArrayList();
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Zeus.getAppApplication().getPackageManager(), Zeus.getAppApplication().getPackageName(), 128).applicationInfo.metaData;
            for (String str : bundle.keySet()) {
                String str2 = i.e;
                if (str2.startsWith("PANGLE_")) {
                    if (str.startsWith(str2) || str.startsWith("ZEUS_PLUGIN_")) {
                        arrayList.add(bundle.getString(str));
                    }
                } else if (str.startsWith(str2)) {
                    arrayList.add(bundle.getString(str));
                }
            }
            try {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    try {
                        Plugin plugin = new Plugin(new JSONObject(str3));
                        concurrentHashMap.put(plugin.mPkgName, plugin);
                        ZeusLogger.i("Zeus/init_pangle", O.C("PluginManagerparsePluginsJson. find ", plugin.mPkgName));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pan24.plu.PluginManager", "parsePluginConfig", "org/json/JSONException", ProfileManager.VERSION);
                        ZeusLogger.errReport("Zeus/init_pangle", O.C("PluginManager parsePluginsJson failed. ", str3.trim()), e);
                    }
                }
                this.mPlugins = concurrentHashMap;
                ZeusLogger.i("Zeus/init_pangle", "PluginManager parsePluginsJson success");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.pan24.plu.PluginManager", "parsePluginConfig", "java/lang/Exception", ProfileManager.VERSION);
                ZeusLogger.errReport("Zeus/init_pangle", "PluginManager parsePluginsJson failed.", e2);
            }
            this.mIsParsePluginConfig = true;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.pan24.plu.PluginManager", "parsePluginConfig", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/init_pangle", "PluginManager parsePluginsJson failed.", e3);
        }
    }

    public Plugin getPlugin(String str) {
        return getPlugin(str, true);
    }

    public boolean loadPlugin(String str) {
        return this.pluginLoader.a(str);
    }

    public boolean isLoaded(String str) {
        Plugin plugin = getPlugin(str);
        if (plugin != null && plugin.isLoaded()) {
            return true;
        }
        return false;
    }

    private void ensurePluginFileExist(Plugin plugin) {
        if (plugin != null && plugin.isInstalled() && !new File(com.bytedance.pangle.d.c.b(plugin.mPkgName, plugin.getVersion())).exists()) {
            unInstallPackage(plugin.mPkgName);
        }
    }

    public boolean checkPluginInstalled(String str) {
        boolean z;
        Plugin plugin = getPlugin(str);
        ensurePluginFileExist(plugin);
        if (plugin != null && plugin.isInstalled()) {
            z = true;
        } else {
            z = false;
        }
        ZeusLogger.d("Zeus/ppm_pangle", "PluginManager checkPluginInstalled, " + str + " = " + z);
        return z;
    }

    public void unInstallPackage(String str) {
        ZeusLogger.d("Zeus/ppm_pangle", "PluginManager unInstallPackage, ".concat(String.valueOf(str)));
        if (getPlugin(str) != null) {
            SharedPreferences.Editor editorEdit = l.a().a.edit();
            editorEdit.putBoolean("UNINSTALL__".concat(String.valueOf(str)), true);
            editorEdit.apply();
            ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils markUnInstallFlag packageName=".concat(String.valueOf(str)));
        }
    }

    public boolean syncInstall(String str, File file) {
        ZeusLogger.i("Zeus/install_pangle", "PluginManager syncInstall, file=".concat(String.valueOf(file)));
        return new a(str, file).a();
    }

    public void asyncInstall(String str, File file) {
        if (file != null) {
            getInstallThreadPool().execute(new a(str, file));
            ZeusLogger.i("Zeus/install_pangle", "PluginManager asyncInstall, file=".concat(String.valueOf(file)));
        } else {
            ZeusPluginStateListener.postStateChange(str, 7, "asyncInstall apk is null !");
            ZeusLogger.w("Zeus/install_pangle", "PluginManager asyncInstall apk is null !");
        }
    }

    public Plugin getPlugin(String str, boolean z) {
        if (!Zeus.hasInit() && com.bytedance.pangle.util.b.a()) {
            throw new RuntimeException("Please init Zeus first!");
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!this.mIsParsePluginConfig) {
            parsePluginConfig();
        }
        Plugin plugin = this.mPlugins.get(str);
        if (z && plugin != null) {
            plugin.init();
        }
        return plugin;
    }

    public void tryOfflineInternalPlugin(String str, int i) {
        Plugin plugin = getPlugin(str);
        if (plugin != null && plugin.getInternalVersionCode() == i) {
            ZeusLogger.d("Zeus/ppm_pangle", "PluginManager offlineInternalPlugin, pkgName:" + str + " pluginVer:" + i + " apiVer:" + plugin.getApiVersionCode());
            l lVarA = l.a();
            int apiVersionCode = plugin.getApiVersionCode();
            SharedPreferences.Editor editorEdit = lVarA.a.edit();
            editorEdit.putInt("OFFLINE_INTERNAL_".concat(String.valueOf(str)), apiVersionCode);
            editorEdit.apply();
        }
    }

    public void setAllowDownloadPlugin(String str, int i, boolean z) {
        ZeusLogger.d("Zeus/ppm_pangle", "PluginManager setAllowDownloadPlugin, " + str + " " + i + " " + z);
        if (getPlugin(str) != null) {
            boolean z2 = !z;
            SharedPreferences.Editor editorEdit = l.a().a.edit();
            String str2 = "DISABLE_DOWNLOAD_" + str + "_" + i;
            if (z2) {
                editorEdit.putInt(str2, 0);
            } else {
                editorEdit.remove(str2);
            }
            editorEdit.apply();
            ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils markAllowDownloadFlag packageName=" + str + " version=" + i + " disable=" + z2);
        }
    }
}

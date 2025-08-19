package com.bytedance.pangle;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.apm.ApmUtils;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
public class Zeus {
    public static Application sApplication;
    public static final HashMap<String, ProviderInfo> serverManagerHashMap = new HashMap<>();
    public static final Object wait = new Object();
    public static volatile boolean onPrivacyAgreed = false;

    public static HashMap<String, ProviderInfo> getServerManagerHashMap() {
        return serverManagerHashMap;
    }

    public static void triggerBgDexOpt() {
        com.bytedance.pangle.e.f.a();
    }

    public static String getHostAbi() {
        return com.bytedance.pangle.d.b.a();
    }

    public static int getHostAbiBit() {
        return com.bytedance.pangle.d.b.b();
    }

    public static boolean hasInit() {
        return j.a().a;
    }

    public static Application getAppApplication() {
        if (sApplication == null) {
            c.a();
            try {
                sApplication = (Application) MethodUtils.invokeMethod(com.bytedance.pangle.d.a.a(), "getApplication", new Object[0]);
            } catch (Throwable unused) {
            }
        }
        return sApplication;
    }

    public static String getZeusDid() {
        String did = GlobalParam.getInstance().getDid();
        if (!TextUtils.isEmpty(did)) {
            return did;
        }
        return ApmUtils.getApmInstance().getDid();
    }

    public static void installFromDownloadDir() {
        if (com.bytedance.pangle.d.d.a(getAppApplication())) {
            PluginManager.getInstance().installFromDownloadDir();
        }
    }

    public static synchronized void onPrivacyAgreed() {
        if (onPrivacyAgreed) {
            return;
        }
        ApmUtils.getApmInstance().init();
        onPrivacyAgreed = true;
    }

    public static void hookHuaWeiVerifier(Application application) {
        com.bytedance.pangle.receiver.b.a(application);
    }

    public static void setSpName(String str) {
        com.bytedance.pangle.e.b.a = str;
    }

    public static void fetchPlugin(String str) {
        fetchPlugin(str, false);
    }

    public static Plugin getPlugin(String str) {
        return getPlugin(str, true);
    }

    public static void unInstallPlugin(String str) {
        PluginManager.getInstance().unInstallPackage(str);
    }

    public static boolean isPluginLoaded(String str) {
        return PluginManager.getInstance().isLoaded(str);
    }

    public static boolean loadPlugin(String str) {
        return PluginManager.getInstance().loadPlugin(str);
    }

    public static void registerPluginStateListener(ZeusPluginStateListener zeusPluginStateListener) {
        j.a().b.add(zeusPluginStateListener);
    }

    public static void unregisterPluginStateListener(ZeusPluginStateListener zeusPluginStateListener) {
        List<ZeusPluginStateListener> list = j.a().b;
        if (list != null) {
            list.remove(zeusPluginStateListener);
        }
    }

    public static void addPluginEventCallback(ZeusPluginEventCallback zeusPluginEventCallback) {
        j jVarA = j.a();
        if (zeusPluginEventCallback != null) {
            synchronized (jVarA.c) {
                jVarA.c.add(zeusPluginEventCallback);
            }
        }
    }

    public static int getMaxInstallVer(String str) {
        if (com.bytedance.pangle.d.d.a(getAppApplication())) {
            return getPlugin(str).getInstalledMaxVer();
        }
        return -1;
    }

    public static boolean isPluginInstalled(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        if (plugin != null && plugin.isInstalled()) {
            return true;
        }
        return false;
    }

    public static void removePluginEventCallback(ZeusPluginEventCallback zeusPluginEventCallback) {
        j jVarA = j.a();
        if (zeusPluginEventCallback != null) {
            synchronized (jVarA.c) {
                jVarA.c.remove(zeusPluginEventCallback);
            }
        }
    }

    public static void setAppContext(Application application) {
        if (application != null && TextUtils.equals(application.getClass().getSimpleName(), "PluginApplicationWrapper")) {
            try {
                sApplication = (Application) FieldUtils.readField(application, "mOriginApplication");
                return;
            } catch (Throwable unused) {
            }
        }
        sApplication = application;
    }

    public static int getInstalledPluginVersion(String str) {
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        if (plugin == null) {
            return -1;
        }
        int version = plugin.getVersion();
        ZeusLogger.d("Zeus/download_pangle", " getInstalledPluginVersion, " + str + " = " + version);
        return version;
    }

    public static boolean waitInit(int i) {
        if (j.a().a) {
            return true;
        }
        Object obj = wait;
        synchronized (obj) {
            if (!j.a().a) {
                try {
                    if (i == -1) {
                        obj.wait();
                    } else {
                        obj.wait(i);
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
        return j.a().a;
    }

    public static Plugin getPlugin(String str, boolean z) {
        return PluginManager.getInstance().getPlugin(str, z);
    }

    public static void init(Application application, boolean z) {
        j.a().a(application, z);
        Object obj = wait;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static void addExternalAssetsForPlugin(String str, String str2) {
        Plugin plugin;
        Resources resources;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (plugin = getPlugin(str)) != null && (resources = plugin.mResources) != null) {
            new com.bytedance.pangle.res.a().a(resources.getAssets(), str2, false);
        }
    }

    public static boolean syncInstallPlugin(String str, String str2) {
        d dVarA = com.bytedance.pangle.servermanager.b.a();
        if (dVarA != null) {
            try {
                return dVarA.a(str, str2);
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.pan24.Zeus", "syncInstallPlugin", "android/os/RemoteException", ProfileManager.VERSION);
                ZeusLogger.w("Zeus/install_pangle", "syncInstallPlugin error.", e);
                return false;
            }
        }
        return false;
    }

    public static void fetchPlugin(final String str, boolean z) {
        com.bytedance.pangle.download.a aVarA = com.bytedance.pangle.download.a.a();
        if (com.bytedance.pangle.d.d.a(getAppApplication())) {
            if (GlobalParam.getInstance().autoFetch()) {
                final com.bytedance.pangle.download.b bVarA = com.bytedance.pangle.download.b.a();
                Runnable runnable = bVarA.c.get(str);
                if (runnable != null) {
                    QmiHandler.removeCallbacks2(bVarA.b, runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: com.bytedance.pangle.download.b.1
                    public CallbackRunnable _d_p;

                    /* renamed from: com_bytedance_pangle_download_b$1_-1942220766_android_app_ActivityManager_getRunningTasks, reason: not valid java name */
                    public static List m617x64307f4(ActivityManager activityManager, int i) {
                        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
                            return activityManager.getRunningTasks(i);
                        }
                        Object[] objArr = {Integer.valueOf(i)};
                        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
                            return activityManager.getRunningTasks(i);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
                        extraInfo.setHashTokenValue(-1942220766);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
                        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(i);
                    }

                    /* renamed from: com_bytedance_pangle_download_b$1_-1942220766_android_content_ComponentName_getPackageName, reason: not valid java name */
                    public static String m618xaeb1af4a(ComponentName componentName) {
                        if (HeliosOptimize.shouldSkip(101322, componentName)) {
                            return componentName.getPackageName();
                        }
                        Object[] objArr = new Object[0];
                        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
                            return componentName.getPackageName();
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                        extraInfo.setHashTokenValue(-1942220766);
                        extraInfo.psm = 1;
                        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return (String) resultPreInvoke.getReturnValue();
                        }
                        String packageName = componentName.getPackageName();
                        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
                        return packageName;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        List listM617x64307f4;
                        ComponentName componentName;
                        Application appApplication = Zeus.getAppApplication();
                        String packageName = appApplication.getPackageName();
                        if (!TextUtils.isEmpty(packageName) && (listM617x64307f4 = m617x64307f4((ActivityManager) appApplication.getSystemService("activity"), 1)) != null && !listM617x64307f4.isEmpty() && (componentName = ((ActivityManager.RunningTaskInfo) listM617x64307f4.get(0)).topActivity) != null && packageName.equals(m618xaeb1af4a(componentName))) {
                            b.this.b.postDelayed(this, 1800000L);
                        }
                    }
                };
                bVarA.c.put(str, runnable2);
                bVarA.b.postDelayed(runnable2, 1800000L);
                com.bytedance.pangle.download.b.a();
                if (!aVarA.a.contains(str)) {
                    aVarA.a.add(str);
                    return;
                }
                return;
            }
            com.bytedance.pangle.download.b.a();
        }
    }

    public static void setAllowDownloadPlugin(String str, int i, boolean z) {
        PluginManager.getInstance().setAllowDownloadPlugin(str, i, z);
    }
}

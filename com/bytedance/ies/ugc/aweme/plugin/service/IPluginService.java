package com.bytedance.ies.ugc.aweme.plugin.service;

import X.C1281390jLC;
import X.C2219421Bmz;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import java.util.List;

/* loaded from: classes47.dex */
public interface IPluginService {
    boolean checkInitialized(boolean z);

    boolean checkPluginInstalled(String str);

    boolean checkPluginInstalledV2(String str);

    boolean checkPluginLoaded(String str);

    void cleanPluginStorageCache();

    Object createPluginClassLoader(String str);

    void doOnReadyOrWaitForRelease(String str, Runnable runnable);

    Class<?> findClassInPlugin(String str, String str2);

    List<String> getAllPluginPackageNames();

    ApplicationInfo getApplicationInfo(String str, int i);

    LegoComponent getArscTask();

    ClassLoader getClassLoader(String str);

    List<String> getInstalledPackageNames();

    int getInstalledVersion(String str);

    int getInstalledVersionInCurrentProcess(String str);

    Context getMiraAppContext();

    String getNativeLibraryDir(String str, int i);

    int getPluginStatus(String str);

    long getPluginStorageCacheCleanableSize();

    ProgressDialog getProgressDialog(Context context, int i);

    Resources getRealResources(Resources resources);

    ActivityInfo getTargetActivityInfo(Intent intent);

    Intent getTargetIntent(Intent intent);

    boolean hasNewPlugin(String str);

    void install(C2219421Bmz c2219421Bmz);

    void installMultiDex(Context context);

    boolean isDyMiraClassLoader(ClassLoader classLoader);

    boolean isInternalPlugin(String str);

    boolean isMiraClassLoader(ClassLoader classLoader);

    boolean isMiraResources(Resources resources);

    boolean linkNSForLive();

    boolean load(String str);

    boolean loadLibrary(String str, String str2);

    boolean needUpgradePlugin(String str);

    void preload(String str);

    void reportPluginDialog(String str, String str2, int i);

    void reportPluginsEnter(String[] strArr, C1281390jLC c1281390jLC, boolean z);

    void reportPluginsEvent(String[] strArr, C1281390jLC c1281390jLC, int i, Boolean bool);

    void reportPluginsTrigger(String[] strArr, C1281390jLC c1281390jLC);

    void supportAssetManager(AssetManager assetManager);

    void uninstallAllPlugin(boolean z);

    void uninstallPlugin(String str, boolean z);

    boolean updatePluginResource(Activity activity, boolean z, AssetManager assetManager);

    Resources wrapperWithMira(Resources resources);
}

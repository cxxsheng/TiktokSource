package com.ss.android.ugc.aweme.plugin;

import X.C01RL;
import X.C1281390jLC;
import X.C21734919v6;
import X.C2219421Bmz;
import X.C2319651FkG;
import X.C2319861Fkb;
import X.C457880Hqh;
import X.C458010Hqu;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.mira.Mira;
import com.bytedance.mira.hook.delegate.DyMiraClassLoader;
import com.bytedance.mira.hook.delegate.MiraClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.arsc.ArscCompressValidateTask;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginProgressDialog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class OldPluginService implements IPluginService {
    public static OldPluginService createNewServiceImplInstanceForSPI() {
        return new OldPluginService();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Context getMiraAppContext() {
        return Mira.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void cleanPluginStorageCache() {
        C2319861Fkb.LIZIZ().cleanPluginStorageCache();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public List<String> getAllPluginPackageNames() {
        return C2319861Fkb.LIZIZ().getAllPluginPackageNames();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public LegoComponent getArscTask() {
        if (C21734919v6.LIZ().LIZIZ) {
            return new ArscCompressValidateTask();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public List<String> getInstalledPackageNames() {
        return C2319861Fkb.LIZIZ().getInstalledPackageNames();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public long getPluginStorageCacheCleanableSize() {
        return C2319861Fkb.LIZIZ().getPluginStorageCacheCleanableSize();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean linkNSForLive() {
        return C2319861Fkb.LIZIZ().linkNSForLive();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean isDyMiraClassLoader(ClassLoader classLoader) {
        return classLoader instanceof DyMiraClassLoader;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean isMiraResources(Resources resources) {
        return resources instanceof MiraResourcesWrapper;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void install(C2219421Bmz c2219421Bmz) {
        C2319861Fkb.LIZIZ().install(c2219421Bmz);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void installMultiDex(Context context) {
        C2319861Fkb.LIZIZ().installMultiDex(context);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void preload(String str) {
        C2319861Fkb.LIZIZ().preload(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void supportAssetManager(AssetManager assetManager) {
        C2319861Fkb.LIZIZ().supportAssetManager(assetManager);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void uninstallAllPlugin(boolean z) {
        C2319861Fkb.LIZIZ().uninstallAllPlugin(z);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Resources wrapperWithMira(Resources resources) {
        return new MiraResourcesWrapper(resources);
    }

    public static IPluginService createIPluginServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginService.class, z);
        if (serviceFromMap != null) {
            return (IPluginService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginInstalledV2(String str) {
        if (!C2319651FkG.LJ(str) && !C457880Hqh.LIZ(str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginLoaded(String str) {
        return C2319861Fkb.LIZIZ().checkPluginLoaded(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Object createPluginClassLoader(String str) {
        return C2319861Fkb.LIZIZ().createPluginClassLoader(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ClassLoader getClassLoader(String str) {
        return C2319861Fkb.LIZJ().getClassLoader(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public int getInstalledVersion(String str) {
        return C2319861Fkb.LIZIZ().getInstalledVersion(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public int getInstalledVersionInCurrentProcess(String str) {
        return C2319861Fkb.LIZIZ().getInstalledVersionInCurrentProcess(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Resources getRealResources(Resources resources) {
        return C2319861Fkb.LIZJ().getRealResources(resources);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ActivityInfo getTargetActivityInfo(Intent intent) {
        return C2319861Fkb.LIZIZ().getTargetActivityInfo(intent);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Intent getTargetIntent(Intent intent) {
        return C2319861Fkb.LIZIZ().getTargetIntent(intent);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean hasNewPlugin(String str) {
        return C2319861Fkb.LIZIZ().hasNewPlugin(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean isInternalPlugin(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return C458010Hqu.LIZIZ().LJ(pkgName);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean isMiraClassLoader(ClassLoader classLoader) {
        if (!(classLoader instanceof DyMiraClassLoader) && !(classLoader instanceof MiraClassLoader)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean load(String str) {
        return C2319861Fkb.LIZIZ().load(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean needUpgradePlugin(String str) {
        return C2319861Fkb.LIZIZ().needUpgradePlugin(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkInitialized(boolean z) {
        if (z) {
            C2319861Fkb.LIZ();
            return true;
        }
        return C2319861Fkb.LIZJ().checkInitialized(false);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginInstalled(String str) {
        if (C01RL.LIZ()) {
            return C2319861Fkb.LIZJ().checkPluginInstalled(str);
        }
        return C2319861Fkb.LIZIZ().checkPluginInstalled(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public int getPluginStatus(String str) {
        try {
            return C457880Hqh.LJI().getPluginStatus(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getPluginStatus failed.", e);
            return 0;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void doOnReadyOrWaitForRelease(String str, Runnable runnable) {
        C2319861Fkb.LIZJ().doOnReadyOrWaitForRelease(str, runnable);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ApplicationInfo getApplicationInfo(String str, int i) {
        return C457880Hqh.LJ(str, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ProgressDialog getProgressDialog(Context context, int i) {
        return new PluginProgressDialog(context, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsTrigger(String[] strArr, C1281390jLC c1281390jLC) {
        C2319861Fkb.LIZIZ().reportPluginsTrigger(strArr, c1281390jLC);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void uninstallPlugin(String str, boolean z) {
        C2319861Fkb.LIZIZ().uninstallPlugin(str, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Class<?> findClassInPlugin(String str, String str2) {
        return C2319861Fkb.LIZJ().findClassInPlugin(str, str2);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public String getNativeLibraryDir(String str, int i) {
        return C2319861Fkb.LIZIZ().getNativeLibraryDir(str, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean loadLibrary(String str, String str2) {
        return C2319861Fkb.LIZIZ().loadLibrary(str, str2);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginDialog(String str, String str2, int i) {
        C2319861Fkb.LIZIZ().reportPluginDialog(str, str2, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsEnter(String[] strArr, C1281390jLC c1281390jLC, boolean z) {
        C2319861Fkb.LIZIZ().reportPluginsEnter(strArr, c1281390jLC, z);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean updatePluginResource(Activity activity, boolean z, AssetManager assetManager) {
        return C2319861Fkb.LIZJ().updatePluginResource(activity, z, assetManager);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsEvent(String[] strArr, C1281390jLC c1281390jLC, int i, Boolean bool) {
        C2319861Fkb.LIZIZ().reportPluginsEvent(strArr, c1281390jLC, i, bool);
    }
}

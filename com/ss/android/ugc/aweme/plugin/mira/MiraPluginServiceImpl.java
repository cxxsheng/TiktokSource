package com.ss.android.ugc.aweme.plugin.mira;

import X.C0VO9;
import X.C1281380jLB;
import X.C1281390jLC;
import X.C21734919v6;
import X.C2219421Bmz;
import X.C2319491Fk0;
import X.C2319531Fk4;
import X.C2319651FkG;
import X.C2319721FkN;
import X.C2319841FkZ;
import X.C2320101Fkz;
import X.C2320111Fl0;
import X.C457750HqU;
import X.C457880Hqh;
import X.C458010Hqu;
import X.C458640Hrv;
import X.C458920HsN;
import X.C459900Htx;
import X.InterfaceC1301440jrX;
import X.InterfaceC1301460jrZ;
import X.InterfaceC2319181FjV;
import X.InterfaceC789150Uqk;
import Y.ACallableS7S1000000_19;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.plugin.core.res.MiraResourcesWrapper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.core.res.AssetManagerProcessor;
import com.bytedance.mira.hook.delegate.DyMiraClassLoader;
import com.bytedance.mira.hook.delegate.MiraClassLoader;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.multidex.PluginMultiDex;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.plugin.PluginLoader;
import com.bytedance.mira.plugin.linker.NSLinker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arsc.ArscCompressValidateTask;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderKeeper;
import com.ss.android.ugc.aweme.plugin.common.ui.DefaultPluginLoadUI;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginDialogBlankActivity;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginProgressDialog;
import com.ss.android.ugc.aweme.plugin.mira.MiraPluginServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class MiraPluginServiceImpl implements IPluginService {
    public static String com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1997835479);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Context getMiraAppContext() {
        return Mira.LIZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ InterfaceC2319181FjV lambda$install$3() {
        return new InterfaceC2319181FjV() { // from class: X.1FjW
            @Override // X.InterfaceC2319181FjV
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC2319181FjV
            public final void LIZIZ(int i) {
            }

            @Override // X.InterfaceC2319181FjV
            public final void LIZJ(int i, InterfaceC1301270jrG interfaceC1301270jrG) {
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public List<String> getInstalledPackageNames() {
        return Mira.getInstalledPackageNames();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public LegoComponent getArscTask() {
        if (C21734919v6.LIZ().LIZIZ) {
            return new ArscCompressValidateTask();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean linkNSForLive() {
        return NSLinker.linkNameSpace(AppContextManager.class.getClassLoader(), C458920HsN.LIZ(PluginLoader.sCachedPluginClassLoader.get("m.l.plugin.veffect_engine")), Collections.singletonList("libeffect.so"));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void cleanPluginStorageCache() {
        Iterator it = ((ArrayList) C2319651FkG.LIZIZ()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Mira.LJ(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanPluginStorageCache, plugin: ");
            sb.append(str);
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public List<String> getAllPluginPackageNames() {
        ArrayList arrayList = new ArrayList();
        List<Plugin> listLIZJ = Mira.LIZJ();
        if (listLIZJ != null) {
            Iterator<Plugin> it = listLIZJ.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public long getPluginStorageCacheCleanableSize() {
        Iterator it = ((ArrayList) C2319651FkG.LIZIZ()).iterator();
        long j = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            File file = new File(C458640Hrv.LJIIIIZZ(str));
            if (file.exists()) {
                long length = file.length();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPluginStorageCacheCleanableSize, plugin: ");
                sb.append(str);
                sb.append(", size: ");
                sb.append(length);
                sb.append(" bytes");
                C2319721FkN.LJI(StringBuilderCache.release(sb), false);
                j += length;
            }
        }
        return j;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void installMultiDex(Context context) {
        PluginMultiDex.install(context);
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
    public boolean checkInitialized(boolean z) {
        return C2319841FkZ.LJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginInstalled(String str) {
        return C2319651FkG.LIZLLL(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginLoaded(String str) {
        return C2319651FkG.LJFF(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public int getInstalledVersion(String str) {
        return C457880Hqh.LJFF(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean hasNewPlugin(String str) {
        return C2320101Fkz.LIZ(8, str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean needUpgradePlugin(String str) {
        return C2319651FkG.LJII(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Resources wrapperWithMira(Resources resources) {
        return new MiraResourcesWrapper(resources);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doPluginCheckBackground, reason: merged with bridge method [inline-methods] */
    public void lambda$install$4(C2219421Bmz c2219421Bmz) {
        ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS386S0100000_50(c2219421Bmz, 6));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean checkPluginInstalledV2(String str) {
        if (!C2319651FkG.LJ(str) && !C457880Hqh.LIZ(str)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ClassLoader getClassLoader(String str) {
        if (str != null) {
            return PluginLoader.sCachedPluginClassLoader.get(str);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Resources getRealResources(Resources resources) {
        if (resources instanceof MiraResourcesWrapper) {
            return ((MiraResourcesWrapper) resources).getResources();
        }
        return resources;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ActivityInfo getTargetActivityInfo(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (ActivityInfo) intent.getParcelableExtra("target_activityinfo");
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Intent getTargetIntent(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Intent) intent.getParcelableExtra("target_intent");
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
    public int getInstalledVersionInCurrentProcess(String str) {
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ != null && pluginLIZJ.LJIILL()) {
            return pluginLIZJ.c;
        }
        return -1;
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
    public boolean load(String str) {
        if (C2319651FkG.LJ(str)) {
            return true;
        }
        boolean zLJIIIIZZ = C458010Hqu.LIZIZ().LJIIIIZZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke load() to load plugin: ");
        sb.append(str);
        sb.append(", stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        return zLJIIIIZZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void preload(String str) {
        if (C2319651FkG.LJ(str)) {
            return;
        }
        C458010Hqu.LIZIZ().LJIIIIZZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke preload() to load plugin: ");
        sb.append(str);
        sb.append(", stacktrace: ");
        sb.append(Log.getStackTraceString(new RuntimeException()));
        C2319721FkN.LJI(StringBuilderCache.release(sb), true);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void uninstallAllPlugin(boolean z) {
        List<Plugin> listLIZJ = Mira.LIZJ();
        if (listLIZJ != null) {
            Iterator<Plugin> it = listLIZJ.iterator();
            while (it.hasNext()) {
                Mira.LJ(it.next().a);
            }
        }
        if (z) {
            AhaUtil.Companion.getClass();
            C459900Htx.LIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Object createPluginClassLoader(String str) {
        if (C2319651FkG.LJ(str) || !C457880Hqh.LIZ(str)) {
            return null;
        }
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ.n < 7) {
            boolean zLJIIJJI = C457880Hqh.LJIIJJI(pluginLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resolve ");
            sb.append(zLJIIJJI);
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
        }
        ApplicationInfo applicationInfoLJ = C457880Hqh.LJ(str, 0);
        if (TextUtils.isEmpty(applicationInfoLJ.sourceDir)) {
            String strLJIIL = C458640Hrv.LJIIL(C457880Hqh.LJFF(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ)), com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ));
            applicationInfoLJ.sourceDir = strLJIIL;
            if (TextUtils.isEmpty(strLJIIL)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("launchPluginApp, pluginAppInfo.sourceDir is empty, ");
                sb2.append(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ));
                C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
                C457750HqU.LIZLLL(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ));
                return null;
            }
        }
        if (TextUtils.isEmpty(applicationInfoLJ.nativeLibraryDir)) {
            String strLJII = C458640Hrv.LJII(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ), C457880Hqh.LJFF(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ)));
            applicationInfoLJ.nativeLibraryDir = strLJII;
            if (TextUtils.isEmpty(strLJII)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("launchPluginApp, pluginAppInfo.nativeLibraryDir is empty, ");
                sb3.append(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ));
                C2319721FkN.LJI(StringBuilderCache.release(sb3), true);
                C457750HqU.LIZLLL(com_ss_android_ugc_aweme_plugin_mira_MiraPluginServiceImpl_1997835479_android_content_pm_ApplicationInfo_packageName(applicationInfoLJ));
                return null;
            }
        }
        File file = new File(new File(applicationInfoLJ.nativeLibraryDir).getParentFile(), "dalvik-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new PluginClassLoader(applicationInfoLJ.sourceDir, file.getPath(), applicationInfoLJ.nativeLibraryDir, ClassLoader.getSystemClassLoader());
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void supportAssetManager(AssetManager assetManager) {
        try {
            AssetManagerProcessor assetManagerProcessor = (AssetManagerProcessor) Reflect.on(MiraResourcesManager.LJ()).get("mAssetManagerProcessor", AssetManagerProcessor.class);
            String strLIZJ = assetManagerProcessor.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("supportAssetManager: pathStr = ");
            sb.append(strLIZJ);
            CrashlyticsWrapper.log("PluginService", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(strLIZJ)) {
                for (String str : strLIZJ.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("supportAssetManager: path = ");
                    sb2.append(str);
                    CrashlyticsWrapper.log("PluginService", StringBuilderCache.release(sb2));
                    String strReplace = str.replace("=0", "");
                    if (strReplace.endsWith(".apk")) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strReplace);
                        sb3.append("=0");
                        if (strLIZJ.contains(StringBuilderCache.release(sb3))) {
                            assetManagerProcessor.LIZLLL(assetManager, strReplace);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.mir.mir3", "supass1man", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("supportAssetManager failed:");
            sb4.append(e.getLocalizedMessage());
            CrashlyticsWrapper.log("PluginService", StringBuilderCache.release(sb4));
        }
    }

    public static void lambda$doPluginCheckBackground$5(final C2219421Bmz c2219421Bmz) throws JSONException {
        String string;
        int i;
        final Context context = c2219421Bmz.LIZ;
        final InterfaceC789150Uqk interfaceC789150Uqk = c2219421Bmz.LJII;
        final InterfaceC1301440jrX interfaceC1301440jrX = c2219421Bmz.LJIIIIZZ;
        if (context == null) {
            context = Mira.LIZ;
        }
        if (interfaceC789150Uqk == null) {
            interfaceC789150Uqk = C2320101Fkz.LIZ;
        }
        if (interfaceC1301440jrX == null) {
            interfaceC1301440jrX = C2320101Fkz.LIZIZ;
        }
        if (!C2320111Fl0.LJ().LJIIIIZZ && !C2319651FkG.LJ(c2219421Bmz.LIZIZ)) {
            if (c2219421Bmz.LIZJ && !c2219421Bmz.LIZLLL) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not already request plugin config ");
                sb.append(c2219421Bmz.LIZIZ);
                sb.append(", call fetchConfig (all) ");
                C2319721FkN.LJI(StringBuilderCache.release(sb), true);
                C2319721FkN.LJI("MiraPluginServiceImpl internalFetchPluginConfigs v2, fromRemote: false", true);
                C2319491Fk0.LIZIZ(false, true);
            } else {
                C2320101Fkz.LIZ(4, c2219421Bmz.LIZIZ);
                Iterator it = ((ArrayList) c2219421Bmz.LJIIIZ).iterator();
                while (it.hasNext()) {
                    C2320101Fkz.LIZ(4, (String) it.next());
                }
            }
        }
        final ArrayList arrayList = new ArrayList();
        if (!C2319651FkG.LIZLLL(c2219421Bmz.LIZIZ)) {
            arrayList.add(c2219421Bmz.LIZIZ);
        }
        ArrayList arrayList2 = new ArrayList();
        if (C2319651FkG.LJII(c2219421Bmz.LIZIZ)) {
            arrayList2.add(c2219421Bmz.LIZIZ);
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = ((ArrayList) c2219421Bmz.LJIIIZ).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!TextUtils.isEmpty(str)) {
                if (!C2319651FkG.LIZLLL(str) && !arrayList.contains(str)) {
                    arrayList.add(str);
                }
                if (C2319651FkG.LJII(str) && !arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
                if (sb2.length() > 0) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb2.append(str);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("plugin check, installed = ");
        sb3.append(arrayList.isEmpty());
        sb3.append(", upgradePlugin = ");
        sb3.append(arrayList2.isEmpty());
        sb3.append(", packageName = ");
        sb3.append(c2219421Bmz.LIZIZ);
        sb3.append(", dependentPlugins = ");
        if (sb2.length() == 0) {
            string = "null";
        } else {
            string = sb2.toString();
        }
        sb3.append(string);
        sb3.append(", isWithDialog = ");
        sb3.append(c2219421Bmz.LIZLLL);
        sb3.append(", isSilentInstall = ");
        sb3.append(c2219421Bmz.LIZJ);
        C2319721FkN.LJI(StringBuilderCache.release(sb3), true);
        if (arrayList.isEmpty()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onSuccess, packageName = ");
            sb4.append(c2219421Bmz.LIZIZ);
            sb4.append(", isSilent = ");
            sb4.append(c2219421Bmz.LIZJ);
            C2319721FkN.LJI(StringBuilderCache.release(sb4), true);
            interfaceC789150Uqk.onSuccessInMainThread(c2219421Bmz.LIZIZ, c2219421Bmz.LIZJ);
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                C2319531Fk4 c2319531Fk4LIZ = C2319531Fk4.LIZ();
                if (c2219421Bmz.LIZJ) {
                    i = 4;
                } else {
                    i = 8;
                }
                c2319531Fk4LIZ.getClass();
                C2319531Fk4.LJ(i, str2);
                C2319721FkN.LJIIJ(str2, "PluginCheckTrack");
            }
            C1281390jLC c1281390jLC = c2219421Bmz.LJ;
            if (c1281390jLC != null) {
                C2319721FkN.LJIIJJI(c1281390jLC.LJ, c1281390jLC, 10, null);
            }
            C0VO9.LIZJ(new Runnable() { // from class: X.1FlE
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    C2219421Bmz c2219421Bmz2 = c2219421Bmz;
                    C2320151Fl4 c2320151Fl4 = new C2320151Fl4(context2, c2219421Bmz2.LIZIZ, arrayList, c2219421Bmz2.LIZLLL, c2219421Bmz2.LIZJ, c2219421Bmz2.LJI, c2219421Bmz2.LJ, interfaceC789150Uqk, interfaceC1301440jrX);
                    if (c2320151Fl4.LIZJ) {
                        if (c2320151Fl4.LJIIJ) {
                            UIUtils.displayToast(c2320151Fl4.LIZ, R.string.__res_0x7f11683e);
                            c2320151Fl4.LIZIZ();
                            return;
                        } else {
                            PluginDialogBlankActivity.LIZ(c2320151Fl4.LIZ);
                            return;
                        }
                    }
                    if (!c2320151Fl4.LJIIJ) {
                        return;
                    }
                    c2320151Fl4.LIZIZ();
                }
            });
        }
        C0VO9.LIZ(new ARunnableS181S0200000_50(arrayList2, arrayList, 2));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void install(final C2219421Bmz c2219421Bmz) {
        String string;
        if (!c2219421Bmz.LJFF && !c2219421Bmz.LJI && c2219421Bmz.LJ == null) {
            PluginLoadTask plugin = Hive.INSTANCE.getPlugin(c2219421Bmz.LIZIZ);
            final InterfaceC789150Uqk interfaceC789150Uqk = c2219421Bmz.LJII;
            if (interfaceC789150Uqk != null) {
                plugin.addOnFail(new PluginLoadFailCallback() { // from class: X.1FlG
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final void onFail(String str, int i) {
                        MiraPluginServiceImpl.lambda$install$0(interfaceC789150Uqk, c2219421Bmz, str, i);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                    public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                        PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
                    }
                }).addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1FlI
                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
                    public final void onSuccess(String str) {
                        MiraPluginServiceImpl.lambda$install$1(interfaceC789150Uqk, c2219421Bmz, str);
                    }
                });
            }
            Iterator it = ((ArrayList) c2219421Bmz.LJIIIZ).iterator();
            while (it.hasNext()) {
                plugin.LJ((String) it.next());
            }
            final InterfaceC1301440jrX interfaceC1301440jrX = c2219421Bmz.LJIIIIZZ;
            if (interfaceC1301440jrX != null) {
                plugin.LJFF(new InterfaceC1301460jrZ() { // from class: X.1FlH
                    @Override // X.InterfaceC1301460jrZ
                    public final InterfaceC2319181FjV LIZ() {
                        return this.LIZ.lambda$install$2(c2219421Bmz, interfaceC1301440jrX);
                    }
                });
            } else if (!c2219421Bmz.LIZJ && !c2219421Bmz.LIZLLL) {
                plugin.LJFF(new InterfaceC1301460jrZ() { // from class: X.1FlK
                    @Override // X.InterfaceC1301460jrZ
                    public final InterfaceC2319181FjV LIZ() {
                        return this.LIZ.lambda$install$3();
                    }
                });
            }
            if (c2219421Bmz.LIZJ && !c2219421Bmz.LIZLLL) {
                plugin.LIZJ();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from_old_install:");
            sb.append(c2219421Bmz.LIZIZ);
            plugin.requireByUser(StringBuilderCache.release(sb));
            return;
        }
        if (C2319651FkG.LJ(c2219421Bmz.LIZIZ)) {
            return;
        }
        String str = c2219421Bmz.LIZIZ;
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : C2319651FkG.LJI(str)) {
            if (!str.equals(str2)) {
                ((ArrayList) c2219421Bmz.LJIIIZ).add(str2);
                if (sb2.length() > 0) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb2.append(str2);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start to install: ");
        sb3.append(str);
        sb3.append(", dependentPlugins: ");
        if (sb2.length() > 0) {
            string = sb2.toString();
        } else {
            string = "null";
        }
        sb3.append(string);
        sb3.append(", stacktrace: ");
        sb3.append(Log.getStackTraceString(new RuntimeException()));
        C2319721FkN.LJI(StringBuilderCache.release(sb3), true);
        if (!c2219421Bmz.LIZLLL && c2219421Bmz.LIZJ) {
            Map<String, List<Runnable>> map = PluginOrderKeeper.LIZ;
            PluginOrderKeeper.LIZIZ(c2219421Bmz.LIZIZ, new ARunnableS181S0200000_50(this, c2219421Bmz, 5));
            return;
        }
        PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
        String pName = c2219421Bmz.LIZIZ;
        pluginOrderAlgo.getClass();
        Intrinsics.checkNotNullParameter(pName, "pName");
        if (!PluginOrderAlgo.LJIIIZ.contains(pName)) {
            Task.callInBackground(new ACallableS7S1000000_19(pName, 0));
        }
        lambda$install$4(c2219421Bmz);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void doOnReadyOrWaitForRelease(String str, Runnable runnable) {
        PluginOrderKeeper.LIZIZ(str, runnable);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ApplicationInfo getApplicationInfo(String str, int i) {
        return C457880Hqh.LJ(str, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public String getNativeLibraryDir(String str, int i) {
        return C458640Hrv.LJII(str, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public ProgressDialog getProgressDialog(Context context, int i) {
        return new PluginProgressDialog(context, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsTrigger(String[] strArr, C1281390jLC c1281390jLC) throws JSONException {
        reportPluginsEvent(strArr, c1281390jLC, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC2319181FjV lambda$install$2(C2219421Bmz c2219421Bmz, final InterfaceC1301440jrX interfaceC1301440jrX) {
        if (c2219421Bmz.LIZLLL) {
            return new DefaultPluginLoadUI() { // from class: X.0jrV
                @Override // com.ss.android.ugc.aweme.plugin.common.ui.DefaultPluginLoadUI, X.InterfaceC2319181FjV
                public final void LIZIZ(int i) {
                    super.LIZIZ(i);
                    interfaceC1301440jrX.onDownloadProgressUpdate(i);
                }
            };
        }
        return new InterfaceC2319181FjV() { // from class: X.0jrY
            @Override // X.InterfaceC2319181FjV
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC2319181FjV
            public final void LIZJ(int i, InterfaceC1301270jrG interfaceC1301270jrG) {
            }

            @Override // X.InterfaceC2319181FjV
            public final void LIZIZ(int i) {
                interfaceC1301440jrX.onDownloadProgressUpdate(i);
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void uninstallPlugin(String str, boolean z) {
        Mira.LJ(str);
        if (z) {
            AhaUtil.Companion.getClass();
            C459900Htx.LIZ();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public Class<?> findClassInPlugin(String str, String str2) {
        ClassLoader classLoader = getClassLoader(str2);
        if (!(classLoader instanceof PluginClassLoader)) {
            return null;
        }
        return ((PluginClassLoader) classLoader).findClassFromCurrent(str);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean loadLibrary(String str, String str2) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.mir.mir3", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            HashMap map = new HashMap();
            try {
                map.put("library_name", str2);
                map.put(MiPushCommandMessage.KEY_REASON, th.getMessage());
                map.put("event_type", "plugin_load_library_failed");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.plu.mir.mir3", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("plugin_bug_track", map, "com.ss.android.ugc.aweme.plugin.mira.MiraPluginServiceImpl", "com.ss.android.ugc.aweme.plugin.mira.MiraPluginServiceImpl", "loadLibrary", "(Ljava/lang/String;Ljava/lang/String;)Z", "0");
            return false;
        }
    }

    public static void lambda$install$1(InterfaceC789150Uqk interfaceC789150Uqk, C2219421Bmz c2219421Bmz, String str) {
        interfaceC789150Uqk.onSuccessInMainThread(c2219421Bmz.LIZIZ, c2219421Bmz.LIZJ);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsEnter(String[] strArr, C1281390jLC c1281390jLC, boolean z) throws JSONException {
        reportPluginsEvent(strArr, c1281390jLC, 1, Boolean.valueOf(z));
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public boolean updatePluginResource(Activity activity, boolean z, AssetManager assetManager) {
        MiraResourcesManager.LJ().LJIILL(activity, z, assetManager);
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginDialog(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1281380jLB.LIZ(str, new C1281390jLC(str2, str2, str2), i, -1L);
    }

    public static void lambda$install$0(InterfaceC789150Uqk interfaceC789150Uqk, C2219421Bmz c2219421Bmz, String str, int i) {
        interfaceC789150Uqk.onFailedInMainThread(c2219421Bmz.LIZIZ, c2219421Bmz.LIZJ, i);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.service.IPluginService
    public void reportPluginsEvent(String[] strArr, C1281390jLC c1281390jLC, int i, Boolean bool) throws JSONException {
        if (strArr != null && c1281390jLC != null) {
            HashSet hashSet = new HashSet();
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.addAll(C2319651FkG.LJI(str));
                }
            }
            C2319721FkN.LJIIJJI(hashSet, c1281390jLC, i, bool);
        }
    }
}

package com.bytedance.pangle.plugin;

import O.O;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusApplication;
import com.bytedance.pangle.d.e;
import com.bytedance.pangle.i;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.k;
import com.bytedance.pangle.util.l;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class Plugin {
    public int mApiVersionCode;
    public final String mAppKey;
    public final String mAppSecretKey;
    public ZeusApplication mApplication;
    public PluginClassLoader mClassLoader;
    public PluginApplicationWrapper mHostApplication;
    public ApplicationInfo mHostApplicationInfoHookSomeField;
    public volatile boolean mInitialized;
    public String mInternalPath;
    public int mInternalVersionCode;
    public boolean mIsSupportLibIso;
    public int mMaxVersionCode;
    public int mMinVersionCode;
    public final boolean mOpenLoadClassOpt;
    public String mPackageDir;
    public String mPkgName;
    public final boolean mReInstallInternalPluginByMd5;
    public Resources mResources;
    public String mSignature;
    public final boolean mUnInstallPluginWhenHostChange;
    public final boolean mUseMemoryForActivityIntent;
    public int mVersionCode;
    public String response;
    public HashMap<String, ActivityInfo> pluginActivities = new HashMap<>();
    public HashMap<String, ServiceInfo> pluginServices = new HashMap<>();
    public HashMap<String, ActivityInfo> pluginReceiver = new HashMap<>();
    public HashMap<String, ProviderInfo> pluginProvider = new HashMap<>();
    public volatile int mLifeCycle = 1;
    public final List<String> mSharedHostSos = new ArrayList();
    public final Object installLock = new Object();
    public final Object initializeLock = new Object();

    public int getApiVersionCode() {
        return this.mApiVersionCode;
    }

    public String getInternalPath() {
        return this.mInternalPath;
    }

    public int getInternalVersionCode() {
        return this.mInternalVersionCode;
    }

    public int getLifeCycle() {
        updateInstallStateFromMainProcess();
        return this.mLifeCycle;
    }

    public int getVersion() {
        updateInstallStateFromMainProcess();
        return this.mVersionCode;
    }

    public boolean isInstalled() {
        updateInstallStateFromMainProcess();
        if (this.mLifeCycle >= 2) {
            return true;
        }
        return false;
    }

    public boolean isLoaded() {
        if (this.mLifeCycle == 3) {
            return true;
        }
        return false;
    }

    public String getNativeLibraryDir() {
        int i = this.mVersionCode;
        if (i > 0) {
            return com.bytedance.pangle.d.c.d(this.mPkgName, i);
        }
        return com.bytedance.pangle.d.c.a(this.mPkgName);
    }

    private void deleteInstalledPlugin() {
        if (TextUtils.isEmpty(this.mPackageDir)) {
            this.mPackageDir = com.bytedance.pangle.d.c.a(this.mPkgName);
        }
        new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.3
            @Override // java.io.FileFilter
            public final boolean accept(File file) throws NumberFormatException {
                if (file.getName().matches("^version-(\\d+)$")) {
                    l.a().a(Plugin.this.mPkgName, Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]), false);
                }
                return false;
            }
        });
        g.a(this.mPackageDir);
    }

    private void installInternalPlugin() {
        if (com.bytedance.pangle.d.d.a(Zeus.getAppApplication())) {
            if (this.mReInstallInternalPluginByMd5) {
                if (getVersion() > this.mInternalVersionCode) {
                    return;
                }
            } else if (getVersion() >= this.mInternalVersionCode) {
                return;
            }
            if (!TextUtils.isEmpty(this.mInternalPath)) {
                e.a(new Runnable() { // from class: com.bytedance.pangle.plugin.Plugin.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String strB = com.bytedance.pangle.d.c.b();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(Plugin.this.mPkgName);
                            sb.append(".apk");
                            File file = new File(strB, StringBuilderCache.release(sb));
                            ZeusLogger.i("Zeus/init_pangle", "Plugin copyInternalPlugin " + Plugin.this.mInternalPath + " --> " + file.getAbsolutePath());
                            g.a(Zeus.getAppApplication().getAssets().open(Plugin.this.mInternalPath), new FileOutputStream(file));
                            if (file.exists()) {
                                PluginManager.getInstance().asyncInstall(Plugin.this.mPkgName, file);
                                return;
                            }
                            ZeusLogger.w("Zeus/install_pangle", "installInternalPlugin failed. " + file.getAbsolutePath() + " is not exists.");
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.pan24.plu.Plugin$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            ZeusLogger.w("Zeus/install_pangle", "installInternalPlugin failed. " + th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public String toString() {
        return "Plugin{pkg=" + this.mPkgName + ", ver=" + this.mVersionCode + ", life=" + this.mLifeCycle + '}';
    }

    private void deleteIfNeeded() {
        if (com.bytedance.pangle.d.d.a(Zeus.getAppApplication())) {
            if (l.a().a.getBoolean("UNINSTALL__".concat(String.valueOf(this.mPkgName)), false)) {
                l lVarA = l.a();
                String str = this.mPkgName;
                SharedPreferences.Editor editorEdit = lVarA.a.edit();
                editorEdit.remove("UNINSTALL__".concat(String.valueOf(str)));
                editorEdit.apply();
                deleteInstalledPlugin();
                ZeusLogger.w("Zeus/init_pangle", O.C("Plugin deleteIfNeeded ", this.mPkgName));
            }
        }
    }

    private void updateInstallStateFromMainProcess() {
        com.bytedance.pangle.d dVarA;
        try {
            if (!com.bytedance.pangle.d.d.a(Zeus.getAppApplication()) && this.mLifeCycle < 2 && (dVarA = com.bytedance.pangle.servermanager.b.a()) != null && dVarA.a(this.mPkgName)) {
                updateToInstalled(dVarA.b(this.mPkgName));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.plu.Plugin", "updateInstallStateFromMainProcess", "java/lang/Throwable", ProfileManager.VERSION);
            Zeus.getAppApplication();
            ZeusLogger.w("Zeus/ppm_pangle", O.C("updateInstallStateFromMainProcess error. process = ", com.bytedance.pangle.d.d.a()), th);
        }
    }

    public int getInstalledMaxVer() throws NumberFormatException {
        if (TextUtils.isEmpty(this.mPackageDir)) {
            this.mPackageDir = com.bytedance.pangle.d.c.a(this.mPkgName);
        }
        File[] fileArrListFiles = new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                if (file != null && file.getName().matches("^version-(\\d+)$")) {
                    return true;
                }
                return false;
            }
        });
        int i = -1;
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                int i2 = Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
                if (i2 > i && l.a().a(this.mPkgName, i2) && new File(com.bytedance.pangle.d.c.b(this.mPkgName, i2)).exists()) {
                    i = i2;
                }
            }
        }
        ZeusLogger.i("Zeus/init_pangle", "Plugin getInstalledMaxVersion, pkg=" + this.mPkgName + ", maxVer=" + i);
        return i;
    }

    private void setupInternalPlugin() throws IOException {
        int iA;
        if (l.a().a.getInt(String.format(Locale.getDefault(), "OFFLINE_INTERNAL_%s", this.mPkgName), -1) == this.mApiVersionCode) {
            return;
        }
        if (!TextUtils.isEmpty(this.mInternalPath) && this.mInternalVersionCode != -1) {
            return;
        }
        try {
            for (String str : Zeus.getAppApplication().getAssets().list(i.d)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mPkgName);
                sb.append("_");
                if (str.startsWith(StringBuilderCache.release(sb)) && (iA = k.a(str.split("_")[1])) != -1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i.d);
                    sb2.append("/");
                    sb2.append(str);
                    this.mInternalPath = StringBuilderCache.release(sb2);
                    this.mInternalVersionCode = iA;
                    return;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.pan24.plu.Plugin", "setupInternalPlugin", "java/io/IOException", ProfileManager.VERSION);
            ZeusLogger.w("Zeus/install_pangle", "setupInternalPlugin failed.", e);
        }
    }

    public void init() {
        boolean z;
        if (this.mInitialized) {
            return;
        }
        synchronized (this.initializeLock) {
            if (this.mInitialized) {
                return;
            }
            if (com.bytedance.pangle.d.d.a(Zeus.getAppApplication())) {
                int iModifyResIfNeed = 0;
                if (!TextUtils.isEmpty(l.a().a.getString("HOST_ABI_".concat(String.valueOf(this.mPkgName)), ""))) {
                    l lVarA = l.a();
                    String str = this.mPkgName;
                    if (!TextUtils.equals(lVarA.a.getString("HOST_ABI_".concat(String.valueOf(str)), ""), Zeus.getHostAbi())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils isHostAbiUpdate HOST_ABI=" + lVarA.a.getString("HOST_ABI_".concat(String.valueOf(str)), "") + ", " + Zeus.getHostAbi() + ", result=" + z);
                } else {
                    z = false;
                }
                deleteIfNeeded();
                int installedMaxVer = getInstalledMaxVer();
                if (checkVersionValid(installedMaxVer, this.mApiVersionCode, z)) {
                    iModifyResIfNeed = modifyResIfNeed(installedMaxVer);
                    updateToInstalled(iModifyResIfNeed);
                }
                deleteOtherExpiredVer(iModifyResIfNeed);
                ZeusLogger.i("Zeus/init_pangle", "Plugin initPlugins result=".concat(String.valueOf(this)));
                l lVarA2 = l.a();
                String str2 = this.mPkgName;
                SharedPreferences.Editor editorEdit = lVarA2.a.edit();
                editorEdit.putString("ROM_LAST_".concat(String.valueOf(str2)), Build.VERSION.INCREMENTAL);
                editorEdit.apply();
                l lVarA3 = l.a();
                String str3 = this.mPkgName;
                String string = lVarA3.a.getString("HOST_ABI_".concat(String.valueOf(str3)), "");
                SharedPreferences.Editor editorEdit2 = lVarA3.a.edit();
                editorEdit2.putString("HOST_ABI_".concat(String.valueOf(str3)), Zeus.getHostAbi());
                editorEdit2.apply();
                ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils setHostAbiUpdated HOST_ABI=" + string + " --> " + Zeus.getHostAbi());
                l lVarA4 = l.a();
                String str4 = this.mPkgName;
                String strA = com.bytedance.pangle.util.b.a(Zeus.getAppApplication());
                String strB = lVarA4.b(str4);
                if (!TextUtils.equals(strB, strA)) {
                    SharedPreferences.Editor editorEdit3 = lVarA4.a.edit();
                    editorEdit3.putString("HOST_IDENTITY_".concat(String.valueOf(str4)), strA);
                    editorEdit3.apply();
                }
                ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils setHostIdentity(" + str4 + ") " + strB + " --> " + strA);
                l lVarA5 = l.a();
                String str5 = this.mPkgName;
                int i = this.mApiVersionCode;
                int iA = lVarA5.a(str5);
                if (iA != i) {
                    SharedPreferences.Editor editorEdit4 = lVarA5.a.edit();
                    editorEdit4.putInt("PLUGIN_API_VERSION_".concat(String.valueOf(str5)), i);
                    editorEdit4.apply();
                }
                ZeusLogger.i("Zeus/init_pangle", "ZeusSpUtils setPluginApiVersion " + iA + " --> " + i);
            } else {
                updateInstallStateFromMainProcess();
            }
            this.mInitialized = true;
            installInternalPlugin();
        }
    }

    public void injectResponse(String str) {
        this.response = str;
    }

    public void setLifeCycle(int i) {
        this.mLifeCycle = i;
    }

    private void updateToInstalled(int i) {
        this.mVersionCode = i;
        this.mLifeCycle = 2;
    }

    public boolean isVersionInstalled(int i) {
        return l.a().a(this.mPkgName, i);
    }

    private void deleteOtherExpiredVer(int i) {
        if (com.bytedance.pangle.d.d.a(Zeus.getAppApplication())) {
            if (TextUtils.isEmpty(this.mPackageDir)) {
                this.mPackageDir = com.bytedance.pangle.d.c.a(this.mPkgName);
            }
            final String strConcat = "version-".concat(String.valueOf(i));
            new File(this.mPackageDir).listFiles(new FileFilter() { // from class: com.bytedance.pangle.plugin.Plugin.4
                @Override // java.io.FileFilter
                public final boolean accept(File file) throws NumberFormatException {
                    if (file != null && !strConcat.equals(file.getName()) && !"data".equals(file.getName())) {
                        g.a(file.getAbsolutePath());
                        ZeusLogger.w("Zeus/init_pangle", O.C("Plugin deleteOtherExpired ", file.getAbsolutePath()));
                        if (file.getName().matches("^version-(\\d+)$")) {
                            l.a().a(Plugin.this.mPkgName, Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]), false);
                        }
                    }
                    return false;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Plugin(JSONObject jSONObject) throws IOException {
        this.mInternalVersionCode = -1;
        this.mMaxVersionCode = UserPublishActiveness.INVALID_VALUE;
        this.mPkgName = JSONObjectProtectorUtils.getString(jSONObject, "packageName");
        this.mMinVersionCode = jSONObject.optInt("minPluginVersion", 0);
        this.mMaxVersionCode = jSONObject.optInt("maxPluginVersion", UserPublishActiveness.INVALID_VALUE);
        this.mApiVersionCode = JSONObjectProtectorUtils.getInt(jSONObject, "apiVersionCode");
        String signature = GlobalParam.getInstance().getSignature(this.mPkgName);
        this.mSignature = signature;
        if (TextUtils.isEmpty(signature)) {
            this.mSignature = jSONObject.optString("signature", "");
        }
        this.mIsSupportLibIso = jSONObject.optBoolean("isSupportLibIsolate", false);
        this.mInternalPath = jSONObject.optString("internalPath", "");
        this.mInternalVersionCode = jSONObject.optInt("internalVersionCode", -1);
        this.mAppKey = jSONObject.optString("appKey", "");
        this.mAppSecretKey = jSONObject.optString("appSecretKey", "");
        this.mOpenLoadClassOpt = jSONObject.optBoolean("loadClassOpt", false);
        this.mUnInstallPluginWhenHostChange = jSONObject.optBoolean("unInstallPluginWhenHostChange", false);
        this.mUseMemoryForActivityIntent = jSONObject.optBoolean("useMemoryForActivityIntent", false);
        this.mReInstallInternalPluginByMd5 = jSONObject.optBoolean("reInstallInternalPluginByMd5", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sharedHostSo");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.mSharedHostSos.add(jSONArrayOptJSONArray.get(i));
            }
        }
        setupInternalPlugin();
    }

    private int modifyResIfNeed(int i) {
        String strA = com.bytedance.pangle.util.b.a(Zeus.getAppApplication());
        if (!TextUtils.isEmpty(strA) && TextUtils.equals(l.a().b(this.mPkgName), strA)) {
            return i;
        }
        if (!this.mUnInstallPluginWhenHostChange && !GlobalParam.getInstance().unInstallPluginWhenHostChange(this.mPkgName)) {
            ZeusLogger.d("Zeus/init_pangle", "modifyRes by init. " + this.mPkgName + " " + i);
            int iA = new com.bytedance.pangle.res.a.c().a(new File(com.bytedance.pangle.d.c.b(this.mPkgName, i)), true, new StringBuilder());
            if (iA != 100 && iA != 200) {
                return 0;
            }
            return i;
        }
        ZeusLogger.d("Zeus/init_pangle", "uninstall plugin by host update. " + this.mPkgName + " " + i);
        return 0;
    }

    public boolean install(File file, com.bytedance.pangle.f.a.e eVar) {
        boolean zA = false;
        try {
            ZeusLogger.i("Zeus/install_pangle", "Plugin install from local file " + file + ", " + ThreadMethodProxy.currentThread().getName());
            String str = eVar.a;
            int i = eVar.b;
            synchronized (this.installLock) {
                ZeusLogger.i("Zeus/install_pangle", "Plugin synchronized begin, plugin=".concat(String.valueOf(this)));
                boolean zCheckValid = checkValid(file, str, i);
                if (zCheckValid) {
                    String str2 = com.bytedance.pangle.util.c.a(file)[0];
                    zA = b.a(file, str, i);
                    if (zA) {
                        l lVarA = l.a();
                        String str3 = this.mPkgName;
                        SharedPreferences.Editor editorEdit = lVarA.a.edit();
                        editorEdit.putString("IDENTITY_".concat(String.valueOf(str3)), str2);
                        editorEdit.apply();
                        l.a().a(this.mPkgName, i, true);
                        ZeusLogger.i("Zeus/install_pangle", "Plugin markPluginInstalled, " + this.mPkgName + Constants.COLON_SEPARATOR + i + " identity=" + str2);
                        g.a(file);
                    }
                }
                synchronized (this) {
                    if (zCheckValid) {
                        if (this.mLifeCycle != 3) {
                            if (zA) {
                                updateToInstalled(i);
                                ZeusLogger.i("Zeus/install_pangle", "Plugin INSTALLED " + str + Constants.COLON_SEPARATOR + i);
                            } else {
                                ZeusLogger.i("Zeus/install_pangle", "Plugin INSTALL_FAILED" + str + Constants.COLON_SEPARATOR + i);
                                g.a(file);
                                ZeusLogger.w("Zeus/install_pangle", "Plugin delete file by failedCount > 0 " + str + Constants.COLON_SEPARATOR + i);
                            }
                        } else {
                            ZeusLogger.w("Zeus/install_pangle", "Plugin LIFE_LOADED, valid next restart " + str + Constants.COLON_SEPARATOR + i);
                        }
                    } else {
                        g.a(file);
                        ZeusLogger.w("Zeus/install_pangle", "Plugin deleting invalid " + str + Constants.COLON_SEPARATOR + i);
                    }
                }
            }
            return zA;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pan24.plu.Plugin", "ins2", "java/lang/Throwable", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/install_pangle", "Plugin IMPOSSIBLE!!!", th);
            return zA;
        }
    }

    public void setApiCompatVersion(int i, int i2, int i3) {
        l lVarA = l.a();
        String str = this.mPkgName;
        SharedPreferences.Editor editorEdit = lVarA.a.edit();
        editorEdit.putInt("API_MIN_" + str + "_" + i, i2);
        editorEdit.putInt("API_MAX_" + str + "_" + i, i3);
        editorEdit.apply();
    }

    private boolean checkValid(File file, String str, int i) {
        if (!TextUtils.equals(this.mPkgName, str)) {
            ZeusLogger.w("Zeus/install_pangle", O.C("Plugin checkValid ", str, " package name not match !!!"));
            return false;
        }
        if (i >= this.mMinVersionCode && i <= this.mMaxVersionCode) {
            if (i < this.mVersionCode && isInstalled()) {
                ZeusLogger.w("Zeus/install_pangle", O.C("Plugin checkValid ", str, String.format(" pluginApk ver[%s] lower than installed plugin[%s].", Integer.valueOf(i), Integer.valueOf(this.mVersionCode))));
                return false;
            }
            if (file != null && file.exists()) {
                if (i == this.mVersionCode && l.a().a.getString("IDENTITY_".concat(String.valueOf(str)), "").equals(com.bytedance.pangle.util.c.a(file)[0])) {
                    ZeusLogger.w("Zeus/install_pangle", O.C("Plugin checkValid ", str, " pluginApk with the same identity has already installed."));
                    return false;
                }
                ZeusLogger.i("Zeus/install_pangle", O.C("Plugin checkValid ", str, Constants.COLON_SEPARATOR, Integer.valueOf(i), " true"));
                return true;
            }
            ZeusLogger.w("Zeus/install_pangle", O.C("Plugin checkValid ", str, " pluginApk not exist."));
            return false;
        }
        ZeusLogger.w("Zeus/install_pangle", O.C("Plugin checkValid ", str, " ", String.format(" pluginApk ver[%s] not match plugin VerRange[%s, %s].", Integer.valueOf(i), Integer.valueOf(this.mMinVersionCode), Integer.valueOf(this.mMaxVersionCode))));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean checkVersionValid(int r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.plugin.Plugin.checkVersionValid(int, int, boolean):boolean");
    }
}

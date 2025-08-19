package com.ttnet.org.chromium.base.library_loader;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.system.ErrnoException;
import android.system.Os;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.CommandLine;
import com.ttnet.org.chromium.base.ContextUtils;
import com.ttnet.org.chromium.base.JNIUtils;
import com.ttnet.org.chromium.base.Log;
import com.ttnet.org.chromium.base.NativeLibraryLoadedStatus;
import com.ttnet.org.chromium.base.StrictModeContext;
import com.ttnet.org.chromium.base.TimeUtils;
import com.ttnet.org.chromium.base.TraceEvent;
import com.ttnet.org.chromium.base.compat.ApiHelperForM;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;
import com.ttnet.org.chromium.base.metrics.UmaRecorderHolder;
import com.ttnet.org.chromium.build.BuildConfig;
import com.ttnet.org.chromium.build.NativeLibraries;
import java.util.Locale;

/* loaded from: classes48.dex */
public class LibraryLoader {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static boolean sBrowserStartupBlockedForTesting;
    public static LibraryLoader sInstance = new LibraryLoader();
    public boolean mCommandLineSwitched;
    public boolean mConfigurationSet;
    public boolean mFallbackToSystemLinker;
    public volatile boolean mInitialized;
    public NativeLibraryPreloader mLibraryPreloader;
    public boolean mLibraryPreloaderCalled;
    public int mLibraryProcessType;
    public Linker mLinker;
    public volatile int mLoadState;
    public boolean mLoadedByZygote;
    public boolean mUseChromiumLinker;
    public boolean mUseModernLinker;
    public final Object mNonMainDexLock = new Object();
    public final MultiProcessMediator mMediator = new MultiProcessMediator();
    public final Object mLock = new Object();

    public interface Natives {
        boolean libraryLoaded(int i);

        void registerNonMainDexJni();
    }

    public static String com_ttnet_org_chromium_base_library_loader_LibraryLoader_2010076536_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(2010076536);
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

    public static String com_ttnet_org_chromium_base_library_loader_LibraryLoader_511812968_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(511812968);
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

    public static void setBrowserProcessStartupBlockedForTesting() {
        sBrowserStartupBlockedForTesting = true;
    }

    public void assertCompatibleProcessType(int i) {
    }

    public static LibraryLoader getInstance() {
        return sInstance;
    }

    public static boolean isBrowserProcessStartupBlockedForTesting() {
        return sBrowserStartupBlockedForTesting;
    }

    public static boolean isInZipFile() {
        return NativeLibraries.sUseLibraryInZipFile;
    }

    public final MultiProcessMediator getMediator() {
        return this.mMediator;
    }

    public void loadNow() {
        loadNowOverrideApplicationContext(ContextUtils.getApplicationContext());
    }

    public void setLibrariesLoadedForNativeTests() {
        this.mLoadState = 2;
        this.mInitialized = true;
    }

    public class MultiProcessMediator {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public volatile int mCreatedIn;
        public volatile boolean mInitDone;
        public long mLoadAddress;

        private long getLoadAddress() {
            long j;
            synchronized (LibraryLoader.this.mLock) {
                j = this.mLoadAddress;
            }
            return j;
        }

        private String creationAsString() {
            int i = this.mCreatedIn;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return "";
                    }
                    return "Child";
                }
                return "Zygote";
            }
            return "Browser";
        }

        public void recordLinkerHistogramsAfterLibraryLoad() {
            if (!LibraryLoader.this.useChromiumLinker()) {
                return;
            }
            LibraryLoader.this.getLinker().recordHistograms(creationAsString());
        }

        public void ensureInitializedInMainProcess() {
            int i;
            if (this.mInitDone) {
                return;
            }
            if (LibraryLoader.this.useChromiumLinker()) {
                boolean zMainProcessIntendsToProvideRelroFd = LibraryLoader.mainProcessIntendsToProvideRelroFd();
                if (zMainProcessIntendsToProvideRelroFd) {
                    i = 2;
                } else {
                    i = 0;
                }
                LibraryLoader.this.getLinker().ensureInitialized(zMainProcessIntendsToProvideRelroFd, i, 0L);
            }
            this.mCreatedIn = 0;
            this.mInitDone = true;
        }

        public void initInAppZygote() {
            if (LibraryLoader.this.useChromiumLinker() && !LibraryLoader.mainProcessIntendsToProvideRelroFd()) {
                LibraryLoader.this.getLinker().ensureInitialized(true, 0, 0L);
            } else {
                LibraryLoader.this.mFallbackToSystemLinker = true;
            }
            this.mCreatedIn = 1;
        }

        public void initInChildProcess() {
            if (!LibraryLoader.this.useChromiumLinker()) {
                this.mInitDone = true;
                return;
            }
            if (LibraryLoader.mainProcessIntendsToProvideRelroFd()) {
                LibraryLoader.this.getLinker().ensureInitialized(false, 1, getLoadAddress());
            } else if (!LibraryLoader.this.isLoadedByZygote()) {
                if (this.mCreatedIn == 1) {
                    LibraryLoader.this.getLinker().ensureInitialized(false, 1, getLoadAddress());
                } else {
                    LibraryLoader.this.getLinker().ensureInitialized(false, 0, getLoadAddress());
                }
            }
            if (this.mCreatedIn != 1) {
                this.mCreatedIn = 2;
            }
            this.mInitDone = true;
        }

        public MultiProcessMediator() {
        }

        public void takeLoadAddressFromBundle(Bundle bundle) {
            this.mLoadAddress = Linker.extractLoadAddressFromBundle(bundle);
        }

        public void putLoadAddressToBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().putLoadAddressToBundle(bundle);
            }
        }

        public void putSharedRelrosToBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().putSharedRelrosToBundle(bundle);
            }
        }

        public void recordLoadThreadTimeHistogram(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChromiumAndroidLinker.");
            sb.append(creationAsString());
            sb.append("ThreadLoadTime");
            RecordHistogram.recordTimesHistogram(StringBuilderCache.release(sb), j);
        }

        public void recordLoadTimeHistogram(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChromiumAndroidLinker.");
            sb.append(creationAsString());
            sb.append("LoadTime2");
            RecordHistogram.recordTimesHistogram(StringBuilderCache.release(sb), j);
        }

        public void takeSharedRelrosFromBundle(Bundle bundle) {
            if (LibraryLoader.this.useChromiumLinker()) {
                LibraryLoader.this.getLinker().takeSharedRelrosFromBundle(bundle);
            }
        }
    }

    private void ensureCommandLineSwitchedAlreadyLocked() {
        if (this.mCommandLineSwitched) {
            return;
        }
        CommandLine.enableNativeProxy();
        this.mCommandLineSwitched = true;
    }

    public static boolean mainProcessIntendsToProvideRelroFd() {
        if (Build.VERSION.SDK_INT <= 30) {
            return true;
        }
        return false;
    }

    public void enableJniChecks() {
        if (!BuildConfig.ENABLE_ASSERTS) {
            return;
        }
        NativeLibraryLoadedStatus.setProvider(new NativeLibraryLoadedStatus.NativeLibraryLoadedStatusProvider() { // from class: com.ttnet.org.chromium.base.library_loader.LibraryLoader.1
            @Override // com.ttnet.org.chromium.base.NativeLibraryLoadedStatus.NativeLibraryLoadedStatusProvider
            public boolean areNativeMethodsReady() {
                return LibraryLoader.this.isInitialized();
            }

            @Override // com.ttnet.org.chromium.base.NativeLibraryLoadedStatus.NativeLibraryLoadedStatusProvider
            public boolean areMainDexNativeMethodsReady() {
                if (LibraryLoader.this.mLoadState >= 1) {
                    return true;
                }
                return false;
            }
        });
    }

    public void ensureInitialized() {
        if (isInitialized()) {
            return;
        }
        ensureMainDexInitialized();
        loadNonMainDex();
    }

    public void initialize() {
        synchronized (this.mLock) {
            initializeAlreadyLocked();
        }
    }

    public boolean isInitialized() {
        if (this.mInitialized && isLoaded()) {
            return true;
        }
        return false;
    }

    public boolean isLoaded() {
        if (this.mLoadState == 2) {
            return true;
        }
        return false;
    }

    public boolean isLoadedByZygote() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mLoadedByZygote;
        }
        return z;
    }

    public void preloadNow() {
        preloadNowOverridePackageName(com_ttnet_org_chromium_base_library_loader_LibraryLoader_511812968_android_content_pm_ApplicationInfo_packageName(ContextUtils.getApplicationContext().getApplicationInfo()));
    }

    public void switchCommandLineForWebView() {
        synchronized (this.mLock) {
            ensureCommandLineSwitchedAlreadyLocked();
        }
    }

    public boolean useChromiumLinker() {
        if (this.mUseChromiumLinker && !forceSystemLinker()) {
            return true;
        }
        return false;
    }

    private boolean forceSystemLinker() {
        if (this.mUseChromiumLinker && !this.mUseModernLinker && Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    private void logLinkersUsed() {
        Log.i("LibraryLoader", "Configuration: useChromiumLinker() = %b, mUseModernLinker = %b", Boolean.valueOf(useChromiumLinker()), Boolean.valueOf(this.mUseModernLinker));
    }

    public static void setEnvForNative() throws ErrnoException {
        if (BuildConfig.IS_UBSAN) {
            try {
                Os.setenv("UBSAN_OPTIONS", "print_stacktrace=1 stack_trace_format='#%n pc %o %m' handle_segv=0 handle_sigbus=0 handle_sigfpe=0", true);
            } catch (Exception e) {
                Log.w("LibraryLoader", "failed to set UBSAN_OPTIONS", e);
            }
        }
    }

    private void setLinkerImplementationIfNeededAlreadyLocked() {
        if (this.mConfigurationSet) {
            return;
        }
        this.mUseChromiumLinker = NativeLibraries.sUseLinker;
        this.mUseModernLinker = NativeLibraries.sUseModernLinker;
        this.mConfigurationSet = true;
    }

    public void ensureMainDexInitialized() {
        synchronized (this.mLock) {
            loadMainDexAlreadyLocked(ContextUtils.getApplicationContext().getApplicationInfo(), false);
            initializeAlreadyLocked();
        }
    }

    public static int getReachedCodeSamplingIntervalUs() {
        StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
        try {
            if (ContextUtils.getAppSharedPreferences().getBoolean("reached_code_profiler_enabled", false)) {
                if (strictModeContextAllowDiskReads != null) {
                    strictModeContextAllowDiskReads.close();
                    return 10000;
                }
                return 10000;
            }
            int i = ContextUtils.getAppSharedPreferences().getInt("reached_code_sampling_interval", 0);
            if (strictModeContextAllowDiskReads != null) {
                strictModeContextAllowDiskReads.close();
            }
            return i;
        } catch (Throwable th) {
            if (strictModeContextAllowDiskReads != null) {
                try {
                    strictModeContextAllowDiskReads.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static boolean isBackgroundThreadPoolEnabled() {
        StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
        try {
            boolean z = ContextUtils.getAppSharedPreferences().getBoolean("background_thread_pool_enabled", false);
            if (strictModeContextAllowDiskReads != null) {
                strictModeContextAllowDiskReads.close();
            }
            return z;
        } catch (Throwable th) {
            if (strictModeContextAllowDiskReads != null) {
                try {
                    strictModeContextAllowDiskReads.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    public Linker getLinker() {
        Linker linker;
        Linker legacyLinker;
        String str;
        synchronized (this.mLock) {
            if (this.mLinker == null) {
                if (this.mUseModernLinker) {
                    legacyLinker = new ModernLinker();
                } else {
                    legacyLinker = new LegacyLinker();
                }
                this.mLinker = legacyLinker;
                if (this.mUseModernLinker) {
                    str = "Using ModernLinker";
                } else {
                    str = "Using LegacyLinker";
                }
                Log.i("LibraryLoader", str, new Object[0]);
            }
            linker = this.mLinker;
        }
        return linker;
    }

    public void loadNonMainDex() {
        if (this.mLoadState == 2) {
            return;
        }
        synchronized (this.mNonMainDexLock) {
            if (this.mLoadState == 2) {
                return;
            }
            TraceEvent traceEventScoped = TraceEvent.scoped("LibraryLoader.loadNonMainDex");
            try {
                if (!JNIUtils.isSelectiveJniRegistrationEnabled()) {
                    LibraryLoaderJni.get().registerNonMainDexJni();
                }
                this.mLoadState = 2;
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } finally {
            }
        }
    }

    private void initializeAlreadyLocked() {
        if (this.mInitialized) {
            return;
        }
        if (this.mLibraryProcessType == 1) {
            int reachedCodeSamplingIntervalUs = getReachedCodeSamplingIntervalUs();
            if (reachedCodeSamplingIntervalUs > 0) {
                CommandLine.getInstance().appendSwitch("enable-reached-code-profiler");
                CommandLine.getInstance().appendSwitchWithValue("reached-code-sampling-interval-us", Integer.toString(reachedCodeSamplingIntervalUs));
            }
            if (isBackgroundThreadPoolEnabled()) {
                CommandLine.getInstance().appendSwitch("enable-background-thread-pool");
            }
        }
        ensureCommandLineSwitchedAlreadyLocked();
        if (LibraryLoaderJni.get().libraryLoaded(this.mLibraryProcessType)) {
            Log.i("LibraryLoader", "Successfully loaded native library", new Object[0]);
            UmaRecorderHolder.onLibraryLoaded();
            TraceEvent.onNativeTracingReady();
            this.mInitialized = true;
            return;
        }
        Log.e("LibraryLoader", "error calling LibraryLoaderJni.get().libraryLoaded", new Object[0]);
        throw new ProcessInitException(1);
    }

    public static void setLibraryLoaderForTesting(LibraryLoader libraryLoader) {
        sInstance = libraryLoader;
    }

    public void setNativeLibraryPreloader(NativeLibraryPreloader nativeLibraryPreloader) {
        synchronized (this.mLock) {
            this.mLibraryPreloader = nativeLibraryPreloader;
        }
    }

    public static void setBackgroundThreadPoolEnabledOnNextRuns(boolean z) {
        ContextUtils.getAppSharedPreferences().edit().putBoolean("background_thread_pool_enabled", z).apply();
    }

    public void loadNowInZygote(ApplicationInfo applicationInfo) {
        synchronized (this.mLock) {
            loadMainDexAlreadyLocked(applicationInfo, true);
            loadNonMainDex();
            this.mLoadedByZygote = true;
        }
    }

    public void preloadNowOverridePackageName(String str) {
        synchronized (this.mLock) {
            setLinkerImplementationIfNeededAlreadyLocked();
            if (useChromiumLinker()) {
                return;
            }
            preloadAlreadyLocked(str, false);
        }
    }

    public void loadNowOverrideApplicationContext(Context context) {
        synchronized (this.mLock) {
            if (this.mLoadState != 0 && context != ContextUtils.getApplicationContext()) {
                throw new IllegalStateException("Attempt to load again from alternate context.");
            }
            loadMainDexAlreadyLocked(context.getApplicationInfo(), false);
        }
        loadNonMainDex();
    }

    public void setLibraryProcessType(int i) {
        int i2 = this.mLibraryProcessType;
        if (i == i2) {
            return;
        }
        if (i2 == 0) {
            this.mLibraryProcessType = i;
            return;
        }
        throw new IllegalStateException(String.format("Trying to change the LibraryProcessType from %d to %d", Integer.valueOf(this.mLibraryProcessType), Integer.valueOf(i)));
    }

    public void setLinkerImplementation(boolean z, boolean z2) {
        this.mUseChromiumLinker = z;
        this.mUseModernLinker = z2;
        this.mConfigurationSet = true;
    }

    public static void setReachedCodeProfilerEnabledOnNextRuns(boolean z, int i) {
        if (z) {
            if (i == 0) {
                i = 10000;
            }
        } else {
            i = 0;
        }
        SharedPreferences.Editor editorEdit = ContextUtils.getAppSharedPreferences().edit();
        editorEdit.remove("reached_code_profiler_enabled");
        editorEdit.putInt("reached_code_sampling_interval", i).apply();
    }

    private void loadWithChromiumLinker(ApplicationInfo applicationInfo, String str) {
        Linker linker = getLinker();
        if (isInZipFile()) {
            String str2 = applicationInfo.sourceDir;
            linker.setApkFilePath(str2);
            Log.i("LibraryLoader", "Loading %s from within %s", str, str2);
        } else {
            Log.i("LibraryLoader", "Loading %s", str);
        }
        linker.loadLibrary(str);
        getMediator().recordLinkerHistogramsAfterLibraryLoad();
    }

    private void preloadAlreadyLocked(String str, boolean z) {
        TraceEvent traceEventScoped = TraceEvent.scoped("LibraryLoader.preloadAlreadyLocked");
        try {
            NativeLibraryPreloader nativeLibraryPreloader = this.mLibraryPreloader;
            if (nativeLibraryPreloader != null && !this.mLibraryPreloaderCalled) {
                nativeLibraryPreloader.loadLibrary(str);
                this.mLibraryPreloaderCalled = true;
            }
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
            throw th;
        }
    }

    private void loadWithSystemLinkerAlreadyLocked(ApplicationInfo applicationInfo, boolean z) throws ErrnoException {
        boolean z2;
        setEnvForNative();
        preloadAlreadyLocked(com_ttnet_org_chromium_base_library_loader_LibraryLoader_2010076536_android_content_pm_ApplicationInfo_packageName(applicationInfo), z);
        for (String str : NativeLibraries.LIBRARIES) {
            if (!forceSystemLinker() && Build.VERSION.SDK_INT >= 29) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (isInZipFile() && !z2) {
                boolean zIsProcess64Bit = ApiHelperForM.isProcess64Bit();
                String str2 = applicationInfo.sourceDir;
                boolean zForceSystemLinker = forceSystemLinker();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("!/");
                sb.append(makeLibraryPathInZipFile(str, zForceSystemLinker, zIsProcess64Bit));
                String strRelease = StringBuilderCache.release(sb);
                Log.i("LibraryLoader", "libraryName: %s", strRelease);
                if (zForceSystemLinker) {
                    Log.w("LibraryLoader", "Forcing system linker, relocations will not be shared. This negatively impacts memory usage.", new Object[0]);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(strRelease);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            }
        }
    }

    public void loadMainDexAlreadyLocked(ApplicationInfo applicationInfo, boolean z) {
        if (this.mLoadState >= 1) {
            return;
        }
        try {
            TraceEvent traceEventScoped = TraceEvent.scoped("LibraryLoader.loadMainDexAlreadyLocked");
            try {
                setLinkerImplementationIfNeededAlreadyLocked();
                TimeUtils.UptimeMillisTimer uptimeMillisTimer = new TimeUtils.UptimeMillisTimer();
                TimeUtils.CurrentThreadTimeMillisTimer currentThreadTimeMillisTimer = new TimeUtils.CurrentThreadTimeMillisTimer();
                if (useChromiumLinker() && !this.mFallbackToSystemLinker) {
                    loadWithChromiumLinker(applicationInfo, NativeLibraries.LIBRARIES[0]);
                } else {
                    loadWithSystemLinkerAlreadyLocked(applicationInfo, z);
                }
                getMediator().recordLoadTimeHistogram(uptimeMillisTimer.getElapsedMillis());
                getMediator().recordLoadThreadTimeHistogram(currentThreadTimeMillisTimer.getElapsedMillis());
                this.mLoadState = 1;
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } finally {
            }
        } catch (UnsatisfiedLinkError e) {
            throw new ProcessInitException(2, e);
        }
    }

    public static String makeLibraryPathInZipFile(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        int i = NativeLibraries.sCpuFamily;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (z2) {
                        str2 = "x86_64";
                    } else {
                        str2 = "x86";
                    }
                } else {
                    throw new RuntimeException("Unknown CPU ABI for native libraries");
                }
            } else if (z2) {
                str2 = "mips64";
            } else {
                str2 = "mips";
            }
        } else if (z2) {
            str2 = "arm64-v8a";
        } else {
            str2 = "armeabi-v7a";
        }
        if (z) {
            str3 = "crazy.";
        } else {
            str3 = "";
        }
        return String.format(Locale.US, "lib/%s/%s%s", str2, str3, System.mapLibraryName(str));
    }
}

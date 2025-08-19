package com.bytedance.common.profilesdk.deximage;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.DexImageLoader;
import com.bytedance.common.profilesdk.DeximageMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.core.CompileOptionsProvider;
import com.bytedance.common.profilesdk.core.Dex2oat;
import com.bytedance.common.profilesdk.core.DexOptimizer;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.ImageUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.common.profilesdk.util.PathUtils;
import com.bytedance.common.profilesdk.util.VersionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class Deximage {
    public static boolean sDebug;
    public static volatile boolean sInited;
    public static Executor sExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public static boolean sEnabled = true;

    public static String compileMessage(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 100 ? i != 101 ? i != 999 ? "unknown" : "disabled" : "failed: failed to compile" : "failed: unsupported OS version" : "skip: empty current profile" : "skip: profile not updated" : "success: compiled with 2dy dex" : "success: compiled with speed" : "success: compiled with speed-profile" : "success: no need to compile";
    }

    public static String composeMessage(int i) {
        if (i == 0) {
            return "success: no need to compose";
        }
        if (i == 1) {
            return "success: compiled with speed-profile";
        }
        if (i == 2) {
            return "success: compiled with speed";
        }
        if (i == 3) {
            return "success: compiled with 2dy dex";
        }
        if (i == 999) {
            return "disabled";
        }
        switch (i) {
            case 100:
                return "failed: unsupported OS version";
            case 101:
                return "failed: failed to compile 2dy dex";
            case 102:
                return "failed: failed to register 2dy dex";
            default:
                return "unknown";
        }
    }

    public static String registerJitMessage(int i) {
        return i != 0 ? i != 1 ? i != 100 ? i != 101 ? i != 999 ? "unknown" : "disabled" : "failed: failed to register" : "failed: unsupported OS version" : "success: registered" : "success: no need to register on O/N";
    }

    public static boolean hasInited() {
        return sInited;
    }

    public static boolean compileSecondaryDex() {
        return DexOptimizer.compileAllSecondaryDex();
    }

    public static boolean supportMakeImage() {
        return VersionUtils.supportMakeImage();
    }

    public static boolean supportVersion() {
        return VersionUtils.supportVersion();
    }

    public static ProfileEditorBuilder createEditorBuidler() {
        return new ProfileEditorBuilder(AppContext.getContext());
    }

    public static class ProfileEditorBuilder {
        public boolean mAllMethod;
        public final Context mContext;
        public String mDexPath;
        public boolean mNeedCompile;
        public boolean mNeverSkip;
        public boolean mPreloadClass;
        public boolean mSkipProfile;
        public String mName = "none";
        public String mVersion = "0";
        public final List<String> mListFileNames = new ArrayList();

        public ProfileEditor build() {
            ProfileEditor profileEditor = new ProfileEditor(this.mContext);
            profileEditor.mNeedCompile = this.mNeedCompile;
            profileEditor.mNeverSkip = this.mNeverSkip;
            profileEditor.mDexPath = this.mDexPath;
            profileEditor.mPreloadClass = this.mPreloadClass;
            profileEditor.mName = this.mName;
            profileEditor.mVersion = this.mVersion;
            profileEditor.mListFileNames = this.mListFileNames;
            profileEditor.mSkipProfile = this.mSkipProfile;
            profileEditor.mAllMethod = this.mAllMethod;
            return profileEditor;
        }

        public ProfileEditorBuilder allMethod(boolean z) {
            this.mAllMethod = z;
            return this;
        }

        public ProfileEditorBuilder dexPath(String str) {
            this.mDexPath = str;
            return this;
        }

        public ProfileEditorBuilder name(String str) {
            this.mName = str;
            return this;
        }

        public ProfileEditorBuilder needCompile(boolean z) {
            this.mNeedCompile = z;
            return this;
        }

        public ProfileEditorBuilder neverSkip(boolean z) {
            this.mNeverSkip = z;
            return this;
        }

        public ProfileEditorBuilder preload(boolean z) {
            this.mPreloadClass = z;
            return this;
        }

        public ProfileEditorBuilder skipProfile(boolean z) {
            this.mSkipProfile = z;
            return this;
        }

        public ProfileEditorBuilder version(String str) {
            this.mVersion = str;
            return this;
        }

        public ProfileEditorBuilder classList(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.mListFileNames.add(str);
            }
            return this;
        }

        public ProfileEditorBuilder(Context context) {
            this.mContext = context.getApplicationContext();
        }
    }

    public static void enable(boolean z) {
        sEnabled = z;
    }

    public static void init(Application application) {
        init(application, (DeximageConfig) null);
    }

    public static void setDebug(boolean z) {
        sDebug = z;
        Logger.enable(z);
    }

    public static void init(Context context) {
        init(context, (DeximageConfig) null);
    }

    public static List<String> checkMaps(String str) {
        List<String> listCheckMaps = ImageUtils.checkMaps(str);
        boolean z = !listCheckMaps.isEmpty();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maps not contain ");
        sb.append(str);
        EnsureManager.ensureTrue(z, StringBuilderCache.release(sb));
        return listCheckMaps;
    }

    public static ProfileEditorBuilder createEditorBuidler(Context context) {
        AppContext.init(context);
        return new ProfileEditorBuilder(AppContext.getContext());
    }

    public static int registerDexToJit(String str) throws FileNotFoundException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iRegisterDexToJitInternal = registerDexToJitInternal(PathUtils.ensureStandardPath(str));
        DeximageMonitor.monitorRegisterJit(SystemClock.uptimeMillis() - jUptimeMillis, iRegisterDexToJitInternal);
        return iRegisterDexToJitInternal;
    }

    public static int registerDexToJitInternal(String str) throws FileNotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Deximage.registerDexToJit dex=");
        sb.append(str);
        Logger.d(StringBuilderCache.release(sb));
        if (!sEnabled) {
            Logger.d("Deximage Disable");
            return 999;
        }
        if (!supportVersion()) {
            return 100;
        }
        if (VersionUtils.isNO()) {
            Logger.d("Skip registerDexToJit, N do not have profile");
            return 0;
        }
        if (FileUtils.fileExists(str)) {
            if (DexImageLoader.registerDexProfileToJit(str)) {
                return 1;
            }
            return 101;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("File not found: ");
        sb2.append(str);
        throw new FileNotFoundException(StringBuilderCache.release(sb2));
    }

    public static void init(Application application, final boolean z) {
        init(application, new DeximageConfig() { // from class: com.bytedance.common.profilesdk.deximage.Deximage.2
            @Override // com.bytedance.common.profilesdk.deximage.DeximageConfig
            public boolean isDebugMode() {
                return z;
            }
        });
    }

    public static void init(Context context, final boolean z) {
        init(context, new DeximageConfig() { // from class: com.bytedance.common.profilesdk.deximage.Deximage.1
            @Override // com.bytedance.common.profilesdk.deximage.DeximageConfig
            public boolean isDebugMode() {
                return z;
            }
        });
    }

    public static void init(Context context, DeximageConfig deximageConfig) {
        AppContext.init(context);
        if (sInited) {
            return;
        }
        if (deximageConfig == null) {
            deximageConfig = new DeximageConfig();
        }
        sInited = true;
        setDebug(deximageConfig.isDebugMode());
    }

    public static int compileHotMethod(Context context, String str, ClassLoader classLoader) throws FileNotFoundException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iCompileHotMethodInternal = compileHotMethodInternal(context, str, classLoader);
        DeximageMonitor.monitorCompile(SystemClock.uptimeMillis() - jUptimeMillis, iCompileHotMethodInternal);
        return iCompileHotMethodInternal;
    }

    public static boolean loadDexFile(String str, String str2, ClassLoader classLoader) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Deximage.loadDexFile dex=");
        sb.append(str);
        sb.append(" optDir=");
        sb.append(str2);
        sb.append(" classLoader=");
        sb.append(classLoader);
        Logger.d(StringBuilderCache.release(sb));
        return FileUtils.loadDex(str, str2, classLoader);
    }

    public static int compileHotMethodInternal(Context context, String str, ClassLoader classLoader) throws FileNotFoundException {
        String strBuildClassLoaderContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Deximage.compileHotMethod dex=");
        sb.append(str);
        sb.append(" classLoader=");
        sb.append(classLoader);
        Logger.d(StringBuilderCache.release(sb));
        if (!sEnabled) {
            Logger.d("Deximage Disable");
            return 999;
        }
        if (!supportVersion()) {
            Logger.d("Current OS version not support");
            return 100;
        }
        AppContext.init(context);
        if (FileUtils.fileExists(str)) {
            if (VersionUtils.isNO()) {
                Logger.d("Skip compileHotMethod, N do not have profile");
                return 0;
            }
            if (!VersionUtils.isPQR()) {
                return 100;
            }
            File secondaryProfile = DexImageLoader.getSecondaryProfile(str);
            if (sDebug) {
                File fileDumpProfileToList = ProfileManager.dumpProfileToList(str, secondaryProfile);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Merge completed, dump profile ");
                sb2.append(secondaryProfile);
                sb2.append(" -> ");
                sb2.append(fileDumpProfileToList);
                Logger.d(StringBuilderCache.release(sb2));
            }
            File secondaryCurrentProfile = DexImageLoader.getSecondaryCurrentProfile(str);
            if (!FileUtils.isFileValid(secondaryCurrentProfile)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Skip compileHotMethod, empty current profile ->");
                sb3.append(secondaryCurrentProfile.getAbsolutePath());
                Logger.d(StringBuilderCache.release(sb3));
                return 5;
            }
            if (sDebug) {
                File fileDumpProfileToList2 = ProfileManager.dumpProfileToList(str, secondaryCurrentProfile);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Dump current profile ");
                sb4.append(secondaryCurrentProfile);
                sb4.append(" -> ");
                sb4.append(fileDumpProfileToList2);
                Logger.d(StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Try to merge profiles: ");
            sb5.append(secondaryCurrentProfile);
            sb5.append(" -> ");
            sb5.append(secondaryProfile);
            Logger.d(StringBuilderCache.release(sb5));
            if (!DexImageLoader.ProfileChoreographer.mergeProfiles(secondaryCurrentProfile, secondaryProfile, true)) {
                Logger.d("Failed to merge profiles, skip compilation");
                return 4;
            }
            if (Dex2oat.isValid()) {
                if (VersionUtils.isQ()) {
                    strBuildClassLoaderContext = "&";
                } else {
                    strBuildClassLoaderContext = CompileOptionsProvider.buildClassLoaderContext(classLoader, str);
                }
                if (DexOptimizer.makeImage(str, PathUtils.getOatDir(str), strBuildClassLoaderContext, secondaryProfile.getAbsolutePath())) {
                    return 1;
                }
                return 101;
            }
            if (!compileSecondaryDex()) {
                return 101;
            }
            return 3;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("File not found: ");
        sb6.append(str);
        throw new FileNotFoundException(StringBuilderCache.release(sb6));
    }

    public static int compose(Context context, String str, String str2, ClassLoader classLoader) {
        return compose(context, str, str2, classLoader, false);
    }

    public static int compose(Context context, String str, String str2, ClassLoader classLoader, boolean z) throws FileNotFoundException {
        String strBuildClassLoaderContext;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (VersionUtils.isQ()) {
            strBuildClassLoaderContext = "&";
        } else {
            strBuildClassLoaderContext = CompileOptionsProvider.buildClassLoaderContext(classLoader, str);
        }
        int iComposeInternal = composeInternal(context, str, str2, strBuildClassLoaderContext, z);
        DeximageMonitor.monitorCompose(SystemClock.uptimeMillis() - jUptimeMillis, iComposeInternal);
        return iComposeInternal;
    }

    public static int compose(Context context, String str, String str2, String str3, boolean z) throws FileNotFoundException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        int iComposeInternal = composeInternal(context, str, str2, str3, z);
        DeximageMonitor.monitorCompose(SystemClock.uptimeMillis() - jUptimeMillis, iComposeInternal);
        return iComposeInternal;
    }

    public static int composeInternal(Context context, String str, String str2, String str3, boolean z) throws FileNotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Deximage.compose dex=");
        sb.append(str);
        sb.append(" optimizedDirectory=");
        sb.append(str2);
        sb.append(" classLoaderContext=");
        sb.append(str3);
        Logger.d(StringBuilderCache.release(sb));
        if (!sEnabled) {
            Logger.d("Deximage Disable");
            return 999;
        }
        AppContext.init(context);
        if (!supportVersion()) {
            Logger.d("Current OS version not support");
            return 100;
        }
        if (FileUtils.fileExists(str)) {
            boolean zCreateProfileForSourceDex = false;
            if (!z && !DexFile.isDexOptNeeded(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("No need to compose ");
                sb2.append(str);
                sb2.append(", skip!");
                Logger.d(StringBuilderCache.release(sb2));
                return 0;
            }
            String secondaryProfilePath = DexImageLoader.getSecondaryProfilePath(str);
            if (VersionUtils.isPQR() && !(zCreateProfileForSourceDex = ProfileManager.createProfileForSourceDex(str, secondaryProfilePath))) {
                Logger.d("Failed to create all-class profile, try to dex2oat with speed");
            }
            String oatDir = PathUtils.getOatDir(str, str2);
            if (!zCreateProfileForSourceDex) {
                secondaryProfilePath = null;
            }
            if (DexOptimizer.makeImage(str, oatDir, str3, secondaryProfilePath)) {
                if (zCreateProfileForSourceDex) {
                    return 1;
                }
                return 2;
            }
            if (compileSecondaryDex()) {
                return 3;
            }
            return 101;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("File not found: ");
        sb3.append(str);
        throw new FileNotFoundException(StringBuilderCache.release(sb3));
    }
}

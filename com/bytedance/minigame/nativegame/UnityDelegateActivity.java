package com.bytedance.minigame.nativegame;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.ReflectUtil;
import com.bytedance.crash.Npth;
import com.bytedance.ies.security.lancet.ContextLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.UnityNativeEngine;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.splash.hook.StartLaunchActivityLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.io.File;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class UnityDelegateActivity extends Application {
    public final String TAG;
    public ApplicationInfo mAppInfo;
    public File mCacheDir;
    public final Context mContext;
    public File mExtCacheDir;
    public File mExtFilesDir;
    public File mFilesDir;
    public final UnityNativeEngine.InitUnityData unityData;

    public void com_bytedance_minigame_nativegame_UnityDelegateActivity__registerActivityLifecycleCallbacks$___twin___(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    public void com_bytedance_minigame_nativegame_UnityDelegateActivity__startActivity$___twin___(Intent intent) {
        INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity(this, intent);
    }

    @Override // android.app.Application
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_ApplicationLifecycleLancet_registerActivityLifecycleCallbacks(this, activityLifecycleCallbacks);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(this, intent);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageCodePath() {
        return this.unityData.getMainPath();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = this.mAppInfo;
        if (applicationInfo == null) {
            ApplicationInfo applicationInfo2 = super.getApplicationInfo();
            Intrinsics.checkNotNullExpressionValue(applicationInfo2, "super.getApplicationInfo()");
            return applicationInfo2;
        }
        return applicationInfo;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        BdpLogger.d(this.TAG, "UC getCacheDir");
        String cacheDir = this.unityData.getCacheDir();
        if (TextUtils.isEmpty(cacheDir)) {
            BdpLogger.e(this.TAG, "UC getCacheDir fallback to super");
            return null;
        }
        if (this.mCacheDir == null) {
            this.mCacheDir = new File(cacheDir);
        }
        return this.mCacheDir;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        BdpLogger.d(this.TAG, "UC getExternalCacheDir");
        String externalCache = this.unityData.getExternalCache();
        if (externalCache.length() == 0) {
            BdpLogger.e(this.TAG, "UC getExternalCacheDir fallback to super");
            return null;
        }
        if (this.mExtCacheDir == null) {
            this.mExtCacheDir = new File(externalCache);
        }
        return this.mExtCacheDir;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getFilesDir() {
        BdpLogger.d(this.TAG, "UC getFilesDir");
        String filesDir = this.unityData.getFilesDir();
        if (TextUtils.isEmpty(filesDir)) {
            BdpLogger.e(this.TAG, "UC getFilesDir fallback to super");
            return null;
        }
        if (this.mFilesDir == null) {
            this.mFilesDir = new File(filesDir);
        }
        return this.mFilesDir;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object systemService = this.mContext.getSystemService(name);
        Intrinsics.checkNotNullExpressionValue(systemService, "mContext.getSystemService(name)");
        return systemService;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        BdpLogger.d(this.TAG, "UC getExternalFilesDir");
        String externalFiles = this.unityData.getExternalFiles();
        if (externalFiles.length() == 0) {
            BdpLogger.e(this.TAG, "UC getExternalFilesDir fallback to super");
            return null;
        }
        if (this.mExtFilesDir == null) {
            this.mExtFilesDir = new File(externalFiles);
        }
        return this.mExtFilesDir;
    }

    public static void com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(UnityDelegateActivity unityDelegateActivity, Intent intent) {
        JatoBoostLancet.monitorFps();
        PlayerJatoHelper.onStartActivity();
        unityDelegateActivity.com_bytedance_minigame_nativegame_UnityDelegateActivity__startActivity$___twin___(intent);
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivity(intent);
        } else {
            ContextLancet.startActivityDelegate(intent, application, "startActivitySelf1");
            super.startActivity(intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
        } else {
            com.ss.android.ugc.aweme.app.tea.deeplink_track.ContextLancet.startActivityDelegate(intent, application, "startActivity1");
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(application, intent);
        } else {
            com.ss.android.ugc.aweme.lancet.ContextLancet.checkRouteCid(intent);
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity(application, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity(Application application, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(application, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            INVOKESPECIAL_com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet(application, intent);
        }
    }

    public static void com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivityForApplication(UnityDelegateActivity unityDelegateActivity, Intent intent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(unityDelegateActivity, intent);
        } else {
            StartLaunchActivityLancet.fixLauncherIntent(intent);
            com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_startActivityForApplication(unityDelegateActivity, intent);
        }
    }

    public static void com_bytedance_minigame_nativegame_UnityDelegateActivity_com_ss_android_ugc_aweme_lancet_ApplicationLifecycleLancet_registerActivityLifecycleCallbacks(UnityDelegateActivity unityDelegateActivity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            RuntimeException runtimeException = new RuntimeException("cannot register null!!!!!!!!");
            if (!"local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                Npth.reportError(runtimeException);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(runtimeException);
                return;
            }
            throw runtimeException;
        }
        unityDelegateActivity.com_bytedance_minigame_nativegame_UnityDelegateActivity__registerActivityLifecycleCallbacks$___twin___(activityLifecycleCallbacks);
    }

    public UnityDelegateActivity(Context mContext, UnityNativeEngine.InitUnityData unityData) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(unityData, "unityData");
        this.mContext = mContext;
        this.unityData = unityData;
        this.TAG = "UnityDelegateActivity";
        ReflectUtil.setFieldOrThrow(this, "mBase", mContext);
        ApplicationInfo applicationInfo = super.getApplicationInfo();
        this.mAppInfo = applicationInfo;
        Intrinsics.checkNotNull(applicationInfo);
        String libPath = unityData.getLibPath();
        String pathSeparator = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(pathSeparator, "pathSeparator");
        applicationInfo.nativeLibraryDir = ((String[]) StringsKt__StringsKt.split$default((CharSequence) libPath, new String[]{pathSeparator}, false, 0, 6, (Object) null).toArray(new String[0]))[0];
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        String strRelease;
        BdpLogger.i(this.TAG, "UC getSharedPreferences");
        String packageName = this.unityData.getPackageName();
        if (packageName.length() == 0) {
            SharedPreferences sharedPreferences = super.getSharedPreferences(str, i);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "super.getSharedPreferences(name, mode)");
            return sharedPreferences;
        }
        if (this.unityData.getVersionType().length() != 0 && !Intrinsics.areEqual(this.unityData.getVersionType(), "current")) {
            strRelease = String.format("_uc_%s_%s_%s", Arrays.copyOf(new Object[]{packageName, this.unityData.getVersionType(), str}, 3));
            Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_uc_");
            sb.append(packageName);
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UC getSharedPreferences newName-->");
        sb2.append(strRelease);
        BdpLogger.i(str2, StringBuilderCache.release(sb2));
        SharedPreferences sharedPreferences2 = super.getSharedPreferences(strRelease, i);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences2, "super.getSharedPreferences(newName, mode)");
        return sharedPreferences2;
    }
}

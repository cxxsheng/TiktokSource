package com.ss.android.downloadlib.utils;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AntiHijackUtils {
    public static boolean isHooked;

    public static void hookAms() {
        Field declaredField;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            if (Build.VERSION.SDK_INT < 26) {
                declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative").getDeclaredField("gDefault");
            } else {
                declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            }
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null || (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.IActivityManager")) == null) {
                return;
            }
            declaredField2.set(obj, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(ThreadMethodProxy.currentThread().getContextClassLoader(), new Class[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName}, new AmsInvocationHandler(obj2)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.AntiHijackUtils", "hookAms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void tryHookAms() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (isHooked) {
            return;
        }
        isHooked = true;
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("hook", 0) == 1) {
            if (iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("is_opt_hook", 0) == 1) {
                if (Build.VERSION.SDK_INT > 26) {
                    return;
                }
                if (!RomUtils.isVivo() && !RomUtils.isOppo() && !RomUtils.isEmui()) {
                    return;
                }
            }
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.utils.AntiHijackUtils.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RomUtils.getName();
                    AntiHijackUtils.hookAms();
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    public static class AmsInvocationHandler implements InvocationHandler {
        public Object iActivityManagerObject;

        public AmsInvocationHandler(Object obj) {
            this.iActivityManagerObject = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
            if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("is_opt_hook", 0) == 1) {
                if ("startActivity".contains(method.getName())) {
                    try {
                        AntiHijackUtils.appendArgsBeforeInstall(objArr);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.AntiHijackUtils$AmsInvocationHandler", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } else {
                try {
                    if ("startActivity".contains(method.getName())) {
                        AntiHijackUtils.appendArgsBeforeInstall(objArr);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.dow1.ut.AntiHijackUtils$AmsInvocationHandler", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.iActivityManagerObject, objArr);
        }
    }

    public static String computeInstalledPkgTTMd5(String str) {
        return computeFileTTMd5(getApkFilePath(str));
    }

    public static String computeFileTTMd5(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return TTMd5.ttmd5(new File(str));
    }

    public static String getApkFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(GlobalInfo.getContext().getPackageManager(), str, 0);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                return applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.AntiHijackUtils", "getApkFilePath", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static void appendArgsBeforeInstall(Object[] objArr) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("hook", 0) == 1 && (objArr[1] instanceof String)) {
            Object obj = objArr[2];
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                if ("android.intent.action.VIEW".equals(intent.getAction()) && "application/vnd.android.package-archive".equals(intent.getType())) {
                    if (RomUtils.isVivo()) {
                        String strOptString = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("hook_vivo_arg", "com.android.settings");
                        if (!"null".equals(strOptString)) {
                            objArr[1] = strOptString;
                            return;
                        }
                        return;
                    }
                    if (RomUtils.isOppo()) {
                        JSONObject tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("com.");
                        sb.append(DownloadConstants.LOWER_OPPO);
                        sb.append(".market");
                        String strOptString2 = tTDownloaderAdSettings.optString("hook_kllk_arg1", StringBuilderCache.release(sb));
                        if (!"null".equals(strOptString2)) {
                            objArr[1] = strOptString2;
                        }
                        String strOptString3 = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("hook_kllk_arg2", "com.android.browser");
                        JSONObject tTDownloaderAdSettings2 = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("m.store.");
                        sb2.append(DownloadConstants.LOWER_OPPO);
                        sb2.append("mobile.com");
                        String strOptString4 = tTDownloaderAdSettings2.optString("hook_kllk_arg3", StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(DownloadConstants.LOWER_OPPO);
                        sb3.append("_extra_pkg_name");
                        intent.putExtra(StringBuilderCache.release(sb3), strOptString3);
                        intent.putExtra("refererHost", strOptString4);
                        if (iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("hook_kllk_arg4", 0) != 1) {
                            return;
                        }
                        Intent intent2 = new Intent();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(DownloadConstants.LOWER_OPPO);
                        sb4.append("_extra_pkg_name");
                        intent2.putExtra(StringBuilderCache.release(sb4), strOptString3);
                        intent2.putExtra("refererHost", strOptString4);
                        intent.putExtra("android.intent.extra.INTENT", intent2);
                        return;
                    }
                    if (!RomUtils.isEmui()) {
                        return;
                    }
                    String strOptString5 = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("hook_huawei_arg1", "com.huawei.appmarket");
                    if (!"null".equals(strOptString5)) {
                        objArr[1] = strOptString5;
                    }
                    intent.putExtra("caller_package", iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("hook_huawei_arg2", "com.huawei.appmarket"));
                }
            }
        }
    }

    public static int checkFileTTMd5(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return TTMd5.checkMd5(new File(str), new File(str2));
        }
        return 5;
    }

    public static int checkTTMd5(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return 5;
        }
        return TTMd5.checkMd5(str, new File(str2));
    }
}

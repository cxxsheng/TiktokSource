package com.ss.android.downloadlib.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdPermissionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class PermissionUtils {
    public static PackageInfo hostPackageInfo;
    public static PackageManager pm;
    public static final PermissionUtils INSTANCE = new PermissionUtils();
    public static final Map<String, Listener> sListenerMap = Collections.synchronizedMap(new HashMap());

    public interface Listener {
        void onDenied(String str);

        void onGranted();
    }

    public final boolean checkPermissionForStartDownload() {
        if (DownloadFileUtils.isScopedStorage() && !hasPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (whetherNeedOptReadWritePermission()) {
                if (!hasPermission("android.permission.READ_MEDIA_AUDIO") && !hasPermission("android.permission.READ_MEDIA_VIDEO") && !hasPermission("android.permission.READ_MEDIA_IMAGES")) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean whetherNeedOptReadWritePermission() {
        JSONObject tTDownloaderAdSettings;
        Integer numValueOf;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            if (pm == null) {
                Context context = GlobalInfo.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "GlobalInfo.getContext()");
                pm = context.getPackageManager();
            }
            if (hostPackageInfo == null) {
                PackageManager packageManager = pm;
                if (packageManager != null) {
                    Context context2 = GlobalInfo.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "GlobalInfo.getContext()");
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context2.getPackageName(), 0);
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                hostPackageInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
            }
            PackageInfo packageInfo = hostPackageInfo;
            if (packageInfo != null && packageInfo.applicationInfo != null) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null || (numValueOf = Integer.valueOf(applicationInfo.targetSdkVersion)) == null || numValueOf.intValue() < 33 || Build.VERSION.SDK_INT < 33) {
                    return false;
                }
                return true;
            }
            AdEventHandler.getInstance().sendUserEvent("bdal_get_application_info_failed", null, null);
            IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class, null);
            if (iAdSDKSettingsProvider == null || (tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings()) == null || tTDownloaderAdSettings.optInt("enable_download_target_33_opt", 0) != 1 || Build.VERSION.SDK_INT < 33) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.PermissionUtils", "whetherNeedOptReadWritePermission", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE("PermissionUtils", "whetherNeedOptReadWritePermission", "判断是否需要进行target33适配时，出现了异常");
            return false;
        }
    }

    @JvmStatic
    public static final void handleYes(String str) {
        Listener listenerRemoveListener;
        if (!TextUtils.isEmpty(str) && (listenerRemoveListener = INSTANCE.removeListener(str)) != null) {
            listenerRemoveListener.onGranted();
        }
    }

    private final Listener removeListener(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return sListenerMap.remove(str);
    }

    @JvmStatic
    public static final boolean hasPermission(String str) {
        IAdPermissionProvider iAdPermissionProvider = (IAdPermissionProvider) DownloadAdRuntimeProvider.getInnerService(IAdPermissionProvider.class, null);
        if (iAdPermissionProvider != null) {
            Context context = GlobalInfo.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "GlobalInfo.getContext()");
            if (iAdPermissionProvider.hasPermissions(context, CollectionsKt__CollectionsJVMKt.listOf(str))) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void addListener(String str, Listener listener) {
        if (!TextUtils.isEmpty(str) && listener != null) {
            Map<String, Listener> sListenerMap2 = sListenerMap;
            Intrinsics.checkExpressionValueIsNotNull(sListenerMap2, "sListenerMap");
            sListenerMap2.put(str, listener);
        }
    }

    @JvmStatic
    public static final void handleNo(String str, String str2) {
        Listener listenerRemoveListener;
        if (!TextUtils.isEmpty(str) && (listenerRemoveListener = INSTANCE.removeListener(str)) != null) {
            listenerRemoveListener.onDenied(str2);
        }
    }

    @JvmStatic
    public static final void request(String[] strArr, Listener listener) {
        if (strArr.length == 0) {
            return;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        INSTANCE.addListener(strValueOf, listener);
        TTDelegateActivity.requestPermission(strValueOf, strArr);
    }
}

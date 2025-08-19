package com.huawei.hms.framework.common.check;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;

/* loaded from: classes3.dex */
public class ProviderCheckUtil {
    public static String TAG = "ProviderCheckUtil";

    public static String com_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(539118786);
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

    public static boolean isValid(Uri uri) {
        if (uri == null) {
            return false;
        }
        PackageManager packageManager = ContextHolder.getAppContext().getPackageManager();
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(uri.getAuthority(), 0);
        if (providerInfoResolveContentProvider != null) {
            ApplicationInfo applicationInfo = providerInfoResolveContentProvider.applicationInfo;
            if (applicationInfo == null) {
                return false;
            }
            String strCom_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName = com_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName(applicationInfo);
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Target provider service's package name is : ");
            sb.append(strCom_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName);
            Logger.v(str, StringBuilderCache.release(sb));
            if (strCom_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName == null || packageManager.checkSignatures(HuaweiApiAvailability.SERVICES_PACKAGE, strCom_huawei_hms_framework_common_check_ProviderCheckUtil_539118786_android_content_pm_ApplicationInfo_packageName) != 0) {
                return false;
            }
            return true;
        }
        Logger.w(TAG, "Invalid param");
        return false;
    }
}

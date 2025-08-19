package com.tt.miniapphost.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.entity.DisableStateEntity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;

/* loaded from: classes4.dex */
public class AppbrandUtil {
    public static String getCurrentDeviceFlag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.BRAND);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(Build.MODEL);
        return StringBuilderCache.release(sb);
    }

    public static File getAppbrandBaseFile(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand");
    }

    public static long convertVersionStrToCode(String str) {
        if (!TextUtils.isEmpty(str)) {
            return getIntFromStr(str.split("\\."));
        }
        return -1L;
    }

    public static String getApplicationName(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            packageManager = null;
        }
        try {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.app29", "gapp2na", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
        }
        return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
    }

    public static int getIntFromStr(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                try {
                    i += (Integer.parseInt(strArr[i2]) * ((int) Math.pow(100.0d, length - 1))) / ((int) Math.pow(100.0d, i2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.min1.uti.app29", "gint3fstr2", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
            return i;
        }
        return 0;
    }

    public static void startMiniAppActivity(Context context, Intent intent) {
        if (context != null && intent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public static void startMiniAppService(Context context, Intent intent) {
        if (context != null && intent != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
        }
    }

    public static void startMiniAppActivityInHostStack(Context context, Intent intent, Bundle bundle) {
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) context.getSystemService("activity")).getAppTasks();
        if (appTasks != null && !appTasks.isEmpty()) {
            appTasks.get(0).startActivity(context, intent, bundle);
        }
    }

    public static void handleAppbrandDisableState(SchemaInfo schemaInfo, Context context, DisableStateEntity disableStateEntity) {
        if (!TextUtils.isEmpty(disableStateEntity.getHintUrl()) && !schemaInfo.isLiveInteractTool()) {
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(context, disableStateEntity.getHintUrl(), "", true);
        } else {
            ToastManager.getGlobalInstance().showToast(context, disableStateEntity.getHintMessage(), 1L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAppbrandDisableState: ");
        sb.append(disableStateEntity.getHintMessage());
        BdpLogger.e("AppbrandUtil", StringBuilderCache.release(sb));
    }
}

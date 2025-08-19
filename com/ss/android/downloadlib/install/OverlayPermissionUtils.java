package com.ss.android.downloadlib.install;

import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.MIUIUtils;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class OverlayPermissionUtils {
    /* renamed from: com_ss_android_downloadlib_install_OverlayPermissionUtils_-1205713868_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m773xee69e9fb(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1205713868);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    /* renamed from: com_ss_android_downloadlib_install_OverlayPermissionUtils_-1205713868_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m774xa2b3c144(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1205713868);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static String getMiuiVersion() {
        return MIUIUtils.getMiuiVersion();
    }

    public static String getPackageName() {
        return GlobalInfo.getContext().getPackageName();
    }

    public static void goSangXinMainager(Context context) throws JSONException {
        goIntentSetting(context);
    }

    public static void goIntentSetting(Context context) throws JSONException {
        requestPermission(context, "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    public static void goOverlayIntentSetting(Context context) throws JSONException {
        requestPermission(context, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
    }

    public static void goCoolpadMainager(Context context) throws JSONException {
        if (!ToolUtils.whetherNeedOptScopedStoragePermission()) {
            doStartApplicationWithPackageName("com.yulong.android.security:remote", context);
        } else {
            goIntentSetting(context);
        }
    }

    public static void goOppoMainager(Context context) throws JSONException {
        if (!ToolUtils.whetherNeedOptScopedStoragePermission()) {
            doStartApplicationWithPackageName("com.coloros.safecenter", context);
        } else {
            goIntentSetting(context);
        }
    }

    public static void goVivoMainager(Context context) throws JSONException {
        if (!ToolUtils.whetherNeedOptScopedStoragePermission()) {
            doStartApplicationWithPackageName("com.bairenkeji.icaller", context);
        } else {
            goIntentSetting(context);
        }
    }

    public static void jumpOverlayPermissionPage(Context context) throws JSONException {
        if (Build.VERSION.SDK_INT >= 28) {
            goOverlayIntentSetting(context);
        } else {
            jumpPermissionPage(context);
        }
    }

    public static boolean hasOverlayPermission(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return Settings.canDrawOverlays(context);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
            return false;
        }
    }

    public static void goHuaWeiMainager(Context context) throws JSONException {
        try {
            Intent intent = new Intent(getPackageName());
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            if (!ToolUtils.whetherNeedOptScopedStoragePermission() && !isIntendedActivityValid(context, intent)) {
                goIntentSetting(context);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "gohua1wei1mai1", "java/lang/Exception", ProfileManager.VERSION);
            goIntentSetting(context);
        }
    }

    public static void goLGMainager(Context context) throws JSONException {
        try {
            Intent intent = new Intent(getPackageName());
            intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$AccessLockSummaryActivity"));
            if (!ToolUtils.whetherNeedOptScopedStoragePermission() && !isIntendedActivityValid(context, intent)) {
                goIntentSetting(context);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "golgmai1", "java/lang/Exception", ProfileManager.VERSION);
            goIntentSetting(context);
        }
    }

    public static void goMeizuMainager(Context context) throws JSONException {
        try {
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", getPackageName());
            if (!ToolUtils.whetherNeedOptScopedStoragePermission() && !isIntendedActivityValid(context, intent)) {
                goIntentSetting(context);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "gomeimai1", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            goIntentSetting(context);
        }
    }

    public static void goSonyMainager(Context context) throws JSONException {
        try {
            Intent intent = new Intent(getPackageName());
            intent.setComponent(new ComponentName("com.sonymobile.cta", "com.sonymobile.cta.SomcCTAMainActivity"));
            if (!ToolUtils.whetherNeedOptScopedStoragePermission() && !isIntendedActivityValid(context, intent)) {
                goIntentSetting(context);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "goson1mai1", "java/lang/Exception", ProfileManager.VERSION);
            goIntentSetting(context);
        }
    }

    public static boolean hasOverlayPermissionBelowMarshmallow(Context context) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            Class cls = Integer.TYPE;
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(AppOpsManager.class.getMethod("checkOp", cls, cls, String.class), appOpsManager, new Object[]{24, Integer.valueOf(Binder.getCallingUid()), context.getApplicationContext().getPackageName()})).intValue() != 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "haove1pebelmar4", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void goXiaoMiMainager(Context context) throws JSONException {
        String miuiVersion = getMiuiVersion();
        Intent intent = new Intent();
        if (!"V6".equals(miuiVersion) && !"V7".equals(miuiVersion)) {
            if (!"V8".equals(miuiVersion) && !"V9".equals(miuiVersion) && !"V10".equals(miuiVersion)) {
                if ("V11".equals(miuiVersion)) {
                    goOverlayIntentSetting(context);
                    return;
                } else {
                    goIntentSetting(context);
                    return;
                }
            }
            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            intent.putExtra("extra_pkgname", getPackageName());
        } else {
            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent.putExtra("extra_pkgname", getPackageName());
        }
        try {
            if (ToolUtils.whetherNeedOptScopedStoragePermission() || isIntendedActivityValid(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "goXiaoMiMainager", "java/lang/Exception", ProfileManager.VERSION);
            AdEventHandler.getInstance().sendAppLinkFailedUserEvent(5000, e.getMessage());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void jumpPermissionPage(Context context) throws JSONException {
        String str = Build.MANUFACTURER;
        str.getClass();
        switch (str.hashCode()) {
            case -1678088054:
                if (str.equals("Coolpad")) {
                    goCoolpadMainager(context);
                    return;
                }
                break;
            case -1675632421:
                if (str.equals("Xiaomi")) {
                    goXiaoMiMainager(context);
                    return;
                }
                break;
            case 2427:
                if (str.equals("LG")) {
                    goLGMainager(context);
                    return;
                }
                break;
            case 2432928:
                if (str.equals("OPPO")) {
                    goOppoMainager(context);
                    return;
                }
                break;
            case 2582855:
                if (str.equals("Sony")) {
                    goSonyMainager(context);
                    return;
                }
                break;
            case 3620012:
                if (str.equals("vivo")) {
                    goVivoMainager(context);
                    return;
                }
                break;
            case 74224812:
                if (str.equals("Meizu")) {
                    goMeizuMainager(context);
                    return;
                }
                break;
            case 1864941562:
                if (str.equals("samsung")) {
                    goSangXinMainager(context);
                    return;
                }
                break;
            case 2141820391:
                if (str.equals("HUAWEI")) {
                    goHuaWeiMainager(context);
                    return;
                }
                break;
        }
        goIntentSetting(context);
    }

    public static boolean isIntendedActivityValid(Context context, Intent intent) {
        if (intent != null && context != null) {
            try {
                if (context.getPackageManager().resolveActivity(intent, 0) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "isint19acval", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void doStartApplicationWithPackageName(String str, Context context) throws JSONException {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setPackage(m773xee69e9fb(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo));
                List listM774xa2b3c144 = m774xa2b3c144(context.getPackageManager(), intent, 0);
                for (int i = 0; i < listM774xa2b3c144.size(); i++) {
                }
                try {
                    ResolveInfo resolveInfo = (ResolveInfo) listM774xa2b3c144.iterator().next();
                    if (resolveInfo != null) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        String str2 = activityInfo.packageName;
                        String str3 = activityInfo.name;
                        Intent intent2 = new Intent("android.intent.action.MAIN");
                        intent2.addCategory("android.intent.category.LAUNCHER");
                        intent2.setComponent(new ComponentName(str2, str3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                        return;
                    }
                    AdEventHandler.getInstance().sendAppLinkFailedUserEvent(5001, "no resolve info");
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "dostapp2wpacna", "java/lang/Exception", ProfileManager.VERSION);
                    goIntentSetting(context);
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.ins.OverlayPermissionUtils", "dostapp2wpacna", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
        }
        goIntentSetting(context);
    }

    public static void requestPermission(Context context, String str) throws JSONException {
        Intent intent = new Intent(str);
        intent.setFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        try {
            if (ToolUtils.whetherNeedOptScopedStoragePermission() || isIntendedActivityValid(context, intent)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ins.OverlayPermissionUtils", "repe", "java/lang/Exception", ProfileManager.VERSION);
            AdEventHandler.getInstance().sendAppLinkFailedUserEvent(5000, e.getMessage());
        }
    }
}

package com.bytedance.minigame.merge.appbase.service.shortcut.util;

import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class ShortcutPermissionUtil {
    public static final String MARK = Build.MANUFACTURER.toLowerCase(Locale.US);

    /* renamed from: com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_-1288153350_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m604xffb30cf1(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1288153350);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static int com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_1018220577_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1018220577);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_474784690_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(474784690);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static String getPhoneBrand() {
        String str = MARK;
        if (str.contains("huawei")) {
            return "huawei";
        }
        if (str.contains("xiaomi")) {
            return "xiaomi";
        }
        if (str.contains("oppo")) {
            return "oppo";
        }
        if (str.contains("vivo")) {
            return "vivo";
        }
        return "other";
    }

    public static Intent openDefaultSetting(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    public static Intent openHWSetting(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
        return intent;
    }

    public static Intent openMZSetting(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return openDefaultSetting(context);
        }
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        intent.putExtra("packageName", context.getPackageName());
        intent.setComponent(new ComponentName("com.meizu.safe", "com.meizu.safe.security.AppSecActivity"));
        return intent;
    }

    public static Intent openOppoSetting(Context context) {
        Intent intent = new Intent();
        intent.putExtra("packageName", context.getPackageName());
        intent.setClassName("com.oppo.launcher", "com.oppo.launcher.shortcut.ShortcutSettingsActivity");
        if (hasActivity(context, intent)) {
            return intent;
        }
        intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
        return intent;
    }

    public static Intent openVivoSetting(Context context) {
        Intent intent = new Intent();
        intent.putExtra("packagename", context.getPackageName());
        intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
        if (hasActivity(context, intent)) {
            return intent;
        }
        intent.setComponent(new ComponentName("com.iqoo.secure", "com.iqoo.secure.safeguard.SoftPermissionDetailActivity"));
        return intent;
    }

    public static String getSystemProperty(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                Runtime runtime = Runtime.getRuntime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getprop ");
                sb.append(str);
                bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.se.sho2.uti.sho8", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                return line;
            }
        } catch (IOException e3) {
            e = e3;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                    return "";
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.mi.me.app.se.sho2.uti.sho8", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                    throw th;
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.mi.me.app.se.sho2.uti.sho8", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void goSettingPage(Context context) throws Throwable {
        Intent intentOpenDefaultSetting;
        String str = MARK;
        if (str.contains("huawei")) {
            intentOpenDefaultSetting = openHWSetting(context);
        } else if (str.contains("xiaomi")) {
            intentOpenDefaultSetting = openMISetting(context);
        } else if (str.contains("oppo")) {
            intentOpenDefaultSetting = openOppoSetting(context);
        } else if (str.contains("vivo")) {
            intentOpenDefaultSetting = openVivoSetting(context);
        } else if (str.contains("meizu")) {
            intentOpenDefaultSetting = openMZSetting(context);
        } else {
            intentOpenDefaultSetting = openDefaultSetting(context);
        }
        if (intentOpenDefaultSetting != null) {
            try {
                intentOpenDefaultSetting.putExtra("start_only_for_android", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "gosetpag", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("ShortcutPermissionUtil", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, openDefaultSetting(context));
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentOpenDefaultSetting);
    }

    public static int isColorOsPermissionGranted(Context context) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://settings/secure/launcher_shortcut_permission_settings"), null, null, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "iscolospegra1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("ShortcutPermissionUtil", e);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return 2;
            }
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_474784690_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "value"));
                if (!TextUtils.isEmpty(string) && string.contains(context.getApplicationContext().getPackageName())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(context.getApplicationContext().getPackageName());
                    sb.append(", 1");
                    boolean zContains = string.contains(StringBuilderCache.release(sb));
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return zContains ? 1 : 0;
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            return 2;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public static int isEmUIGrantedInternal(Context context) {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.hsm.permission.PermissionManager").getMethod("canSendBroadcast", Context.class, Intent.class), null, new Object[]{context, new Intent("com.android.launcher.action.INSTALL_SHORTCUT")});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                if (((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue()) {
                    return 1;
                }
                return 0;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "isemuigra1int1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ShortcutPermissionUtil", e);
            return 2;
        }
    }

    public static int isFunTouchOsPermissionGranted(Context context) {
        int i = 0;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse("content://com.bbk.launcher2.settings/favorites"), null, null, null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "isfun2toospegra1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("ShortcutPermissionUtil", e);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                return 2;
            }
            while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_1018220577_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "intent"));
                if (!TextUtils.isEmpty(string) && string.contains(context.getApplicationContext().getPackageName())) {
                    int i2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(com_bytedance_minigame_merge_appbase_service_shortcut_util_ShortcutPermissionUtil_1018220577_android_database_Cursor_getColumnIndex(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "shortcutPermission"));
                    if (i2 == 16 || i2 == 18) {
                        i = 1;
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return i;
                }
            }
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            return 2;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            throw th;
        }
    }

    public static Intent openMISetting(Context context) throws Throwable {
        String systemProperty = getSystemProperty("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(systemProperty) && !systemProperty.contains("V7") && !systemProperty.contains("V8")) {
            if (!TextUtils.isEmpty(systemProperty) && !systemProperty.contains("V9") && !systemProperty.contains("V10") && !systemProperty.contains("V11")) {
                return openDefaultSetting(context);
            }
            Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
            intent.putExtra("extra_pkgname", context.getPackageName());
            return intent;
        }
        Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent2.putExtra("extra_pkgname", context.getPackageName());
        return intent2;
    }

    public static boolean hasActivity(Context context, Intent intent) {
        if (m604xffb30cf1(context.getPackageManager(), intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP).size() > 0) {
            return true;
        }
        return false;
    }

    public static int isEmUIPermissionGranted(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (compareVersionName("10.1.0", str) <= 0) {
            return 2;
        }
        return isEmUIGrantedInternal(context);
    }

    public static int compareVersionName(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
            for (int i = 0; i < iMin; i++) {
                int i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                if (i2 != 0) {
                    return i2;
                }
            }
            return strArrSplit.length - strArrSplit2.length;
        }
        throw new RuntimeException("version name can not be null");
    }

    public static int isMiUIPermissionGranted(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (compareVersionName("11.0.6", str) < 0) {
            return 2;
        }
        try {
            Object systemService = context.getSystemService("appops");
            if (systemService instanceof AppOpsManager) {
                AppOpsManager appOpsManager = (AppOpsManager) systemService;
                Class<?> cls = appOpsManager.getClass();
                Class<?> cls2 = Integer.TYPE;
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getMethod("checkOpNoThrow", cls2, cls2, String.class), appOpsManager, new Object[]{(Integer) cls.getDeclaredField("OP_INSTALL_SHORTCUT").get(Integer.class), Integer.valueOf(context.getApplicationInfo().uid), context.getApplicationContext().getPackageName()});
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                    if (((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue() == 1) {
                        return 0;
                    }
                    return 1;
                }
            }
            return 2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.se.sho2.uti.sho8", "ismiuipegra1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("ShortcutPermissionUtil", e);
            return 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016 A[ADDED_TO_REGION, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int isRomPermissionGranted(android.content.Context r4, com.bytedance.minigame.merge.appbase.util.RomUtil.RomEntity r5) {
        /*
            if (r5 != 0) goto L6
            com.bytedance.minigame.merge.appbase.util.RomUtil$RomEntity r5 = com.bytedance.minigame.merge.appbase.util.RomUtil.getRomEntity()
        L6:
            java.lang.String r1 = r5.getRomType()
            r1.getClass()
            int r0 = r1.hashCode()
            r3 = 2
            r2 = 1
            switch(r0) {
                case -314765822: goto L62;
                case 3117372: goto L51;
                case 3351856: goto L40;
                case 97536331: goto L31;
                case 949547143: goto L24;
                case 1396500768: goto L17;
                default: goto L16;
            }
        L16:
            return r3
        L17:
            java.lang.String r0 = "funtouch"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            int r0 = isFunTouchOsPermissionGranted(r4)
            return r0
        L24:
            java.lang.String r0 = "coloros"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            int r0 = isColorOsPermissionGranted(r4)
            return r0
        L31:
            java.lang.String r0 = "flyme"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r1 < r0) goto L6c
            return r2
        L40:
            java.lang.String r0 = "miui"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = r5.getSpecificVersion()
            int r0 = isMiUIPermissionGranted(r4, r0)
            return r0
        L51:
            java.lang.String r0 = "emui"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = r5.getSpecificVersion()
            int r0 = isEmUIPermissionGranted(r4, r0)
            return r0
        L62:
            java.lang.String r0 = "primary"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            return r2
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.shortcut.util.ShortcutPermissionUtil.isRomPermissionGranted(android.content.Context, com.bytedance.minigame.merge.appbase.util.RomUtil$RomEntity):int");
    }
}

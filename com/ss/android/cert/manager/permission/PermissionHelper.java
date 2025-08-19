package com.ss.android.cert.manager.permission;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cert.manager.BytedCertSdkManager;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.ablity.ICertCompliance;
import com.ss.android.cert.manager.utils.SystemInfoTools;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class PermissionHelper {

    public interface OnPermissionEventListener {
        void onPermissionEvent(String str, JSONObject jSONObject);
    }

    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface PermissionRequestCallback {
        void onRequest(boolean z, boolean z2, HashMap<String, PermissionEntity> map, String str);
    }

    /* renamed from: com_ss_android_cert_manager_permission_PermissionHelper_-1667226315_android_content_Context_checkPermission, reason: not valid java name */
    public static int m759x195b1bf8(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1667226315));
        extraInfo.setHashTokenValue(-1667226315);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    /* renamed from: com_ss_android_cert_manager_permission_PermissionHelper_-345337297_android_app_Activity_shouldShowRequestPermissionRationale, reason: not valid java name */
    public static boolean m760x64cfde1a(Activity activity, String str) {
        if (HeliosOptimize.shouldSkip(102609, activity)) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102609, activity, objArr)) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-345337297));
        extraInfo.setHashTokenValue(-345337297);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : activity.shouldShowRequestPermissionRationale(str);
    }

    public static Intent getMeiZuPermissionPageIntent(Context context) {
        Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
        if (isActivityExistAndExported(context, intent)) {
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", context.getPackageName());
            return intent;
        }
        return null;
    }

    public static Intent getMiPermissionPageIntent(Context context) {
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        if (isActivityExistAndExported(context, intent)) {
            intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
            intent.putExtra("extra_pkgname", context.getPackageName());
            return intent;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static Intent getPermissionPageIntent(Context context) {
        Intent miPermissionPageIntent;
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        if (BytedCertSdkManager.getInstance().isOptPermissionRequest() && !TextUtils.isEmpty(lowerCase)) {
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -759499589:
                    if (lowerCase.equals("xiaomi")) {
                        miPermissionPageIntent = getMiPermissionPageIntent(context);
                        break;
                    }
                    break;
                case 3418016:
                    if (lowerCase.equals("oppo")) {
                        miPermissionPageIntent = getOppoPermissionPageIntent(context);
                        break;
                    }
                    break;
                case 103777484:
                    if (lowerCase.equals("meizu")) {
                        miPermissionPageIntent = getMeiZuPermissionPageIntent(context);
                        break;
                    }
                    break;
            }
            if (miPermissionPageIntent != null) {
                return miPermissionPageIntent;
            }
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    public static Intent getOppoPermissionPageIntent(Context context) {
        if (Build.VERSION.SDK_INT <= 23) {
            Intent component = new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
            Intent component2 = new Intent().setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionAppAllPermissionActivity"));
            Intent component3 = new Intent().setComponent(new ComponentName("com.google.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity"));
            if (isActivityExistAndExported(context, component)) {
                component.putExtra("pkg_name", context.getPackageName());
                component.putExtra("app_name", context.getResources().getString(context.getApplicationInfo().labelRes));
                component.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, PermissionHelper.class.getName());
                component.addFlags(268435456);
                return component;
            }
            if (isActivityExistAndExported(context, component2)) {
                component2.putExtra("packageName", context.getPackageName());
                component2.addFlags(268435456);
                return component2;
            }
            if (isActivityExistAndExported(context, component3)) {
                component3.putExtra("android.intent.extra.PACKAGE_NAME", context.getPackageName());
                component3.addFlags(268435456);
                return component3;
            }
            return null;
        }
        return null;
    }

    public static void openSettings(Activity activity, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, getPermissionPageIntent(activity), i);
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        return m760x64cfde1a(activity, str);
    }

    public static boolean checkSelfPermission(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, "android.permission.CAMERA") && Build.VERSION.SDK_INT <= 23) {
                return SystemInfoTools.isCameraValid();
            }
            if (m759x195b1bf8(context, str, Process.myPid(), Process.myUid()) == 0) {
                return true;
            }
            return false;
        }
        throw new IllegalArgumentException("permission is null");
    }

    public static boolean isActivityExistAndExported(Context context, Intent intent) {
        ActivityInfo activityInfo;
        if (context != null && intent != null) {
            try {
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 1);
                if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                    return activityInfo.exported;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.PermissionHelper", "isActivityExistAndExported", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static boolean isFulfill(Map<String, PermissionEntity> map, Map<String, PermissionEntity> map2) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        if (map2 == null || map2.isEmpty()) {
            return false;
        }
        Iterator<PermissionEntity> it = map.values().iterator();
        while (it.hasNext()) {
            if (!map2.containsKey(it.next().permission)) {
                return false;
            }
        }
        return true;
    }

    public static void checkRequestPermissions(Context context, OnPermissionEventListener onPermissionEventListener, PermissionRequest permissionRequest) {
        checkRequestPermissions(context, null, onPermissionEventListener, permissionRequest);
    }

    public static void requestPermissions(Activity activity, String[] strArr, int i) {
        ICertCompliance certCompliance = CertManager.getInstance().getCertCompliance();
        if (certCompliance != null) {
            certCompliance.requestPermissions(activity, strArr, i);
            return;
        }
        throw new NullPointerException("cert compliance is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$requestPermissions$0(String[] strArr, Activity activity, int i) {
        try {
            int[] iArr = new int[strArr.length];
            PackageManager packageManager = activity.getPackageManager();
            String packageName = activity.getPackageName();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
            }
            ((OnRequestPermissionsResultCallback) activity).onRequestPermissionsResult(i, strArr, iArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.cer.man.per.PermissionHelper", "lambda$requestPermissions$0", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void checkRequestPermissions(Context context, HashMap<String, String> map, OnPermissionEventListener onPermissionEventListener, PermissionRequest permissionRequest) {
        if (permissionRequest.callback != null && context != null) {
            HashMap<String, PermissionEntity> map2 = permissionRequest.entities;
            if (map2 != null && !map2.isEmpty()) {
                HashMap map3 = new HashMap();
                for (PermissionEntity permissionEntity : permissionRequest.entities.values()) {
                    if (!checkSelfPermission(context, permissionEntity.permission)) {
                        map3.put(permissionEntity.permission, permissionEntity);
                    }
                }
                if (map3.isEmpty()) {
                    permissionRequest.callback.onRequest(true, true, permissionRequest.entities, "none");
                    return;
                } else {
                    PermissionActivity.launch(context, permissionRequest.entities, permissionRequest.cancelable, map, permissionRequest.callback, onPermissionEventListener);
                    return;
                }
            }
            permissionRequest.callback.onRequest(true, true, permissionRequest.entities, "none");
        }
    }
}

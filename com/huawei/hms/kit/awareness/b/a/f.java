package com.huawei.hms.kit.awareness.b.a;

import X.C0HKI;
import X.C2215371BgS;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public final class f {
    public static int a(Context context, String str) {
        if (m705xf929bf03(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return 10102;
        }
        return context.getPackageManager().checkPermission("android.permission.ACCESS_FINE_LOCATION", str) != 0 ? 10101 : 0;
    }

    public static boolean a(Context context) {
        if (!g.a() && ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH") != 0) {
            c.c("PermissionChecker", "checkCoreSelfBlueToothPermission()-> BLUETOOTH denied", new Object[0]);
            return false;
        }
        if (!g.a() || ContextCompat.checkSelfPermission(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
            return true;
        }
        c.c("PermissionChecker", "checkCoreSelfBlueToothPermission()-> BLUETOOTH_CONNECT denied", new Object[0]);
        return false;
    }

    public static int b(Context context, String str) {
        if (m704x5e88fc82(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return 10102;
        }
        return context.getPackageManager().checkPermission("android.permission.ACCESS_COARSE_LOCATION", str) != 0 ? 10101 : 0;
    }

    /* renamed from: com_huawei_hms_kit_awareness_b_a_f_-1613540113_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m704x5e88fc82(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1613540113));
        extraInfo.setHashTokenValue(-1613540113);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    /* renamed from: com_huawei_hms_kit_awareness_b_a_f_-1613540114_android_content_Context_checkSelfPermission, reason: not valid java name */
    public static int m705xf929bf03(Context context, String str) {
        if (HeliosOptimize.shouldSkip(102608, context)) {
            return context.checkSelfPermission(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102608, context, objArr)) {
            return context.checkSelfPermission(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1613540114));
        extraInfo.setHashTokenValue(-1613540114);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102608, "android/content/Context", "checkSelfPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkSelfPermission(str);
    }

    public static boolean a(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        if (context.getPackageManager().checkPermission(str, str2) == -1) {
            return false;
        }
        String strLIZLLL = C0HKI.LIZLLL(str);
        if (strLIZLLL == null) {
            return true;
        }
        try {
            if (C2215371BgS.LIZIZ((AppOpsManager) context.getSystemService("appops"), strLIZLLL, context.getPackageManager().getPackageUid(str2, 0), str2) != 0) {
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" can not find the packageName.");
            sb.append(str2);
            c.d("PermissionChecker", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }
}

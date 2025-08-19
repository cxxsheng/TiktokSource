package com.bytedance.apm.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public class PermissionUtils {
    /* renamed from: com_bytedance_apm_util_PermissionUtils_-1697901860_android_content_Context_checkPermission, reason: not valid java name */
    public static int m341xaec701f3(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1697901860));
        extraInfo.setHashTokenValue(-1697901860);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    public static boolean isGrantSDCardWritePermission(Context context) {
        return checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean checkSelfPermission(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || m341xaec701f3(context, str, Process.myPid(), Process.myUid()) != 0) {
            return false;
        }
        return true;
    }
}

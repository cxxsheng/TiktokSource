package ms.bd.c;

import android.content.Context;
import android.os.Process;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public final class f1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a() {
        return a(com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "066dd3", new byte[]{32, 58, 65, 2, 84, 45, 55, 89, 119, 49, 51, 57, 76, 3, 72, 45, 60, 25, 41, 21, 2, 23, 96, 35, 104, 27, 4, 62, 65, 29, 30, 7, 113, 49, 111, 1}));
    }

    public static boolean a(String... strArr) {
        try {
            Context contextB = q0.a().b();
            for (String str : strArr) {
                if (m3600ms_bd_c_f1_803773462_android_content_Context_checkPermission(contextB, str, Process.myPid(), Process.myUid()) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ms_bd_c_f1_-803773462_android_content_Context_checkPermission, reason: not valid java name */
    public static int m3600ms_bd_c_f1_803773462_android_content_Context_checkPermission(Context context, String str, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-803773462));
        extraInfo.setHashTokenValue(-803773462);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }
}

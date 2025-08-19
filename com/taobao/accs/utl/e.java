package com.taobao.accs.utl;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class e {
    /* renamed from: com_taobao_accs_utl_e_-1589696893_android_os_StatFs_getAvailableBlocks, reason: not valid java name */
    public static int m1047xdb6b1300(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-1589696893);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    public static int com_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104011, statFs)) {
            return statFs.getAvailableBlocks();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104011, statFs, objArr)) {
            return statFs.getAvailableBlocks();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1356958722);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int availableBlocks = statFs.getAvailableBlocks();
        heliosApiHook.postInvoke(104011, "android/os/StatFs", "getAvailableBlocks", statFs, objArr, Integer.valueOf(availableBlocks), extraInfo, true);
        return availableBlocks;
    }

    public static long a() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (dataDirectory == null) {
                return -1L;
            }
            return dataDirectory.getUsableSpace();
        } catch (Throwable th) {
            ALog.e("AdapterUtilityImpl", "getUsableSpace", th, new Object[0]);
            return -1L;
        }
    }

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                return String.valueOf(((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled());
            } catch (Throwable th) {
                ALog.e("AdapterUtilityImpl", "Android above 7.0 isNotificationEnabled", th, new Object[0]);
                return "unknown";
            }
        }
        try {
            AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            String packageName = context.getApplicationContext().getPackageName();
            int i = applicationInfo.uid;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(AppOpsManager.class.getName());
            Class<?> cls = Integer.TYPE;
            boolean z = true;
            if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("checkOpNoThrow", cls, cls, String.class), appOpsManager, new Object[]{Integer.valueOf(((Integer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField(NotificationManagerCompat.OP_POST_NOTIFICATION).get(appOpsManager)).intValue()), Integer.valueOf(i), packageName})).intValue() != 0) {
                z = false;
            }
            return String.valueOf(z);
        } catch (Throwable th2) {
            ALog.e("AdapterUtilityImpl", "isNotificationEnabled", th2, new Object[0]);
            return "unknown";
        }
    }

    public static boolean a(String str, int i) {
        if (str == null) {
            return false;
        }
        try {
            StatFs statFs = new StatFs(str);
            int blockSize = statFs.getBlockSize();
            long jCom_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks = com_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks(statFs);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("st.getAvailableBlocks()=");
            sb.append(com_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks(statFs));
            sb.append(",st.getAvailableBlocks() * blockSize=");
            long j = blockSize;
            sb.append(com_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks(statFs) * j);
            ALog.d("FileCheckUtils", StringBuilderCache.release(sb), new Object[0]);
            if (com_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks(statFs) <= 10) {
                return false;
            }
            if (jCom_taobao_accs_utl_e_1356958722_android_os_StatFs_getAvailableBlocks * j <= i) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}

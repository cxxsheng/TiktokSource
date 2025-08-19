package com.bytedance.bdp.bdpbase.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class DateUtils extends android.text.format.DateUtils {
    public static String fillZero(int i) {
        StringBuilder sb;
        String str;
        if (i < 10) {
            sb = StringBuilderCache.get();
            str = "0";
        } else {
            sb = StringBuilderCache.get();
            str = "";
        }
        sb.append(str);
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static int trimZero(String str) {
        try {
            if (str.startsWith("0")) {
                str = str.substring(1);
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DateUtils", "trimZero", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String parseDate(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DateUtils", "pada", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String parseDateToSecond(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DateUtils", "parseDateToSecond", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isAmPm(android.content.Context r12) {
        /*
            android.content.ContentResolver r3 = r12.getContentResolver()
            java.lang.Class<android.provider.Settings$System> r0 = android.provider.Settings.System.class
            r4 = 102003(0x18e73, float:1.42937E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r0)
            java.lang.String r2 = "time_12_24"
            if (r0 != 0) goto L74
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r1 = 0
            r9[r1] = r3
            r0 = 1
            r9[r0] = r2
            java.lang.Class<android.provider.Settings$System> r0 = android.provider.Settings.System.class
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r0, r9)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;"
            r11.<init>(r1, r0)
            r0 = 1618248835(0x60748483, float:7.0477407E19)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 102003(0x18e73, float:1.42937E-40)
            java.lang.String r6 = "android/provider/Settings$System"
            java.lang.String r7 = "getString"
            java.lang.Class<android.provider.Settings$System> r8 = android.provider.Settings.System.class
            java.lang.String r10 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L65
            java.lang.String r6 = "android/provider/Settings$System"
            java.lang.String r7 = "getString"
            java.lang.Class<android.provider.Settings$System> r8 = android.provider.Settings.System.class
            java.lang.Object r10 = r1.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r10 = r1.getReturnValue()
        L5e:
            java.lang.String r0 = "12"
            boolean r0 = r0.equals(r10)
            return r0
        L65:
            java.lang.String r10 = android.provider.Settings.System.getString(r3, r2)
            java.lang.String r6 = "android/provider/Settings$System"
            java.lang.String r7 = "getString"
            java.lang.Class<android.provider.Settings$System> r8 = android.provider.Settings.System.class
            r12 = 1
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L5e
        L74:
            java.lang.String r10 = android.provider.Settings.System.getString(r3, r2)
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.DateUtils.isAmPm(android.content.Context):boolean");
    }

    public static int calculateDaysInMonth(int i, int i2) {
        String[] strArr = {ProfileManager.VERSION, "3", "5", "7", "8", "10", "12"};
        String[] strArr2 = {"4", "6", GeckoXAdapter.DEFAULT_BUCKET_ID, "11"};
        List listAsList = Arrays.asList(strArr);
        List listAsList2 = Arrays.asList(strArr2);
        if (listAsList.contains(String.valueOf(i2))) {
            return 31;
        }
        if (listAsList2.contains(String.valueOf(i2))) {
            return 30;
        }
        if (i <= 0) {
            return 29;
        }
        if ((i % 4 == 0 && i % 100 != 0) || i % 400 == 0) {
            return 29;
        }
        return 28;
    }
}

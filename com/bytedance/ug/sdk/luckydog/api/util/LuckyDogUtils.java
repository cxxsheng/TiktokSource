package com.bytedance.ug.sdk.luckydog.api.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;

/* loaded from: classes37.dex */
public class LuckyDogUtils {
    public static String LIZ;

    public static String getLuckyDogApiVersionName() {
        return "8.87.0-rc.5";
    }

    public static String getLuckyDogSdkVersionName() {
        ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
        if (luckyDogSDKImpl != null) {
            return luckyDogSDKImpl.getSDKVersionName();
        }
        return "";
    }

    public static String LIZ(Context context) {
        if (context == null) {
            LuckyDogLogger.i("LuckyDogUtils", "getAppVersionName() context为空，return");
            return LIZ;
        }
        if (!TextUtils.isEmpty(LIZ)) {
            return LIZ;
        }
        if (!LuckyDogSDKApiManager.getInstance().LJ()) {
            LuckyDogLogger.i("LuckyDogUtils", "getAppVersionName() 没有同意隐私弹窗，return");
            return "";
        }
        try {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogUtils", "gappvena", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            LuckyDogLogger.e("", e.getMessage());
        }
        if (LIZ == null) {
            LIZ = "";
        }
        return LIZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:2:0x0000, B:3:0x000c, B:5:0x0011, B:6:0x0033, B:9:0x003c, B:12:0x0045, B:15:0x004e, B:32:0x008b, B:34:0x008f, B:18:0x0057, B:21:0x0062, B:24:0x006d, B:27:0x0078, B:30:0x0083, B:36:0x0097), top: B:44:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void openAppMarket(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r1 = android.os.Build.BRAND     // Catch: java.lang.Exception -> La5
            java.util.Locale r0 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = r1.toLowerCase(r0)     // Catch: java.lang.Exception -> La5
            int r0 = r1.hashCode()     // Catch: java.lang.Exception -> La5
            switch(r0) {
                case -1320380160: goto L33;
                case -1206476313: goto L3c;
                case -934971466: goto L45;
                case -759499589: goto L4e;
                case 3418016: goto L57;
                case 3620012: goto L62;
                case 97536331: goto L6d;
                case 99462250: goto L78;
                case 108389869: goto L83;
                case 1864941562: goto L97;
                default: goto Lf;
            }     // Catch: java.lang.Exception -> La5
        Lf:
            java.lang.String r3 = "market://details?id="
        L11:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Exception -> La5
            java.lang.String r1 = "android.intent.action.VIEW"
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> La5
            r0.append(r3)     // Catch: java.lang.Exception -> La5
            r0.append(r5)     // Catch: java.lang.Exception -> La5
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)     // Catch: java.lang.Exception -> La5
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> La5
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> La5
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r2.addFlags(r0)     // Catch: java.lang.Exception -> La5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r4, r2)     // Catch: java.lang.Exception -> La5
            goto La3
        L33:
            java.lang.String r0 = "oneplus"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            goto L5f
        L3c:
            java.lang.String r0 = "huawei"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            goto L80
        L45:
            java.lang.String r0 = "realme"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            goto L5f
        L4e:
            java.lang.String r0 = "xiaomi"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            goto L8b
        L57:
            java.lang.String r0 = "oppo"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
        L5f:
            java.lang.String r3 = "oppomarket://details?packagename="
            goto L11
        L62:
            java.lang.String r0 = "vivo"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            java.lang.String r3 = "vivoMarket://details?id="
            goto L11
        L6d:
            java.lang.String r0 = "flyme"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            java.lang.String r3 = "mstore://details?packagename="
            goto L11
        L78:
            java.lang.String r0 = "honor"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
        L80:
            java.lang.String r3 = "appmarket://details?id="
            goto L11
        L83:
            java.lang.String r0 = "redmi"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
        L8b:
            boolean r0 = X.C204980152p.LIZ     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto L93
            X.C204980152p.LIZ(r4, r5)     // Catch: java.lang.Exception -> La5
            goto La4
        L93:
            java.lang.String r3 = "mimarket://details?id="
            goto L11
        L97:
            java.lang.String r0 = "samsung"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Exception -> La5
            if (r0 == 0) goto Lf
            java.lang.String r3 = "samsungapps://ProductDetail/"
            goto L11
        La3:
            return
        La4:
            return
        La5:
            r4 = move-exception
            java.lang.String r3 = "c.b.ug.sd.luc.api.uti.LuckyDogUtils"
            java.lang.String r2 = "openAppMarket"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            java.lang.String r1 = "LuckyDogUtils"
            java.lang.String r0 = "手机无应用商店，安装失败"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils.openAppMarket(android.content.Context, java.lang.String):void");
    }
}

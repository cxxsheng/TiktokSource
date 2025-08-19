package com.huawei.hms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.AGConnectOptionsBuilder;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;

/* loaded from: classes3.dex */
public class AGCUtils {
    public static boolean c(Context context) {
        return context.getPackageName().equals(HMSPackageManager.getInstance(context).getHMSPackageNameForMultiService());
    }

    public static String a(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get(Constants.HUAWEI_HMS_CLIENT_APPID)) != null) {
                String strValueOf = String.valueOf(obj);
                if (strValueOf.startsWith("appid=")) {
                    return strValueOf.substring(6);
                }
                return strValueOf;
            }
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.");
            return "";
        } catch (RuntimeException e) {
            HMSLog.e("AGCUtils", "In getMetaDataAppId, Failed to read meta data for the AppID.", e);
            return "";
        }
    }

    public static String b(Context context) {
        Bundle bundle;
        Object obj;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to get 'PackageManager' instance.");
            return "";
        }
        try {
            ApplicationInfo applicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("com.huawei.hms.client.cpid")) != null) {
                String strValueOf = String.valueOf(obj);
                if (strValueOf.startsWith("cpid=")) {
                    return strValueOf.substring(5);
                }
                return strValueOf;
            }
            HMSLog.i("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.");
            return "";
        } catch (RuntimeException e) {
            HMSLog.e("AGCUtils", "In getMetaDataCpId, Failed to read meta data for the CpId.", e);
            return "";
        }
    }

    public static String getAppId(Context context) throws IOException {
        String string;
        if (c(context)) {
            string = a(context, "client/app_id");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        } else {
            string = null;
        }
        try {
            AGConnectInstance aGConnectInstance = AGConnectInstance.getInstance();
            if (aGConnectInstance.getContext() != context) {
                aGConnectInstance = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(context));
            }
            string = aGConnectInstance.getOptions().getString("client/app_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get appId with AGConnectServicesConfig failed");
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strA = a(context);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        return a(context, "client/app_id");
    }

    public static String getCpId(Context context) {
        String string;
        if (c(context)) {
            return a(context, "client/cp_id");
        }
        try {
            AGConnectInstance aGConnectInstance = AGConnectInstance.getInstance();
            if (aGConnectInstance.getContext() != context) {
                aGConnectInstance = AGConnectInstance.buildInstance(new AGConnectOptionsBuilder().build(context));
            }
            string = aGConnectInstance.getOptions().getString("client/cp_id");
        } catch (NullPointerException unused) {
            HMSLog.e("AGCUtils", "Get cpid with AGConnectServicesConfig failed");
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String strB = b(context);
        if (!TextUtils.isEmpty(strB)) {
            return strB;
        }
        return a(context, "client/cp_id");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String r6 = "Get "
            java.lang.String r3 = "AGCUtils"
            java.lang.String r5 = ""
            r4 = 0
            com.huawei.agconnect.AGConnectOptionsBuilder r2 = new com.huawei.agconnect.AGConnectOptionsBuilder     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            r2.<init>()     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            android.content.res.Resources r0 = r7.getResources()     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            android.content.res.AssetManager r1 = r0.getAssets()     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            java.lang.String r0 = "agconnect-services.json"
            java.io.InputStream r4 = r1.open(r0)     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            r2.setInputStream(r4)     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            com.huawei.agconnect.AGConnectOptions r0 = r2.build(r7)     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            java.lang.String r1 = r0.getString(r8)     // Catch: java.lang.NullPointerException -> L26 java.io.IOException -> L41 java.lang.Throwable -> L7f
            goto L5c
        L26:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7f
            r1.append(r6)     // Catch: java.lang.Throwable -> L7f
            r1.append(r8)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = " with AGConnectServicesConfig failed: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7f
            r1.append(r2)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7f
            com.huawei.hms.support.log.HMSLog.e(r3, r0)     // Catch: java.lang.Throwable -> L7f
            goto L5b
        L41:
            r2 = move-exception
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7f
            r1.append(r6)     // Catch: java.lang.Throwable -> L7f
            r1.append(r8)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = " failed: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7f
            r1.append(r2)     // Catch: java.lang.Throwable -> L7f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7f
            com.huawei.hms.support.log.HMSLog.e(r3, r0)     // Catch: java.lang.Throwable -> L7f
        L5b:
            r1 = r5
        L5c:
            com.huawei.hms.utils.IOUtils.closeQuietly(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L66
            return r1
        L66:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "The "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = " is null."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.huawei.hms.support.log.HMSLog.e(r3, r0)
            return r5
        L7f:
            r0 = move-exception
            com.huawei.hms.utils.IOUtils.closeQuietly(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.common.util.AGCUtils.a(android.content.Context, java.lang.String):java.lang.String");
    }
}

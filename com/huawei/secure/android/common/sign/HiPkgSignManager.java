package com.huawei.secure.android.common.sign;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.util.LogsUtil;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class HiPkgSignManager {
    /* renamed from: com_huawei_secure_android_common_sign_HiPkgSignManager_-1945084561_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m718xd3004ecd(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1945084561);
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

    public static String com_huawei_secure_android_common_sign_HiPkgSignManager_382235965_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(382235965);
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

    public static List<String> a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        if (signatureArr != null && signatureArr.length != 0) {
            for (Signature signature : signatureArr) {
                arrayList.add(b(signature.toByteArray()));
            }
        }
        return arrayList;
    }

    public static String b(byte[] bArr) {
        try {
            return a(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NoSuchAlgorithmException");
            sb.append(e.getMessage());
            LogsUtil.e("HiPkgSignManager", StringBuilderCache.release(sb));
            return "";
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            if ((b & 255) < 16) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("0");
                sb.append(Integer.toHexString(bArr[i] & 255));
                stringBuffer.append(StringBuilderCache.release(sb));
            } else {
                stringBuffer.append(Integer.toHexString(b & 255));
            }
        }
        return stringBuffer.toString().toUpperCase(Locale.ENGLISH);
    }

    public static String getInstalledAppHash(Context context, String str) {
        byte[] installedAPPSignature = getInstalledAPPSignature(context, str);
        if (installedAPPSignature != null && installedAPPSignature.length > 0) {
            return b(installedAPPSignature);
        }
        return "";
    }

    public static String getUnInstalledAPPPackageName(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            PackageInfo packageInfoA = a(context, str);
            if (packageInfoA == null) {
                return "";
            }
            return m718xd3004ecd(packageInfoA);
        }
        LogsUtil.e("HiPkgSignManager", "archiveFilePath is null or context is null");
        return "";
    }

    public static String getUnInstalledAppHash(Context context, String str) {
        byte[] unInstalledAPPSignature = getUnInstalledAPPSignature(context, str);
        if (unInstalledAPPSignature != null && unInstalledAPPSignature.length > 0) {
            return b(unInstalledAPPSignature);
        }
        return "";
    }

    public static PackageInfo a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageArchiveInfo(str, 64);
            }
            return null;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception : ");
            sb.append(e.getMessage());
            LogsUtil.e("HiPkgSignManager", StringBuilderCache.release(sb), true);
            return null;
        }
    }

    public static byte[] getUnInstalledAPPSignature(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            PackageInfo packageInfoA = a(context, str);
            if (packageInfoA != null) {
                Signature signature = packageInfoA.signatures[0];
                if (signature != null) {
                    return signature.toByteArray();
                }
            } else {
                LogsUtil.e("HiPkgSignManager", "PackageInfo is null ");
            }
            return new byte[0];
        }
        LogsUtil.e("HiPkgSignManager", "archiveFilePath is null or context is null");
        return new byte[0];
    }

    public static byte[] getInstalledAPPSignature(Context context, String str) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 64)) != null) {
                    return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PackageManager.NameNotFoundException : ");
                sb.append(e.getMessage());
                LogsUtil.e("HiPkgSignManager", StringBuilderCache.release(sb), true);
            } catch (Exception e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception : ");
                sb2.append(e2.getMessage());
                LogsUtil.e("HiPkgSignManager", StringBuilderCache.release(sb2), true);
            }
            return new byte[0];
        }
        LogsUtil.e("HiPkgSignManager", "packageName is null or context is null");
        return new byte[0];
    }

    public static List<String> getInstalledAppHashV2V3(Context context, String str) {
        PackageManager packageManager;
        Signature[] signatureArr;
        SigningInfo signingInfo;
        try {
            packageManager = context.getPackageManager();
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 134217728);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || (signingInfo = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signingInfo) == null) {
                return null;
            }
            if (signingInfo.hasMultipleSigners()) {
                return a(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signingInfo.getApkContentsSigners());
            }
            return a(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signingInfo.getSigningCertificateHistory());
        }
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 64);
        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2 != null && (signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo2.signatures) != null && signatureArr.length != 0 && signatureArr[0] != null) {
            return a(signatureArr);
        }
        return null;
    }

    public static boolean doCheckInstalled(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && context != null) {
            return str.equalsIgnoreCase(getInstalledAppHash(context, str2));
        }
        return false;
    }

    public static boolean doCheckInstalledV2V3(Context context, List<String> list, String str) {
        List<String> installedAppHashV2V3;
        if (TextUtils.isEmpty(str) || list == null || context == null || (installedAppHashV2V3 = getInstalledAppHashV2V3(context, str)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
        }
        Iterator<String> it2 = installedAppHashV2V3.iterator();
        while (it2.hasNext()) {
            if (!arrayList.contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean doCheckArchiveApk(Context context, String str, String str2, String str3) {
        PackageInfo packageInfoA;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || context == null || TextUtils.isEmpty(str3) || (packageInfoA = a(context, str2)) == null) {
            return false;
        }
        String strB = b(packageInfoA.signatures[0].toByteArray());
        String strCom_huawei_secure_android_common_sign_HiPkgSignManager_382235965_android_content_pm_PackageInfo_packageName = com_huawei_secure_android_common_sign_HiPkgSignManager_382235965_android_content_pm_PackageInfo_packageName(packageInfoA);
        if (!str.equalsIgnoreCase(strB) || !str3.equals(strCom_huawei_secure_android_common_sign_HiPkgSignManager_382235965_android_content_pm_PackageInfo_packageName)) {
            return false;
        }
        return true;
    }
}

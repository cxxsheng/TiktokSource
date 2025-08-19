package com.bytedance.common.utility;

import android.content.Context;
import android.content.pm.Signature;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class SignUtils {
    public static byte[] getApkSignature(String str) {
        try {
            Signature[] apkSignaturesCompatible = getApkSignaturesCompatible(str);
            if (apkSignaturesCompatible == null) {
                return null;
            }
            return apkSignaturesCompatible[0].toByteArray();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.SignUtils", "getApkSignature", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Signature[] getAppSignatures(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64).signatures;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.SignUtils", "getAppSignatures", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static Signature[] getApkSignaturesCompatible(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.pm.PackageParser");
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            new DisplayMetrics().setToDefaults();
            Class<?> cls = Integer.TYPE;
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("parsePackage", File.class, cls);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{new File(str), 64});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("collectCertificates", objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass(), cls), objNewInstance, new Object[]{objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, 64});
            return (Signature[]) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("mSignatures").get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.SignUtils", "getApkSignaturesCompatible", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static boolean checkSignature(Context context, String str) {
        Signature[] appSignatures;
        Signature[] apkSignatures = getApkSignatures(context, str);
        if (apkSignatures == null || (appSignatures = getAppSignatures(context)) == null) {
            return true;
        }
        for (Signature signature : appSignatures) {
            for (Signature signature2 : apkSignatures) {
                if (signature.equals(signature2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Signature[] getApkSignatures(Context context, String str) {
        Signature[] signatureArr;
        try {
            signatureArr = context.getPackageManager().getPackageArchiveInfo(str, 64).signatures;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.SignUtils", "getApkSignatures", "java/lang/Exception", ProfileManager.VERSION);
            signatureArr = null;
        }
        if (signatureArr == null) {
            return getApkSignaturesCompatible(str);
        }
        return signatureArr;
    }
}

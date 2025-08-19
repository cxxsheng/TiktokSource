package com.bytedance.wttsharesdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class TTSDKUtils {
    public static final char[] hexNums = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static boolean isAppKeyValid(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean isEmpty(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static String digest(String str) {
        try {
            return digest(str.getBytes());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "digest", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String getToutiaoPackageName(Context context) {
        if (isAppInstalled(context, "com.ss.android.article.local")) {
            return "com.ss.android.article.local";
        }
        if (isAppInstalled(context, "com.ss.android.article.news")) {
            return "com.ss.android.article.news";
        }
        return "";
    }

    public static boolean isAppSupportAPI(Context context) {
        if (!isAppSupportAPI(context, "com.ss.android.article.news") && !isAppSupportAPI(context, "com.ss.android.article.local")) {
            return false;
        }
        return true;
    }

    public static boolean isToutiaoInstalled(Context context) {
        if (!isAppInstalled(context, "com.ss.android.article.news") && !isAppInstalled(context, "com.ss.android.article.local")) {
            return false;
        }
        return true;
    }

    public static String getSignDigest(Context context) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 64);
            int i = 0;
            while (true) {
                Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
                if (i >= signatureArr.length) {
                    return null;
                }
                byte[] byteArray = signatureArr[i].toByteArray();
                if (byteArray != null) {
                    return digest(byteArray);
                }
                i++;
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "getSignDigest", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.wttsharesdk.TTSDKUtils", "getSignDigest", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String digest(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b = bArrDigest[i2];
                int i3 = i + 1;
                char[] cArr2 = hexNums;
                cArr[i] = cArr2[(b >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = cArr2[b & 15];
            }
            return new String(cArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "digest", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static boolean isImageListUriValid(List<Uri> list) {
        if (list.size() > 9) {
            return false;
        }
        Iterator<Uri> it = list.iterator();
        while (it.hasNext()) {
            String path = it.next().getPath();
            if (TextUtils.isEmpty(path) || !new File(path).exists()) {
                return false;
            }
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
                if (options.outWidth == -1 || options.outHeight == -1) {
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.wttsharesdk.TTSDKUtils", "isImageListUriValid", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    public static String getWttShareSDKVersion(Context context, String str) {
        Bundle bundle;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128);
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                    return bundle.getString("WTTSHARE_SDK_VERSION");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "getWttShareSDKVersion", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) != null) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "isappins3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isAppSupportAPI(Context context, int i) {
        if (!isAppSupportAPI(context, "com.ss.android.article.news", i) && !isAppSupportAPI(context, "com.ss.android.article.local", i)) {
            return false;
        }
        return true;
    }

    public static boolean ttPublisherExported(Context context, String str) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, "com.ss.android.publish.send.TTSendPostActivity"));
        intent.setAction("com.toutiao.sdk.action.SHARE_POST");
        ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(context.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported) {
            return true;
        }
        return false;
    }

    public static int compareVersion(String str, String str2) {
        if (isEmpty(str) || isEmpty(str2)) {
            return Integer.MIN_VALUE;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        if (strArrSplit.length != strArrSplit2.length) {
            return Integer.MIN_VALUE;
        }
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                int iIntValue = Integer.valueOf(strArrSplit[i]).intValue();
                int iIntValue2 = Integer.valueOf(strArrSplit2[i]).intValue();
                if (iIntValue <= iIntValue2) {
                    if (iIntValue < iIntValue2) {
                        return -1;
                    }
                } else {
                    return 1;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.TTSDKUtils", "com13ve", "java/lang/Exception", ProfileManager.VERSION);
                return Integer.MIN_VALUE;
            }
        }
        return 0;
    }

    public static boolean isAppSupportAPI(Context context, String str) {
        if (context == null || !isAppInstalled(context, str)) {
            return false;
        }
        String wttShareSDKVersion = getWttShareSDKVersion(context, str);
        if (TextUtils.isEmpty(wttShareSDKVersion) || compareVersion(wttShareSDKVersion, "2.0.0") < 0) {
            return false;
        }
        return ttPublisherExported(context, str);
    }

    public static boolean isAppSupportAPI(Context context, String str, int i) {
        if (context == null || !isAppInstalled(context, str)) {
            return false;
        }
        String wttShareSDKVersion = getWttShareSDKVersion(context, str);
        if (i == 1) {
            if (TextUtils.isEmpty(wttShareSDKVersion) || compareVersion(wttShareSDKVersion, "1.0.0") < 0) {
                return false;
            }
        } else if (i != 2 || TextUtils.isEmpty(wttShareSDKVersion) || compareVersion(wttShareSDKVersion, "2.0.0") < 0) {
            return false;
        }
        return ttPublisherExported(context, str);
    }
}

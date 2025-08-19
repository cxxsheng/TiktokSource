package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.IPrivacyPolicyCallback;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class SecurityUtils {
    public static Boolean isSecure;

    /* renamed from: com_ss_android_socialbase_appdownloader_util_SecurityUtils_-6807119_android_telephony_TelephonyManager_getSimState, reason: not valid java name */
    public static int m794x26812fa7(TelephonyManager telephonyManager) {
        if (HeliosOptimize.shouldSkip(102048, telephonyManager)) {
            return telephonyManager.getSimState();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102048, telephonyManager, objArr)) {
            return telephonyManager.getSimState();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-6807119);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102048, "android/telephony/TelephonyManager", "getSimState", telephonyManager, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager.getSimState();
    }

    public static boolean isRoot() {
        if (getRoSecureProp() == 0) {
            return true;
        }
        return isSUExist();
    }

    public static boolean isSecure() {
        Boolean bool = isSecure;
        if (bool != null && !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public static int getRoSecureProp() {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{decode("726f2e736563757265")});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                if (str != null && "0".equals(str)) {
                    return 0;
                }
                return 1;
            }
            return 1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "getRoSecureProp", "java/lang/Exception", ProfileManager.VERSION);
            return 1;
        }
    }

    public static boolean isFridaExist() throws UnknownHostException {
        try {
            InetAddress.getByName(decode("3132372e302e302e31"));
            new Socket("3132372e302e302e31", Integer.parseInt(decode("3237303432")));
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "isFridaExist", "java/io/IOException", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isSUExist() {
        try {
            String[] strArr = {decode("2f7362696e2f7375"), decode("2f73797374656d2f62696e2f7375"), decode("2f73797374656d2f7862696e2f7375"), decode("2f646174612f6c6f63616c2f7862696e2f7375"), decode("2f646174612f6c6f63616c2f62696e2f7375"), decode("2f73797374656d2f73642f7862696e2f7375"), decode("2f73797374656d2f62696e2f6661696c736166652f7375"), decode("2f646174612f6c6f63616c2f7375")};
            int i = 0;
            while (!new File(strArr[i]).exists()) {
                i++;
                if (i >= 8) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "isSUExist", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean findHookAppFile() throws IOException {
        try {
            HashSet hashSet = new HashSet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/maps");
            BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.endsWith(".so") || line.endsWith(".jar")) {
                    hashSet.add(line.substring(line.lastIndexOf(" ") + 1));
                }
            }
            bufferedReader.close();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!str.contains(decode("636f6d2e73617572696b2e737562737472617465")) && !str.contains(decode("58706f7365644272696467652e6a6172")) && !str.contains(decode("6c696273616e64686f6f6b2e656478702e736f"))) {
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "findHookAppFile", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String decode(String str) {
        return DownloadUtils.hexToString(str);
    }

    public static boolean isXposedExist(Context context) {
        if (!findHookAppFile() && !findHookAppName(context)) {
            return false;
        }
        return true;
    }

    public static boolean isDebug(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 2) == 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "isde", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean hasSimCard(Context context) {
        try {
            int iM794x26812fa7 = m794x26812fa7((TelephonyManager) context.getSystemService("phone"));
            if (iM794x26812fa7 == 1 || iM794x26812fa7 == 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.sec30", "hasSimCard", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isUsbCharging(Context context) {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        if ((RomUtils.isEmui() && Build.VERSION.SDK_INT <= 23) || (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null || intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("plugged", -1) != 2) {
            return false;
        }
        return true;
    }

    public static boolean findHookAppName(Context context) {
        List listAsList = Arrays.asList(decode("64652e726f62762e616e64726f69642e78706f736564"), decode("636f6d2e746f706a6f686e77752e6d616769736b"), decode("696f2e76612e6578706f736564"), decode("636f6d2e77696e642e636f74746572"), decode("6f72672e6d656f776361742e656478706f7365642e6d616e61676572"), decode("6d652e7765697368752e657870"), decode("636f6d2e73617572696b2e737562737472617465"));
        PackageManager packageManager = context.getPackageManager();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            try {
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "findHookAppName", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, (String) it.next(), 0) != null) {
                return true;
            }
        }
        return false;
    }

    public static synchronized void init(Context context) {
        boolean z;
        if (isSecure == null) {
            try {
                IPrivacyPolicyCallback privacyPolicyCallback = AppDownloader.getInstance().getPrivacyPolicyCallback();
                if (privacyPolicyCallback != null && !privacyPolicyCallback.isUserAgreePrivacyPolicy()) {
                    isSecure = Boolean.FALSE;
                    Logger.globalError("SecurityUtils", "init", "Before UserAgreePrivacyPolicy");
                    return;
                }
                if (!isRoot() && !isDebug(context) && !isUsbCharging(context) && hasSimCard(context) && !isFridaExist() && !isXposedExist(context)) {
                    z = true;
                } else {
                    z = false;
                }
                isSecure = Boolean.valueOf(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.sec30", "in", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}

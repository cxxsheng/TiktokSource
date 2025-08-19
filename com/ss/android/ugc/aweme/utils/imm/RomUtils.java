package com.ss.android.ugc.aweme.utils.imm;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.refact.RuntimeOptInvoker;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* loaded from: classes3.dex */
public class RomUtils {
    public static int is360Rom = 3;
    public static int isHuaweiRom = 3;
    public static int isLenovoRom = 3;
    public static int isLetvRom = 3;
    public static int isMeizuRom = 3;
    public static int isMiuiRom = 3;
    public static int isOppoRom = 3;
    public static int isSmartisanRom = 3;
    public static int isVivoRom = 3;

    public static boolean isGoogle() {
        return "Google".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean isHonorRom() {
        return "honor".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean isHuaweiOrHonor() {
        if (!isHuaweiRom() && !isHonorRom()) {
            return false;
        }
        return true;
    }

    public static boolean isMIUI6Later() throws Throwable {
        int miuiVersion = getMiuiVersion();
        if (miuiVersion == -1 || miuiVersion < 6) {
            return false;
        }
        return true;
    }

    public static boolean isSumsang() {
        return "samsung".equalsIgnoreCase(Build.BRAND);
    }

    public static String getMeizuOSVersion() {
        if (isMeizuRom()) {
            return getSystemProperty("ro.build.display.id");
        }
        return "";
    }

    public static boolean checkIs360Rom() {
        int i;
        Boolean boolInvokeCheckIs360Rom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeCheckIs360Rom();
        if (boolInvokeCheckIs360Rom != null) {
            return boolInvokeCheckIs360Rom.booleanValue();
        }
        int i2 = is360Rom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("QiKU")) {
            i = 1;
        } else {
            i = 2;
        }
        is360Rom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static int getMiuiVersion() throws Throwable {
        String systemProperty = getSystemProperty("ro.miui.ui.version.name");
        if (TextUtils.isEmpty(systemProperty)) {
            try {
                return Integer.parseInt(systemProperty.substring(1));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "gmiuve", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static boolean isHuaweiRom() {
        int i;
        Boolean boolInvokeHuaweiRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeHuaweiRom();
        if (boolInvokeHuaweiRom != null) {
            return boolInvokeHuaweiRom.booleanValue();
        }
        int i2 = isHuaweiRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
            i = 1;
        } else {
            i = 2;
        }
        isHuaweiRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isLetvRom() {
        int i;
        Boolean boolInvokeLetvRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeLetvRom();
        if (boolInvokeLetvRom != null) {
            return boolInvokeLetvRom.booleanValue();
        }
        int i2 = isLetvRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(getSystemProperty("ro.letv.eui"))) {
            i = 1;
        } else {
            i = 2;
        }
        isLetvRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isMeizuRom() throws Throwable {
        int i;
        Boolean boolInvokeMeizuROM = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeMeizuROM();
        if (boolInvokeMeizuROM != null) {
            return boolInvokeMeizuROM.booleanValue();
        }
        int i2 = isMeizuRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String systemProperty = getSystemProperty("ro.build.display.id");
        if (!TextUtils.isEmpty(systemProperty) && systemProperty.toLowerCase().contains("flyme")) {
            i = 1;
        } else {
            i = 2;
        }
        isMeizuRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isMiuiRom() {
        int i;
        Boolean boolInvokeMiuiRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeMiuiRom();
        if (boolInvokeMiuiRom != null) {
            return boolInvokeMiuiRom.booleanValue();
        }
        int i2 = isMiuiRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name"))) {
            i = 1;
        } else {
            i = 2;
        }
        isMiuiRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isOppoRom() throws Throwable {
        int i;
        Boolean boolInvokeOppoRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeOppoRom();
        if (boolInvokeOppoRom != null) {
            return boolInvokeOppoRom.booleanValue();
        }
        int i2 = isOppoRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String systemProperty = getSystemProperty("ro.product.brand");
        if (!TextUtils.isEmpty(systemProperty) && systemProperty.toLowerCase().contains("oppo")) {
            i = 1;
        } else {
            i = 2;
        }
        isOppoRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isSmartisan() {
        int i;
        Boolean boolInvokeSmartisan = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeSmartisan();
        if (boolInvokeSmartisan != null) {
            return boolInvokeSmartisan.booleanValue();
        }
        int i2 = isSmartisanRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        if (!TextUtils.isEmpty(getSystemProperty("ro.smartisan.version"))) {
            i = 1;
        } else {
            i = 2;
        }
        isSmartisanRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static boolean isVivoRom() throws Throwable {
        int i;
        Boolean boolInvokeVivoRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeVivoRom();
        if (boolInvokeVivoRom != null) {
            return boolInvokeVivoRom.booleanValue();
        }
        int i2 = isVivoRom;
        if (i2 != 3) {
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String systemProperty = getSystemProperty("ro.vivo.os.name");
        if (!TextUtils.isEmpty(systemProperty) && systemProperty.toLowerCase().contains("funtouch")) {
            i = 1;
        } else {
            i = 2;
        }
        isVivoRom = i;
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static String getManufacturerSimpleName() {
        if (isHuaweiRom()) {
            return "Huawei";
        }
        if (isGoogle()) {
            return "Pixel";
        }
        if (isLenovoRom()) {
            return "Lenovo";
        }
        if (isLetvRom()) {
            return "Letv";
        }
        if (isMeizuRom()) {
            return "Meizu";
        }
        if (isMiuiRom()) {
            return "Miui";
        }
        if (isVivoRom()) {
            return "Vivo";
        }
        if (isOppoRom()) {
            return "Oppo";
        }
        if (isSmartisan()) {
            return "Smartisan";
        }
        if (checkIs360Rom()) {
            return "360";
        }
        return "other";
    }

    public static boolean isFlymeOS4Later() {
        int iIntValue;
        String meizuOSVersion = getMeizuOSVersion();
        if (!meizuOSVersion.isEmpty()) {
            try {
                if (meizuOSVersion.toLowerCase(Locale.getDefault()).contains("os")) {
                    iIntValue = Integer.valueOf(meizuOSVersion.substring(9, 10)).intValue();
                } else {
                    iIntValue = Integer.valueOf(meizuOSVersion.substring(6, 7)).intValue();
                }
                if (iIntValue < 4) {
                    return false;
                }
                return true;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "isFlymeOS4Later", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isLenovoRom() throws Throwable {
        Boolean boolInvokeLenovoRom = RuntimeOptInvoker.createIRuntimeOptInvokerbyMonsterPlugin(false).invokeLenovoRom();
        if (boolInvokeLenovoRom != null) {
            return boolInvokeLenovoRom.booleanValue();
        }
        int i = isLenovoRom;
        if (i != 3) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        String str = Build.FINGERPRINT;
        int i2 = 2;
        if (!TextUtils.isEmpty(str)) {
            if (str.contains("VIBEUI_V2")) {
                i2 = 1;
            }
            isLenovoRom = i2;
            if (i2 != 1) {
                return false;
            }
            return true;
        }
        String systemProperty = getSystemProperty("ro.build.version.incremental");
        if (!TextUtils.isEmpty(systemProperty) && systemProperty.contains("VIBEUI_V2")) {
            i2 = 1;
        }
        isLenovoRom = i2;
        if (i2 != 1) {
            return false;
        }
        return true;
    }

    public static boolean isRunByASecretHand(Context context) {
        if (getAppRunFrom(context) == 0) {
            return true;
        }
        return false;
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public static int getAppRunFrom(Context context) {
        try {
            String[] strArrSplit = execCmd("ps").split("\n");
            String packageName = context.getPackageName();
            for (String str : strArrSplit) {
                if (str.contains(packageName)) {
                    if (str.contains(":push")) {
                        return 0;
                    }
                    return 1;
                }
            }
            return -1;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "getAppRunFrom", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String execCmd(java.lang.String r7) throws java.lang.Throwable {
        /*
            r6 = 0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
            java.lang.Process r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r0, r7)     // Catch: java.lang.Throwable -> L4f java.lang.Exception -> L53
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L70
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L70
            java.io.InputStream r0 = r3.getInputStream()     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L70
            r5.<init>(r1)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L70
            java.lang.String r2 = r5.readLine()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
        L1b:
            if (r2 == 0) goto L3d
            java.lang.String r0 = "null"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            if (r0 != 0) goto L3d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r1.append(r6)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r1.append(r2)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.lang.String r0 = "\n"
            r1.append(r0)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.lang.String r2 = r5.readLine()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            goto L1b
        L3d:
            r3.destroy()
            closeQuietly(r5)
            return r6
        L44:
            r0 = move-exception
            goto L72
        L46:
            r4 = move-exception
            r7 = r6
            r6 = r3
            goto L56
        L4a:
            r4 = move-exception
            r5 = r6
            r6 = r3
            r7 = r5
            goto L56
        L4f:
            r0 = move-exception
            r5 = r6
            r3 = r5
            goto L72
        L53:
            r4 = move-exception
            r7 = r6
            r5 = r6
        L56:
            java.lang.String r3 = "c.s.a.u.aw.ut.imm5.rom4"
            java.lang.String r2 = "execCmd"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L69
            r6.destroy()
        L69:
            closeQuietly(r5)
            return r7
        L6d:
            r0 = move-exception
            r3 = r6
            goto L72
        L70:
            r0 = move-exception
            r5 = r6
        L72:
            if (r3 == 0) goto L77
            r3.destroy()
        L77:
            closeQuietly(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.imm.RomUtils.execCmd(java.lang.String):java.lang.String");
    }

    public static String getSystemProperty(String str) throws Throwable {
        BufferedReader bufferedReader;
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec;
        BufferedReader bufferedReader2;
        if (Build.VERSION.SDK_INT <= 23) {
            return getSystemProperty(str, "");
        }
        try {
            try {
                Runtime runtime = Runtime.getRuntime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getprop ");
                sb.append(str);
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
            bufferedReader2 = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
        }
        try {
            bufferedReader2 = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
            try {
                String line = bufferedReader2.readLine();
                bufferedReader2.close();
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                try {
                    bufferedReader2.close();
                    return line;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.imm5.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    return line;
                }
            } catch (IOException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                }
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        return null;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ut.imm5.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader2 = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                    throw th;
                } catch (IOException e6) {
                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ut.imm5.rom4", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, str2});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.imm5.rom4", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str2;
        }
    }
}

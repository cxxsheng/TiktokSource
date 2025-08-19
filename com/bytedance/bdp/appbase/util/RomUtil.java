package com.bytedance.bdp.appbase.util;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;

/* loaded from: classes3.dex */
public class RomUtil {
    public static final String[] LIZ = {"samsung", "nexus", "pixel"};

    public static class RomEntity {
        public final String LIZ;
        public final String LIZIZ;

        public String getRomType() {
            return this.LIZ;
        }

        public String getSpecificVersion() {
            String str = this.LIZ;
            str.getClass();
            if (!str.equals("emui")) {
                if (!str.equals("miui")) {
                    return "";
                }
                String strLJFF = RomUtil.LJFF(this.LIZIZ, "V\\d+(.\\d+)*");
                if (TextUtils.isEmpty(strLJFF)) {
                    return "";
                }
                return strLJFF.substring(1);
            }
            String strLJFF2 = RomUtil.LJFF(this.LIZIZ, "EmotionUI_\\d+(.\\d+)*");
            if (TextUtils.isEmpty(strLJFF2) || strLJFF2.length() <= 10) {
                return "";
            }
            return strLJFF2.substring(10);
        }

        public RomEntity(String str, String str2) {
            this.LIZ = str;
            this.LIZIZ = str2;
        }
    }

    public static boolean LIZLLL() throws IOException {
        String strLIZ = LIZ("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(strLIZ) && strLIZ.toLowerCase(Locale.US).contains("funtouch")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append(Build.BRAND);
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(strRelease)) {
            return false;
        }
        String lowerCase = strRelease.toLowerCase(Locale.getDefault());
        if (!lowerCase.contains("360") && !lowerCase.contains("qiku")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.US).contains("flyme")) {
            if (!TextUtils.isEmpty(Build.USER) && Build.USER.toLowerCase(Locale.US).equals("flyme")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        boolean z;
        try {
            z = !TextUtils.isEmpty(LIZ("ro.miui.ui.version.name"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.uti.rom", "isMiUI", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RomUtil", e);
            z = false;
        }
        if (!z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
                return true;
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.uti.rom", "isMiUI", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("RomUtil", e2);
            }
        }
        return z;
    }

    public static RomEntity getRomEntity() {
        String strRelease = "";
        if (LJ()) {
            if (LJ()) {
                String strLIZ = LIZ("ro.miui.ui.version.name");
                if (!TextUtils.isEmpty(strLIZ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miui");
                    sb.append(strLIZ);
                    sb.append("__");
                    sb.append(Build.VERSION.INCREMENTAL);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            return new RomEntity("miui", strRelease);
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
            if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
                String strLIZ2 = LIZ("ro.build.version.emui");
                if (!TextUtils.isEmpty(strLIZ2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZ2);
                    sb2.append("__");
                    sb2.append(Build.DISPLAY);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            return new RomEntity("emui", strRelease);
        }
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo")) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo")) {
                String strLIZ3 = LIZ("ro.build.version.opporom");
                if (!TextUtils.isEmpty(strLIZ3)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("coloros__");
                    sb3.append(strLIZ3);
                    sb3.append("__");
                    sb3.append(Build.DISPLAY);
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            return new RomEntity("coloros", strRelease);
        }
        if (LIZLLL()) {
            if (LIZLLL()) {
                String strLIZ4 = LIZ("ro.vivo.os.build.display.id");
                if (!TextUtils.isEmpty(strLIZ4)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("funtouch__");
                    sb4.append(strLIZ4);
                    sb4.append("__");
                    sb4.append(LIZ("ro.vivo.product.version"));
                    strRelease = StringBuilderCache.release(sb4);
                }
            }
            return new RomEntity("funtouch", strRelease);
        }
        if (LIZJ()) {
            if (LIZJ()) {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2) && str2.toLowerCase(Locale.US).contains("flyme")) {
                    strRelease = str2;
                }
            }
            return new RomEntity("flyme", strRelease);
        }
        String str3 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.US).contains("amigo")) {
            if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.US).contains("amigo")) {
                String strLIZ5 = LIZ("ro.gn.sv.version");
                if (!TextUtils.isEmpty(strLIZ5)) {
                    strRelease = strLIZ5;
                }
            }
            return new RomEntity("amigo", strRelease);
        }
        if (LIZIZ()) {
            if (LIZIZ()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(LIZ("ro.build.uiversion"));
                sb5.append("__");
                sb5.append(str3);
                strRelease = StringBuilderCache.release(sb5);
            }
            return new RomEntity("360s", strRelease);
        }
        if (Arrays.asList(LIZ).contains(Build.BRAND.toLowerCase(Locale.US))) {
            return new RomEntity("primary", Build.VERSION.RELEASE);
        }
        return new RomEntity("other", str3);
    }

    public static String LIZ(String str) throws IOException {
        BufferedReader bufferedReader;
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        BdpLogger.e("RomUtil", e);
                        return line;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.bd.app.uti.rom", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                        if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                return "";
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.bd.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e("RomUtil", e2);
                                return "";
                            }
                        }
                        return "";
                    } catch (Throwable th2) {
                        if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th2;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.bd.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                                BdpLogger.e("RomUtil", e3);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
        }
    }

    public static String LJFF(String str, String str2) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str);
            if (matcher.find()) {
                return matcher.group(0);
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.uti.rom", "parseSpecificVersion", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RomUtil", e);
            return "";
        }
    }
}

package com.bytedance.minigame.merge.appbase.util;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;

/* loaded from: classes3.dex */
public class RomUtil {
    public static final String[] PRIMARY_BRAND_LIST = {"samsung", "nexus", "pixel"};

    public static class RomEntity {
        public String romInfo;
        public String romType;

        public String getRomInfo() {
            return this.romInfo;
        }

        public String getRomType() {
            return this.romType;
        }

        public String getSpecificVersion() {
            String str = this.romType;
            str.getClass();
            if (!str.equals("emui")) {
                if (!str.equals("miui")) {
                    return "";
                }
                String specificVersion = RomUtil.parseSpecificVersion(this.romInfo, "V\\d+(.\\d+)*");
                if (TextUtils.isEmpty(specificVersion)) {
                    return "";
                }
                return specificVersion.substring(1);
            }
            String specificVersion2 = RomUtil.parseSpecificVersion(this.romInfo, "EmotionUI_\\d+(.\\d+)*");
            if (TextUtils.isEmpty(specificVersion2) || specificVersion2.length() <= 10) {
                return "";
            }
            return specificVersion2.substring(10);
        }

        public RomEntity(String str, String str2) {
            this.romType = str;
            this.romInfo = str2;
        }
    }

    public static String getAmigoOSVersion() throws IOException {
        if (!isAmigoOS()) {
            return "";
        }
        String systemProperty = getSystemProperty("ro.gn.sv.version");
        if (TextUtils.isEmpty(systemProperty)) {
            return "";
        }
        return systemProperty;
    }

    public static boolean isAmigoOS() {
        String str = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && str.toLowerCase(Locale.US).contains("amigo")) {
            return true;
        }
        return false;
    }

    public static boolean isColorOS() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("oppo")) {
            return true;
        }
        return false;
    }

    public static boolean isEmUI() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("HUAWEI")) {
            return true;
        }
        return false;
    }

    public static boolean isFunTouchOS() throws IOException {
        String systemProperty = getSystemProperty("ro.vivo.os.build.display.id");
        if (!TextUtils.isEmpty(systemProperty) && systemProperty.toLowerCase(Locale.US).contains("funtouch")) {
            return true;
        }
        return false;
    }

    public static boolean isPrimaryRom() {
        return Arrays.asList(PRIMARY_BRAND_LIST).contains(Build.BRAND.toLowerCase(Locale.US));
    }

    public static String get360OSVersion() {
        if (!is360OS()) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSystemProperty("ro.build.uiversion"));
        sb.append("__");
        sb.append(Build.DISPLAY);
        return StringBuilderCache.release(sb);
    }

    public static String getColorOSVersion() throws IOException {
        if (!isColorOS()) {
            return "";
        }
        String systemProperty = getSystemProperty("ro.build.version.opporom");
        if (TextUtils.isEmpty(systemProperty)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coloros__");
        sb.append(systemProperty);
        sb.append("__");
        sb.append(Build.DISPLAY);
        return StringBuilderCache.release(sb);
    }

    public static String getEUIVersion() {
        if (!isEUI()) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eui__");
        sb.append(getSystemProperty("ro.letv.release.version"));
        sb.append("__");
        sb.append(Build.DISPLAY);
        return StringBuilderCache.release(sb);
    }

    public static String getEmUIVersion() throws IOException {
        if (!isEmUI()) {
            return "";
        }
        String systemProperty = getSystemProperty("ro.build.version.emui");
        if (TextUtils.isEmpty(systemProperty)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(systemProperty);
        sb.append("__");
        sb.append(Build.DISPLAY);
        return StringBuilderCache.release(sb);
    }

    public static String getFlyMeVersion() {
        if (!isFlyMe()) {
            return "";
        }
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.US).contains("flyme")) {
            return "";
        }
        return str;
    }

    public static String getFunTouchOsVersion() throws IOException {
        if (!isFunTouchOS()) {
            return "";
        }
        String systemProperty = getSystemProperty("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(systemProperty)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("funtouch__");
        sb.append(systemProperty);
        sb.append("__");
        sb.append(getSystemProperty("ro.vivo.product.version"));
        return StringBuilderCache.release(sb);
    }

    public static String getMiUIVersion() throws IOException {
        if (!isMiUI()) {
            return "";
        }
        String systemProperty = getSystemProperty("ro.miui.ui.version.name");
        if (TextUtils.isEmpty(systemProperty)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miui");
        sb.append(systemProperty);
        sb.append("__");
        sb.append(Build.VERSION.INCREMENTAL);
        return StringBuilderCache.release(sb);
    }

    public static boolean is360OS() {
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

    public static boolean isEUI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.BRAND);
        sb.append(Build.MANUFACTURER);
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(getSystemProperty("ro.letv.release.version"))) {
            if (!TextUtils.isEmpty(strRelease) && strRelease.toLowerCase(Locale.getDefault()).contains("letv")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean isFlyMe() {
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.US).contains("flyme")) {
            if (!TextUtils.isEmpty(Build.USER) && Build.USER.toLowerCase(Locale.US).equals("flyme")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean isMiUI() {
        boolean z;
        try {
            z = !TextUtils.isEmpty(getSystemProperty("ro.miui.ui.version.name"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.uti.rom", "isMiUI", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("RomUtil", e);
            z = false;
        }
        if (!z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
                return true;
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.uti.rom", "isMiUI", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                AppBrandLogger.i("RomUtil", e2);
            }
        }
        return z;
    }

    public static RomEntity getRomEntity() {
        if (isMiUI()) {
            return new RomEntity("miui", getMiUIVersion());
        }
        if (isEmUI()) {
            return new RomEntity("emui", getEmUIVersion());
        }
        if (isColorOS()) {
            return new RomEntity("coloros", getColorOSVersion());
        }
        if (isFunTouchOS()) {
            return new RomEntity("funtouch", getFunTouchOsVersion());
        }
        if (isFlyMe()) {
            return new RomEntity("flyme", getFlyMeVersion());
        }
        if (isAmigoOS()) {
            return new RomEntity("amigo", getAmigoOSVersion());
        }
        if (is360OS()) {
            return new RomEntity("360s", get360OSVersion());
        }
        if (isPrimaryRom()) {
            return new RomEntity("primary", Build.VERSION.RELEASE);
        }
        return new RomEntity("other", Build.DISPLAY);
    }

    public static String getSystemProperty(String str) throws IOException {
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec;
        BufferedReader bufferedReader;
        String line = "";
        BufferedReader bufferedReader2 = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
            bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()), 1024);
        } catch (Throwable th) {
            th = th;
        }
        try {
            line = bufferedReader.readLine();
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            try {
                bufferedReader.close();
                return line;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("RomUtil", e);
                return line;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            try {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.uti.rom", "gsyspro1", "java/lang/Throwable", ProfileManager.VERSION);
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        return line;
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.e("RomUtil", e2);
                        return line;
                    }
                }
                return line;
            } catch (Throwable th3) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th3;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.app.uti.rom", "gsyspro1", "java/io/IOException", ProfileManager.VERSION);
                        AppBrandLogger.e("RomUtil", e3);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }

    public static String parseSpecificVersion(String str, String str2) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str);
            if (matcher.find()) {
                return matcher.group(0);
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.uti.rom", "parseSpecificVersion", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("RomUtil", e);
            return "";
        }
    }
}

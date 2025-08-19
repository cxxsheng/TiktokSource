package com.bytedance.common.profilesdk.util;

import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class PathUtils {
    public static int getUserId() {
        return Process.myUid() / 100000;
    }

    public static File getPrimaryCurProfile() {
        String packageName = AppContext.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/data/misc/profiles/cur/");
        sb.append(getUserId());
        sb.append("/");
        sb.append(packageName);
        sb.append("/primary.prof");
        return new File(StringBuilderCache.release(sb));
    }

    public static String ensureCanonicalPath(String str) {
        return new File(str).getCanonicalPath();
    }

    public static void ensureExist(String str) {
        if (str != null && !new File(str).exists()) {
            new File(str).mkdirs();
        }
    }

    public static String getOatFilePath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getOatDir(str));
        sb.append(File.separator);
        sb.append(getOatFileName(str));
        return StringBuilderCache.release(sb);
    }

    public static String ensureStandardPath(String str) {
        if (str.startsWith("/data/data/")) {
            String str2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContext.getContext()).toString().split(AppContext.getPackageName())[0];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str.substring(11));
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static String getOatDir(String str) {
        String strSubstring = str.substring(0, str.lastIndexOf("/"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strSubstring);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("oat");
        sb.append(str2);
        sb.append(AppContext.getInstructionSet());
        String strRelease = StringBuilderCache.release(sb);
        ensureExist(strRelease);
        return strRelease;
    }

    public static String getOatFileName(String str) {
        String str2;
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf("."));
        if (Build.VERSION.SDK_INT < 26) {
            str2 = ".dex";
        } else {
            str2 = ".odex";
        }
        if (!".dex".equals(strSubstring2) && !".zip".equals(strSubstring2) && !".apk".equals(strSubstring2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return strSubstring.replace(strSubstring2, str2);
    }

    public static String getOatDir(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 26) {
            str2 = getOatDir(str);
        }
        ensureExist(str2);
        return str2;
    }

    public static String getOatFilePath(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getOatDir(str, str2));
        sb.append(File.separator);
        sb.append(getOatFileName(str));
        return StringBuilderCache.release(sb);
    }
}

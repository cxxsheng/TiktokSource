package com.bytedance.pangle.d;

import O.O;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.i;
import java.io.File;

/* loaded from: classes3.dex */
public final class c {
    public static File a;
    public static File b;
    public static File c;

    public static void d() {
        if (a == null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Zeus.getAppApplication()), O.C("pangle", i.c));
            a = file;
            a(file);
        }
    }

    public static String b() {
        Application appApplication = Zeus.getAppApplication();
        if (c == null) {
            c = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appApplication), O.C(".pangle", i.a));
        }
        return a(c);
    }

    public static String c() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Application appApplication = Zeus.getAppApplication();
        try {
            if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()) && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(appApplication, O.C(".pangle", i.b))) != null) {
                return a(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            }
            return null;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String a() {
        Application appApplication = Zeus.getAppApplication();
        if (b == null) {
            File downloadDir = GlobalParam.getInstance().getDownloadDir();
            if (downloadDir == null) {
                downloadDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appApplication), O.C(".pangle", i.b));
            }
            b = downloadDir;
        }
        return a(b);
    }

    public static String a(String str) {
        return a(str);
    }

    public static String a(File file) {
        if (file != null) {
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getPath();
        }
        return null;
    }

    public static String a(String... strArr) {
        d();
        File file = a;
        if (strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file = new File(file, str);
                }
            }
        }
        return a(file);
    }

    public static String i(String str, int i) {
        return a(str, "version-".concat(String.valueOf(i)), "secondary-dexes");
    }

    public static String a(String str, int i) {
        d();
        File file = a;
        int i2 = 0;
        String[] strArr = {str, "version-".concat(String.valueOf(i))};
        do {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                file = new File(file, str2);
            }
            i2++;
        } while (i2 < 2);
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    public static String d(String str, int i) {
        return a(str, "version-".concat(String.valueOf(i)), "lib");
    }

    public static String e(String str, int i) {
        return new File(a(str, "version-".concat(String.valueOf(i)), "apk", "temp"), "base-1.apk").getPath();
    }

    public static String f(String str, int i) {
        return new File(a(str, "version-".concat(String.valueOf(i)), "apk")).getPath();
    }

    public static String g(String str, int i) {
        return new File(a(str, "version-".concat(String.valueOf(i)), "apk", "temp")).getPath();
    }

    public static String b(String str, int i) {
        return new File(a(str, "version-".concat(String.valueOf(i)), "apk"), "base-1.apk").getPath();
    }

    public static String c(String str, int i) {
        if (com.bytedance.pangle.util.i.i()) {
            return a(str, "version-".concat(String.valueOf(i)), "apk", "oat", com.bytedance.pangle.e.b.a());
        }
        return a(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    public static String h(String str, int i) {
        if (com.bytedance.pangle.util.i.i()) {
            return a(str, "version-".concat(String.valueOf(i)), "apk", "temp", "oat", com.bytedance.pangle.e.b.a());
        }
        return a(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }
}

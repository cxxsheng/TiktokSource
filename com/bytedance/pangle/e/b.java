package com.bytedance.pangle.e;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.util.MethodUtils;
import com.bytedance.pangle.util.i;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b {
    public static String a = "pangle_plugin_oat_info";
    public static int b = 1;
    public static int c = 2;

    public static String a() {
        try {
            return (String) MethodUtils.invokeStaticMethod(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime"), "getCurrentInstructionSet", new Object[0]);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static SharedPreferences a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), a, 0);
    }

    public static String b(String str) {
        String str2;
        String strSubstring = str.substring(str.lastIndexOf("."));
        if (Build.VERSION.SDK_INT < 26) {
            str2 = ".dex";
        } else {
            str2 = ".odex";
        }
        if (".dex".equals(strSubstring)) {
            return strSubstring;
        }
        if (!".zip".equals(strSubstring) && !".apk".equals(strSubstring)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public static String a(String str) {
        String str2;
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf("."));
        if (Build.VERSION.SDK_INT < 26) {
            str2 = ".dex";
        } else {
            str2 = ".odex";
        }
        if (!".dex".equals(strSubstring2)) {
            if (!".zip".equals(strSubstring2) && !".apk".equals(strSubstring2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            return strSubstring.replace(strSubstring2, str2);
        }
        return strSubstring;
    }

    public static boolean a(String... strArr) {
        File file = new File(strArr[0]);
        if (!file.exists() || !h.a(file)) {
            return false;
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        return a.a(a(str, str2, b));
    }

    public static boolean a(String str, String... strArr) {
        for (String str2 : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(a(str2));
            if (!new File(StringBuilderCache.release(sb)).exists()) {
                return false;
            }
        }
        return true;
    }

    public static String[] a(String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("dex2oat");
        if (Build.VERSION.SDK_INT >= 24) {
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
        }
        arrayList.add(O.C("--instruction-set=", a()));
        if (i == b) {
            if (i.i()) {
                arrayList.add("--compiler-filter=quicken");
            } else {
                arrayList.add("--compiler-filter=interpret-only");
            }
        } else if (i == c) {
            arrayList.add("--compiler-filter=speed");
        }
        arrayList.add("--dex-file=".concat(String.valueOf(str)));
        arrayList.add("--oat-file=".concat(String.valueOf(str2)));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}

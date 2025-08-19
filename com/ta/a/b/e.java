package com.ta.a.b;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes3.dex */
public class e {
    public static String d() {
        try {
            return com.ta.a.c.b.c(b());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b() {
        Context context = com.ta.a.a.a().getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a(context));
        sb.append(File.separator);
        sb.append("4635b664f789000d");
        String strRelease = StringBuilderCache.release(sb);
        com.ta.a.c.g.b("", strRelease);
        return strRelease;
    }

    public static String c() {
        Context context = com.ta.a.a.a().getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a(context));
        sb.append(File.separator);
        sb.append("9983c160aa044115");
        return StringBuilderCache.release(sb);
    }

    public static void a(String str) {
        try {
            com.ta.a.c.g.e();
            com.ta.a.c.b.b(b(), str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1041a(Context context) {
        try {
            return !context.getFileStreamPath("3c9b584e65e6c983").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    public static String a(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        sb.append(File.separator);
        sb.append(".7934039a7252be16");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UtdidAppRoot dir:");
        sb2.append(strRelease);
        com.ta.a.c.g.b("", StringBuilderCache.release(sb2));
        com.ta.a.c.b.b(strRelease);
        return strRelease;
    }
}

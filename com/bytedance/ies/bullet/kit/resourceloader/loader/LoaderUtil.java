package com.bytedance.ies.bullet.kit.resourceloader.loader;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LoaderUtil {
    public static final LoaderUtil INSTANCE = new LoaderUtil();

    public final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                str = "";
            }
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    public static void LJ(InputStream inputStream) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        try {
            inputStream.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.loa.loa2", "saclo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LIZLLL(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (!uri.isHierarchical()) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString()");
            return string;
        }
        try {
            String string2 = uri.buildUpon().clearQuery().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "{\n           buildUpon()…ry().toString()\n        }");
            return string2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.loa2", "guriwitq", "java/lang/Throwable", ProfileManager.VERSION);
            String string3 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "{\n            toString()\n        }");
            return string3;
        }
    }

    public static double LIZJ(File f) throws Throwable {
        int iAvailable;
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(f, "f");
        if (f.exists() && !f.isDirectory()) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    fileInputStream = new FileInputStream(f);
                } finally {
                    th = th;
                    if (fileInputStream == null) {
                    }
                    LJ(fileInputStream);
                    throw th;
                }
            } catch (Exception e) {
                e = e;
            }
            try {
                iAvailable = fileInputStream.available();
                LJ(fileInputStream);
            } catch (Exception e2) {
                e = e2;
                fileInputStream2 = fileInputStream;
                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.loa.loa2", "gfisi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (fileInputStream2 != null) {
                    LJ(fileInputStream2);
                }
                iAvailable = 0;
                return MathKt__MathJVMKt.roundToInt((iAvailable / 1024.0d) * 100) / 100.0d;
            } catch (Throwable th) {
                th = th;
                LJ(fileInputStream);
                throw th;
            }
        } else {
            iAvailable = 0;
        }
        return MathKt__MathJVMKt.roundToInt((iAvailable / 1024.0d) * 100) / 100.0d;
    }

    public static String LIZ(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(channel);
            sb.append('/');
            sb.append(StringsKt__StringsKt.removePrefix(bundle, (CharSequence) "/"));
            return StringBuilderCache.release(sb);
        }
        return channel;
    }
}

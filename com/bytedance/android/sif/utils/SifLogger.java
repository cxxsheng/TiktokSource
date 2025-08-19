package com.bytedance.android.sif.utils;

import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class SifLogger {
    public static final SifLogger LIZ = new SifLogger();

    @JvmStatic
    public static final void aLogInfo(String str) {
        for (String str2 : LIZ.checkLogMessageLength(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bda_sif_log : ");
            sb.append(str2);
            d("Sif-", StringBuilderCache.release(sb));
            IALogDepend iALogDepend = (IALogDepend) BDASdkServiceManager.Companion.getService(IALogDepend.class, null);
            if (iALogDepend != null) {
                iALogDepend.i("bda_sif_log", str2);
            }
        }
    }

    public final String[] checkLogMessageLength(String str) {
        String strSubstring;
        int i = 0;
        if (str != null && str.length() != 0) {
            int length = str.length();
            int i2 = length / 4096;
            if (length % 4096 != 0) {
                i2++;
            }
            String[] strArr = new String[i2];
            while (i < i2) {
                int i3 = i + 1;
                if (i3 != i2) {
                    strSubstring = str.substring(i * 4096, i3 * 4096);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = str.substring(i * 4096, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                strArr[i] = strSubstring;
                i = i3;
            }
            return strArr;
        }
        return new String[0];
    }

    @JvmStatic
    public static final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = tag.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "sif", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sif-");
            sb.append(tag);
            StringBuilderCache.release(sb);
        }
    }

    @JvmStatic
    public static final void e(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = tag.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "sif", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Sif-");
            sb.append(tag);
            StringBuilderCache.release(sb);
        }
    }
}

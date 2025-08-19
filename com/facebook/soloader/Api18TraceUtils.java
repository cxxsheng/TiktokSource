package com.facebook.soloader;

import android.os.Trace;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;

/* loaded from: classes21.dex */
public class Api18TraceUtils {
    public static void endSection() {
        Trace.endSection();
    }

    public static void beginTraceSection(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease.length() > 127 && str2 != null) {
            int length = (NitaOptAB.OPEN_ALL - str.length()) - str3.length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(str2.substring(0, length));
            sb2.append(str3);
            strRelease = StringBuilderCache.release(sb2);
        }
        Trace.beginSection(strRelease);
    }
}

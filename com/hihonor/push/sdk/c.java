package com.hihonor.push.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* loaded from: classes3.dex */
public class c {
    public static void a(String str, String str2, Throwable th) {
        if (str2.length() > 4000) {
            int i = 0;
            while (i < str2.length()) {
                int length = str2.length();
                int i2 = i + ReportExperiment.REPORT_RANDOM_MAX;
                if (length > i2) {
                    str2.substring(i, i2);
                } else {
                    str2.substring(i);
                }
                i = i2;
            }
        }
    }

    public static void a(String str) {
        String strSubstring;
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i < stackTrace.length) {
                if (!stackTrace[i].getClass().equals(c.class)) {
                    String className = stackTrace[i].getClassName();
                    strSubstring = className.substring(className.lastIndexOf(46) + 1);
                    break;
                }
                i++;
            } else {
                strSubstring = "";
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HonorPush_");
        sb.append(strSubstring);
        a(StringBuilderCache.release(sb), str, null);
    }
}

package com.bytedance.rd;

import X.C1266030iwQ;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import org.json.JSONArray;

/* loaded from: classes21.dex */
public class LogReporter {
    public static JSONArray getJsonArrayFromFile(String str) {
        BufferedReader bufferedReader;
        JSONArray jSONArray;
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONArray = new JSONArray();
            bufferedReader = new BufferedReader(new FileReader(str));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            File file = new File(str);
            long j = 512000;
            if (file.length() > j) {
                bufferedReader.skip(file.length() - j);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    jSONArray.put(line);
                } else {
                    C1266030iwQ.LIZ(bufferedReader);
                    return jSONArray;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                CatcherTrace.reportThrowable(th, "c.b.rd.LogReporter", "getJsonArrayFromFile", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            } finally {
                if (bufferedReader != null) {
                    C1266030iwQ.LIZ(bufferedReader);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0165 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:5:0x0016, B:7:0x0095, B:11:0x00f1, B:10:0x00ea, B:12:0x00ff, B:14:0x011c, B:17:0x012f, B:19:0x014e, B:21:0x0157, B:23:0x0165, B:24:0x016c, B:8:0x00e5), top: B:31:0x0016, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void reportLog(android.content.Context r11, java.lang.String r12, boolean r13, boolean r14, java.lang.Throwable r15) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.rd.LogReporter.reportLog(android.content.Context, java.lang.String, boolean, boolean, java.lang.Throwable):void");
    }
}

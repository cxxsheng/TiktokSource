package com.ta.a.c;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* loaded from: classes3.dex */
public class b {
    public static String c(String str) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(str));
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            char[] cArr = new char[100];
            StringBuilder sb = new StringBuilder("");
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i != -1) {
                    sb.append(cArr, 0, i);
                } else {
                    String string = sb.toString();
                    try {
                        inputStreamReader.close();
                        return string;
                    } catch (Exception e2) {
                        g.b("FileUtils", e2, new Object[0]);
                        return string;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            inputStreamReader2 = inputStreamReader;
            g.b("FileUtils", e, new Object[0]);
            if (inputStreamReader2 != null) {
                try {
                    inputStreamReader2.close();
                    return "";
                } catch (Exception e4) {
                    g.b("FileUtils", e4, new Object[0]);
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            inputStreamReader2 = inputStreamReader;
            if (inputStreamReader2 != null) {
                try {
                    inputStreamReader2.close();
                    throw th;
                } catch (Exception e5) {
                    g.b("FileUtils", e5, new Object[0]);
                    throw th;
                }
            }
            throw th;
        }
    }

    public static void b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (!file.exists()) {
                    g.b("FileUtils", "mkdirs path", str, "created", Boolean.valueOf(file.mkdirs()));
                } else {
                    g.b("FileUtils", "path exists", str);
                }
            }
        } catch (Exception e) {
            g.b("FileUtils", e, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r3 = "FileUtils"
            r4 = 0
            r6 = 0
            java.io.FileWriter r5 = new java.io.FileWriter     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L71
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L71
            r0.<init>(r7)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L71
            r5.<init>(r0)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L71
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L57
            r0.<init>(r5)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L57
            r0.write(r8)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r0.flush()     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L32
            r0.close()     // Catch: java.lang.Exception -> L1d
            goto L23
        L1d:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
        L23:
            r5.close()     // Catch: java.lang.Exception -> L27
            goto L2d
        L27:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
        L2d:
            r0 = 1
            return r0
        L2f:
            r2 = move-exception
            r6 = r0
            goto L5a
        L32:
            r1 = move-exception
            r6 = r0
            goto L39
        L35:
            r1 = move-exception
            goto L39
        L37:
            r1 = move-exception
            r5 = r6
        L39:
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L57
            com.ta.a.c.g.b(r3, r1, r0)     // Catch: java.lang.Throwable -> L57
            if (r6 == 0) goto L4a
            r6.close()     // Catch: java.lang.Exception -> L44
            goto L4a
        L44:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
        L4a:
            if (r5 == 0) goto L56
            r5.close()     // Catch: java.lang.Exception -> L50
            return r4
        L50:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
        L56:
            return r4
        L57:
            r2 = move-exception
            if (r6 == 0) goto L64
        L5a:
            r6.close()     // Catch: java.lang.Exception -> L5e
            goto L64
        L5e:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
        L64:
            if (r5 == 0) goto L72
            r5.close()     // Catch: java.lang.Exception -> L6a
            throw r2
        L6a:
            r1 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.ta.a.c.g.b(r3, r1, r0)
            throw r2
        L71:
            r2 = move-exception
        L72:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.a.c.b.b(java.lang.String, java.lang.String):boolean");
    }
}

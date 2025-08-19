package com.bytedance.pangle.util.a;

/* loaded from: classes3.dex */
public final class a {
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] a(java.io.File r12) throws java.lang.Throwable {
        /*
            java.lang.String r11 = ""
            r10 = 1
            r1 = 0
            r9 = 0
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La4
            r4.<init>(r12)     // Catch: java.lang.Throwable -> L9e java.lang.Exception -> La4
            java.util.Enumeration r8 = r4.entries()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r3.<init>()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r7 = 0
            r6 = 0
            r5 = 0
        L16:
            boolean r0 = r8.hasMoreElements()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L63
            java.lang.Object r2 = r8.nextElement()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.util.zip.ZipEntry r2 = (java.util.zip.ZipEntry) r2     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r0 = "META-INF/"
            boolean r0 = r1.startsWith(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L16
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r0 = "MANIFEST.MF"
            boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L3c
            r5 = 1
            goto L57
        L3c:
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r0 = ".SF"
            boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L4a
            r7 = 1
            goto L57
        L4a:
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r0 = ".RSA"
            boolean r0 = r1.endsWith(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L57
            r6 = 1
        L57:
            long r0 = r2.getCrc()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r3.add(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            goto L16
        L63:
            java.util.Comparator r0 = java.util.Collections.reverseOrder()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.util.Collections.sort(r3, r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r2.<init>()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.util.Iterator r1 = r3.iterator()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
        L73:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            if (r0 == 0) goto L83
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r2.append(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            goto L73
        L83:
            if (r5 == 0) goto L93
            if (r7 == 0) goto L93
            if (r6 == 0) goto L93
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            java.lang.String r3 = com.bytedance.pangle.util.f.a(r0)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> La3
            r2 = r11
            goto L97
        L93:
            java.lang.String r2 = "without v1 signature."
            r3 = r11
        L97:
            com.bytedance.pangle.util.a.c.a(r4)
            goto La9
        L9b:
            r0 = move-exception
            r1 = r4
            goto L9f
        L9e:
            r0 = move-exception
        L9f:
            com.bytedance.pangle.util.a.c.a(r1)
            throw r0
        La3:
            r1 = r4
        La4:
            com.bytedance.pangle.util.a.c.a(r1)
            r3 = r11
            r2 = r11
        La9:
            r0 = 3
            java.lang.String[] r1 = new java.lang.String[r0]
            r1[r9] = r3
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lb6
            java.lang.String r11 = "V1"
        Lb6:
            r1[r10] = r11
            r0 = 2
            r1[r0] = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.util.a.a.a(java.io.File):java.lang.String[]");
    }
}

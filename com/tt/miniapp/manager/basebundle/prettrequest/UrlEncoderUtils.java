package com.tt.miniapp.manager.basebundle.prettrequest;

/* loaded from: classes.dex */
public final class UrlEncoderUtils {
    public static final UrlEncoderUtils INSTANCE = new UrlEncoderUtils();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean hasUrlEncoded(java.lang.String r9) {
        /*
            java.lang.String r0 = "str"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8 = 0
            r6 = 0
        L8:
            int r1 = r9.length()
            r0 = 1
            if (r6 >= r1) goto L81
            char r1 = r9.charAt(r6)
            r7 = 58
            r5 = 48
            if (r5 > r1) goto L26
            if (r1 < r7) goto L23
            r0 = 97
            if (r0 > r1) goto L26
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 >= r0) goto L80
        L23:
            int r6 = r6 + 1
            goto L8
        L26:
            r0 = 0
            r4 = 65
            if (r0 != 0) goto L23
            if (r4 > r1) goto L32
            r0 = 91
            if (r1 >= r0) goto L3b
            goto L23
        L32:
            r0 = 43
            if (r1 == r0) goto L23
            r0 = 45
            if (r1 != r0) goto L3b
            goto L23
        L3b:
            r0 = 95
            if (r1 == r0) goto L23
            r0 = 46
            if (r1 == r0) goto L23
            r0 = 42
            if (r1 == r0) goto L23
            r0 = 37
            if (r1 != r0) goto L80
            int r3 = r6 + 2
            int r0 = r9.length()
            if (r3 >= r0) goto L80
            int r2 = r6 + 1
            char r0 = r9.charAt(r2)
            if (r5 > r0) goto L7e
            if (r0 >= r7) goto L7e
            r0 = 1
        L5e:
            r1 = 71
            if (r0 != 0) goto L6a
            char r0 = r9.charAt(r2)
            if (r4 > r0) goto L80
            if (r0 >= r1) goto L80
        L6a:
            char r0 = r9.charAt(r3)
            if (r5 > r0) goto L75
            if (r0 >= r7) goto L75
        L72:
            int r6 = r6 + 3
            goto L8
        L75:
            char r0 = r9.charAt(r3)
            if (r4 > r0) goto L80
            if (r0 >= r1) goto L80
            goto L72
        L7e:
            r0 = 0
            goto L5e
        L80:
            return r8
        L81:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.manager.basebundle.prettrequest.UrlEncoderUtils.hasUrlEncoded(java.lang.String):boolean");
    }
}

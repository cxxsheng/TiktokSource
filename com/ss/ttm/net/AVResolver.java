package com.ss.ttm.net;

import X.C21752819xz;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Hashtable;

/* loaded from: classes41.dex */
public class AVResolver {
    public static int LJFF = 600000;
    public static final Hashtable<String, C21752819xz> LJI = new Hashtable<>();
    public String LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String[] LIZLLL;
    public C21752819xz LJ;

    public void freeAddress() {
    }

    public int isSuccess() {
        if (!this.LIZIZ) {
            return 0;
        }
        String[] strArr = this.LIZLLL;
        if (strArr != null && strArr[0] != null) {
            return 1;
        }
        return -1;
    }

    public String getAddress() {
        String[] strArr;
        if (this.LIZIZ && (strArr = this.LIZLLL) != null && strArr[0] != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAddress return ip:");
            sb.append(this.LIZLLL[0]);
            StringBuilderCache.release(sb);
            return this.LIZLLL[0];
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("parser host name: ");
        sb2.append(this.LIZ);
        sb2.append(" error.err msg:");
        sb2.append(this.LIZJ);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r2.charAt(r2.length() - 1) == ']') goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getAddressInfo(java.lang.String r13) {
        /*
            r12 = this;
            r12.LIZ = r13
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r4 = 1
            if (r0 == 0) goto Lc
            r12.LIZIZ = r4
            return
        Lc:
            java.lang.String r2 = r12.LIZ
            int r1 = r2.length()
            r0 = 7
            java.lang.String r6 = "c.s.ttm2.ne.AVResolver"
            java.lang.String r5 = "1"
            java.lang.String r3 = "java/lang/Exception"
            r8 = 0
            if (r1 < r0) goto L35
            int r1 = r2.length()
            r0 = 15
            if (r1 > r0) goto L35
            java.lang.String r0 = "([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}"
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L55
            java.util.regex.Matcher r0 = r0.matcher(r2)     // Catch: java.lang.Exception -> L55
            boolean r0 = r0.find()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L5e
            goto L4a
        L35:
            char r1 = r2.charAt(r8)
            r0 = 91
            if (r1 != r0) goto L5e
            int r0 = r2.length()
            int r0 = r0 - r4
            char r1 = r2.charAt(r0)
            r0 = 93
            if (r1 != r0) goto L5e
        L4a:
            java.lang.String[] r1 = new java.lang.String[r4]
            r12.LIZLLL = r1
            java.lang.String r0 = r12.LIZ
            r1[r8] = r0
            r12.LIZIZ = r4
            return
        L55:
            r1 = move-exception
            java.lang.String r0 = "isip"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r3, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L5e:
            java.util.Hashtable<java.lang.String, X.19xz> r9 = com.ss.ttm.net.AVResolver.LJI
            java.lang.Object r0 = r9.get(r13)
            X.19xz r0 = (X.C21752819xz) r0
            r12.LJ = r0
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L89
            long r10 = java.lang.System.currentTimeMillis()
            X.19xz r7 = r12.LJ
            long r0 = r7.LIZIZ
            long r10 = r10 - r0
            int r0 = com.ss.ttm.net.AVResolver.LJFF
            long r1 = (long) r0
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 >= 0) goto L89
            java.lang.String[] r1 = new java.lang.String[r4]
            r12.LIZLLL = r1
            java.lang.String r0 = r7.LIZ
            r1[r8] = r0
            r12.LIZIZ = r4
            return
        L89:
            r9.remove(r13)
            r0 = 0
            r12.LJ = r0
        L8f:
            X.19xy r1 = new X.19xy     // Catch: java.lang.Exception -> L9a
            java.lang.String r0 = r12.LIZ     // Catch: java.lang.Exception -> L9a
            r1.<init>(r12, r0)     // Catch: java.lang.Exception -> L9a
            X.C1A16.LIZ(r1)     // Catch: java.lang.Exception -> L9a
            return
        L9a:
            r1 = move-exception
            java.lang.String r0 = "getAddressInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r0, r3, r5)
            r12.LIZIZ = r4
            java.lang.String r0 = r1.getMessage()
            r12.LIZJ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.net.AVResolver.getAddressInfo(java.lang.String):void");
    }
}

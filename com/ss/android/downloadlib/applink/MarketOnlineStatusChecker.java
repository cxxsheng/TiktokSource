package com.ss.android.downloadlib.applink;

/* loaded from: classes35.dex */
public class MarketOnlineStatusChecker {
    public static final String TAG = "MarketOnlineStatusChecker";
    public static int romMarket = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isApkInMarket(int r7) {
        /*
            int r0 = com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket
            r2 = 15
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L10
            if (r0 != r2) goto Lb
            return r5
        Lb:
            r7 = r7 & r0
            if (r7 != r0) goto Lf
            r6 = 1
        Lf:
            return r6
        L10:
            java.lang.String r3 = com.ss.android.socialbase.appdownloader.util.RomUtils.getName()
            r3.getClass()
            int r0 = r3.hashCode()
            r1 = 2
            switch(r0) {
                case 2132284: goto L78;
                case 2366768: goto L6b;
                case 2634924: goto L5f;
                case 1547013345: goto L52;
                default: goto L1f;
            }
        L1f:
            boolean r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.isOppo()
            if (r0 == 0) goto L4f
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r1
        L27:
            com.ss.android.downloadlib.utils.TTDownloaderLogger r4 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r3 = com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "当前的应用商店标识为:"
            r1.append(r0)
            int r0 = com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket
            r1.append(r0)
            java.lang.String r0 = ",打包传递的上架标识为:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "isApkInMarket"
            r4.innerLogD(r3, r0, r1)
            int r0 = com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket
            if (r0 != r2) goto L83
            return r5
        L4f:
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r2
            goto L27
        L52:
            java.lang.String r0 = "MAGICUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 16
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r0
            goto L27
        L5f:
            java.lang.String r0 = "VIVO"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 4
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r0
            goto L27
        L6b:
            java.lang.String r0 = "MIUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            r0 = 8
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r0
            goto L27
        L78:
            java.lang.String r0 = "EMUI"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1f
            com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.romMarket = r5
            goto L27
        L83:
            r7 = r7 & r0
            if (r7 != r0) goto L87
            r6 = 1
        L87:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.applink.MarketOnlineStatusChecker.isApkInMarket(int):boolean");
    }
}

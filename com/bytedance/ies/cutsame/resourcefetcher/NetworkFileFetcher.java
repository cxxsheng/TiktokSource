package com.bytedance.ies.cutsame.resourcefetcher;

import X.C1113830eyw;
import X.C1787080wUp;
import X.InterfaceC1787090wUq;
import com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcherCallBack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* loaded from: classes30.dex */
public abstract class NetworkFileFetcher implements ResourceFetcher {
    public abstract void LLJJ(String str, C1787080wUp c1787080wUp);

    public static class DownloadItem {
        public String url = "";
        public String md5 = "";

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(this.url);
            sb.append(", ");
            sb.append(this.md5);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0wUp] */
    @Override // com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcher
    public final void fetch(String str, final ResourceFetcherCallBack resourceFetcherCallBack) {
        DownloadItem downloadItem = (DownloadItem) GsonProtectorUtils.fromJson(new Gson(), str, DownloadItem.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch ");
        sb.append(downloadItem);
        C1113830eyw.LJ("cut.NetworkFileFetcher", StringBuilderCache.release(sb));
        String str2 = downloadItem.url;
        final String str3 = downloadItem.md5;
        LLJJ(str2, new InterfaceC1787090wUq(str3, resourceFetcherCallBack) { // from class: X.0wUp
            public final String LIZ;
            public final ResourceFetcherCallBack LIZIZ;

            /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
            @Override // X.InterfaceC1787090wUq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void notifySuccess(java.lang.String r10) throws java.security.NoSuchAlgorithmException, java.io.IOException {
                /*
                    r9 = this;
                    java.io.File r0 = new java.io.File
                    r0.<init>(r10)
                    boolean r0 = r0.exists()
                    r6 = -18
                    java.lang.String r5 = "cut.NetworkFileFetcher"
                    if (r0 != 0) goto L1a
                    java.lang.String r0 = "notifySuccess but file not exist"
                    X.C1113830eyw.LIZIZ(r5, r0)
                    java.lang.String r0 = "file doesn't exist"
                    r9.notifyError(r6, r0)
                    return
                L1a:
                    java.lang.String r0 = r9.LIZ
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto Lb7
                    java.io.File r1 = new java.io.File
                    r1.<init>(r10)
                    boolean r0 = r1.isFile()
                    if (r0 == 0) goto L86
                    r7 = 1024(0x400, float:1.435E-42)
                    byte[] r4 = new byte[r7]
                    java.lang.String r0 = "MD5"
                    java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Exception -> L77
                    java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L77
                    r2.<init>(r1)     // Catch: java.lang.Exception -> L77
                L3c:
                    r8 = 0
                    int r1 = r2.read(r4, r8, r7)     // Catch: java.lang.Exception -> L77
                    r0 = -1
                    if (r1 == r0) goto L48
                    r3.update(r4, r8, r1)     // Catch: java.lang.Exception -> L77
                    goto L3c
                L48:
                    r2.close()     // Catch: java.lang.Exception -> L77
                    byte[] r7 = r3.digest()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    java.lang.String r0 = ""
                    r4.<init>(r0)
                    if (r7 == 0) goto L86
                    int r0 = r7.length
                    if (r0 <= 0) goto L86
                    r3 = 0
                L5c:
                    int r0 = r7.length
                    if (r3 >= r0) goto L88
                    r0 = r7[r3]
                    r0 = r0 & 255(0xff, float:3.57E-43)
                    java.lang.String r2 = java.lang.Integer.toHexString(r0)
                    int r1 = r2.length()
                    r0 = 2
                    if (r1 >= r0) goto L71
                    r4.append(r8)
                L71:
                    r4.append(r2)
                    int r3 = r3 + 1
                    goto L5c
                L77:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.ie.cut1.uti.md51"
                    java.lang.String r0 = "gfimd5"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                L86:
                    r2 = 0
                    goto L8c
                L88:
                    java.lang.String r2 = r4.toString()
                L8c:
                    java.lang.String r0 = r9.LIZ
                    boolean r0 = android.text.TextUtils.equals(r0, r2)
                    if (r0 != 0) goto Lb7
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "notifySuccess but md5 verify failed. md5="
                    r1.append(r0)
                    java.lang.String r0 = r9.LIZ
                    r1.append(r0)
                    java.lang.String r0 = ", fileMd5="
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1113830eyw.LIZIZ(r5, r0)
                    java.lang.String r0 = "md5 verify failed"
                    r9.notifyError(r6, r0)
                    return
                Lb7:
                    com.bytedance.ies.cutsame.resourcefetcher.ResourceFetcherCallBack r0 = r9.LIZIZ
                    r0.notifySuccess(r10)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1787080wUp.notifySuccess(java.lang.String):void");
            }

            {
                this.LIZ = str3;
                this.LIZIZ = resourceFetcherCallBack;
            }

            @Override // X.InterfaceC1787090wUq
            public final void notifyError(int i, String str4) {
                this.LIZIZ.notifyError(i, str4);
            }
        });
    }
}

package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import java.util.concurrent.ExecutorService;

/* loaded from: classes9.dex */
public final class PhotoMvGoNextHelper {
    public static final PhotoMvGoNextHelper LIZ = new PhotoMvGoNextHelper();
    public static ExecutorService LIZIZ;

    public static int LIZ(boolean z) {
        boolean z2;
        boolean z3;
        if (z && ABManager.getInstance().getBooleanValue(true, "studio_quickflash_convert_mv", 31744, true)) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "image_mvp_support_mode_recall", 31744, true);
        if (Keva.getRepo("last_published_aweme_type").getInt("aweme_type", -1) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i = Keva.getRepo("last_published_aweme_type").getInt("aweme_type", -1);
        if (booleanValue && !z3) {
            if (i == 61) {
                return 0;
            }
            if (i != 68) {
                if (i == 119) {
                    return 0;
                }
                return -1;
            }
            return 1;
        }
        if (z2) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final java.lang.String r7, java.util.List r8) {
        /*
            java.lang.String r0 = "medias"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0SDN r6 = r0.LJJLI()
            java.lang.System.currentTimeMillis()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper.LIZIZ
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isShutdown()
            if (r0 == 0) goto L3a
        L1d:
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            int r1 = r0 + (-1)
            com.ss.android.ugc.aweme.thread.ThreadPoolType r0 = com.ss.android.ugc.aweme.thread.ThreadPoolType.FIXED
            com.ss.android.ugc.aweme.thread.ThreadPoolOptions$Builder r0 = com.ss.android.ugc.aweme.thread.ThreadPoolOptions.newBuilder(r0)
            r0.nThread(r1)
            com.ss.android.ugc.aweme.thread.ThreadPoolOptions r0 = r0.build()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.createExecutor(r0)
            com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper.LIZIZ = r0
        L3a:
            java.util.concurrent.ExecutorService r5 = com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper.LIZIZ
            if (r5 != 0) goto L3f
            return
        L3f:
            java.util.Iterator r4 = r8.iterator()
            r1 = 0
        L44:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r3 = r4.next()
            int r2 = r1 + 1
            if (r1 >= 0) goto L55
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L55:
            java.lang.String r3 = (java.lang.String) r3
            boolean r0 = r6.LJIILIIL(r3)
            if (r0 != 0) goto L6f
            if (r1 >= 0) goto L71
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.LJI(r7, r1, r3)
        L6f:
            r1 = r2
            goto L44
        L71:
            com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper$initImageBufferTask$1$1 r0 = new com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper$initImageBufferTask$1$1
            r0.<init>()
            r5.submit(r0)
            goto L6f
        L7a:
            r5.shutdown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextHelper.LIZIZ(java.lang.String, java.util.List):void");
    }
}

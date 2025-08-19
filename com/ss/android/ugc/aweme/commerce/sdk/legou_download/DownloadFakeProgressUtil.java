package com.ss.android.ugc.aweme.commerce.sdk.legou_download;

import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

/* loaded from: classes35.dex */
public final class DownloadFakeProgressUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(134));

    public static float LIZJ(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getTotalBytes() > 0) {
            if (downloadInfo.getCurBytes() > downloadInfo.getTotalBytes()) {
                return 100.0f;
            }
            return (downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Float LIZIZ(com.ss.android.socialbase.downloader.model.DownloadInfo r6) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.commerce.sdk.legou_download.ab.LegouDownloadOptAB.LIZ()
            r5 = 0
            if (r0 != 0) goto L8
            return r5
        L8:
            if (r6 == 0) goto Lb
            goto Ld
        Lb:
            r1 = r5
            goto L2b
        Ld:
            java.lang.String r0 = r6.getExtra()     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto Lb
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = "fake_start_progress"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L2f
            float r0 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Throwable -> L2f
        L2b:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2f
            goto L42
        L2f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.leg4.dow49"
            java.lang.String r2 = "gfakstper8"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L42:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L49
            r5 = r1
        L49:
            java.lang.Float r5 = (java.lang.Float) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadFakeProgressUtil.LIZIZ(com.ss.android.socialbase.downloader.model.DownloadInfo):java.lang.Float");
    }

    public static float LIZLLL(float f, float f2) {
        if (!LegouDownloadOptAB.LIZ()) {
            return f;
        }
        if (f > 2.0f) {
            if (f > 0.0f && f < 100.0f) {
                return Math.max(f2, (float) (Math.sqrt(f) * 10));
            }
            return (float) (Math.sqrt(f) * 10);
        }
        return f2;
    }

    public static long LIZ(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null || downloadInfo.getTotalBytes() <= 0) {
            return 0L;
        }
        if (downloadInfo.getCurBytes() > downloadInfo.getTotalBytes()) {
            return downloadInfo.getTotalBytes();
        }
        if (z) {
            Float fLIZIZ = LIZIZ(downloadInfo);
            if (fLIZIZ != null) {
                float fFloatValue = fLIZIZ.floatValue();
                if (fFloatValue > 0.0f) {
                    return (long) ((downloadInfo.getTotalBytes() * LIZLLL(LIZJ(downloadInfo), fFloatValue)) / 100);
                }
            }
            return downloadInfo.getCurBytes();
        }
        return downloadInfo.getCurBytes();
    }
}

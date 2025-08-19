package com.ss.android.ugc.aweme.notification.sidebar.preload;

import X.C20517315Aa;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import java.util.concurrent.FutureTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

/* loaded from: classes37.dex */
public final class GeneralNoticeListPreloadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(538));
    public static C20517315Aa LIZIZ;
    public static FutureTask<NoticeResponse> LIZJ;

    public static void LIZIZ(long j) {
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeListPreloadHelper cancelAndCleanTask taskKey=");
        sb.append(j);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C20517315Aa c20517315Aa = LIZIZ;
        if (c20517315Aa != null && c20517315Aa.LJIJJ == j) {
            FutureTask<NoticeResponse> futureTask = LIZJ;
            if (futureTask != null) {
                futureTask.cancel(true);
            }
            LIZJ = null;
            LIZIZ = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C20517315Aa r9) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.sidebar.preload.GeneralNoticeListPreloadHelper.LIZ(X.15Aa):boolean");
    }
}

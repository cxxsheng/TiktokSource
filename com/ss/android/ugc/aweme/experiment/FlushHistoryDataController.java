package com.ss.android.ugc.aweme.experiment;

import X.C21675919la;
import X.C21676019lb;
import X.InterfaceC21654719iA;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.experiment.FlushHistoryDataController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;

/* loaded from: classes41.dex */
public final class FlushHistoryDataController {
    public static volatile boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(5));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(6));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((FlushHistoryDataController$configRequestTimes$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.FlushHistoryDataController$configRequestTimes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(((AppLogFlushHistoryConfig) AppLogFlushHistoryAB.LIZIZ.getValue()).getRequestTimesLimit());
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((FlushHistoryDataController$configScanLogTimes$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.FlushHistoryDataController$configScanLogTimes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(((AppLogFlushHistoryConfig) AppLogFlushHistoryAB.LIZIZ.getValue()).getScanLogMaxTimes());
        }
    });
    public static final C21675919la LJFF = C21675919la.a;
    public static final C21676019lb LJI = new InterfaceC21654719iA() { // from class: X.19lb
        @Override // X.InterfaceC21654719iA
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC21654719iA
        public final void LIZ() {
            if (FlushHistoryDataController.LIZ) {
                AppLog.flushHistorySession();
            }
        }
    };
}

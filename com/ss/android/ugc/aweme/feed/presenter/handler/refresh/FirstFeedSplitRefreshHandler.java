package com.ss.android.ugc.aweme.feed.presenter.handler.refresh;

import X.AbstractC1020580cYX;
import X.C0UON;
import X.C1020630cYc;
import X.C1020710cYk;
import X.C1259400ilj;
import X.C1269800j2V;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.experiment.FirstFeedBindOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* loaded from: classes17.dex */
public final class FirstFeedSplitRefreshHandler extends RecommendFeedFetchHandler {
    public final String TAG = "FeedFetchModel";

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<? extends Aweme> list;
        C1020710cYk c1020710cYk = C1269800j2V.LIZJ;
        if (c1020710cYk != null && 2 == c1020710cYk.LJII && (list = c1020710cYk.LIZLLL) != null && list.size() > 1) {
            c1020710cYk.LIZLLL(((C0UON) FirstFeedBindOptAB.LIZJ.getValue()).LIZ(), true, false);
            c1020710cYk.LJII = 3;
        } else {
            CountDownLatch countDownLatch = C1259400ilj.LIZ;
            if (!C1259400ilj.LJFF || !C1259400ilj.LJ) {
                Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        }
        CrashlyticsWrapper.log(4, this.TAG, "intercept by FirstFeedSplitHelper");
        return Unit.INSTANCE;
    }
}

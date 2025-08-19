package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.C0M4N;
import X.C933520aI7;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshRevisit$1$revisitRefreshJob$2$1$1 extends FunctionReferenceImpl implements Function3<LiveTabFeedChannelResponse, C933520aI7, C0M4N, Unit> {
    public LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshRevisit$1$revisitRefreshJob$2$1$1(Object obj) {
        super(3, obj, LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.class, "dispatchRevisitData", "dispatchRevisitData(Lcom/ss/android/ugc/aweme/xtab/newtab/response/LiveTabFeedChannelResponse;Lcom/ss/android/ugc/aweme/xtab/newtab/middleware/RefreshAction;Lcom/ss/android/ugc/aweme/kiwi/redux/IDispatcher;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LiveTabFeedChannelResponse liveTabFeedChannelResponse, C933520aI7 c933520aI7, C0M4N c0m4n) {
        invoke2(liveTabFeedChannelResponse, c933520aI7, c0m4n);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LiveTabFeedChannelResponse p0, C933520aI7 c933520aI7, C0M4N p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        this.receiver.getClass();
        LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.LIZLLL(p0, c933520aI7, p2);
    }
}

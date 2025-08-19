package com.ss.ugc.aweme.visitor.impl.followfeed;

import X.C1008830cFa;
import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VisitorFollowFeedExtensionsFactory$getDataFetcher$1 implements FeedDataPresenterProvider {
    public String a = "";

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJ(FeedItemList feedItemList, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJFF(FeedItemList feedItemList) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJIILJJIL(FeedItemList feedItemList) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJJIII(C1008830cFa request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.LIZJ = "/aweme/v1/guest/follow/feed/";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.LIZIZ() == 1) {
            this.a = "";
        }
        return VisitorNetworkApi.LIZ.followFeed(this.a, 12).map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(this, 1181), 27));
    }
}

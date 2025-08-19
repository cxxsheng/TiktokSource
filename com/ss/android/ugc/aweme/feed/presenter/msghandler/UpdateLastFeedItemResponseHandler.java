package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class UpdateLastFeedItemResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public int mCurrentFeedAdResponseCount;
    public int mCurrentFeedResponseCount;
    public FeedItemList mLastFeedItemList;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    public final int getMCurrentFeedAdResponseCount() {
        return this.mCurrentFeedAdResponseCount;
    }

    public final int getMCurrentFeedResponseCount() {
        return this.mCurrentFeedResponseCount;
    }

    public final FeedItemList getMLastFeedItemList() {
        return this.mLastFeedItemList;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean isFeedItemEmpty(FeedItemList feedItemList) {
        if (feedItemList != null && feedItemList.getItems() != null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r4 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.FeedItemList r4 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r4
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = r5.mLastFeedItemList
            boolean r0 = r5.isFeedItemEmpty(r0)
            if (r0 != 0) goto L50
            boolean r0 = r5.isFeedItemEmpty(r4)
            if (r0 != 0) goto L50
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            boolean r0 = r4.isForceAppend()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.FeedItemList r1 = r5.mLastFeedItemList
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Long r0 = r4.getNetworkInfoKey()
            r1.setNetworkInfoKey(r0)
        L2d:
            r3 = 0
            if (r4 == 0) goto L53
            java.util.List r0 = r4.getItems()
            if (r0 == 0) goto L53
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L3b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r0 = r0.isAd()
            if (r0 == 0) goto L3b
            int r1 = r1 + 1
            goto L3b
        L50:
            r5.mLastFeedItemList = r4
            goto L2d
        L53:
            r1 = 0
        L54:
            r5.mCurrentFeedAdResponseCount = r1
            if (r4 == 0) goto L69
            java.util.List r0 = r4.getItems()
            if (r0 == 0) goto L69
            java.util.List r0 = r4.getItems()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.size()
        L69:
            r5.mCurrentFeedResponseCount = r3
            java.lang.Object r0 = r6.request()
            java.lang.Object r1 = r6.LIZ(r0, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L7a
            return r1
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.UpdateLastFeedItemResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

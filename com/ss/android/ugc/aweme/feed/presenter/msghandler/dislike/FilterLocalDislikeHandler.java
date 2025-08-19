package com.ss.android.ugc.aweme.feed.presenter.msghandler.dislike;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FilterLocalDislikeHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public List<Function1<Aweme, Boolean>> removeConditions = CollectionsKt__CollectionsKt.mutableListOf(AFLambdaS353S0000000_1.get$arr$(272));

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final void handleData(FeedItemList feedItemList, C1020630cYc c1020630cYc) {
        List<Aweme> items;
        List<Aweme> items2;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && !items.isEmpty() && (items2 = feedItemList.getItems()) != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) items2, (Function1) new ALambdaS885S0100000_1(this, 166));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
        /*
            r2 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.SkipColdBootLocalFeedFilter.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.experiment.SkipColdBootLocalFeedFilter.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L25
            java.util.ArrayList<java.lang.Runnable> r0 = com.ss.android.ugc.playerkit.coldboot.Cbof.LIZ
            boolean r0 = com.ss.android.ugc.playerkit.coldboot.Cbof.LJI
            if (r0 != 0) goto L25
        L16:
            java.lang.Object r0 = r3.request()
            java.lang.Object r1 = r3.LIZ(r0, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L39
            return r1
        L25:
            java.lang.Object r0 = r3.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r1 = r0.LIZ
            com.ss.android.ugc.aweme.feed.model.FeedItemList r1 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r1
            java.lang.Object r0 = r3.LIZIZ()
            X.0cYc r0 = (X.C1020630cYc) r0
            r2.handleData(r1, r0)
            goto L16
        L39:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.dislike.FilterLocalDislikeHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

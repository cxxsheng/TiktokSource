package com.ss.android.ugc.aweme.story.repo.lifefeed;

import X.AnonymousClass1132;
import X.C01F3;
import X.C1369670lda;
import X.C15F7;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import com.ss.android.ugc.aweme.story.feed.api.StoryApi;
import com.ss.android.ugc.aweme.story.feed.model.LifeFeed;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS352S0000000_1;
import kotlin.jvm.internal.ALambdaS400S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LifeFeedRepository extends Repository {
    public LifeFeedRepository(AnonymousClass1132 lifeFeedAllCache, C1369670lda userStoryCache) {
        Intrinsics.checkNotNullParameter(lifeFeedAllCache, "lifeFeedAllCache");
        Intrinsics.checkNotNullParameter(userStoryCache, "userStoryCache");
        keySyncTo(new AbstractFetcher<Long, List<? extends UserStory>, C01F3, LifeFeed>() { // from class: X.15Ey
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                return 0L;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<LifeFeed> requestActual(C01F3 req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                Observable<LifeFeed> observableLIZIZ = StoryApi.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "fetchLifeFeed(...)");
                return observableLIZIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                LifeFeed resp = (LifeFeed) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp.getUserStoryList();
            }
        }, lifeFeedAllCache, new ALambdaS352S0000000_1(0));
        batchSyncTo(lifeFeedAllCache, userStoryCache, new Function1<?, Unit>() { // from class: com.ss.android.ugc.aweme.story.repo.lifefeed.LifeFeedRepository$special$$inlined$syncChangedListTo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                C15F7 batchSyncTo = (C15F7) obj;
                Intrinsics.checkNotNullParameter(batchSyncTo, "$this$batchSyncTo");
                ALambdaS352S0000000_1 aLambdaS352S0000000_1 = new ALambdaS352S0000000_1(1);
                batchSyncTo.getClass();
                batchSyncTo.LIZIZ = aLambdaS352S0000000_1;
                return Unit.INSTANCE;
            }
        });
        predicatedSyncTo(userStoryCache, lifeFeedAllCache, new ALambdaS400S0000000_42(1));
    }
}

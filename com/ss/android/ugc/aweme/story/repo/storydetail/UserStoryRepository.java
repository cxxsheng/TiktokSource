package com.ss.android.ugc.aweme.story.repo.storydetail;

import X.C1369670lda;
import X.C1369680ldb;
import X.C20529715Eu;
import X.C20530215Ez;
import X.C344601Fh;
import X.C344701Fi;
import X.C345401Fp;
import X.C345501Fq;
import X.C350690DiC;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.story.feed.api.StoryApi;
import com.ss.android.ugc.aweme.story.feed.api.StoryStatsApi;
import com.ss.android.ugc.aweme.story.feed.model.LifeOneUserModel;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UserStoryRepository extends Repository {
    public final C20530215Ez a;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.15Ez, com.bytedance.jedi.model.fetcher.IFetcher] */
    public UserStoryRepository(C1369670lda userStoryCache) {
        Intrinsics.checkNotNullParameter(userStoryCache, "userStoryCache");
        SimpleFetcher<C345401Fp, LifeOneUserModel> simpleFetcher = new SimpleFetcher<C345401Fp, LifeOneUserModel>() { // from class: X.15F0
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                Observable observableSubscribeOn = StoryApi.LJ().subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        };
        SimpleFetcher<C344601Fh, LifeOneUserModel> simpleFetcher2 = new SimpleFetcher<C344601Fh, LifeOneUserModel>() { // from class: X.15F1
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                Observable observableSubscribeOn = StoryApi.LIZJ().subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        };
        SimpleFetcher<C344701Fi, LifeOneUserModel> simpleFetcher3 = new SimpleFetcher<C344701Fi, LifeOneUserModel>() { // from class: X.15F2
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                Observable observableSubscribeOn = StoryApi.LIZLLL().subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }
        };
        ?? r0 = new SimpleFetcher<C20529715Eu, BaseResponse>() { // from class: X.15Ez
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object obj) {
                C20529715Eu req = (C20529715Eu) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Observable<BaseResponse> observableLIZ = StoryApi.LIZ(req.LIZ);
                Intrinsics.checkNotNullExpressionValue(observableLIZ, "deleteStroy(...)");
                return observableLIZ;
            }
        };
        this.a = r0;
        SimpleFetcher<C345501Fq, BaseResponse> simpleFetcher4 = new SimpleFetcher<C345501Fq, BaseResponse>() { // from class: X.0G2l
            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable requestActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                req.getClass();
                Observable observableLIZ = StoryStatsApi.LIZ();
                Intrinsics.checkNotNullExpressionValue(observableLIZ, "awemeStatsReport(...)");
                return observableLIZ;
            }
        };
        sync(C350690DiC.LIZJ(r0), C350690DiC.LIZ(userStoryCache), C1369680ldb.LIZ(AFLambdaS495S0000000_42.get$arr$(5), AFLambdaS457S0000000_42.get$arr$(27)));
        sync(C350690DiC.LIZJ(simpleFetcher), C350690DiC.LIZ(userStoryCache), C1369680ldb.LIZ(new ALambdaS1026S0100000_42(this, 12), AFLambdaS457S0000000_42.get$arr$(28)));
        sync(C350690DiC.LIZJ(simpleFetcher4), C350690DiC.LIZ(userStoryCache), C1369680ldb.LIZ(AFLambdaS495S0000000_42.get$arr$(6), AFLambdaS422S0000000_9.get$arr$(62)));
        sync(C350690DiC.LIZJ(simpleFetcher2), C350690DiC.LIZ(userStoryCache), C1369680ldb.LIZ(AFLambdaS495S0000000_42.get$arr$(7), AFLambdaS457S0000000_42.get$arr$(29)));
        sync(C350690DiC.LIZJ(simpleFetcher3), C350690DiC.LIZ(userStoryCache), C1369680ldb.LIZ(AFLambdaS495S0000000_42.get$arr$(4), AFLambdaS457S0000000_42.get$arr$(30)));
    }
}

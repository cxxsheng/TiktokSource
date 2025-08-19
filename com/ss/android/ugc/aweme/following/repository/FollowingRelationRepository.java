package com.ss.android.ugc.aweme.following.repository;

import X.AnonymousClass0109;
import X.C113Z;
import X.C194799113a;
import Y.AFunctionS470S0100000_38;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.repository.FollowRelationApi;
import com.ss.android.ugc.aweme.following.repository.FollowingListApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowingRelationRepository extends Repository {
    public final C113Z a;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.113Z] */
    public FollowingRelationRepository() {
        new AbstractFetcher<AnonymousClass0109, List<? extends User>, AnonymousClass0109, FollowingItemList>() { // from class: X.0G5N
            public final FollowRelationApi LIZ;

            {
                FollowRelationApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowRelationApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                this.LIZ = (FollowRelationApi) objCreate;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<FollowingItemList> requestActual(AnonymousClass0109 req) {
                Intrinsics.checkNotNullParameter(req, "req");
                FollowRelationApi followRelationApi = this.LIZ;
                req.getClass();
                Observable<FollowingItemList> observableSubscribeOn = followRelationApi.queryFollowingList(null, null, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                FollowingItemList resp = (FollowingItemList) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp.getItems();
            }
        };
        this.a = new AbstractFetcher<C194799113a, List<? extends User>, C194799113a, FollowingItemList>() { // from class: X.113Z
            public final FollowingListApi LIZ;

            {
                FollowingListApi.LIZ.getClass();
                Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowingListApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                this.LIZ = (FollowingListApi) objCreate;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return req;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<FollowingItemList> requestActual(C194799113a c194799113a) {
                C194799113a req = c194799113a;
                Intrinsics.checkNotNullParameter(req, "req");
                FollowingListApi followingListApi = this.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("user_id", req.LIZ);
                linkedHashMap.put("sec_user_id", req.LIZIZ);
                linkedHashMap.put("max_time", String.valueOf(req.LIZJ));
                linkedHashMap.put("min_time", String.valueOf(req.LJIIJ));
                linkedHashMap.put("count", String.valueOf(req.LIZLLL));
                linkedHashMap.put("offset", String.valueOf(req.LJ));
                linkedHashMap.put("source_type", String.valueOf(req.LJFF));
                linkedHashMap.put("address_book_access", String.valueOf(req.LJI));
                linkedHashMap.put("gps_access", String.valueOf(req.LJII));
                linkedHashMap.put("vcd_count", String.valueOf(req.LJIIIIZZ));
                linkedHashMap.put("vcd_auth_first_time", String.valueOf(req.LJIIIZ));
                linkedHashMap.put("relation_filter_type", String.valueOf(req.LJIIJJI));
                linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(req.LJIIL));
                linkedHashMap.put("store_page", String.valueOf(req.LJIILIIL));
                linkedHashMap.put("insert_unread_uids", String.valueOf(req.LJIILJJIL));
                linkedHashMap.put("filter_type", String.valueOf(req.LJIILL));
                Observable<FollowingItemList> observableSubscribeOn = followingListApi.queryFollowingList(linkedHashMap).subscribeOn(Schedulers.io());
                Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                return observableSubscribeOn;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object obj) {
                FollowingItemList resp = (FollowingItemList) obj;
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp.getItems();
            }
        };
    }

    public final Observable<FollowingItemList> LJJ(C194799113a followingListQueryParam) {
        Intrinsics.checkNotNullParameter(followingListQueryParam, "followingListQueryParam");
        Observable map = request(followingListQueryParam).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(198), 15));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}

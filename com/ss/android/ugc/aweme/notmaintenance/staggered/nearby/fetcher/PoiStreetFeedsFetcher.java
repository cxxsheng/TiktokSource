package com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.fetcher;

import X.C2282451EFk;
import X.C2282511EFq;
import X.C408330Fsy;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes46.dex */
public final class PoiStreetFeedsFetcher extends SimpleFetcher<C2282451EFk, C408330Fsy> {
    public final PoiStreetFeedApi LIZ;

    public interface PoiStreetFeedApi {
        public static final C2282511EFq LIZ = C2282511EFq.LIZ;

        @GET("/aweme/v1/street/feed/")
        Observable<C408330Fsy> getStreetFeedList(@Query("city") String str, @Query("street_id") String str2, @Query("street_name") String str3, @Query("count") int i, @Query("longitude") double d, @Query("latitude") double d2, @Query("cover_aweme_id") long j, @Query("pull_type") int i2, @Query("street_longitude") double d3, @Query("street_latitude") double d4);
    }

    public PoiStreetFeedsFetcher() {
        PoiStreetFeedApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiStreetFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (PoiStreetFeedApi) objCreate;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        C2282451EFk req = (C2282451EFk) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        Observable<C408330Fsy> observableSubscribeOn = this.LIZ.getStreetFeedList(req.LIZ, req.LIZIZ, req.LIZJ, 20, 0.0d, 0.0d, req.LIZLLL, req.LJ, req.LJFF, req.LJI).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}

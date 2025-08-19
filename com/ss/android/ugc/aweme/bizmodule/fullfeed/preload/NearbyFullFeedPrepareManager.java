package com.ss.android.ugc.aweme.bizmodule.fullfeed.preload;

import X.C1006140cBF;
import X.C972830bJW;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class NearbyFullFeedPrepareManager {
    public static final C972830bJW<NearbyFullFeedPrepareManager> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(168));
    public final NearbyPageType LIZ;
    public final NearbyFeedPrepareApi LIZIZ;

    public interface NearbyFeedPrepareApi {
        @GET("/aweme/v1/nearby/feed/pre/")
        Observable<BaseResponse> prepareFeedData(@Query("filter_warn") int i, @Query("location_permission") int i2, @Query("last_nearby_feed_fmp") long j, @Query("feed_style") int i3, @Query("city") String str, @Query(Scene.SCENE_SERVICE) int i4, @Query("load_brush") int i5);
    }

    public static String LIZIZ() {
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            String strLIZJ = C1006140cBF.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
            return strLIZJ;
        }
        String strLJIIJJI = C1006140cBF.LJIIJJI();
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getSelectCityCode(...)");
        return strLJIIJJI;
    }

    public final void LIZ() {
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return;
        }
        Observable.just(1).subscribeOn(Schedulers.io()).flatMap(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(this, 287), 12)).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(169), 37), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(170), 37));
    }

    public NearbyFullFeedPrepareManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = (NearbyFeedPrepareApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(NearbyFeedPrepareApi.class);
    }
}

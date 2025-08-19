package com.ss.android.ugc.aweme.fund.base.utils;

import X.C1AZC;
import com.ss.android.ugc.aweme.fund.base.model.PromotionInfoResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes42.dex */
public interface FeelGoodApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FeelGoodApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(284));
    }

    @POST("/promotion_put/query_common_put_promotion_info")
    Observable<PromotionInfoResponse> queryPromotionInfo(@Body C1AZC c1azc);
}

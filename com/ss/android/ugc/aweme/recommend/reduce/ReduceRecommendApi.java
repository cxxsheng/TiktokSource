package com.ss.android.ugc.aweme.recommend.reduce;

import X.AnonymousClass1164;
import Y.AConsumerS97S0100000_9;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public final class ReduceRecommendApi {
    public static final Api LIZ = (Api) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(com.ss.android.ugc.aweme.app.api.Api.LIZIZ).create(Api.class);

    /* loaded from: classes2.dex */
    public interface Api {
        @FormUrlEncoded
        @POST("/aweme/v1/familiar/decrease/recommend/user/")
        Observable<BaseResponse> report(@Field("decrease_recommend") Boolean bool, @Field("set_from") Integer num, @Field("disable_recommend") boolean z);

        @GET("/aweme/v1/contact/shield/")
        Observable<BaseResponse> shield(@Query("type") int i);
    }

    public static Observable LIZ(Boolean bool, Integer num, boolean z) {
        if (z) {
            AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().setCloseRecommendEverOpen();
        }
        Observable<BaseResponse> observableDoOnNext = LIZ.report(bool, num, z).subscribeOn(Schedulers.io()).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS903S0100000_19(bool, 571), 42)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS903S0100000_19(bool, 572), 42)).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS29S0010000_19(z, 15), 42));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}

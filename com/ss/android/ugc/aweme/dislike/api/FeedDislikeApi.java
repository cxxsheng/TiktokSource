package com.ss.android.ugc.aweme.dislike.api;

import X.C08E4;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public interface FeedDislikeApi {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/api/ad/v1/dislike/")
    Observable<BaseResponse> adDislikeAweme(@Query("feedback_type") int i, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/api/ad/v1/dislike/cancel/")
    Observable<BaseResponse> adDislikeAwemeCancel(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/aweme/v1/commit/item/skip/")
    Object commitItemSkip(@FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/familiar/commit/dislike/item/")
    Observable<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @Field("author_id") String str2, @Field("template_id") String str3, @Field("dislike_reason_id") Integer num, @Field("level") Integer num2, @Field("video_type") Integer num3, @Field("channel_id") Integer num4);

    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/item/")
    Observable<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/item/")
    Object dislikeAwemeWithReason(@Query("aweme_id") String str, @FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/dislike/dimension/update/")
    Object dislikeDimensionUpdate(@Query("block_type") int i, @Query("aweme_id") String str, @FieldMap Map<String, String> map, Continuation<? super BaseResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/dislike/item/dimension/list/")
    Observable<C08E4> getDislikePanelInfoWithKeyword(@Field("aweme_id") String str, @Field("dislike_dimension_list") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/questionnaire/stats")
    Object questionnaireStatsUpdate(@FieldMap Map<String, Object> map, Continuation<? super BaseResponse> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FeedDislikeApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(354));
        public static final Lazy<FeedDislikeApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(353));

        public static FeedDislikeApi LIZIZ() {
            return LIZIZ.getValue();
        }

        public static FeedDislikeApi LIZ() {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(FeedDislikeApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (FeedDislikeApi) objCreate;
        }
    }
}

package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface SuggestWordsApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getAdSuggestWords(@Query("business_id") String str, @Query("penetrate_params") String str2, @Query("from_group_id") String str3, @Query("words_source") String str4, @Query("category_name") String str5, @Query("pd") String str6);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getCommentSuggestWords(@Query("from_group_id") String str, @Query("query") String str2, @Query("comment_id") String str3, @Query("business_id") String str4, @Query("pd") String str5, @Query("category_name") String str6, @Query("penetrate_params") String str7);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getHubbleSuggestWords(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("penetrate_params") String str3, @Query("enter_from") String str4);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getLongerVideoTabSuggestWords(@Query("business_id") String str);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getRecommendWords(@Query("from_group_id") String str, @Query("query") String str2, @Query("pd") String str3, @Query("category_name") String str4, @Query("business_id") String str5, @Query("ad_id") String str6, @Query("src_title") String str7, @Query("penetrate_params") String str8);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getSuggestWords(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("query") String str3, @Query("word_in_box") String str4, @Query("presearch") String str5);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getSuggestWordsLongBar(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("count") int i, @Query("penetrate_params") String str3);

    @GET("/api/suggest_words/")
    Observable<SuggestWordResponse> getSuggestWordsRxJava(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("query") String str3, @Query("word_in_box") String str4);

    @GET("/api/suggest_words/")
    Task<String> getSuggestWordsWithRawString(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("query") String str3, @Query("count") Integer num, @Query("penetrate_params") String str4, @Query("presearch") String str5, @Query("pd") String str6, @Query("is_prefetch") int i, @Query("enter_from") String str7, @Query("enter_from_second") String str8);

    @GET("/api/suggest_words/")
    Task<String> getWidgetSuggestWordsWithRawString(@Query("business_id") String str, @Query("penetrate_params") String str2, @Query("enter_from") String str3, @Query("count") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/search/guess/prefetch/ack/")
    Task<Object> searchTouchPrefetchAck(@Field("prefetch_id") String str, @Field("enter_from") String str2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SuggestWordsApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(146));

        public static SuggestWordsApi LIZ() {
            SuggestWordsApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}

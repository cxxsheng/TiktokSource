package com.ss.android.ugc.aweme.feed.alien_card.template;

import X.C1676710tco;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Header;

/* loaded from: classes28.dex */
public interface AlienCardApi {
    public static final C1676710tco LIZ = C1676710tco.LIZ;

    @POST("/aweme/v1/feed/card/click/event/")
    Observable<BaseResponse> commitClickEvent(@Query("click_event") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/card/")
    Observable<BaseResponse> commitDislikeCard(@Field("card_id") String str, @Field("business_id") String str2, @Field("business_extra") String str3, @Field("main_card_type") String str4, @Field("main_container_type") String str5, @Field("feed_card_template_enter_from") String str6);

    @FormUrlEncoded
    @POST("/aweme/v2/feedcard/")
    Observable<AlienCardFetchResponse> fetchFeedCard(@Header("x-tt-request-tag") String str, @Query("card_enter_from") String str2, @Query("business_id") String str3, @Field("business_param") String str4, @Field("client_extra") String str5);
}

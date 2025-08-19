package com.ss.android.ugc.aweme.feed.recommend.api;

import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public interface FriendLikeUsersApi {
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/cancel/")
    Observable<BaseResponse> requestFamiliarRecommendCancel(@Field("type") long j, @Field("source") long j2, @Field("item_id") long j3, @Field("preview") long j4);

    @FormUrlEncoded
    @POST("/aweme/v1/familiar/recommend/submit/")
    Observable<BaseResponse> requestFamiliarRecommendSubmit(@Field("type") long j, @Field("source") long j2, @Field("item_id") String str, @Field("is_friend_recommend") Integer num, @Field("friend_recommend_uids") String str2, @Field("enter_method") String str3);
}

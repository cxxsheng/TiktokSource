package com.ss.android.ugc.aweme.interaction.profilevisitor.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorFirstListResponse;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorListResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes44.dex */
public interface ProfileVisitorApi {
    @GET("/aweme/v1/visitor/list/combine/")
    Observable<ProfileVisitorFirstListResponse> fetchFirstProfileVisitorList(@Query("address_book_access") Integer num, @Query("count") Integer num2, @Query("mark_read") Integer num3, @Query("top_user_id") String str, @Query("force_unlock") Integer num4, @Query("new_visitor_count") Integer num5, @Query("visitor_permission") Integer num6, @Query("cached_uids") String str2);

    @GET("/aweme/v1/visitor/list/history/")
    Observable<ProfileVisitorListResponse> fetchHistoryProfileVisitorList(@Query("cursor") Long l, @Query("count") Integer num, @Query("unread_cursor") Long l2, @Query("address_book_access") Integer num2);

    @GET("/aweme/v1/visitor/list/new/")
    Observable<ProfileVisitorListResponse> fetchNewProfileVisitorList(@Query("cursor") Long l, @Query("count") Integer num, @Query("unread_cursor") Long l2, @Query("filter_count") Integer num2, @Query("address_book_access") Integer num3);

    @FormUrlEncoded
    @POST("/aweme/v1/user/set/settings/")
    Observable<BaseResponse> setItem(@Field("field") String str, @Field("value") int i);
}

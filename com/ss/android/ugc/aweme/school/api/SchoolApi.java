package com.ss.android.ugc.aweme.school.api;

import com.bytedance.retrofit2.http.Field;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.model.FeedSchoolResponse;
import com.ss.android.ugc.aweme.school.model.LeaderBoardItemList;
import com.ss.android.ugc.aweme.school.model.SchoolAuthResponse;
import com.ss.android.ugc.aweme.school.model.SchoolDetail;
import com.ss.android.ugc.aweme.school.model.SchoolItemList;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface SchoolApi {
    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/item/")
    Observable<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @FieldMap Map<String, String> map);

    @GET("/aweme/v1/cf/feed/get/settings/")
    Observable<GetSettingResponse> getCampusCardGuideDialogShownStatus(@Query("field") String str, @Query("enter_from") int i);

    @GET("/aweme/v1/school/life/detail/")
    Observable<SchoolDetail> getSchoolDetail(@Query("school_id") String str);

    @GET("/aweme/v1/school/life/feed/")
    Object getSchoolFeed(@Query("school_id") String str, @Query("cursor") long j, @Query("pull_type") int i, @Query("count") int i2, @Query("sort_type") int i3, @Query("gps_access") int i4, @Query("feed_type") int i5, @Query("enter_from") String str2, Continuation<? super FeedSchoolResponse> continuation);

    @GET("/aweme/v1/school/life/feed/")
    Observable<FeedSchoolResponse> getSchoolFeedList(@Query("school_id") String str, @Query("cursor") long j, @Query("pull_type") int i, @Query("count") int i2, @Query("sort_type") int i3, @Query("gps_access") int i4, @Query("feed_type") int i5, @Query("enter_from") String str2);

    @GET("/aweme/v1/school/life/trending/user/")
    Observable<LeaderBoardItemList> getSchoolLeaderBoardUser(@Query("school_id") String str);

    @GET("/aweme/v1/school/life/school/list/")
    Observable<SchoolItemList> getSchoolList(@Query("cursor") long j, @Query("location_permission") boolean z, @Query("latitude") String str, @Query("longitude") String str2, @Query("list_type") int i, @Query("school_type") int i2, @Query("place_school_ids") String str3);

    @GET("/aweme/v1/school/life/user/")
    Observable<SchoolUserInfo> getSchoolUserInfo(@Query("location_permission") boolean z, @Query("latitude") String str, @Query("longitude") String str2, @Query("enter_from") String str3);

    @FormUrlEncoded
    @POST("/aweme/v1/cf/feed/set/settings/")
    Observable<BaseResponse> reportCampusCardGuideDialogShown(@Field("field") String str, @Field("value") int i, @Field("enter_from") int i2);

    @GET("/aweme/v1/school/life/search/school/")
    Observable<SchoolItemList> searchSchool(@Query("keyword") String str, @Query("cursor") long j, @Query("count") int i, @Query("school_type") int i2);

    @GET("/aweme/v1/school/life/auth/user/")
    Observable<SchoolAuthResponse> verifySchool(@Query("location_permission") boolean z, @Query("school_name") String str, @Query("is_fake_auth") boolean z2);
}

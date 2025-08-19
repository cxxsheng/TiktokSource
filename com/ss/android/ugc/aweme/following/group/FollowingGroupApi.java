package com.ss.android.ugc.aweme.following.group;

import X.C01OM;
import X.C01OU;
import X.C1489270okU;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public interface FollowingGroupApi {
    public static final C1489270okU LIZ = C1489270okU.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/user/settings/")
    Observable<AddFollowingGroupUserResponse> addUserToFollowingGroups(@Field("sec_user_id") String str, @Field("add_group_ids") String str2, @Field("del_group_ids") String str3);

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/user/update/")
    Observable<C01OU> batchOperateUserToFollowingGroup(@Field("sec_user_ids") String str, @Field("group_id") long j, @Field("action") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/create/")
    Observable<CreateFollowingGroupResponse> createFollowingGroup(@Field("group_name") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/delete/")
    Observable<DeleteFollowingGroupResponse> deleteFollowingGroup(@Field("group_id") long j);

    @GET("/aweme/v1/follow/group/list/")
    Observable<QueryFollowingGroupListResponse> queryFollowingGroupList(@Query("cursor") long j, @Query("count") int i, @Query("member_count") int i2, @Query("sec_user_id") String str, @Query("group_type") int i3, @Query("source") int i4, @Query("sort_type") int i5);

    @GET("/aweme/v1/follow/group/uid/list/")
    Observable<C01OM> queryFollowingGroupUserIds(@Query("group_id") long j);

    @GET("/aweme/v1/follow/group/user/list/")
    Observable<QueryFollowingGroupUserListResponse> queryFollowingGroupUserList(@Query("group_id") long j, @Query("cursor") long j2, @Query("count") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/update/")
    Observable<UpdateFollowingGroupResponse> updateFollowingGroup(@Field("group_id") long j, @Field("key") String str, @Field("value") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/follow/group/priority/update/")
    Observable<Object> updateFollowingGroupPriority(@Field("group_ids") String str);
}

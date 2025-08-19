package com.ss.android.ugc.aweme.following.repository;

import X.C0G5M;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FollowRelationApi {
    public static final C0G5M LIZ = C0G5M.LIZ;

    @GET("/aweme/v1/user/follower/list/")
    Observable<FollowerItemList> queryFollowerList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6, @Query("store_page") String str3);

    @GET("/aweme/v1/user/following/list/")
    Observable<FollowingItemList> queryFollowingList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6, @Query("vcd_auth_first_time") int i7, @Query("relation_filter_type") int i8, @Query(Scene.SCENE_SERVICE) int i9, @Query("store_page") String str3, @Query("insert_unread_uids") String str4);
}

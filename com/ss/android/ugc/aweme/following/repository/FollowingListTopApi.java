package com.ss.android.ugc.aweme.following.repository;

import X.C01OX;
import X.C194770111x;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes33.dex */
public interface FollowingListTopApi {
    public static final C194770111x LIZ = C194770111x.LIZ;

    @GET("/aweme/v1/following/list/top/")
    Observable<C01OX> updateFollowingUserTopStatus(@Query("user_id") String str, @Query("type") int i, @Query("sec_user_id") String str2, @Query("user_id_list_in_order") String str3, @Query("sec_user_id_list_in_order") String str4);
}

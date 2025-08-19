package com.ss.android.ugc.aweme.following.repository;

import X.C411090FxQ;
import com.ss.android.ugc.aweme.following.model.FollowerGroupListResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FollowerGroupApi {
    public static final C411090FxQ LIZ = C411090FxQ.LIZ;

    @GET("/aweme/v1/user/follower/group/list/")
    Observable<FollowerGroupListResponse> getGroupMember(@Query("user_id") String str, @Query("count") int i, @Query("group_type") int i2, @Query("offset") int i3);
}

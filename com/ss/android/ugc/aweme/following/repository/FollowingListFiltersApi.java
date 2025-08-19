package com.ss.android.ugc.aweme.following.repository;

import X.C194772111z;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.following.model.FollowingListFiltersResp;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes33.dex */
public interface FollowingListFiltersApi {
    public static final C194772111z LIZ = C194772111z.LIZ;

    @GET("/aweme/v1/user/following/group/list/")
    Observable<FollowingListFiltersResp> fetchFollowingListFilters(@Query("sec_user_id") String str);
}

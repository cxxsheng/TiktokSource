package com.ss.android.ugc.aweme.im.sdk.utils;

import com.ss.android.ugc.aweme.feedliveshare.api.model.RecommendFriendsResp;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes21.dex */
public interface IFlsApi {
    @GET("/aweme/v1/together/friend/list/")
    Observable<RecommendFriendsResp> getRecommendInviteFriends(@Query("cursor") int i, @Query("count") int i2, @Query("call_source") int i3);
}

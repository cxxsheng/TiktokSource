package com.ss.android.ugc.aweme.im.sdk.utils;

import bolts.Task;
import com.ss.android.ugc.aweme.im.compatible.LiveFansGroupInviteResponse;
import com.ss.android.ugc.aweme.im.sdk.model.LivePushResponse;
import com.ss.android.ugc.aweme.im.sdk.model.LiveRoomAdminResponse;
import com.ss.android.ugc.aweme.im.sdk.model.LiveSubscribeInfoResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface LiveApi {
    @GET("/webcast/social/im/get_fans_group_invite_list/")
    Task<LiveFansGroupInviteResponse> fetchLiveFansGroupInviteList(@Query("invite_list_type") String str);

    @GET("/webcast/user/admin/list/")
    Observable<LiveRoomAdminResponse> fetchLiveRoomAdminList(@Query("anchor_id") long j, @Query("sec_anchor_id") String str, @Query("sec_user_id") String str2);

    @GET("/webcast/privilege/subscribe/info/")
    Observable<LiveSubscribeInfoResponse> fetchLiveSubscribeInfo(@Header("x-tt-request-tag") String str, @Query("anchor_id") long j);

    @GET("webcast/room/recommend_follow_anchor/")
    Task<LivePushResponse> fetchRecommendAnchor(@Query("type") int i);
}

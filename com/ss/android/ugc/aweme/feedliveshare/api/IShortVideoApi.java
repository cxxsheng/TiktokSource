package com.ss.android.ugc.aweme.feedliveshare.api;

import X.C2251051Cwu;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface IShortVideoApi {
    @GET("/webcast/linkmic_audience/link_distance/")
    Observable<Response<Object>> getCallUserDistanceData(@Query("room_id") long j, @Query("peer_uid") long j2);

    @GET("/webcast/linkmic_audience/last_link_user/")
    Observable<Response<C2251051Cwu>> getLastLinkData(@Query("link_scene") int i, @Query("live_room_mode") int i2, @Query("room_acquaintance_status") int i3);
}

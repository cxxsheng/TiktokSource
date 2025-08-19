package com.bytedance.livesdk.profile.api;

import X.C926250a6O;
import com.bytedance.livesdk.profile.model.VSProfileHeadInfoResponse;
import com.bytedance.livesdk.profile.model.VSProgramAlbumResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface VSProfileProgramApi {
    public static final C926250a6O LIZ = C926250a6O.LIZ;

    @GET("/webcast/show/profile/preview_info/")
    Observable<VSProfileHeadInfoResponse> queryHeadInfo(@Query("user_id") String str);

    @GET("/webcast/show/aweme/v3/list/")
    Observable<VSProgramAlbumResponse> queryProgramAlbum(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("page_size") int i, @Query("cursor") long j, @Query("has_more") long j2, @Query("history_episode_id") long j3);
}

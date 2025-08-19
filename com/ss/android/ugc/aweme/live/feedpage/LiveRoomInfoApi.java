package com.ss.android.ugc.aweme.live.feedpage;

import X.C925490a5A;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveRoomInfoApi {
    public static final C925490a5A LIZ = C925490a5A.LIZ;

    @GET("/webcast/room/info_by_user/")
    Observable<LiveRoomInfoResponse> fetchUserRoom(@Query("user_id") long j, @Query("sec_user_id") String str, @Query("chat_group_id") String str2);

    @GET("/webcast/room/info_by_user/")
    Observable<LiveRoomInfoResponse> fetchUserRoomWithScene(@Query("user_id") long j, @Query("sec_user_id") String str, @Query("chat_group_id") String str2, @Query(Scene.SCENE_SERVICE) String str3);
}

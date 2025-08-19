package com.ss.android.ugc.aweme.live.api;

import X.C288390BBy;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes16.dex */
public interface IInsertPreRoomApi {
    @GET("/webcast/feed/")
    Observable<C288390BBy<FeedItem, FeedExtra>> feed(@Query("channel_id") long j, @Query("style") long j2, @Query("sub_type") String str, @Query("tab_id") long j3, @Query("type") String str2, @Query("max_time") long j4, @Query("req_from") String str3, @Query("enter_source") String str4, @QueryMap Map<String, String> map);

    @GET("/webcast/room/info/")
    Observable<Response<Room>> fetchRoomInfo(@Query("room_id") long j, @Query("pack_level") int i);

    @GET("/webcast/room/info_by_scene/")
    Observable<Response<Room>> fetchRoomInfoByScene(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/show/episode/info/?scene=android_tool")
    Observable<Response<Episode>> fetchVsVideo(@Query("episode_id") Long l);
}

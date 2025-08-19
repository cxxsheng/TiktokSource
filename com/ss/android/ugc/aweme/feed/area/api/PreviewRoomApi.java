package com.ss.android.ugc.aweme.feed.area.api;

import X.C925280a4p;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface PreviewRoomApi {
    public static final C925280a4p LIZ = C925280a4p.LIZ;

    @GET("/webcast/room/info_by_scene/")
    Observable<Response<Room>> fetchRoomInfo(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);
}

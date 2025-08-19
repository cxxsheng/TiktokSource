package com.ss.android.ugc.aweme.live.extend;

import X.C938970aQu;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface IFetchRoomApi {
    public static final C938970aQu LIZ = C938970aQu.LIZ;

    @GET("/webcast/room/info_by_scene/")
    Observable<Response<Room>> fetchRoomInfo(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str, @Query("enter_from") String str2, @Query("item_id") long j2);
}

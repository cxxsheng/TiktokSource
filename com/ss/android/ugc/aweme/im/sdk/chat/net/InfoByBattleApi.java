package com.ss.android.ugc.aweme.im.sdk.chat.net;

import X.C21208317sM;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes39.dex */
public interface InfoByBattleApi {
    public static final C21208317sM LIZ = C21208317sM.LIZ;

    @GET("/webcast/room/info_by_battle/")
    Observable<InfoByBattleResponse> fetchBattleInfo(@Query("anchor_id") long j, @Query("room_id") long j2, @Query("battle_id") long j3, @Query("channel_id") long j4, @Query(Scene.SCENE_SERVICE) String str, @Query("rival_room_id") long j5);
}

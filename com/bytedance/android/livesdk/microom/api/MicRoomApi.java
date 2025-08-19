package com.bytedance.android.livesdk.microom.api;

import X.C0B5R;
import X.C14ON;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface MicRoomApi {
    @GET("/webcast/room/now_official_channel/")
    Observable<C941030aUE<C14ON>> getCurrentOfficialRoomInfo(@Query("channel_uid") long j);

    @GET("/webcast/room/next_official_channel/")
    Observable<C941030aUE<C0B5R>> getNextRoomData(@Query("channel_uid") String str, @Query("now_anchor_id") String str2);

    @GET("/webcast/room/get_show_list/")
    Observable<C941030aUE<Object>> getShowListInfo(@Query("channel_uid") long j);
}

package com.ss.android.ugc.aweme.feed.widget.backCard.api;

import X.C925140a4b;
import X.C925160a4d;
import X.C925270a4o;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.response.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveRoomBackPreviewCardApi {
    public static final C925270a4o LIZ = C925270a4o.LIZ;

    @GET("/webcast/room/collect_unread/")
    Observable<C941030aUE<Object>> collectUnreadRequest(@Query("unread_extra") String str, @Query("room_ids") String str2);

    @GET("/webcast/distribution/preview_cards/")
    Observable<BaseResponse<C925160a4d, C925140a4b>> getPreviewCards(@Query("require_room_num") int i, @Query("enter_source") String str, @Query("stay_time") long j, @Query("anchor_id") String str2, @Query("current_room_id") long j2, @Query(Scene.SCENE_SERVICE) int i2, @Query(MiPushMessage.KEY_EXTRA) String str3);

    @GET("/webcast/distribution/preview_exit_guide")
    Observable<Object> getSimilarLiveFlag(@Query("enter_source") String str, @Query("current_anchor_id") String str2, @Query("current_room_id") long j);

    @GET("/webcast/distribution/write_impression/")
    Observable<C941030aUE<Object>> writeImpression(@Query(Scene.SCENE_SERVICE) int i, @Query("room_ids") String str);
}

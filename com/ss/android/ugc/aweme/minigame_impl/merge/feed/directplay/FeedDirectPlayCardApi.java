package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import X.C1676510tcU;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes28.dex */
public interface FeedDirectPlayCardApi {
    public static final C1676510tcU LIZ = C1676510tcU.LIZ;

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/feed/sync_feed_game_event")
    Observable<BaseResponse> syncFeedGameStatus(@Header("Rpc-Persist-Lane-P-Aid") String str, @Header("Rpc-Persist-Lane-P-Did") String str2, @Header("x-tma-host-sessionid") String str3, @Field("feed_game_id") Long l, @Field("mp_id") String str4, @Field(Scene.SCENE_SERVICE) Integer num, @Field("event") int i);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/feed_platform/upload_feed_game_image")
    Observable<BaseResponse> uploadFeedGameScreenshot(@Field("mp_id") String str, @Field("feed_game_id") Long l, @Field(Scene.SCENE_SERVICE) Integer num, @Field("content_id") String str2, @Field("top_color") String str3, @Field("bottom_color") String str4, @Field("image_uri") String str5, @Field("feed_game_channel") Integer num2);
}

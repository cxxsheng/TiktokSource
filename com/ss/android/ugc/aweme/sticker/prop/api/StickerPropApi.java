package com.ss.android.ugc.aweme.sticker.prop.api;

import X.C1104390eji;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.prop.model.StickerPropAwemeList;
import com.ss.android.ugc.aweme.sticker.prop.presenter.ChallengeResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface StickerPropApi {
    @GET("/luckycat/aweme/v1/creation/get_challenge_info")
    Observable<ChallengeResponse<C1104390eji>> getChallengeInfo(@Query("sticker") String str);

    @GET("/aweme/v1/sticker/detail/")
    ListenableFuture<NewFaceStickerListBean> getStickerDetail(@Query("sticker_ids") String str, @Query("source") int i);

    @GET("/aweme/v1/sticker/detail/")
    ListenableFuture<NewFaceStickerListBean> getStickerDetail(@Query("sticker_ids") String str, @Query(Scene.SCENE_SERVICE) String str2);

    @GET("/aweme/v1/sticker/aweme/")
    ListenableFuture<StickerPropAwemeList> queryStickerAwemeList(@Query("sticker_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("source") int i2, @Query("is_order_flow") int i3, @Query("video_cover_shrink") String str2);

    @GET("/aweme/v1/sticker/aweme/")
    ListenableFuture<StickerPropAwemeList> queryStickerAwemeList(@Query("sticker_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("is_order_flow") int i2, @Query("video_cover_shrink") String str2, @Query(Scene.SCENE_SERVICE) String str3);
}

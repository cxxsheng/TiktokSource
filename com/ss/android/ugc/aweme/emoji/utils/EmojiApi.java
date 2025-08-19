package com.ss.android.ugc.aweme.emoji.utils;

import X.C1737450vCm;
import X.C390301Ww;
import X.C399800FfD;
import X.C400690Fge;
import X.C409520Fut;
import X.C774720UKl;
import X.C806502yi;
import bolts.Task;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.aiemoji.model.AIEmojiAddResponse;
import com.ss.android.ugc.aweme.emoji.aiemoji.model.AIEmojiResponse;
import com.ss.android.ugc.aweme.emoji.aiemoji.model.FaceImageUploadResponse;
import com.ss.android.ugc.aweme.emoji.bean.WordCheckResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.emoji.gifemoji.model.TrendingEmojisResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiBatchAddResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiResourcesExistedResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiResourcesResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiResponse;
import com.ss.android.ugc.aweme.emoji.model.EmojiSingleHeyCanResponse;
import com.ss.android.ugc.aweme.emoji.model.GifSearchKeyResponse;
import com.ss.android.ugc.aweme.emoji.model.ResourcesResponse;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiResponse;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiUploadResponse;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface EmojiApi {
    @POST("im_communication/aigc/sticker/batch_create/")
    Observable<AIEmojiAddResponse> addAIEmoji(@Body C399800FfD c399800FfD, @Query("art_id") String str);

    @POST("im/resources/sticker/create/")
    ListenableFuture<EmojiResponse> addSelfEmoji(@Query("hash") String str, @Query("animate_uri") String str2, @Query("static_uri") String str3, @Query("animate_type") String str4, @Query("static_type") String str5, @Query("width") int i, @Query("height") int i2, @Query("sticker_info_source") String str6);

    @POST("im/resources/sticker/batchcreate/")
    ListenableFuture<EmojiBatchAddResponse> batchAddSelfEmoji(@Body C400690Fge c400690Fge);

    @POST("im/resources/sticker/collect/")
    Task<EmojiResponse> collectEmoji(@Query("action") int i, @Query("sticker_ids") String str);

    @POST("im/resources/sticker/collect/")
    Task<EmojiResponse> collectEmoji(@Query("action") int i, @Query("sticker_ids") String str, @Query("sticker_uri") String str2, @Query("sticker_url") String str3, @Query("resource_id") long j, @Query("sticker_type") int i2);

    @POST("im_communication/aigc/sticker/delete/")
    Task<BaseResponse> deleteAIEmoji(@Query("art_id") String str, @Query("sticker_ids") String str2);

    @GET("im_communication/dirty_word_check/")
    Observable<WordCheckResponse> dirtyWordCheck(@Query("keyword") String str, @Query(Scene.SCENE_SERVICE) String str2);

    @POST("im/resources/xmoji/upload/face_image/")
    Observable<XEmojiUploadResponse> generateXEmoji(@Query("uri") String str);

    @GET("im/resources/avatar_emoji/get/")
    Observable<CloneXEmojiResponse> getActionBarCloneXEmojis(@Query("etag") String str, @Query("sticker_ids") String str2, @Query("need_icon") Boolean bool);

    @GET("im/resources/avatar_emoji/list/")
    Task<CloneXEmojiResponse> getAllCloneXEmojis(@Query("etag") String str, @Query("polling_count") int i, @Query("need_icon") Boolean bool);

    @GET("im/resources/vocabs/")
    Observable<GifSearchKeyResponse> getAllSearchKeyFromServer(@Query("checksum") String str, @Query("source") int i);

    @GET("im/resources/xmoji/list/")
    Task<XEmojiResponse> getAllXEmojis(@Query("limit") long j);

    @GET("im/resources/sticker/existed/")
    Observable<EmojiResourcesExistedResponse> getEmojiExistedResource(@Query("hash") String str, @Query("source") String str2);

    @GET("im/resources/")
    ListenableFuture<ResourcesResponse> getResources(@Header("x-tt-request-tag") String str, @Query("resource_type") String str2);

    @GET("im/resources/sticker/list/")
    Task<EmojiResourcesResponse> getSelfEmojis(@Header("x-tt-request-tag") String str);

    @GET("im/resources/sticker/list/page/")
    Observable<EmojiResourcesResponse> getSelfPageEmojis(@Query("cursor") int i, @Query("page_size") int i2);

    @GET("im/resources/similar/")
    Observable<SimilarEmojiResponse> getSimilarEmoji(@Header("x-tt-request-tag") String str, @Query("sticker_type") int i, @Query("source") String str2, @Query("message_id") long j, @Query("conversation_short_id") long j2, @Query("sticker_id") long j3, @Query("sticker_uri") String str3, @Query("sticker_url") String str4, @Query("gender") int i2, @Query("rec_age") int i3, @Query("conversation_type") int i4, @Query("to_uid") long j4, @Query("commend_id") String str5);

    @GET("im/resources/sticker/get/")
    Observable<EmojiSingleHeyCanResponse> getSingleHeyCanAuthor(@Header("x-tt-request-tag") String str, @Query("sticker_ids") String str2);

    @GET("im/resources/emoji/")
    Observable<OnlineSmallEmojiResponse> getSmallEmojiResources(@Header("x-tt-request-tag") String str);

    @GET("im/resources/emoticon/trending/")
    Task<TrendingEmojisResponse> getTrendingEmojis(@Header("x-tt-request-tag") String str, @Query("cursor") int i, @Query("count") int i2, @Query("source") String str2, @Query("group_id") String str3);

    @GET("/webcast/subscribe/get_user_emoji_info/")
    Observable<C409520Fut<C1737450vCm>> getUserEmojiInfo(@Query("emoji_id") Long l, @Query("send_user_id") Long l2, @Query("sec_author_id") String str);

    @GET("/webcast/subscribe/get_subscribe_list/")
    Observable<C409520Fut<C774720UKl>> getUserSubscribeList(@Header("x-tt-request-tag") String str);

    @GET("im_communication/aigc/sticker/get/")
    Observable<AIEmojiResponse> pullAIEmoji(@Query("task_ids") String str, @Query("art_id") String str2);

    @POST("im/resources/sticker/collect/")
    Observable<EmojiResponse> rxCollectEmoji(@Query("action") int i, @Query("sticker_ids") String str);

    @POST("im/resources/sticker/collect/")
    Observable<EmojiResponse> rxCollectEmoji(@Query("action") int i, @Query("sticker_ids") String str, @Query("sticker_uri") String str2, @Query("sticker_url") String str3, @Query("resource_id") long j, @Query("sticker_type") int i2, @Query("sticker_info_source") String str4);

    @GET("im/resources/xmoji/list/")
    Observable<XEmojiResponse> rxGetAllXEmojis(@Query("limit") long j);

    @POST("im/resources/sticker/top/")
    Task<EmojiResponse> topEmoji(@Query("sticker_ids") String str);

    @POST("im/resources/sticker/upload/")
    Observable<C806502yi> uploadEmoji(@Body C390301Ww c390301Ww);

    @POST("im_communication/aigc/face_image/upload/")
    Observable<FaceImageUploadResponse> uploadFaceImage(@Query("uri") String str, @Query("art_id") String str2, @Query("source") String str3, @Query("gender_prob") Float f);
}

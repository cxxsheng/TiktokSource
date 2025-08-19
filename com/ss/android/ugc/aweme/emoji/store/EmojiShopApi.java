package com.ss.android.ugc.aweme.emoji.store;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceCreatorListResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceDetailResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourceHandleResponse;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.EmojiStoreSearchResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface EmojiShopApi {
    @GET("im/resources/list/aggregation/")
    ListenableFuture<ResourcesListAggregationResponse> getCloneXEmojiList(@Query("scenes") String str, @Query("avatar_emoji_list") String str2, @Query("avatar_dual_emoji_list") String str3);

    @GET("im/resources/creator/list/")
    ListenableFuture<ResourceCreatorListResponse> getCreatorEmojiList(@Query("sec_author_id") String str, @Query("cursor") long j, @Query("limit") long j2, @Query("need_total_count") boolean z);

    @GET("im/resources/elf_sticker/list/")
    Observable<ElfEmojiResponse> getElfEmojiList(@Query("conv_short_id") String str, @Query("sticker_type") int i, @Query("is_loading") int i2, @Query("polling_times") int i3, @Query("ext_version") long j);

    @GET("im/resources/get/")
    ListenableFuture<ResourceDetailResponse> getResourcesDetail(@Query("resources_ids") String str);

    @GET("im/resources/list/aggregation/")
    ListenableFuture<ResourcesListAggregationResponse> getResourcesList(@Header("x-tt-request-tag") String str, @Query("scenes") String str2, @Query("xmoji_cursor") int i, @Query("xmoji_version") int i2, @Query("xmoji_limit") int i3, @Query("gif_cursor") int i4, @Query("gif_limit") int i5, @Query("recommend_cursor") int i6, @Query("recommend_limit") int i7, @Query("recommend_series_curosr") int i8, @Query("recommend_sereis_limit") int i9, @Query("requires_lean_resource") boolean z, @Query("custom_cursor") int i10, @Query("custom_limit") int i11, @Query("need_ai_emoji") boolean z2, @Query("need_subscribe") boolean z3, @Query("need_elf_emoji") boolean z4);

    @FormUrlEncoded
    @POST("im/resources/handle/")
    ListenableFuture<ResourceHandleResponse> handleResources(@Field("resources_ids") String str, @Field("action") int i, @Field("sticker_types") String str2);

    @FormUrlEncoded
    @POST("im/resources/handle/")
    Observable<ResourceHandleResponse> handleResources(@Field("resources_ids") String str, @Field("action") int i, @Field("conv_short_id") long j, @Field("sticker_types") String str2);

    @GET("im/resources/search/")
    ListenableFuture<EmojiStoreSearchResponse> searchStoreEmoji(@Query("resource_search_req") String str, @Query("sticker_search_req") String str2);

    @FormUrlEncoded
    @POST("im/resources/sort/")
    ListenableFuture<BaseResponse> sortResources(@Field("sorted_resources_ids") String str, @Field("sticker_types") String str2);
}

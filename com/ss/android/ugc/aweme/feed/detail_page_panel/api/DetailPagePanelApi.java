package com.ss.android.ugc.aweme.feed.detail_page_panel.api;

import X.C1290650ja8;
import X.InterfaceC1230530i1A;
import Y.AFunctionS459S0100000_26;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Streaming;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedChunkExp;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DetailPagePanelApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(283));

    public interface API {
        @POST("/aweme/v1/related/feed/")
        @Priority(3)
        Observable<FeedItemList> queryFullChunkItem(@Body JsonObject jsonObject);

        @GET("/aweme/v1/related/feed/")
        Observable<FeedItemList> recommendRelateItems(@Query("count") int i, @Query("first_screen_count") int i2, @Query("related_aweme_id") String str, @Query("related_rt") int i3, @Query("author_sec_uid") String str2, @Query("related_rec_mask_enter") int i4, @Query("related_extra") String str3, @Query("max_cursor") long j, @Query("client_extra") String str4, @Query("video_cover_shrink") String str5, @Query("trigger_keyphrase_list") String str6);

        @Headers({"Use-Fall-Stream: true", "x-nx-chunk: enable"})
        @POST("/aweme/v1/related/feed/")
        @Priority(3)
        @Streaming
        Call<C1290650ja8> recommendRelateItemsChunk(@Query("count") int i, @Query("first_screen_count") int i2, @Query("related_aweme_id") String str, @Query("related_rt") int i3, @Query("author_sec_uid") String str2, @Query("related_rec_mask_enter") int i4, @Query("related_extra") String str3, @Query("max_cursor") long j, @Query("client_extra") String str4, @Query("video_cover_shrink") String str5, @Query("is_outer_first_req") Boolean bool, @Query("trigger_keyphrase_list") String str6, @Body JsonObject jsonObject);

        @GET("/aweme/v1/related/feed/")
        Observable<FeedItemList> recommendRelateItemsInner(@Query("count") int i, @Query("related_aweme_id") String str, @Query("related_entrance_aweme_id") String str2, @Query("related_rt") int i2, @Query("author_sec_uid") String str3, @Query("related_rec_mask_enter") int i3, @Query("related_extra") String str4, @Query("max_cursor") long j, @Query("client_extra") String str5);
    }

    public static Observable LIZ(int i, int i2, String relatedAwemeId, String str, String secAuthorUid, int i3, String relatedExtra, String clientExtra, long j, String str2, int i4, boolean z, InterfaceC1230530i1A interfaceC1230530i1A, String str3, String str4) {
        Intrinsics.checkNotNullParameter(relatedAwemeId, "relatedAwemeId");
        Intrinsics.checkNotNullParameter(secAuthorUid, "secAuthorUid");
        Intrinsics.checkNotNullParameter(relatedExtra, "relatedExtra");
        Intrinsics.checkNotNullParameter(clientExtra, "clientExtra");
        if (str != null) {
            return ((API) LIZ.getValue()).recommendRelateItemsInner(i, relatedAwemeId, str, i3, secAuthorUid, 1, relatedExtra, j, clientExtra);
        }
        if (DPPC2FeedChunkExp.LIZIZ(str3)) {
            API api = (API) LIZ.getValue();
            Boolean boolValueOf = Boolean.valueOf(z);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("is_tidy", ProfileManager.VERSION);
            Call<C1290650ja8> callRecommendRelateItemsChunk = api.recommendRelateItemsChunk(i, i2, relatedAwemeId, i3, secAuthorUid, 1, relatedExtra, j, clientExtra, str2, boolValueOf, str4, jsonObject);
            Intrinsics.checkNotNullParameter(callRecommendRelateItemsChunk, "<this>");
            Observable map = Observable.just(Integer.valueOf(i4)).map(new AFunctionS459S0100000_26(new ALambdaS499S0200000_26((Call) callRecommendRelateItemsChunk, (Call<C1290650ja8>) interfaceC1230530i1A, (InterfaceC1230530i1A) 22), 5));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        return ((API) LIZ.getValue()).recommendRelateItems(i, i2, relatedAwemeId, i3, secAuthorUid, 1, relatedExtra, j, clientExtra, str2, str4);
    }
}

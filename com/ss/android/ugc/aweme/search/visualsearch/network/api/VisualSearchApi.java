package com.ss.android.ugc.aweme.search.visualsearch.network.api;

import X.C1194880h5f;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.app.api.Api;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Streaming;

/* loaded from: classes20.dex */
public final class VisualSearchApi {
    public static final String LIZ = Api.LIZIZ;
    public static final String LIZIZ = "https://tsearch.amemv.com";
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(954));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(955));

    public interface RealApi {
        @POST("/aweme/v2/search/vision/overlay/")
        @Priority(3)
        @Multipart
        Task<C1194880h5f> fetchVisionOverlay(@Part("image") TypedOutput typedOutput);

        @Streaming
        @POST("/aweme/v1/search/general/vision/")
        @Priority(3)
        @Multipart
        Task<ChunkDataStream<C1194880h5f>> loadMixData(@Part("image") TypedOutput typedOutput, @Part("image_uri") String str, @Part("detection") String str2, @Part("detection_index") Integer num, @Part("search_id") String str3, @Part("search_source") String str4, @Part("enter_from") String str5, @Part("cursor") int i, @Part("count") int i2, @Part("level") String str6, @Part("search_channel") String str7, @Part("target_channel") String str8, @Part("need_chunk") int i3, @Part("pre_general_query") String str9, @Part("mmobject_tag") String str10, @Part("aweme_id") String str11, @Part("item_play_time") Integer num2, @Part("enter_from_second") String str12, @Part(MiPushMessage.KEY_EXTRA) String str13, @Part("bcm_chain") String str14, @Part("mmobject_source") String str15, @Part("image_url") String str16, @Query("user_avatar_shrink") String str17, @Query("video_cover_shrink") String str18, @Part("vision_extra") String str19, @Part("user_query") String str20, @Part("hidden_tab") Integer num3, @Part("is_pic_inflow") String str21, @Part("search_id_for_sync") String str22, @Part("previous_searchid") String str23, @Part("is_vision_suggest_mode") String str24, @Part("vision_suggest_words_extra") String str25, @Part("new_search_framework_params") String str26, @Part("circle_or_click_to_search") Integer num4, @Part("is_load_more") Integer num5, @Part("is_draw_page") Integer num6, @Part("draw_page_enter_method") String str27, @Part("require_full_box") Integer num7, @Part("need_ocr") Integer num8, @Part("is_text_search") Integer num9, @Part("vision_ai_new_framework") Integer num10, @Part("ai_need_double_column") Integer num11, @Part("first_search_need_ai_card") Integer num12, @Part("ai_search_conversation_id") String str28, @Part("enter_from_third") String str29);
    }
}

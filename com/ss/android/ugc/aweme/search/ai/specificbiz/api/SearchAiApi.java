package com.ss.android.ugc.aweme.search.ai.specificbiz.api;

import X.C01YH;
import X.C01YI;
import X.C0X5C;
import X.C2340908zc;
import X.C261560A6t;
import X.C320080CZv;
import X.C438801gV;
import X.C439001gX;
import X.C649102Yk;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import defpackage.g2;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes15.dex */
public final class SearchAiApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(469));

    /* loaded from: classes20.dex */
    public interface RealApi {
        public static final C0X5C LIZ = C0X5C.LIZ;

        @GET("/aweme/v1/search/gpt/aisearch/check_video_status/")
        Task<Map<String, Boolean>> checkVideoStatus(@Query("aweme_id_list") JSONArray jSONArray);

        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        Object fetch(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2, Continuation<JsonObject> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/user_model_config/")
        @Priority(3)
        Object fetchCurrentModelConfig(@Field("uid") String str, @Field("appid") int i, @Field("did") String str2, Continuation<? super C649102Yk> continuation);

        @POST("/aweme/v1/search/gpt/aisearch/get_aync_share_info/")
        @Priority(3)
        Object geAyncShareInfo(@Query("pre_id") String str, Continuation<? super C01YI> continuation);

        @GET("/aweme/v1/search/gpt/aisearch/get_agent_info/")
        Object getAiAgentInfo(@Query("client_server_extra") String str, Continuation<? super g2> continuation);

        @GET("/aweme/v1/search/gpt/aisearch/get_feed_rs")
        Object getAiFeedRS(@Query("gid") String str, @Query("media_type") String str2, @Query("source") String str3, @Query("video_timestamp") Integer num, @Query("pause_index") Integer num2, Continuation<? super C439001gX> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/history/")
        @Priority(3)
        Object getAiHistory(@Field("message_ts") long j, @Field("enter_ts") long j2, @Field("ai_chat_message_use_native") int i, @Field("ai_chat_message_use_lynx") int i2, @Field("need_integration_card") int i3, @Field("get_history_scene") String str, @Field("fetch_history_type") String str2, @Field("conversation_id") String str3, @Field("is_new_framework_v2") int i4, @MaxLength int i5, Continuation<? super C898510Z6o> continuation);

        @GET("/aweme/v1/search/gpt/aisearch/history_preview/")
        @Priority(3)
        Object getLastHistoryItemInfo(@Query("uid") String str, @Query("appid") int i, @Query("did") String str2, @Query("enter_ts") long j, @Query("history_preview_type") String str3, Continuation<? super C438801gV> continuation);

        @POST("/api/faas/mermaid/png")
        @Priority(3)
        Object getMermaidImage(@Body Map<String, String> map, Continuation<? super C320080CZv> continuation);

        @POST("/aweme/v1/search/gpt/aisearch/get_share_info/")
        @Priority(3)
        Object getShareInfo(@Query("search_ids") String str, @Query("need_cover") int i, @QueryMap Map<String, String> map, @Query("share_source") String str2, @Body Map<String, String> map2, Continuation<? super C2340908zc> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/double_column_loadmore")
        @Priority(3)
        Object postSearchAiDoubleFeedLoadMore(@Field("query") String str, @Field("search_id") String str2, @Field("conversation_id") String str3, @Field("ai_search_root_card_id") String str4, @Field("ai_search_double_column_root_card_id") String str5, @Field("double_column_load_subcard_count") Integer num, @Field("offset") Integer num2, @Field("double_column_keyword") String str6, @Field("displayed_doc_id_list") JSONArray jSONArray, @Field("double_column_search_query") String str7, Continuation<? super C261560A6t> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/summary_button/action/")
        @Priority(3)
        Object postSummaryButtonAction(@Field("device_id") String str, @Field("action") int i, Continuation<? super JsonObject> continuation);

        @FormUrlEncoded
        @POST("/aweme/v2/search/ai/stream/")
        @Priority(3)
        @Streaming
        Task<TypedInput> searchAiSseDataTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        @Streaming
        Task<TypedInput> searchSseDataTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/update_model_config/")
        @Priority(3)
        Object updateSearchAiEngineConfig(@Field("uid") String str, @Field("appid") int i, @Field("did") String str2, @Field("search_aigc_model_name") String str3, @Field("enable_ai_search_deep_mode") Boolean bool, @Field("enable_deepseek_deep_mode") Boolean bool2, Continuation<? super C01YH> continuation);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/upload_feed_pause_frame")
        @Priority(3)
        Task<TypedInput> uploadFeedPauseFrame(@Field("gid") String str, @Field("image_uri") String str2, @Field("video_timestamp") Integer num, @Field("media_type") String str3, @Field("pause_index") Integer num2);
    }

    @JvmStatic
    public static final RealApi LIZ() {
        RealApi.LIZ.getClass();
        return C0X5C.LIZIZ;
    }

    public static Task LIZIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            return LIZ().searchAiSseDataTask(map);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.api.SearchAiApi", "searchAiSseDataTask", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}

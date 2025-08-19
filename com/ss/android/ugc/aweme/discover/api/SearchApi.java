package com.ss.android.ugc.aweme.discover.api;

import X.C0Z4A;
import X.C101Z;
import X.C365501Ni;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.RequestPriority;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.hotspot.data.HotSpotAwemes;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeResult;
import com.ss.android.ugc.aweme.discover.model.SearchBaseAwemeList;
import com.ss.android.ugc.aweme.discover.model.SearchChallengeList;
import com.ss.android.ugc.aweme.discover.model.SearchEpisodeDataList;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalLoadMoreResult;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalLoadMoreResultV2;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLoadMoreRemainingResult;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.model.SearchRecommendLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchUserAwemeList;
import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.discover.model.survey.SearchSurveyResponse;
import com.ss.android.ugc.aweme.search.model.SearchPropsResponse;
import com.ss.android.ugc.aweme.search.model.widget.SearchWidgetEntranceData;
import com.ss.android.ugc.aweme.search.voice.model.VoiceSearchInitResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* loaded from: classes20.dex */
public final class SearchApi {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;

    @JvmStatic
    public static final RealApi LIZ() {
        RealApi.LIZ.getClass();
        return RealApi.Companion.LIZJ;
    }

    public static RealApi LIZIZ() {
        RealApi.LIZ.getClass();
        return RealApi.Companion.LIZIZ;
    }

    public static IRetrofit LJ() {
        return (IRetrofit) LJ.getValue();
    }

    public static IRetrofit LJFF() {
        return (IRetrofit) LJII.getValue();
    }

    public static IRetrofit LJI() {
        return (IRetrofit) LJIIIIZZ.getValue();
    }

    public interface RealApi {
        public static final Companion LIZ = Companion.LIZ;

        @GET("/aweme/v1/search/ai_summary/answer_detail/")
        Object getAiAnswerDetailByKey(@Query("search_id") String str, @Query("answer_key") String str2, @Query("id_str") String str3, @Query(MiPushMessage.KEY_TITLE) String str4, @Query("pack_source") String str5, Continuation<Object> continuation);

        @GET("/common/aladdin/openApi")
        Observable<HotSpotAwemes> getAwemesBySearchAladinOpenApi(@Query("alasrc") String str, @Query("keyword") String str2, @Query("group_id") int i, @Query("count") Integer num, @Query("cursor") long j);

        @FormUrlEncoded
        @POST("/aweme/v1/search/discuss/newest_comment/")
        @Priority(3)
        Task<C0Z4A> getDiscussNewestComment(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/dynamic_tab_v2/")
        @Priority(3)
        Observable<SearchDynamicTabResponse> getDynamicTabList(@Field("keyword") String str, @Field("search_source") String str2, @Field("search_channel") String str3, @Field("search_scene") String str4, @Field("dy_tab_adjust") String str5, @Field("fixed_tab_map") String str6, @Field("no_trace_search_switch") String str7, @Field("exit_guide_id_list") JSONArray jSONArray, @Field("from_group_id") String str8);

        @FormUrlEncoded
        @POST("/aweme/v1/search/dynamic_tab_v2/")
        @Priority(3)
        Task<SearchDynamicTabResponse> getDynamicTabListByTask(@Field("keyword") String str, @Field("search_source") String str2, @Field("search_channel") String str3, @Field("search_scene") String str4, @Field("dy_tab_adjust") String str5, @Field("fixed_tab_map") String str6, @Field("no_trace_search_switch") String str7, @Field("exit_guide_id_list") JSONArray jSONArray);

        @FormUrlEncoded
        @RequestPriority(1)
        @POST("/aweme/v1/search/dynamic_tab_v2/")
        @Priority(0)
        Task<SearchDynamicTabResponse> getDynamicTabListByTaskLowPriority(@Field("keyword") String str, @Field("search_source") String str2, @Field("search_channel") String str3, @Field("search_scene") String str4, @Field("dy_tab_adjust") String str5, @Field("fixed_tab_map") String str6, @Field("no_trace_search_switch") String str7, @Field("exit_guide_id_list") JSONArray jSONArray);

        @GET("/aweme/v1/search/horizontal/loadmore/")
        Observable<SearchHorizontalLoadMoreResult> getHorizontalList(@Query("logid") String str, @Query("card_type_name") String str2);

        @GET("/aweme/v1/hot/search/list/")
        Task<String> getHotSearchList(@Query("source") int i, @Query("detail_list") int i2);

        @GET("/aweme/v1/hot/search/list/")
        Task<HotSearchListResponse> getHotSearchList(@Query("detail_list") int i, @Query("request_tag_from") String str, @Query("source") int i2);

        @GET
        Task<String> getHotSearchListCommonPrefetch(@Url String str, @QueryMap(encode = true) Map<String, Object> map, @Query("from_prefetch") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/search/gpt/aisearch/history/")
        @Priority(3)
        Task<C898510Z6o> getHubbleSearchSessionHistory(@Field("message_ts") long j, @Field("enter_ts") long j2, @Field("ai_chat_message_use_native") int i, @Field("ai_chat_message_use_lynx") int i2, @Field("need_integration_card") int i3, @Field("get_history_scene") String str, @Field("fetch_history_type") String str2, @Field("conversation_id") String str3, @Field("search_id") String str4, @Field("scene_type") Integer num, @Field("is_new_framework_v2") int i4, @Field("direction") String str5);

        @GET("/aweme/v1/search/pack/")
        Observable<SearchAwemeResult> getInnerPageVideoList(@Query("ids") JSONArray jSONArray);

        @FormUrlEncoded
        @POST("/aweme/v1/search/life_service_tab/")
        @Priority(3)
        Task<SearchDynamicTabResponse> getLifeDynamicTabListByTask(@Field("keyword") String str, @Field("search_source") String str2, @Field("search_channel") String str3, @Field("search_scene") String str4, @Field("landing_strategy") String str5);

        @GET("/aweme/v1/search/page/loadmore/")
        Observable<SearchLoadMoreRemainingResult> getLoadMoreRemainingList(@Query("page_load_more_scene") String str, @Query("page_load_more_uuid") String str2);

        @GET("/aweme/v1/search/pack/playlet/recommend")
        Task<C898510Z6o> getPlayletRecommend(@Query("cid") String str, @Query("provider_doc_id") String str2, @Query("search_id") String str3, @Query("search_keyword") String str4);

        @FormUrlEncoded
        @POST("/aweme/v1/loadmore/related_detail")
        Observable<C101Z> getServerTranscodeData(@Field("client_trace_id") String str, @Field("need_verify_source") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/search/feelgood_survey/")
        Observable<SearchSurveyResponse> getSurveyInfo(@Field("keyword") String str, @Field("search_id") String str2, @Field("search_type") String str3, @Field("search_survey_type") int i);

        @GET("https://search.ecombdapi.com/aweme/v1/ecom/search/feelgood_survey/")
        Observable<SearchSurveyResponse> getSurveyInfoFromEcommerce(@Query("search_id") String str, @Query("search_type") String str2, @Query("search_channel") String str3, @Query("enter_from") String str4);

        @GET("/aweme/v1/search/voice_sug/")
        Observable<VoiceSearchInitResponse> getVoiceSearchInitParamsObservable(@Query("biz_type") String str);

        @GET("/aweme/v1/search/voice_sug/")
        Task<VoiceSearchInitResponse> getVoiceSearchInitParamsTask();

        @FormUrlEncoded
        @POST
        Call<String> postAsCall(@Url String str, @FieldMap Map<String, Object> map);

        @FormUrlEncoded
        @POST
        Task<String> postAsTask(@Url String str, @FieldMap Map<String, Object> map);

        @FormUrlEncoded
        @POST("/aweme/v1/music/rank/")
        ListenableFuture<SearchMusicList> rankMusicList(@Field("cursor") long j, @Field("count") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/recommend/challenge/")
        ListenableFuture<SearchChallengeList> recommendChallengeList(@Field("max_cursor") long j, @Field("count") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/challenge/search/")
        ListenableFuture<SearchChallengeList> searchChallengeListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/challenge/search/")
        Observable<SearchChallengeList> searchChallengeListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/challenge/search/")
        Task<SearchChallengeList> searchChallengeListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v2/search/ecom/inner/loadmore/")
        ListenableFuture<SearchCommodityAggregateResponse> searchCommerceListFuture(@Field("query") String str, @Field("search_id") String str2, @Field("pre_search_id") String str3, @Field("shown_ecom_doc_ids") String str4, @Field("search_source") String str5, @Field("search_channel") String str6, @Field("count") String str7, @Field("cursor") String str8, @Field("pre_new_source") String str9, @Field("pre_doc_id") String str10, @Field("from_card_type") String str11, @Field("history_send_back_docs") String str12, @Field("search_session_id") String str13, @Field("pre_rs_type") String str14);

        @FormUrlEncoded
        @POST("/aweme/v1/search/experience/")
        ListenableFuture<C898510Z6o> searchExperienceListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/experience/")
        Observable<C898510Z6o> searchExperienceListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/experience/")
        Task<C898510Z6o> searchExperienceListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/data/report/")
        Observable<C365501Ni> searchFeelGoodEntranceReport(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/search/page/loadmore/")
        Observable<SearchHorizontalLoadMoreResultV2> searchHorizontalListV2(@Query("page_load_more_scene") String str, @Query("page_load_more_uuid") String str2);

        @FormUrlEncoded
        @POST("/aweme/v2/search/images/")
        Task<C898510Z6o> searchImagesListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/live/search/")
        ListenableFuture<SearchLiveList> searchLiveListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v2/search/live/")
        ListenableFuture<C898510Z6o> searchLiveListNewFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v2/search/live/")
        Observable<C898510Z6o> searchLiveListNewObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v2/search/live/")
        Task<C898510Z6o> searchLiveListNewTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/live/search/")
        Observable<SearchLiveList> searchLiveListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/live/search/")
        Task<SearchLiveList> searchLiveListTask(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/search/load/inner_live/")
        ListenableFuture<SearchLiveList> searchLoadInnerLiveFuture(@QueryMap Map<String, String> map);

        @Streaming
        @FormUrlEncoded
        @POST("/aweme/v1/general/search/stream/")
        @Priority(3)
        ListenableFuture<ChunkDataStream<SearchMixFeedList>> searchMixFeedChunkListFuture(@FieldMap Map<String, String> map);

        @Streaming
        @FormUrlEncoded
        @POST("/aweme/v1/general/search/stream/")
        @Priority(3)
        Observable<ChunkDataStream<SearchMixFeedList>> searchMixFeedChunkListObservable(@FieldMap Map<String, String> map);

        @Streaming
        @FormUrlEncoded
        @POST("/aweme/v1/general/search/stream/")
        @Priority(3)
        Task<ChunkDataStream<SearchMixFeedList>> searchMixFeedChunkListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/inner/search/")
        @Priority(3)
        ListenableFuture<SearchMixFeedList> searchMixFeedInnerListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/inner/search/")
        @Priority(3)
        Observable<SearchMixFeedList> searchMixFeedInnerListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/inner/search/")
        @Priority(3)
        Task<SearchMixFeedList> searchMixFeedInnerListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/search/single/")
        @Priority(3)
        ListenableFuture<SearchMixFeedList> searchMixFeedListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/search/single/")
        @Priority(3)
        Observable<SearchMixFeedList> searchMixFeedListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/general/search/single/")
        @Priority(3)
        Task<SearchMixFeedList> searchMixFeedListTask(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/loadmore/lvideo/episodes/")
        ListenableFuture<SearchEpisodeDataList> searchMovieEpisodeList(@Query("album_id") String str, @Query("offset") long j, @Query("count") int i, @Query("mp_id") int i2, @Query("sort_type") int i3, @Query("schema_type") int i4, @Query("medium_type") int i5, @Query("status") int i6);

        @FormUrlEncoded
        @POST("/aweme/v1/music/search/")
        ListenableFuture<SearchMusicList> searchMusicListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("aweme/v4/search/music/")
        ListenableFuture<SearchMusicList> searchMusicListFutureV2(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/music/search/")
        Observable<SearchMusicList> searchMusicListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/music/search/")
        Task<SearchMusicList> searchMusicListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/poi/vertical/")
        ListenableFuture<C898510Z6o> searchPoiListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/poi/vertical/")
        Observable<C898510Z6o> searchPoiListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/poi/vertical/")
        Task<C898510Z6o> searchPoiListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/poi/vertical/")
        ListenableFuture<C898510Z6o> searchPoiNew(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/loadmore/wish/")
        Task<SearchPropsResponse> searchPropsList(@Field("keyword") String str, @Field("alasrc") String str2, @Field("source") String str3, @Field("offset") int i, @Field("limit") int i2, @Field("aid") int i3);

        @retrofit2.http.GET
        ListenableFuture<SearchRecommendLiveList> searchRecommendLiveList(@Url String str, @retrofit2.http.Query("max_time") long j, @retrofit2.http.Query("req_from") String str2);

        @GET
        ListenableFuture<SearchBaseAwemeList> searchUrlAwemeListFuture(@Url String str, @Query("offset") int i, @Query("count") int i2);

        @FormUrlEncoded
        @POST
        ListenableFuture<SearchCommodityAggregateResponse> searchUrlEcomListFuture(@Url String str, @Field("count") int i, @Field("cursor") int i2, @Field("need_personal_recommend") int i3, @Field("query") String str2, @Field("search_id") String str3, @Field("ecom_theme") String str4, @Field("search_channel") String str5, @Field("enter_from") String str6, @Field(MiPushMessage.KEY_EXTRA) String str7);

        @FormUrlEncoded
        @POST("/aweme/v1/discover/search/")
        ListenableFuture<SearchUserList> searchUserListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/discover/search/")
        Observable<SearchUserList> searchUserListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/discover/search/")
        Task<SearchUserList> searchUserListTask(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/home/search/item/")
        ListenableFuture<SearchUserAwemeList> searchUserProfileListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/home/search/item/")
        Observable<SearchUserAwemeList> searchUserProfileListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/home/search/item/")
        Task<SearchUserAwemeList> searchUserProfileListTask(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/loadmore/wish/")
        ListenableFuture<SearchEpisodeDataList> searchVSEpisodeList(@Query("album_id") String str, @Query("alasrc") String str2, @Query("offset") int i, @Query("count") int i2);

        @FormUrlEncoded
        @POST("/aweme/v1/search/item/")
        ListenableFuture<SearchAwemeFeedList> searchVideoListFuture(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/item/")
        Observable<SearchAwemeFeedList> searchVideoListObservable(@FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/search/item/")
        Task<SearchAwemeFeedList> searchVideoListTask(@FieldMap Map<String, String> map);

        @GET("/aweme/v1/search/widget_recom_entrance/")
        Task<SearchWidgetEntranceData> searchWidgetEntrance(@Query("source") String str, @Query("method") String str2);

        @GET
        Observable<Object> sendGetRequest(@Url String str, @QueryMap Map<String, String> map);

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final RealApi LIZIZ;
            public static final RealApi LIZJ;
            public static final RealApi LIZLLL;
            public static final Lazy<RealApi> LJ;

            static {
                Object objCreate = ((IRetrofit) SearchApi.LJI.getValue()).create(RealApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                LIZIZ = (RealApi) objCreate;
                Object objCreate2 = SearchApi.LJ().create(RealApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
                LIZJ = (RealApi) objCreate2;
                Object objCreate3 = SearchApi.LJI().create(RealApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate3, "create(...)");
                LIZLLL = (RealApi) objCreate3;
                LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(142));
            }
        }
    }

    static {
        SearchComponentApi searchComponentApi = SearchComponentApi.LIZ;
        LIZ = "https://search.amemv.com";
        LIZIZ = "https://i.snssdk.com";
        LIZJ = "https://search.ecombdapi.com";
        LIZLLL = "https://tsearch.amemv.com";
        new HashMap();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(137));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(138));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(139));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(140));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(141));
    }

    public static IRetrofit LIZJ(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return SearchComponentApi.LIZ(host, null, true);
    }

    public static Observable LIZLLL(JSONArray ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            return LIZIZ().getInnerPageVideoList(ids);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "getInnerPageVideoList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    @JvmStatic
    public static final Observable LJIIIIZZ(int i, String clientTraceId) {
        Intrinsics.checkNotNullParameter(clientTraceId, "clientTraceId");
        RealApi.LIZ.getClass();
        return RealApi.Companion.LIZLLL.getServerTranscodeData(clientTraceId, i);
    }

    public static Task LJII(int i, String keyword, String alaSrc) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(alaSrc, "alaSrc");
        return LIZIZ().searchPropsList(keyword, alaSrc, "search_tab", i, 15, AppContextManager.INSTANCE.getAppId());
    }
}

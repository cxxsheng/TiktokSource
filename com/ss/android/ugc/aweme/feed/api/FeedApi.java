package com.ss.android.ugc.aweme.feed.api;

import X.C0UOP;
import X.C0UOR;
import X.C1232620i4X;
import X.C1232970i56;
import X.C1238510iE2;
import X.C1240550iHK;
import X.C1259400ilj;
import X.C1269920j2h;
import X.C1275610jBs;
import X.C1292810jdc;
import X.C1293260jeL;
import X.C14KP;
import X.C1767106pG;
import Y.AObjectS120S0000000_27;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.annotation.Mark;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestBusinessOptAB;
import com.ss.android.ugc.aweme.experiment.HtsFeedParamReportExp;
import com.ss.android.ugc.aweme.experiment.NewUserNoDidFeedServerLaunchOpt;
import com.ss.android.ugc.aweme.familiar.multitab.service.FamiliarTabServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.FeedParamsDelayComposeHelper;
import com.ss.android.ugc.aweme.feed.FeedPreloadEnsureInterceptor;
import com.ss.android.ugc.aweme.feed.FeedPreloadEnsureInterceptorV2;
import com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushFeedRequestExp;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedTimeLineItemList;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedService;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes21.dex */
public final class FeedApi {
    public static volatile C1292810jdc LIZIZ;
    public static volatile C1292810jdc LIZJ;
    public static volatile C1292810jdc LIZLLL;
    public static volatile C1292810jdc LJ;
    public static volatile IRetrofit LJFF;
    public static final AtomicBoolean LIZ = new AtomicBoolean(true);
    public static final Object LJI = new Object();
    public static final Object LJII = new Object();
    public static int LJIIIIZZ = 0;
    public static final IFamiliarRepetitionService LJIIIZ = FamiliarTabServiceImpl.LIZ().repetitionService();
    public static String LJIIJ = "";
    public static String LJIIJJI = "";
    public static Keva LJIIL = null;
    public static String LJIILIIL = "";

    public interface RetrofitApi {
        @GET("/aweme/v1/poi/vertical/aweme/")
        ListenableFuture<FeedItemList> fetchPoiTypeFeeds(@Query("count") int i, @Query("feed_style") Integer num, @Query("filter_warn") int i2, @Query("city_code") String str, @Query("latitude") String str2, @Query("longitude") String str3, @Query("poi_class_code") int i3, @Query("cursor") long j);

        @GET("/aweme/v1/feed/")
        @Priority(3)
        Task<FeedItemList> fetchRecommendFeedImmediate(@Query("type") int i, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2, @Query("feed_style") Integer num, @Query("aweme_id") String str, @Query("volume") double d, @Query("pull_type") int i3, @Query("need_relieve_aweme") int i4, @Query("filter_warn") int i5, @Query("req_from") String str2, @Query("aweme_ids") String str3, @Query("push_params") String str4, @Query("is_cold_start") int i6, @Query("longitude") String str5, @Query("latitude") String str6, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("top_view_cid") String str7, @Query("top_view_aid") Long l, @Query("preload_live_item_id") String str8, @Query("cached_item_num") Integer num4, @Query("last_ad_show_interval") Long l2, @Query("mac_address") String str9, @Query("local_cache") String str10, @Query("preload_aweme_ids") String str11, @Query("real_time_actions") String str12, @Query("download_sdk_info") String str13, @Query("interest_list") String str14, @Query("action_mask") int i7, @Query("action_mask_detail") String str15, @Query("action_mask_info") String str16, @Query("teen_protector_vote_aweme_count") int i8, @Query("last_teen_protector_vote_aweme_interval") int i9, @Query("sp") int i10, @Query("show_ids") String str17, @Query("cache_ids") String str18, @Query("is_order_flow") int i11, @Query("user_avatar_shrink") String str19, @Query("gd_label") String str20, @Query("client_extra") String str21);

        @Mark("feed_api_get")
        @GET("{feed_final_path}")
        Task<FeedItemList> fetchRecommendFeedV3(@Path(encoded = true, value = "feed_final_path") String str, @Query("type") int i, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2, @Query("feed_style") Integer num, @Query("aweme_id") String str2, @Query("volume") double d, @Query("pull_type") int i3, @Query("need_relieve_aweme") int i4, @Query("filter_warn") int i5, @Query("req_from") String str3, @Query("aweme_ids") String str4, @Query("push_params") String str5, @Query("is_cold_start") int i6, @Query("longitude") String str6, @Query("latitude") String str7, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("top_view_cid") String str8, @Query("top_view_aid") Long l, @Query("splash_cid") String str9, @Query("splash_type") int i7, @Query("preload_live_item_id") String str10, @Query("cached_item_num") Integer num4, @Query("last_ad_show_interval") Long l2, @Query("mac_address") String str11, @Query("discard_cids") String str12, @Query("local_cache") String str13, @Query("preload_aweme_ids") String str14, @Query("real_time_actions") String str15, @Query("download_sdk_info") String str16, @Query("interest_list") String str17, @Query("action_mask") int i8, @Query("action_mask_detail") String str18, @Query("action_mask_info") String str19, @Query("ad_extra") String str20, @Query("teen_protector_vote_aweme_count") int i9, @Query("last_teen_protector_vote_aweme_interval") int i10, @Query("sp") int i11, @Query("show_ids") String str21, @Query("cache_ids") String str22, @Query("is_order_flow") int i12, @Query("user_avatar_shrink") String str23, @Query("gd_label") String str24, @Query("screen_type") int i13, @Query("pitaya_type") int i14, @Query("pitaya_info") String str25, @Query("location_permission") boolean z, @QueryMap Map<String, String> map, @Query("together_room_id") String str26, @Query("live_room_mode") String str27, @Query("recent_items") String str28, @Query("play_style") int i15, @ExtraInfo Object obj, @Header("Cookie") String str29, @Query("filter_live_cell") boolean z2, @Query("ug_lh") String str30, @Query("addiction_info") String str31, @Query("client_extra") String str32, @Query("from_push") int i16, @Query("show_unread_entrance") int i17, @Query("show_jump_tab_list") String str33, @Query("danmaku_switch_status") int i18, @Query("elder_mode") int i19, @Query("need_hotlist_card") boolean z3, @Query("mock_info") String str34, @Query("life_card_accept") int i20, @Query("life_card_unexposed_cards") String str35, @Query("nearby_extra_data") String str36, @Query("effect_icon_type") Integer num5, @Query("need_chime_time") Integer num6, @Query("chime_info") String str37, @Query("bd_light_bi_wi_info") String str38, @Query("tab_guide") String str39);

        @POST("{feed_final_path}")
        @Mark("feed_api_post")
        Task<FeedItemList> fetchRecommendFeedV3Post(@Path(encoded = true, value = "feed_final_path") String str, @Query("type") int i, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2, @Query("feed_style") Integer num, @Query("aweme_id") String str2, @Query("volume") double d, @Query("pull_type") int i3, @Query("need_relieve_aweme") int i4, @Query("filter_warn") int i5, @Query("req_from") String str3, @Query("aweme_ids") String str4, @Query("push_params") String str5, @Query("is_cold_start") int i6, @Query("longitude") String str6, @Query("latitude") String str7, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("top_view_cid") String str8, @Query("top_view_aid") Long l, @Query("splash_cid") String str9, @Query("splash_type") int i7, @Query("preload_live_item_id") String str10, @Query("cached_item_num") Integer num4, @Query("last_ad_show_interval") Long l2, @Query("mac_address") String str11, @Query("discard_cids") String str12, @Query("local_cache") String str13, @Query("preload_aweme_ids") String str14, @Query("real_time_actions") String str15, @Query("download_sdk_info") String str16, @Query("interest_list") String str17, @Query("action_mask") int i8, @Query("action_mask_detail") String str18, @Query("action_mask_info") String str19, @Query("ad_extra") String str20, @Query("teen_protector_vote_aweme_count") int i9, @Query("last_teen_protector_vote_aweme_interval") int i10, @Query("sp") int i11, @Query("show_ids") String str21, @Query("cache_ids") String str22, @Query("is_order_flow") int i12, @Query("user_avatar_shrink") String str23, @Query("gd_label") String str24, @Query("screen_type") int i13, @Query("pitaya_type") int i14, @Query("pitaya_info") String str25, @Query("location_permission") boolean z, @QueryMap Map<String, String> map, @Query("together_room_id") String str26, @Query("live_room_mode") String str27, @Query("recent_items") String str28, @Query("play_style") int i15, @ExtraInfo Object obj, @Header("Cookie") String str29, @Query("filter_live_cell") boolean z2, @Query("ug_lh") String str30, @Query("addiction_info") String str31, @Query("client_extra") String str32, @Query("from_push") int i16, @Query("show_unread_entrance") int i17, @Query("show_jump_tab_list") String str33, @Query("danmaku_switch_status") int i18, @Query("elder_mode") int i19, @Query("need_hotlist_card") boolean z3, @Query("mock_info") String str34, @Query("life_card_accept") int i20, @Query("life_card_unexposed_cards") String str35, @Query("nearby_extra_data") String str36, @Query("effect_icon_type") Integer num5, @Body JsonObject jsonObject, @Query("need_chime_time") Integer num6, @Query("chime_info") String str37, @Query("tab_guide") String str38);

        @GET("/aweme/v1/fresh/feed/")
        ListenableFuture<FeedTimeLineItemList> fetchTimelineFeed(@Query("type") int i, @Query("max_time") long j, @Query("min_time") long j2, @Query("count") int i2, @Query("aweme_id") String str, @Query("aweme_ids") String str2, @Query("push_params") String str3, @Query("filter_warn") int i3);

        @GET("/aweme/v1/related/feed/")
        Observable<FeedItemList> recommendRelateItems(@Query("type") int i, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2, @Query("feed_style") Integer num, @Query("aweme_id") String str, @Query("volume") double d, @Query("pull_type") int i3, @Query("need_relieve_aweme") int i4, @Query("filter_warn") int i5, @Query("req_from") String str2, @Query("aweme_ids") String str3, @Query("push_params") String str4, @Query("is_cold_start") int i6, @Query("longitude") String str5, @Query("latitude") String str6, @Query("address_book_access") Integer num2, @Query("gps_access") Integer num3, @Query("top_view_cid") String str7, @Query("top_view_aid") Long l, @Query("preload_live_item_id") String str8, @Query("cached_item_num") Integer num4, @Query("last_ad_show_interval") Long l2, @Query("local_cache") String str9, @Query("preload_aweme_ids") String str10, @Query("real_time_actions") String str11, @Query("download_sdk_info") String str12, @Query("interest_list") String str13, @Query("action_mask") int i7, @Query("action_mask_detail") String str14, @Query("action_mask_info") String str15, @Query("teen_protector_vote_aweme_count") int i8, @Query("last_teen_protector_vote_aweme_interval") int i9, @Query("sp") int i10, @Query("show_ids") String str16, @Query("cache_ids") String str17, @Query("is_order_flow") int i11, @Query("user_avatar_shrink") String str18, @Query("gd_label") String str19, @Query("related_aweme_id") String str20, @Query("related_rt") int i12, @Query("author_sec_uid") String str21, @Query("addiction_info") String str22, @Query("related_rec_mask_enter") int i13, @Query("related_extra") String str23);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(78:0|2|(1:4)(1:119)|(1:6)(75:116|(1:118)|8|(4:106|(2:108|(1:110))(1:114)|111|(1:113)(1:115))(1:12)|13|(1:105)(1:17)|18|(1:104)(1:22)|23|(1:103)(1:27)|28|(1:102)(1:34)|35|(1:38)|39|(1:101)(1:(1:100)(1:45))|(3:95|(1:97)(1:99)|98)(1:51)|52|(1:54)|55|(1:57)(1:94)|58|(1:60)(1:93)|61|(1:63)(1:92)|64|(1:121)(6:71|(1:73)(1:91)|(3:77|(1:79)(1:90)|80)|81|(3:83|(4:86|(3:446|88|449)(3:445|89|448)|447|84)|444)|120)|122|(3:124|(1:126)|127)(1:180)|128|(5:130|(1:132)(1:179)|133|(1:135)|(2:137|(1:143)))|144|(2:148|(1:150)(1:178))|151|(1:177)(1:155)|156|(1:176)(1:162)|163|(1:165)|166|(1:168)|169|(1:175)(1:173)|174|440|181|(1:227)(1:187)|188|(1:225)(1:226)|193|(1:195)|196|(1:198)(1:220)|199|(1:201)(1:219)|202|(1:204)(1:218)|205|(1:207)|208|(3:210|(3:212|(1:453)(2:216|451)|217)|450)|228|(1:230)|231|(1:233)(1:(1:255))|234|(3:236|(3:238|(8:240|(1:242)(1:253)|243|(1:245)|246|(1:248)|249|(2:251|455)(1:457))(1:456)|252)|454)|(1:257)|258|(1:318)(4:260|(1:262)|263|(3:265|(1:267)(3:314|(1:316)|317)|(1:317)(2:269|(1:271)(2:311|(1:313)(0))))(0))|(4:273|(1:275)(2:296|(1:298)(4:6a6|306|(1:308)(1:310)|309))|276|(1:278))|279|(8:281|(1:283)|284|(4:286|(3:288|(6:291|436|292|460|295|289)|458)|319|(1:332)(5:434|325|(4:328|(3:462|330|465)(1:464)|463|326)|461|331))(1:333)|371|(1:373)(1:396)|374|(7:377|(1:379)(1:395)|380|(1:382)|383|(1:385)|386)(0))(8:334|(1:368)(5:338|(1:340)|341|(1:343)(1:367)|344)|345|(1:347)(1:366)|348|(1:350)(1:365)|351|(7:354|(1:356)(1:364)|357|(1:359)|360|(1:362)|363)(0))|387|(2:389|(8:391|(4:394|438|397|400)|401|(1:403)|404|(2:408|(1:(2:424|(1:426))(4:415|(4:418|(3:467|420|470)(1:469)|468|416)|466|(0))))|422|423)(2:427|428))(2:429|430))|7|8|(5:10|106|(0)(0)|111|(0)(0))(0)|13|(2:15|105)(0)|18|(2:20|104)(0)|23|(2:25|103)(0)|28|(2:30|102)(0)|35|(1:38)(0)|39|(1:101)(0)|(3:95|(0)(0)|98)(0)|52|(0)|55|(0)(0)|58|(0)(0)|61|(0)(0)|64|(2:66|121)(0)|122|(0)(0)|128|(0)|144|(3:146|148|(0)(0))|151|(2:153|177)(0)|156|(2:158|176)(0)|163|(0)|166|(0)|169|(2:171|175)(0)|174|440|181|(2:185|227)(0)|188|(4:190|221|223|225)(3:221|223|225)|193|(0)|196|(0)(0)|199|(0)(0)|202|(0)(0)|205|(0)|208|(0)|228|(0)|231|(0)(0)|234|(0)|(0)|258|(0)(0)|(0)|279|(0)(0)|387|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x040c, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x040d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.s.a.u.aw.f.api.FeedApi", "getFromPushAndRemove", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r22 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0861 A[PHI: r6
      0x0861: PHI (r6v9 com.bytedance.ttnet.http.RequestContext) = (r6v7 com.bytedance.ttnet.http.RequestContext), (r6v6 com.bytedance.ttnet.http.RequestContext) binds: [B:355:0x07f1, B:353:0x07e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x09b8 A[PHI: r5
      0x09b8: PHI (r5v30 com.bytedance.ttnet.http.RequestContext) = (r5v28 com.bytedance.ttnet.http.RequestContext), (r5v27 com.bytedance.ttnet.http.RequestContext) binds: [B:378:0x08f2, B:376:0x08e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.FeedItemList LJI(X.C1293260jeL r182) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.FeedApi.LJI(X.0jeL):com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }

    public static C1292810jdc LIZJ() {
        C1232620i4X.LIZ("feed_params_before_create_retrofit", "feed_params_create_retrofit");
        if (LIZIZ == null) {
            synchronized (LJI) {
                if (LIZIZ == null) {
                    C1275610jBs.LIZ.getClass();
                    List<Interceptor> listLIZ = C1275610jBs.LIZ();
                    if (C1269920j2h.LJ()) {
                        ((ArrayList) listLIZ).add(new FeedLightLocationInterceptor());
                    }
                    ((ArrayList) listLIZ).add(DeepLinkServiceImpl.LIZ().createUGLibraQueryNetworkPartner());
                    LIZIZ = new C1292810jdc((RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ, listLIZ).create(RetrofitApi.class));
                }
            }
        }
        C1232620i4X.LIZ("feed_params_create_retrofit", "feed_params_after_create_retrofit");
        return LIZIZ;
    }

    public static C1292810jdc LIZLLL() {
        if (LJ == null) {
            synchronized (LJII) {
                if (LJ == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(FeedCacheHeaderInterceptor.a);
                    C1275610jBs.LIZ.getClass();
                    arrayList.addAll(C1275610jBs.LIZ());
                    LJ = new C1292810jdc((RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ, arrayList).create(RetrofitApi.class));
                }
            }
        }
        return LJ;
    }

    public static Map LIZ(C1293260jeL c1293260jeL) {
        Map map = c1293260jeL.LJIIZILJ;
        if (map == null) {
            map = new HashMap(8);
        }
        if (!FeedRequestExceptionOpt.LIZ()) {
            if (NewUserNoDidFeedServerLaunchOpt.LIZ() > 1) {
                map.put("item_backup_type_17", ProfileManager.VERSION);
            }
            int iLIZ = Feed0VVManagerUtils.LIZ();
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0UOR c0uor = C0UOP.LIZ;
            C0UOR c0uor2 = (C0UOR) settingsManager.getValueSafely("user_applog_flush_config", C0UOR.class, c0uor);
            if (c0uor2 != null) {
                c0uor = c0uor2;
            }
            if (iLIZ < c0uor.LIZ() && C14KP.LIZIZ().intValue() >= 4) {
                map.put("enable_dynamic_feed_count", String.valueOf(1));
            }
        }
        map.put("launch_times", String.valueOf(Feed0VVManagerUtils.LIZ() + 1));
        Integer num = c1293260jeL.LIZ;
        if (num != null && num.intValue() == 0) {
            int i = LJIIIIZZ + 1;
            LJIIIIZZ = i;
            map.put("feed_recommend_req_index", String.valueOf(i));
        }
        if (AppContextManager.INSTANCE.isHotsoon()) {
            int i2 = LJIIIIZZ;
            ((IHotsoonFeedService) ServiceManager.get().getService(IHotsoonFeedService.class)).LIZ();
            map.put("feed_recommend_req_index", String.valueOf(i2));
            if (((Number) HtsFeedParamReportExp.LIZ.getValue()).intValue() == 1) {
                map.put("feed_req_index_hts", String.valueOf(LJIIIIZZ));
            }
        }
        FeedRequestExceptionOpt.LIZJ(map, new AObjectS120S0000000_27(3));
        return map;
    }

    public static C1292810jdc LJ(int i) {
        C1232620i4X.LIZ("feed_params_before_create_retrofit", "feed_params_create_retrofit");
        if (LIZLLL == null) {
            synchronized (LJI) {
                if (LIZLLL == null) {
                    C1275610jBs.LIZ.getClass();
                    List<Interceptor> listLIZ = C1275610jBs.LIZ();
                    Lazy lazy = FeedParamsDelayComposeHelper.LIZ;
                    if ((i & 2) > 0) {
                        ((ArrayList) listLIZ).add(new FeedPreloadEnsureInterceptorV2());
                    }
                    if (FeedParamsDelayComposeHelper.LIZIZ(i)) {
                        ((ArrayList) listLIZ).add(new FeedPreloadEnsureInterceptor());
                    }
                    ((ArrayList) listLIZ).add(DeepLinkServiceImpl.LIZ().createUGLibraQueryNetworkPartner());
                    LJFF = null;
                    FeedPreloadRequestBusinessOptAB feedPreloadRequestBusinessOptAB = FeedPreloadRequestBusinessOptAB.LIZ;
                    if (FeedPreloadRequestBusinessOptAB.LIZ(2)) {
                        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
                        iBuilderCreateBuilder.addInterceptors(listLIZ);
                        LJFF = iBuilderCreateBuilder.build();
                        LIZLLL = new C1292810jdc((RetrofitApi) LJFF.create(RetrofitApi.class));
                    } else {
                        LIZLLL = new C1292810jdc((RetrofitApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ, listLIZ).create(RetrofitApi.class));
                    }
                }
            }
        }
        C1232620i4X.LIZ("feed_params_create_retrofit", "feed_params_after_create_retrofit");
        return LIZLLL;
    }

    public static C1292810jdc LJFF(C1293260jeL c1293260jeL) {
        if (8 == c1293260jeL.LJI.intValue()) {
            return LIZLLL();
        }
        if (c1293260jeL.LJIJJLI) {
            C1232620i4X.LIZ("feed_params_before_create_retrofit", "feed_params_create_retrofit");
            if (LIZJ == null) {
                synchronized (LJI) {
                    if (LIZJ == null) {
                        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
                        Interceptor interceptorCreateUGLibraQueryNetworkPartner = DeepLinkServiceImpl.LIZ().createUGLibraQueryNetworkPartner();
                        C1275610jBs.LIZ.getClass();
                        LIZJ = new C1292810jdc((RetrofitApi) iBuilderCreateBuilder.addInterceptors(C1275610jBs.LIZ()).addInterceptor(interceptorCreateUGLibraQueryNetworkPartner).useOkHttp(true).build().create(RetrofitApi.class));
                    }
                }
            }
            C1232620i4X.LIZ("feed_params_create_retrofit", "feed_params_after_create_retrofit");
            return LIZJ;
        }
        int i = c1293260jeL.LJIL;
        Lazy lazy = FeedParamsDelayComposeHelper.LIZ;
        if ((i & 3) > 0) {
            return LJ(i);
        }
        return LIZJ();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static FeedItemList LJII(C1293260jeL c1293260jeL) throws Exception {
        boolean z;
        FeedItemList feedItemListLJI;
        int iIntValue;
        boolean z2 = c1293260jeL.LJIJJLI;
        int i = c1293260jeL.LJIL;
        Lazy lazy = FeedParamsDelayComposeHelper.LIZ;
        final int i2 = 1;
        if ((i & 3) > 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = c1293260jeL.LJJ;
        if (!z2 && !z && !z3) {
            return LJI(c1293260jeL);
        }
        final int i3 = 2;
        try {
            feedItemListLJI = LJI(c1293260jeL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.api.FeedApi", "getRecommendFeedWithRetry", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null || (!StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "ensure mainactivity timeout", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "network not available", false, 2, (Object) null))) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.02PP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String message2;
                        Throwable th2 = th;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NetXChunk feed failed! ");
                        Throwable th3 = th;
                        if (th3 != null) {
                            message2 = th3.getMessage();
                        } else {
                            message2 = null;
                        }
                        sb.append(message2);
                        Ensure.ensureNotReachHereWithLogType("NetXChunk", th2, StringBuilderCache.release(sb));
                    }
                });
            }
            feedItemListLJI = null;
        }
        if (feedItemListLJI == null || C1767106pG.LIZ(feedItemListLJI.getItems())) {
            if (C1259400ilj.LJ && !C1259400ilj.LIZJ) {
                C1259400ilj.LJ = false;
                C1259400ilj.LIZJ = true;
                C1259400ilj.LIZ.countDown();
            }
            if (AppContextManager.INSTANCE.isHotsoon() && C1232970i56.LIZ()) {
                Integer num = c1293260jeL.LIZ;
                int iIntValue2 = -1;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                Integer num2 = c1293260jeL.LJI;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                if (iIntValue == 0 && iIntValue2 == 0 && (C1232970i56.LIZLLL & 9) > 0) {
                    boolean zLJII = C1232970i56.LIZIZ;
                    if (!C1232970i56.LIZJ) {
                        zLJII = BootLandingServiceImpl.LJIIIZ().LJII();
                        C1232970i56.LIZIZ = zLJII;
                    }
                    if (!zLJII) {
                        return feedItemListLJI;
                    }
                }
            }
            c1293260jeL.LJIJJLI = false;
            c1293260jeL.LJIL = 0;
            c1293260jeL.LJJ = false;
            Map<String, String> map = OpenPushFeedRequestExp.LIZ;
            if (C1238510iE2.LIZIZ) {
                C1240550iHK.LIZ();
            }
            if (!OpenPushFeedRequestExp.LIZLLL) {
                OpenPushFeedRequestExp.LIZLLL = true;
                Map<String, String> map2 = OpenPushFeedRequestExp.LIZ;
                OpenPushFeedRequestExp.LIZ = null;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        String key = entry.getKey();
                        switch (key.hashCode()) {
                            case -1512022125:
                                if (key.equals("aweme_id")) {
                                    c1293260jeL.LJFF = entry.getValue();
                                    break;
                                } else {
                                    break;
                                }
                            case -34474421:
                                if (key.equals("push_params")) {
                                    c1293260jeL.LJIIIIZZ = entry.getValue();
                                    break;
                                } else {
                                    break;
                                }
                            case 371954496:
                                if (key.equals("aweme_ids")) {
                                    c1293260jeL.LJII = entry.getValue();
                                    break;
                                } else {
                                    break;
                                }
                            case 499389714:
                                if (key.equals("gd_label")) {
                                    c1293260jeL.LJIILJJIL = entry.getValue();
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
            }
            feedItemListLJI = LJI(c1293260jeL);
            if (feedItemListLJI != null && !C1767106pG.LIZ(feedItemListLJI.getItems())) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01bS
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("is_success", -2);
                            jSONObject.put("errorCode", -101);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cache_feed_request_response", jSONObject, "com.ss.android.ugc.aweme.feed.api.FeedApi", "com.ss.android.ugc.aweme.feed.api.FeedApi", "lambda$statOkError$2", "()V", ProfileManager.VERSION);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.FeedApi", "lambda$statOkError$2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                if (z3) {
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01bT
                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            int i4 = i2;
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("is_error", i4);
                                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("netxchunk_feed_request_error", jSONObject, "com.ss.android.ugc.aweme.feed.api.FeedApi", "com.ss.android.ugc.aweme.feed.api.FeedApi", "lambda$statNetXChunkError$3", "(I)V", ProfileManager.VERSION);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.FeedApi", "lambda$statNetXChunkError$3", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            } else if (z3) {
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.01bT
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        int i4 = i3;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("is_error", i4);
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("netxchunk_feed_request_error", jSONObject, "com.ss.android.ugc.aweme.feed.api.FeedApi", "com.ss.android.ugc.aweme.feed.api.FeedApi", "lambda$statNetXChunkError$3", "(I)V", ProfileManager.VERSION);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.FeedApi", "lambda$statNetXChunkError$3", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return feedItemListLJI;
            }
        }
        return feedItemListLJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0126  */
    /* JADX WARN: Type inference failed for: r0v91, types: [X.0iDN] */
    /* JADX WARN: Type inference failed for: r0v93, types: [X.0iDQ] */
    /* JADX WARN: Type inference failed for: r0v95, types: [X.0iDR] */
    /* JADX WARN: Type inference failed for: r0v97, types: [X.0i4g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(final com.ss.android.ugc.aweme.feed.model.FeedItemList r13, final int r14, int r15) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.FeedApi.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.FeedItemList, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136 A[PHI: r5 r6 r7
      0x0136: PHI (r5v4 boolean) = (r5v3 boolean), (r5v8 boolean) binds: [B:63:0x0135, B:51:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:63:0x0135, B:51:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:63:0x0135, B:51:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.FeedItemList LIZIZ(int r40, long r41, long r43, int r45, java.lang.Integer r46, java.lang.String r47, int r48, java.lang.String r49, java.lang.String r50, X.C0M5B r51, android.os.Bundle r52, int r53, java.util.Map r54) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 819
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.FeedApi.LIZIZ(int, long, long, int, java.lang.Integer, java.lang.String, int, java.lang.String, java.lang.String, X.0M5B, android.os.Bundle, int, java.util.Map):com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }
}

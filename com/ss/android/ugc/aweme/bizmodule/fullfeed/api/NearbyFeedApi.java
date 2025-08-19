package com.ss.android.ugc.aweme.bizmodule.fullfeed.api;

import X.C1003610c7A;
import X.C1003920c7f;
import X.C1004010c7o;
import X.C1004040c7r;
import X.C1004150c82;
import X.C1004280c8F;
import X.C1004330c8K;
import X.C1004360c8N;
import X.C1004450c8W;
import X.C1006140cBF;
import X.C10K4;
import X.C1972707hK;
import X.C212700l8;
import X.C2329561G0p;
import X.C411650FyK;
import X.C547560LSt;
import X.C891403Tp;
import X.C972830bJW;
import X.C973850bLA;
import X.C976530bPU;
import X.C976740bPp;
import X.C979700bUb;
import X.C990170blU;
import X.C993880brT;
import X.C994500bsT;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.Gson;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedMultiPoiDetailCardConfigExperiment;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFeedPoiDetailCardSetting;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyFullFeedNetRetryInterceptor;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyPoiCardMobHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.DCardProvideParam;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class NearbyFeedApi {
    public static final RetrofitApi LIZ;
    public static final PreloadApi LIZIZ;
    public static boolean LIZJ = true;
    public static String LIZLLL = null;
    public static long LJ = 0;
    public static String LJFF = "";
    public static final NearbyFullFeedNetRetryInterceptor LJI;
    public static final NearbyConnectMonitorInterceptor LJII;

    public interface PreloadApi {
        @GET("/aweme/v1/nearby/feed/")
        Observable<NearbyFeedItemList> fetchNearbyFeed(@Query("feed_style") int i, @Query("city") String str, @Query("filter_warn") int i2, @Query("pull_type") int i3, @Query("location_permission") int i4, @Query("is_hot_recommend") int i5, @HeaderMap Map<String, String> map);
    }

    public interface RetrofitApi {
        @GET("/aweme/v1/nearby/feed/")
        ListenableFuture<NearbyFeedItemList> fetchNearbyFeed(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("feed_style") Integer num, @Query("aweme_id") String str, @Query("filter_warn") int i2, @Query("city") String str2, @Query("poi_class_code") int i3, @Query("pull_type") int i4, @Query("location_permission") int i5, @Query("nearby_distance") int i6, @Query("roam_city_name") String str3, @Query("roam_city_code") String str4, @Query("insert_fresh_aweme_ids") String str5, @Query("insert_fresh_type") int i7, @Query("is_order_flow") int i8, @Query("user_avatar_shrink") String str6, @Query("video_cover_shrink") String str7, @Query("source") int i9, @Query("filter_landing_aweme_id") String str8, @Query(Scene.SCENE_SERVICE) int i10, @Query("filter_live_cell") boolean z, @Query("to_secondary_video_id") String str9, @Query("nearby_scope_list") String str10, @Query("toast_show") boolean z2, @Query("poi_id") String str11, @Query("life_exp_params") String str12, @Query("from_nearby_trans_extra") String str13, @Query("life_card_param_list") String str14, @Query("local_cache_aweme_ids") String str15, @Query("first_pull_scene") int i11, @Query("feed_origin_gid_info") String str16, @Query("guide_param") String str17, @Query("life_card_exposure_params") String str18, @Query("tab_name") String str19, @Query("nearby_app_session") String str20, @Query("load_brush") int i12, @Query("delivery_info") String str21, @Query("life_card_accept") int i13, @Query("life_card_unexposed_cards") String str22, @Query("switch_pull_type") int i14, @Query("feed_feature_channel") String str23, @Query("feed_debug_insert_list") String str24, @Query("common_trans_info") String str25, @HeaderMap Map<String, String> map);

        @GET("/aweme/v1/nearby/feed/")
        Observable<NearbyFeedItemList> fetchNearbyFeedObservable(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("feed_style") Integer num, @Query("aweme_id") String str, @Query("filter_warn") int i2, @Query("city") String str2, @Query("poi_class_code") int i3, @Query("pull_type") int i4, @Query("location_permission") int i5, @Query("nearby_distance") int i6, @Query("roam_city_name") String str3, @Query("roam_city_code") String str4, @Query("insert_fresh_aweme_ids") String str5, @Query("insert_fresh_type") int i7, @Query("is_order_flow") int i8, @Query("user_avatar_shrink") String str6, @Query("video_cover_shrink") String str7, @Query("source") int i9, @Query("filter_landing_aweme_id") String str8, @Query(Scene.SCENE_SERVICE) int i10, @Query("filter_live_cell") boolean z, @Query("to_secondary_video_id") String str9, @Query("nearby_scope_list") String str10, @Query("toast_show") boolean z2, @Query("poi_id") String str11, @Query("life_exp_params") String str12, @Query("from_nearby_trans_extra") String str13, @Query("life_card_param_list") String str14, @Query("local_cache_aweme_ids") String str15, @Query("first_pull_scene") int i11, @Query("feed_origin_gid_info") String str16, @Query("guide_param") String str17, @Query("life_card_exposure_params") String str18, @Query("tab_name") String str19, @Query("nearby_app_session") String str20, @Query("load_brush") int i12, @Query("delivery_info") String str21, @Query("life_card_accept") int i13, @Query("life_card_unexposed_cards") String str22, @Query("switch_pull_type") int i14, @Query("feed_feature_channel") String str23, @Query("feed_debug_insert_list") String str24, @Query("common_trans_info") String str25, @HeaderMap Map<String, String> map);
    }

    public static String LIZLLL() {
        if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
            return C1006140cBF.LIZJ();
        }
        return C1006140cBF.LJIIJJI();
    }

    static {
        ArrayList arrayList = new ArrayList(C411650FyK.LIZ());
        if (C993880brT.LIZIZ || C1004360c8N.LIZIZ || C1004360c8N.LIZJ || C1004360c8N.LIZLLL) {
            NearbyFullFeedNetRetryInterceptor nearbyFullFeedNetRetryInterceptor = new NearbyFullFeedNetRetryInterceptor();
            LJI = nearbyFullFeedNetRetryInterceptor;
            arrayList.add(nearbyFullFeedNetRetryInterceptor);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = new NearbyConnectMonitorInterceptor();
        LJII = nearbyConnectMonitorInterceptor;
        arrayList2.add(nearbyConnectMonitorInterceptor);
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        String str = CommonConstants.LIZIZ;
        LIZ = (RetrofitApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(str, arrayList2).create(RetrofitApi.class);
        LIZIZ = (PreloadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).addInterceptors(arrayList).build().create(PreloadApi.class);
    }

    public static void LIZ(List<Map<String, Object>> list) {
        HashMap map = new HashMap();
        NearbyLifeCardType nearbyLifeCardType = NearbyLifeCardType.LIFE_CARD_MULTI_POI_DETAIL;
        map.put("card_type", Integer.valueOf(nearbyLifeCardType.getType()));
        map.put("reject_life_card", Integer.valueOf(C1003920c7f.LJI() ? 1 : 0));
        map.put("last_card_show_index", Integer.valueOf(C1003920c7f.LJIJJ));
        map.put("card_extras", String.valueOf(C1003920c7f.LJIIL));
        Keva keva = C1003920c7f.LIZ;
        map.put("show_count", Integer.valueOf(C1003610c7A.LJFF(keva, "key_feed_multi_poi_detail_card_show_times")));
        map.put("skip_count", Integer.valueOf(C1003610c7A.LJI(keva, "key_feed_multi_poi_detail_card_skip_times", NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LJ(), true)));
        map.put("dislike_count", Integer.valueOf(C1003610c7A.LJI(keva, "key_feed_multi_poi_detail_card_dislike_times", NearbyFeedMultiPoiDetailCardConfigExperiment.LIZ().LJ(), true)));
        int iIntValue = 0;
        if (C1004040c7r.LIZLLL != null) {
            Object obj = ((LinkedHashMap) C1003920c7f.LJIILIIL).get(C547560LSt.LJFF(C1004040c7r.LIZLLL));
            if (obj == null) {
                obj = -1;
            }
            if (((Number) obj).intValue() < 0) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
        }
        map.put("last_send_index", Integer.valueOf(iIntValue));
        map.put("send_cnt_current_session", Integer.valueOf(C1004040c7r.LJFF));
        map.put("show_cnt_current_session", Integer.valueOf(C1004040c7r.LJII));
        ((ArrayList) list).add(map);
        Integer num2 = C1003920c7f.LJIILL;
        if (num2 != null && !C994500bsT.LIZ()) {
            NearbyPoiCardMobHelper.LIZIZ(new NearbyPoiCardMobHelper.CardRejectedInfo(num2.intValue(), Integer.valueOf(nearbyLifeCardType.getType())));
        }
    }

    public static void LIZIZ(List<Map<String, Object>> list) {
        HashMap map = new HashMap();
        NearbyLifeCardType nearbyLifeCardType = NearbyLifeCardType.LIFE_CARD_POI_DETAIL;
        map.put("card_type", Integer.valueOf(nearbyLifeCardType.getType()));
        map.put("reject_life_card", Integer.valueOf(C1003920c7f.LJII() ? 1 : 0));
        map.put("last_card_show_index", Integer.valueOf(C1003920c7f.LJIIJJI));
        map.put("card_extras", String.valueOf(C1003920c7f.LJIIL));
        Keva keva = C1003920c7f.LIZ;
        map.put("show_count", Integer.valueOf(C1003610c7A.LJFF(keva, "key_feed_poi_detail_card_show_times")));
        map.put("skip_count", Integer.valueOf(C1003610c7A.LJI(keva, "key_feed_poi_detail_card_skip_times", NearbyFeedPoiDetailCardSetting.LIZ().LJ(), true)));
        map.put("dislike_count", Integer.valueOf(C1003610c7A.LJI(keva, "key_feed_poi_detail_card_dislike_times", NearbyFeedPoiDetailCardSetting.LIZ().LJ(), true)));
        int iIntValue = 0;
        if (C1004040c7r.LIZJ != null) {
            Object obj = ((LinkedHashMap) C1003920c7f.LJIILIIL).get(C547560LSt.LJFF(C1004040c7r.LIZJ));
            if (obj == null) {
                obj = -1;
            }
            if (((Number) obj).intValue() < 0) {
                obj = null;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
        }
        map.put("last_send_index", Integer.valueOf(iIntValue));
        map.put("send_cnt_current_session", Integer.valueOf(C1004040c7r.LJ));
        map.put("show_cnt_current_session", Integer.valueOf(C1004040c7r.LJI));
        map.put("nearby_poi_detail_card_picture_style_ab", Integer.valueOf(PoiServiceImpl.LLJJJJLIIL().LJIIL()));
        ((ArrayList) list).add(map);
        Integer num2 = C1003920c7f.LJIILJJIL;
        if (num2 != null && !C994500bsT.LIZ()) {
            NearbyPoiCardMobHelper.LIZIZ(new NearbyPoiCardMobHelper.CardRejectedInfo(num2.intValue(), Integer.valueOf(nearbyLifeCardType.getType())));
        }
    }

    public static NearbyFeedItemList LIZJ(long j, long j2, int i, String str, int i2, boolean z, int i3, C1004280c8F c1004280c8F) throws ExecutionException, InterruptedException {
        int i4;
        String name;
        String strLIZ;
        String strRelease;
        String strRelease2;
        String strJoin;
        boolean z2;
        boolean z3;
        String json;
        String json2;
        int iIntValue;
        int i5 = c1004280c8F.LIZJ;
        try {
            int i6 = c1004280c8F.LJFF;
            int i7 = c1004280c8F.LJI;
            int i8 = c1004280c8F.LIZLLL;
            int i9 = c1004280c8F.LJ;
            String str2 = c1004280c8F.LJIIIZ;
            String str3 = c1004280c8F.LJIIJ;
            String str4 = c1004280c8F.LJIIJJI;
            String str5 = c1004280c8F.LJIILJJIL;
            String str6 = c1004280c8F.LJIILL;
            int i10 = c1004280c8F.LJIILLIIL;
            if (SimpleLocationHelper.isLocationEnabled()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            String strLIZLLL = LIZLLL();
            NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
            String str7 = "";
            if (cityBeanLJIIIZ == null) {
                name = "";
            } else {
                name = cityBeanLJIIIZ.getName();
            }
            NearbyCities.CityBean cityBeanLJIIIZ2 = C1006140cBF.LJIIIZ();
            if (cityBeanLJIIIZ2 == null || (strLIZ = cityBeanLJIIIZ2.roamCityCode) == null) {
                strLIZ = "";
            }
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(201);
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append("_");
                sb.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb);
            }
            if (iArrLIZ2 == null) {
                strRelease2 = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ2[0]);
                sb2.append("_");
                sb2.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb2);
            }
            int iLJIILLIIL = FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL();
            Set<String> setLIZ = C1004330c8K.LIZ();
            if (CollectionUtils.isEmpty(setLIZ)) {
                strJoin = "";
            } else {
                strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, setLIZ);
                setLIZ.clear();
                Keva.getRepo("key_repo_nearby_publish_setting").storeStringSet("key_filter_landing_aweme_id", setLIZ);
            }
            if (i7 == 7) {
                strLIZLLL = C1006140cBF.LIZJ();
                name = "";
                strLIZ = "";
            }
            if (LIZJ) {
                i5 = 0;
                LIZJ = false;
            }
            LiveOuterService.LLLLLLIL().LLIILZL();
            if (!C2329561G0p.LIZ.hasPluginInstalled()) {
                z2 = true;
            } else {
                z2 = false;
            }
            HashMap map = new HashMap();
            if (!C1003920c7f.LJIIJ()) {
                z3 = true;
            } else {
                z3 = false;
            }
            map.put("reject_life_card", Boolean.valueOf(z3));
            map.put("poi_rank_card_exp_group", Integer.valueOf(C212700l8.LIZ));
            try {
                json = new Gson().toJson(map);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.api.nea26", "fetfeli", "java/lang/Exception", ProfileManager.VERSION);
                json = null;
            }
            LIZLLL = json;
            ArrayList arrayList = new ArrayList();
            LIZIZ(arrayList);
            LIZ(arrayList);
            try {
                json2 = GsonUtil.getGson().toJson(arrayList);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.api.nea26", "fetfeli", "java/lang/Exception", ProfileManager.VERSION);
                json2 = null;
            }
            NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C973850bLA c973850bLALIZ = C976740bPp.LIZ(null, pageType);
            String strLIZ2 = C1004450c8W.LIZ();
            C1004150c82.LIZIZ = System.currentTimeMillis();
            NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(pageType);
            if (newNearbyUndertakeManager != null) {
                C979700bUb undertakeCityHandler = newNearbyUndertakeManager.getUndertakeCityHandler();
                if (undertakeCityHandler != null) {
                    strLIZLLL = undertakeCityHandler.LIZ("city", strLIZLLL);
                    name = undertakeCityHandler.LIZ("roam_city_name", name);
                    strLIZ = undertakeCityHandler.LIZ("roam_city_code", strLIZ);
                }
                str7 = newNearbyUndertakeManager.getUndertakeParams().LIZLLL;
            }
            Integer num = (Integer) DCardServiceImpl.LJIJ().LIZIZ(DCardProvideParam.FRESH_FEED_API_PARAM_ACCEPT, false);
            if (num == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            String str8 = (String) DCardServiceImpl.LJIJ().LIZIZ(DCardProvideParam.FRESH_FEED_API_PARAM_UNEXPOSED, false);
            if (TextUtils.isEmpty(str6)) {
                str6 = LJFF;
            }
            Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.NEARBY_FEED);
            if (mapLIZ == null) {
                mapLIZ = new HashMap<>();
            }
            try {
                NearbyFeedItemList nearbyFeedItemList = LIZ.fetchNearbyFeed(j, j2, i, Integer.valueOf(i8), null, ComplianceServiceProvider.teenModeService().getContentFilterFlag(), strLIZLLL, 0, i5, i4, i9, name, strLIZ, str, i2, iLJIILLIIL, strRelease, strRelease2, i6, strJoin, i7, z2, str2, str3, z, str4, json, c973850bLALIZ.LIZJ, json2, str5, c973850bLALIZ.LIZ, c973850bLALIZ.LIZIZ, c973850bLALIZ.LIZLLL, strLIZ2, C1004010c7o.LIZIZ(), NearbyAppSessionManager.LIZ(), i3, str6, numValueOf.intValue(), str8, i10, C891403Tp.LIZ(), null, str7, mapLIZ).get();
                LJ = System.currentTimeMillis();
                if (nearbyFeedItemList != null) {
                    C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
                    NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(pageType);
                    if (nearbyFeedColdCacheManagerLIZ != null) {
                        nearbyFeedColdCacheManagerLIZ.LJIIJJI(NearbyFeedStyle.FULL, C1006140cBF.LJII(pageType), nearbyFeedItemList);
                    }
                    if (nearbyFeedItemList.getItems() != null) {
                        for (int i11 = 0; i11 < nearbyFeedItemList.getItems().size(); i11++) {
                            Aweme aweme = nearbyFeedItemList.getItems().get(i11);
                            if (aweme.getPoiStruct() != null && aweme.getPoiBizStruct() != null) {
                                aweme.getPoiStruct().tradingDecInfo = aweme.getPoiBizStruct().getNearbyTradingDecisionInfo();
                            }
                        }
                    }
                    String requestId = nearbyFeedItemList.getRequestId();
                    LogPbBean logPb = nearbyFeedItemList.getLogPb();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestId:");
                    sb3.append(requestId);
                    StringBuilder sb4 = new StringBuilder(StringBuilderCache.release(sb3));
                    if (logPb != null) {
                        sb4.append(",logPb:");
                        sb4.append(logPb.getImprId());
                    }
                    CrashlyticsWrapper.log(sb4.toString());
                    C1972707hK.LIZ.LJII(logPb, requestId);
                    if (i5 == 0 || i5 == 1) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("last requestId = ");
                        sb5.append(requestId);
                        CrashlyticsWrapper.log("NearbyFeedApi", StringBuilderCache.release(sb5));
                    }
                    return nearbyFeedItemList;
                }
                CrashlyticsWrapper.log("nearby itemList is null");
                if (i5 == 0 && C990170blU.LIZIZ && !C994500bsT.LIZ() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
                    Thread.sleep(C990170blU.LIZ * CameraPositionSearchWaitTime.DEFAULT);
                }
                return nearbyFeedItemList;
            } catch (ExecutionException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.api.nea26", "fetfeli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                LJ = 0L;
                throw ModelChecker.getCompatibleException(e);
            }
        } catch (ExecutionException e4) {
            e = e4;
        }
    }
}

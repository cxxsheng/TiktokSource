package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.CollectedMicroAppListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.GidVideoResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppFollowRelation;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpBaseResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.SideBarCaptionResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppDiamondListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppExpandModuleListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppRecordUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppSearchHintResponse;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.ExecutionException;

/* loaded from: classes36.dex */
public class MicroAppApi {
    public static final IRetrofit RETROFIT = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com");
    public static final IRetrofit RETROFIT_MINI_APP = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ma.zijieapi.com");

    public interface RealApi {
        @GET
        ListenableFuture<String> executeGet(int i, @Url String str);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/discover/list/")
        ListenableFuture<String> getBannerModule(@Query("from_source") int i, @Query("version") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/collect/list/")
        ListenableFuture<CollectedMicroAppListResponse> getCollectMicroAppList(@Query("cursor") int i, @Query("count") int i2, @Query("user_id") String str, @Query("sec_user_id") String str2);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/deep/relation/")
        ListenableFuture<MiniAppOrderListResponse> getDeepRelationList(@Query("from_source") int i, @Query(MiPushMessage.KEY_EXTRA) String str, @Query("version") int i2);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/solid_entrance/")
        ListenableFuture<MiniAppDiamondListResponse> getDiamondList(@Query("from_source") int i, @Query("version") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/follow/relation/")
        ListenableFuture<MicroAppFollowRelation> getFollowRelation(@Query("from_user_token") String str, @Query("to_user_id") long j);

        @GET("https://gate.snssdk.com/developer/api/get_gid/")
        ListenableFuture<GidVideoResponse> getGid(@Query("alias_id") String str);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/homepage_sidebar_guidance/info/")
        ListenableFuture<MiniAppGuidancePopupResponse> getGuidancePopupInfo(@Query("from_source") int i, @Query("has_homepage_sidebar") boolean z);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/discover/list/")
        ListenableFuture<MiniAppBannerListResponse> getLandingPageBannerList(@Query("from_source") int i);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/record/list/")
        ListenableFuture<LandingPageMiniAppListResponse> getLandingPageMiniAppList(@Query("offset") int i, @Query("count") int i2, @Query("model_code") int i3, @Query("from_source") int i4, @Query("version") int i5);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/record/list/")
        ListenableFuture<LandingPageMiniAppListResponse> getLandingPageMiniAppList(@Query("offset") int i, @Query("cloud_game_offset") int i2, @Query("count") int i3, @Query("model_code") int i4, @Query("from_source") int i5, @Query("version") int i6);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/search/")
        ListenableFuture<LandingPageMiniAppListResponse> getLandingPageSearchMiniAppList(@Query("key_word") String str, @Query("offset") int i, @Query("count") int i2, @Query("range") int i3, @Query("from_source") int i4, @Query("version") int i5);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/model/list/")
        ListenableFuture<MiniAppExpandModuleListResponse> getMiniAppExpandModuleList(@Query("from_source") int i);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/model/list/")
        ListenableFuture<String> getRankModule(@Query("from_source") int i, @Query("version") int i2);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/search_hint/")
        ListenableFuture<MiniAppSearchHintResponse> getSearchHint(@Query("from_source") int i, @Query("version") int i2);

        @GET("https://api.amemv.com/aweme/v2/microapp/caption/get/")
        ListenableFuture<SideBarCaptionResponse> getSideBarCaption(@Header("x-tt-request-tag") String str);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/aweme/")
        ListenableFuture<String> getVideoList(@Query("micro_app_id") String str, @Query("hashtag_name") String str2, @Query("count") long j, @Query("cursor") long j2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/mutual/follow/")
        ListenableFuture<MpBaseResponse> mutualFollowUser(@Query("from_user_id") long j, @Query("to_user_id") long j2, @Query("sec_from_user_id") String str);

        @POST("https://api.amemv.com/aweme/v2/microapp/landing_page/callback/")
        ListenableFuture<BaseResponse> reportLandingPageCallBack(@Body JsonObject jsonObject);

        @GET("https://aweme.snssdk.com/aweme/v2/microapp/client/event/report")
        ListenableFuture<BaseResponse> reportMiniAppEvent(@Query("from_source") int i, @Query("report_event") String str, @Query("report_time") long j, @Query("report_content") String str2);

        @POST("https://api.amemv.com/aweme/v2/microapp/homepage_sidebar/report/")
        ListenableFuture<BaseResponse> reportMiniAppHomepageSideBar(@Body JsonObject jsonObject);

        @GET("https://api.amemv.com/aweme/v2/microapp/caption/callback/")
        ListenableFuture<BaseResponse> reportSideBarCaptionCallBack(@Query("is_display") Boolean bool, @Query("is_click") Boolean bool2, @Query("distribute_extra") String str);

        @GET("https://cgp.snssdk.com/game_query/cloud_game_info/collect/edit")
        ListenableFuture<BaseResponse> updateCloudGameCollectRecord(@Query("game_id") String str, @Query("collect_type") int i, @Query("user_id") String str2, @Query(Constants.APP_ID) String str3);

        @GET("https://cgp.snssdk.com/game_query/user/game_use_history/edit/")
        ListenableFuture<BaseResponse> updateCloudGameRecord(@Query("game_id") String str, @Query("edit_type") int i, @Query("user_id") String str2, @Query(Constants.APP_ID) String str3);

        @POST("https://aweme.snssdk.com/aweme/v1/microapp/record/update/")
        ListenableFuture<MiniAppUpdateResponse> updateMicroAppRecord(@Body JsonObject jsonObject);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/collect/update/")
        ListenableFuture<MiniAppRecordUpdateResponse> updateMiniAppCollectRecord(@Query("micro_app_id") String str, @Query("action") int i, @Query("version") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/record/update/")
        ListenableFuture<MiniAppRecordUpdateResponse> updateMiniAppRecord(@Query("micro_app_id") String str, @Query("action") int i, @Query("schema") String str2, @Query("version") int i2);
    }

    public static String getBannerModule(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getBannerModule(i, 2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gbanmod2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppDiamondListResponse getDiamondList(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getDiamondList(i, 2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gdia1li", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppBannerListResponse getLandingPageBannerList(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getLandingPageBannerList(i).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "glanpagbanli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppExpandModuleListResponse getMiniAppExpandModuleList(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getMiniAppExpandModuleList(i).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gmiappexp2mod2li", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String getRankModule(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getRankModule(i, 2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gran1mod2", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppSearchHintResponse getSearchHint(int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getSearchHint(i, 2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gseahin", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static SideBarCaptionResponse getSideBarCaption(String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getSideBarCaption(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gsidbarcap1", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static GidVideoResponse getVideoGid(String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getGid(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gvigid", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse reportLandingPageCallBack(JsonObject jsonObject) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).reportLandingPageCallBack(jsonObject).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "rlanpagcalbac", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse reportMiniAppHomepageSideBar(JsonObject jsonObject) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).reportMiniAppHomepageSideBar(jsonObject).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "rmiapphomsidbar", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppUpdateResponse updateMicroAppRecord(JsonObject jsonObject) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMicroAppRecord(jsonObject).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "umicapprec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String executeGet(int i, String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).executeGet(i, str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "exeg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppOrderListResponse getDeepRelationList(int i, String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getDeepRelationList(i, str, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gdeerel1li", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MicroAppFollowRelation getFollowRelation(String str, long j) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getFollowRelation(str, j).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gfolrel1", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppGuidancePopupResponse getGuidancePopupInfo(int i, boolean z) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getGuidancePopupInfo(i, z).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "ggui1popi", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MpBaseResponse mutualFollowUser(long j, long j2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).mutualFollowUser(j, j2, "").get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "mut2folus", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppRecordUpdateResponse updateMiniAppCollectRecord(String str, int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMiniAppCollectRecord(str, i, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "umiappcol1rec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse reportSideBarCaptionCallBack(Boolean bool, Boolean bool2, String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).reportSideBarCaptionCallBack(bool, bool2, str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "rsidbarcap1calbac", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppRecordUpdateResponse updateMiniAppRecord(String str, int i, String str2) {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMiniAppRecord(str, i, str2, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "umiapprec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppOrderListResponse getDeepRelationList(int i, String str, int i2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getDeepRelationList(i, str, i2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gdeerel1li", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppRecordUpdateResponse updateMiniAppCollectRecord(String str, int i, int i2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMiniAppCollectRecord(str, i, i2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "umiappcol1rec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static CollectedMicroAppListResponse getCollectedMicroAppList(int i, int i2, String str, String str2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getCollectMicroAppList(i, i2, str, str2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gcol6micappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static LandingPageMiniAppListResponse getLandingPageMiniAppList(int i, int i2, int i3, int i4) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getLandingPageMiniAppList(i, i2, i3, i4, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "glanpagmiappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String getVideoList(String str, String str2, long j, long j2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getVideoList(str, str2, j, j2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "gvili", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse reportMiniAppEvent(int i, String str, long j, String str2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).reportMiniAppEvent(i, str, j, str2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "rmiappe", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse updateCloudGameCollectRecord(String str, int i, String str2, String str3) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateCloudGameCollectRecord(str, i, str2, str3).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "uclo2gacol1rec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static BaseResponse updateCloudGameRecord(String str, int i, String str2, String str3) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateCloudGameRecord(str, i, str2, str3).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "uclo2garec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppRecordUpdateResponse updateMiniAppRecord(String str, int i, String str2, int i2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMiniAppRecord(str, i, str2, i2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "umiapprec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static LandingPageMiniAppListResponse getLandingPageSearchMiniAppList(String str, int i, int i2, int i3, int i4) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getLandingPageSearchMiniAppList(str, i, i2, i3, i4, 1).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "glanpagseamiappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static LandingPageMiniAppListResponse getLandingPageMiniAppList(int i, int i2, int i3, int i4, int i5, int i6) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getLandingPageMiniAppList(i, i2, i3, i4, i5, i6).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "glanpagmiappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static LandingPageMiniAppListResponse getLandingPageSearchMiniAppList(String str, int i, int i2, int i3, int i4, int i5) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT_MINI_APP.create(RealApi.class)).getLandingPageSearchMiniAppList(str, i, i2, i3, i4, i5).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.mic", "glanpagseamiappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }
}

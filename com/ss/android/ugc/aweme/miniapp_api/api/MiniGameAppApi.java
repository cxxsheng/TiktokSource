package com.ss.android.ugc.aweme.miniapp_api.api;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.miniapp_api.model.CollectedMicroAppListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.CollectedMicroAppStatusResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.GidVideoResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppFollowRelation;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppListResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MiniAppUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_api.model.MpBaseResponse;
import java.util.concurrent.ExecutionException;

/* loaded from: classes36.dex */
public class MiniGameAppApi {
    public static final IRetrofit RETROFIT = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com");

    public interface RealApi {
        @GET
        ListenableFuture<String> executeGet(int i, @Url String str);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/collect/list/")
        ListenableFuture<CollectedMicroAppListResponse> getCollectMicroAppList(@Query("cursor") int i, @Query("count") int i2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/follow/relation/")
        ListenableFuture<MicroAppFollowRelation> getFollowRelation(@Query("from_user_token") String str, @Query("to_user_id") long j);

        @GET("https://gate.snssdk.com/developer/api/get_gid/")
        ListenableFuture<GidVideoResponse> getGid(@Query("alias_id") String str);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/recommend/list/")
        ListenableFuture<CollectedMicroAppListResponse> getHotRecommendMicroAppList(@Query("cursor") int i, @Query("count") int i2, @Query("from_source") int i3);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/record/list/")
        ListenableFuture<MicroAppListResponse> getMicroAppList(@Query("page") int i, @Query("page_size") int i2, @Query("list_type") int i3);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/aweme/")
        ListenableFuture<String> getVideoList(@Query("micro_app_id") String str, @Query("hashtag_name") String str2, @Query("count") long j, @Query("cursor") long j2);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/mutual/follow/")
        ListenableFuture<MpBaseResponse> mutualFollowUser(@Query("from_user_id") long j, @Query("to_user_id") long j2, @Query("sec_from_user_id") String str);

        @POST("https://aweme.snssdk.com/aweme/v1/microapp/collect/update/")
        ListenableFuture<CollectedMicroAppStatusResponse> updateCollectedMicroAppStatus(@Query("micro_app_id") String str, @Query("action") int i);

        @GET("https://aweme.snssdk.com/aweme/v1/microapp/record/update/")
        ListenableFuture<MiniAppUpdateResponse> updateMicroRecord(@Query("schema") String str);
    }

    public static GidVideoResponse getVideoGid(String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getGid(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "gvigid", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MiniAppUpdateResponse updateMicroAppRecord(String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateMicroRecord(str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "umicapprec", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String executeGet(int i, String str) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).executeGet(i, str).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "exeg", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static CollectedMicroAppListResponse getCollectedMicroAppList(int i, int i2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getCollectMicroAppList(i, i2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "gcol6micappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MicroAppFollowRelation getFollowRelation(String str, long j) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getFollowRelation(str, j).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "gfolrel1", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MpBaseResponse mutualFollowUser(long j, long j2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).mutualFollowUser(j, j2, "").get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "mut2folus", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static CollectedMicroAppStatusResponse updateCollectedMicroAppStatus(String str, int i) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).updateCollectedMicroAppStatus(str, i).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "ucol6micappsta", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static CollectedMicroAppListResponse getHotRecommendMicroAppList(int i, int i2, int i3) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getHotRecommendMicroAppList(i, i2, i3).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "ghotrec2micappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static MicroAppListResponse getMicroAppList(int i, int i2, int i3) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getMicroAppList(i, i2, i3).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "gmicappli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }

    public static String getVideoList(String str, String str2, long j, long j2) throws ExecutionException {
        try {
            return ((RealApi) RETROFIT.create(RealApi.class)).getVideoList(str, str2, j, j2).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.api.min10", "gvili", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw e;
        }
    }
}

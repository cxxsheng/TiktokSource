package com.ss.android.ugc.aweme.feed.api;

import X.C209700ke;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import retrofit2.http.Header;

/* loaded from: classes44.dex */
public final class AwemeStatsApi {
    public static final AwemeStatsService LIZ = (AwemeStatsService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(AwemeStatsService.class);

    /* loaded from: classes40.dex */
    public interface AwemeStatsService {
        @FormUrlEncoded
        @POST("/aweme/v1/im/share_feed/stats/")
        ListenableFuture<BaseResponse> awemeExposureStatsReport(@Field("item_id") String str, @Field("from_uid") long j, @Field("view_state") Integer num);

        @FormUrlEncoded
        @POST("/aweme/v1/familiar/video/stats/")
        ListenableFuture<BaseResponse> awemeFamiliarStatsReport(@Field("item_id") String str, @Field("author_id") String str2, @Field("follow_status") Integer num, @Field("follower_status") Integer num2, @Field("is_dormer") Integer num3, @Field(Scene.SCENE_SERVICE) String str3);

        @FormUrlEncoded
        @POST("/aweme/v1/fast/stats/")
        ListenableFuture<BaseResponse> awemeFastStatsReport(@Field("item_id") String str, @Field("tab_type") int i, @Field("aweme_type") int i2, @Field("origin_item_id") String str2);

        @FormUrlEncoded
        @POST("/aweme/v1/aweme/stats/")
        ListenableFuture<AwemeStatsResponse> awemeStatsReport(@Header("x-tt-request-tag") String str, @FieldMap Map<String, String> map);

        @FormUrlEncoded
        @POST("/aweme/v1/aweme/stats/")
        ListenableFuture<AwemeStatsResponse> awemeStatsReport(@FieldMap Map<String, String> map);
    }

    public static void LIZIZ(String str) {
        try {
            LIZLLL(LIZ.awemeFamiliarStatsReport(str, null, null, null, null, "familiar_feed"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.awe23", "awfamsta10r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(final ListenableFuture<?> listenableFuture) throws ExecutionException, InterruptedException {
        if (!ThreadUtils.isMainThread()) {
            listenableFuture.get();
            return;
        }
        boolean z = C209700ke.LIZ;
        if (!C209700ke.LIZ) {
            listenableFuture.get();
        } else {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0Fwp
                @Override // java.lang.Runnable
                public final void run() throws ExecutionException, InterruptedException {
                    try {
                        listenableFuture.get();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.awe23", "lam88req9", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x047f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C2266311DgQ r9, com.ss.android.ugc.quota.IBDNetworkTagContextProvider r10) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.api.AwemeStatsApi.LIZJ(X.1DgQ, com.ss.android.ugc.quota.IBDNetworkTagContextProvider):void");
    }

    public static void LIZ(Integer num, Integer num2, Integer num3, String str, String str2) {
        try {
            LIZLLL(LIZ.awemeFamiliarStatsReport(str, str2, num, num2, num3, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.awe23", "awfamsta10r", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

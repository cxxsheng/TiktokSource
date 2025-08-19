package com.ss.android.ugc.campaign.coin.manager;

import X.C01O5;
import X.C1033403uD;
import X.C1102710eh0;
import X.C2121608Ct;
import X.C416601cv;
import X.C779460Ub7;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public final class Server {
    public static final CoinApi LIZ;

    public interface CoinApi {
        @POST("/aweme/ughun/incentive/video_task_close_permanent/")
        ListenableFuture<C1033403uD> closeForever(@Query("pendant_id") String str, @Query("can_del") int i);

        @POST("/aweme/ughun/incentive/close_gold_pendant/")
        Observable<C2121608Ct> closeGoldPendant(@Query("enter_from") String str, @Query("close_days") int i);

        @GET("/aweme/ughun/incentive/feed_bar_info/")
        ListenableFuture<C1102710eh0> getBottomBarInfo(@Query("task_id") String str);

        @POST("/aweme/ughun/incentive/pendant_close/")
        ListenableFuture<C416601cv> getCloseBubble(@Query("pendant_id") String str, @Query("can_del") int i, @Query("reopen_bubble_showed") int i2);

        @GET("/aweme/ughun/incentive/cold_start_resource/")
        ListenableFuture<CoinShareTaskResponse> getShareTask(@Header("x-tt-request-tag") String str, @Query("client_storage") C779460Ub7 c779460Ub7, @Query(Scene.SCENE_SERVICE) String str2, @Query("batch_id") String str3, @Query("total_not_incentive_share") Integer num, @Query("ignore_incentive_share_days") Integer num2, @Query("widget_info") String str4, @Query("manual_search_excitation") Integer num3, @Query("search_gold_refactor") Integer num4, @Query("is_auto") String str5);

        @GET("/aweme/ughun/incentive/video_task_info/")
        ListenableFuture<C1033403uD> getTask(@Header("x-tt-request-tag") String str, @Query("req_from") String str2, @Query("launch_method") String str3, @Query("watch_video_sign_in_timestamp") String str4, @Query("coin_pendant_is_fold") String str5, @Query("open_gold_pendant") Boolean bool);

        @GET("/aweme/ughun/incentive/pickup_task_detail_panel/")
        ListenableFuture<C1102710eh0> getTaskDetailPanel(@Query("task_id") String str, @Query("item_id") String str2, @Query(Scene.SCENE_SERVICE) String str3);

        @POST("/aweme/ughun/incentive/feed_snack_bar/show")
        Observable<C01O5> reportSnackBarShow(@Query("snack_bar_freq_id") String str);

        @POST("/aweme/ughun/incentive/task_done/")
        ListenableFuture<C1033403uD> uploadTask(@Query("req_from") String str, @Query("token") String str2, @Query("f_version") String str3, @Query("done_task_cross_days") String str4, @Query("launch_method") String str5, @Query("coin_pendant_is_fold") String str6);

        @POST("/aweme/ughun/incentive/video_progress/")
        ListenableFuture<C1033403uD> videoProgress(@Query("total_time") int i, @Query("current_time") int i2, @Query("token") String str, @Query("force_refresh") int i3);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(CoinApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (CoinApi) objCreate;
    }
}

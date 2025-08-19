package com.ss.android.ugc.campaign.coin.manager;

import X.C01O6;
import X.C01O7;
import X.C01O8;
import X.C1033403uD;
import X.C1035603uZ;
import X.C1036803ul;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.scene.Scene;
import com.ss.android.constants.CommonConstants;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes12.dex */
public final class CoinRemoteServer {
    public static final ICoinApi LIZ = (ICoinApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ICoinApi.class);

    public interface ICoinApi {
        @POST("/aweme/ughun/incentive/pendant_activate/")
        Observable<C1035603uZ> activatePendant(@Query("req_from") String str);

        @POST("/aweme/ughun/incentive/exit_f_user/")
        Observable<C01O8> crowdTaskExit(@Header("x-tt-request-tag") String str);

        @POST("/aweme/ughun/incentive/pendant_degrade/")
        Observable<C01O7> crowdToRedCoin(@Header("x-tt-request-tag") String str);

        @POST("{path}")
        Observable<C1033403uD> doneCountTask(@Path(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("req_from") String str2, @Query("token") String str3);

        @GET("/aweme/ughun/incentive/feed/guide/")
        Observable<C1036803ul> finishGuideTask(@Query(Scene.SCENE_SERVICE) String str);

        @GET("/aweme/ughun/incentive/delay_task_info/")
        Observable<Object> getTaskRemindInfo(@Query("task_key") String str);

        @POST("/aweme/ughun/incentive/pendant_guide_show/")
        Observable<C01O6> notifyPendantGuideShow(@Query("guide_name") String str, @Query("trigger_guide_type") String str2);
    }

    public static Observable LIZ(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        Observable<C1035603uZ> observableObserveOn = LIZ.activatePendant(reqFrom).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Observable LIZIZ(String token, String reqFrom) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "/aweme/ughun/incentive/count_task_done/";
        }
        Observable<C1033403uD> observableObserveOn = LIZ.doneCountTask((String) callScope.getCallResult().value, reqFrom, token).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}

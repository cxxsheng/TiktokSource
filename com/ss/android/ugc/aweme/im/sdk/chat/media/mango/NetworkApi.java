package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C407310FrK;
import X.C504800JkB;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface NetworkApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/im/effect/task_process")
    Observable<IMAigcTaskResponse> imAiTaskReport(@Body C504800JkB c504800JkB);

    @POST("/aweme/v1/im_communication/aggregation_info/query")
    Observable<ImSocialAgragationResponseInfo> queryAggregationInfo(@Body C407310FrK c407310FrK);

    @GET("/aweme/v1/im/effect/panel/query")
    Observable<ImEffectPanelResponse> queryList();

    @GET("/aweme/v1/im_communication/effect_game/list")
    Observable<EffectGameResponse> queryRecommendEffectList(@Query("category") String str, @Query("sdk_version") String str2, @Query("page_show_count") long j);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(242));
        public static final Lazy<NetworkApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(243));

        public static NetworkApi LIZ() {
            NetworkApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}

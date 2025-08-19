package com.ss.android.ugc.aweme.ml.video.channel.network.api;

import X.C020E;
import X.C08E3;
import X.C1259950imc;
import X.C20292914Ls;
import X.C21331418Td;
import X.C997103oM;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPreloadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelBannerCardsBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.interceptor.AdFeedAwemeReceiveProcessInterceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.interceptor.MLResponseHeaderInterceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.interceptor.ThreadPriorityAdjustInterceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.interceptor.UgFeatureIndexInterceptor;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLChanEntranceStrategyResponse;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLTopEntranceResponse;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes42.dex */
public interface MLVideoChannelApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/douyin/select/diamond/config/")
    Call<MLTopEntranceResponse> getChannelTopEntranceData(@QueryMap Map<String, String> map);

    @GET("/mid_chan/feed/banner/")
    Call<MLChannelBannerCardsBean> getMediumBannerData(@Query("banner_num_type") Integer num);

    @POST("/aweme/v2/medium/channel/feed/")
    @Priority(3)
    Call<MLViewChannelResponse> getMediumFeed(@QueryMap Map<String, String> map, @Body Map<String, String> map2);

    @POST("/aweme/v2/medium/channel/feed/")
    @Priority(3)
    Call<MLViewChannelResponse> getMediumFeedPPE(@Header("X-TT-ENV") String str, @Header("X-USE-PPE") String str2, @QueryMap Map<String, String> map, @Body Map<String, String> map2);

    @POST("/aweme/v2/medium/channel/light/feed/")
    @Priority(3)
    Call<MLViewChannelResponse> getMediumLightFeed(@QueryMap Map<String, String> map, @Body Map<String, String> map2);

    @GET("/yumme/v2/diversion/related_video_v3/")
    @Priority(3)
    Call<C020E> getMediumRelatedVideo(@Query("channel_id") int i, @Query("re_fresh_type") int i2, @Query("a_item_id_list") String str, @Query("insert_items") String str2, @Query("container_type") int i3, @Query("author_id") long j);

    @POST("/aweme/v2/medium/channel/feed/")
    @Priority(3)
    Call<TypedInput> getTheFirstMediumFeed(@QueryMap Map<String, String> map, @Body Map<String, String> map2);

    @POST("/aweme/v2/medium/channel/light/feed/")
    @Priority(3)
    Call<TypedInput> getTheFirstMediumLightFeed(@QueryMap Map<String, String> map, @Body Map<String, String> map2);

    @GET("/aweme/v2/mid_chan/entrance/strategy/")
    Call<MLChanEntranceStrategyResponse> requestEntranceStrategy(@QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/aweme/v2/video/safety/check/")
    Call<C08E3> requestVideoSafetyCheck(@Header("x-tt-request-tag") String str, @Field("item_ids") String str2, @Field("refer_string") String str3);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C20292914Ls LIZIZ;
        public static final MLVideoChannelApi LIZJ;
        public static boolean LIZLLL;
        public static boolean LJ;

        public static void LIZ() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new MLVideoChannelApi$Companion$loadChannelBannerData$1(null), 3, null);
        }

        /* JADX WARN: Type inference failed for: r0v15, types: [T, kotlin.Unit] */
        static {
            C20292914Ls c20292914Ls = new C20292914Ls();
            LIZIZ = c20292914Ls;
            IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new ThreadPriorityAdjustInterceptor());
            FastLoaderManager.INSTANCE.getClass();
            IBuilder iBuilderAddInterceptor2 = iBuilderAddInterceptor.addInterceptor(FastLoaderManager.LIZ(c20292914Ls)).addInterceptor(new MLResponseHeaderInterceptor()).addInterceptor(new UgFeatureIndexInterceptor()).addInterceptor(new AdFeedAwemeReceiveProcessInterceptor());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C21331418Td.LIZIZ("MLVideoChannelApi addInterceptor");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            LIZJ = (MLVideoChannelApi) iBuilderAddInterceptor2.build().create(MLVideoChannelApi.class);
            LJ = true;
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
        public static void LIZIZ(boolean z) {
            if (!MLChannelPreloadOpt.LIZ().LIZ()) {
                C1259950imc c1259950imc = C997103oM.LIZ;
                if (c1259950imc.LJ && c1259950imc.LJIIIZ("feed_boot_to_feed_request")) {
                    c1259950imc.LJI("feed_boot_to_feed_request", true);
                    return;
                }
                return;
            }
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId != null && strTryGetDeviceId.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MLVideoChannelApi, canPreload:");
                sb.append(z);
                sb.append(", didIsNull:");
                sb.append(false);
                sb.append(", did:");
                sb.append(strTryGetDeviceId);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                if (!z || !LJ) {
                    return;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    PreloadRepository.LIZ.getClass();
                    PreloadRepository.LIZJ(z);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                LJ = false;
            }
        }
    }
}

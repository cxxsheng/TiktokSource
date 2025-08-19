package com.ss.android.ugc.aweme.playlet.api;

import X.C08E7;
import X.C1292890jdk;
import X.C161200cp;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.entertainment.mob.network.MobNetworkInterceptor;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface PlayletDetailApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/series/aweme/prepare/")
    Observable<C08E7> checkPlayletAvailable(@Query("series_id") String str, @Query("source") String str2);

    @GET("/aweme/v1/series/detail/")
    Observable<PlayletInfo> getPlayletInfo(@Query("series_id") String str);

    @GET("/aweme/v1/series/detail/")
    Observable<PlayletInfo> getPlayletInfo(@Query("series_id") String str, @Query("source") String str2, @Query("need_cover_color") int i, @Query("campaign_ad_param") CampaignAdExtra campaignAdExtra, @Query("advertise_param") String str3);

    @GET("/aweme/v1/series/aweme/")
    Observable<PlayletList> getPlayletListAweme(@Query("series_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pull_type") int i2, @Query(Scene.SCENE_SERVICE) String str2, @Query("source") String str3, @Query("disable_insert_ad") int i3, @Query("pre_current_episode") long j2, @Query("is_related_bar") int i4, @Query("hit_strategy_type") String str4, @Query("need_history") int i5, @Query("campaign_ad_param") CampaignAdExtra campaignAdExtra, @Query("continue_broadcast_episode") long j3, @Query("is_free_watch_btn") int i6, @Query("has_show_free_watch_btn") int i7, @Query("pre_current_item_id") String str5, @Query("related_item_tag") Integer num, @Query("recommend_info") String str6, @Query("advertise_param") String str7, @Query("schema_params") String str8, @Query("pre_series_aweme_index") Long l, @Query("pre_series_material_type") Integer num2, @Query("enter_type") Integer num3);

    @GET("/aweme/v1/series/select/panel/")
    Observable<PlayletList> getSelectionPanleListAweme(@Query("series_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pull_type") int i2, @Query(Scene.SCENE_SERVICE) String str2, @Query("source") String str3, @Query("disable_insert_ad") int i3, @Query("pre_current_episode") long j2, @Query("is_related_bar") int i4);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PlayletDetailApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(703));

        public static PlayletDetailApi LIZ(Companion companion) {
            companion.getClass();
            if (PlayletPerfExp.LIZ().LJ()) {
                return LIZIZ.getValue();
            }
            return LIZIZ(false);
        }

        public static PlayletDetailApi LIZIZ(boolean z) {
            IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ);
            if (C161200cp.LIZ) {
                C1292890jdk c1292890jdk = new C1292890jdk(null);
                c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(5000, 0, 2, null, 10));
                iBuilderCreateBuilder.setCommonExtraInfo(c1292890jdk);
            }
            iBuilderCreateBuilder.addInterceptor(new MobNetworkInterceptor());
            if (z) {
                iBuilderCreateBuilder.addInterceptor(SeriesRequestRetryInterceptor.a);
            }
            Object objCreate = iBuilderCreateBuilder.build().create(PlayletDetailApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (PlayletDetailApi) objCreate;
        }
    }
}

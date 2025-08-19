package com.ss.android.ugc.aweme.mix.api;

import X.C1292890jdk;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserResponse;
import com.ss.android.ugc.aweme.mix.model.MixInfo;
import com.ss.android.ugc.aweme.mix.model.MixItemMoveResponse;
import com.ss.android.ugc.aweme.mix.model.MixList;
import com.ss.android.ugc.aweme.mix.model.MixListCollectionResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes38.dex */
public interface MixDetailApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/mix/item/move/")
    Observable<MixItemMoveResponse> addOrMoveMix(@Query("item_id") String str, @Query("target_mix_id") String str2, @Query("operate_type") int i);

    @POST("/web/api/mix/inapp/destroy")
    Observable<Object> deleteMix(@Query("mix_id") String str);

    @GET("/aweme/v1/mix/listcollection/")
    Observable<MixListCollectionResponse> getFavoriteMixCollection(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("mix_ids") String str3);

    @GET("/aweme/v1/mix/aweme/")
    Observable<MixList> getFavoriteMixListAweme(@Query("mix_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pull_type") int i2, @Query("skip_local_cache") boolean z, @Query("req_from") String str2);

    @POST("/aweme/v1/mix/collect/user/")
    Observable<MixCollectedUserResponse> getMixCollectedUserList(@Query("type") int i, @Query("retry_count") int i2, @Query("notice_id") String str, @Body RequestBody requestBody);

    @GET("/aweme/v1/mix/detail/")
    Observable<MixInfo> getMixInfo(@Query("mix_id") String str, @Query("skip_local_cache") boolean z, @Query("req_from") String str2);

    @GET("/aweme/v1/mix/aweme/")
    Observable<MixList> getMixListAweme(@Query("mix_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pull_type") int i2, @Query("skip_local_cache") boolean z, @Query("req_from") String str2);

    @GET("/aweme/v1/mix/list/")
    Observable<MixListCollectionResponse> getMixListCollection(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("show_live_replay_strategy") int i2);

    @GET("/aweme/v1/mix/list/")
    Observable<MixListCollectionResponse> getMixListCollectionInPost(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i, @Query("cursor") long j, @Query("show_live_replay_strategy") int i2, @Query("list_scene") int i3, @Query("cur_mix_id") String str3, @Query("skip_local_cache") boolean z, @Query("req_from") String str4);

    @GET("/aweme/v1/mix/detail/")
    Object getSuspendMixInfo(@Query("mix_id") String str, @Query("skip_local_cache") boolean z, @Query("req_from") String str2, Continuation<? super MixInfo> continuation);

    @GET("/aweme/v1/mix/aweme/")
    Object getSuspendMixListAweme(@Query("mix_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pull_type") int i2, @Query("skip_local_cache") boolean z, @Query("req_from") String str2, Continuation<? super MixList> continuation);

    /* loaded from: classes22.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C1292890jdk> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(391));

        public static MixDetailApi LIZ() {
            IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ);
            iBuilderCreateBuilder.setCommonExtraInfo(LIZIZ.getValue());
            Object objCreate = iBuilderCreateBuilder.build().create(MixDetailApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (MixDetailApi) objCreate;
        }
    }
}

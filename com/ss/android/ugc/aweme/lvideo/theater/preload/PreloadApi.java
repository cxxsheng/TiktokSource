package com.ss.android.ugc.aweme.lvideo.theater.preload;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public final class PreloadApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(740));

    public interface Api {
        @GET("/aweme/v1/long/video/entity")
        Observable<BlockListResp> preloadEntity(@Query("entity_id") String str, @Query("id_type") int i, @Query("count") int i2, @Query("offset") int i3, @Query("theater_from") Integer num, @Query(Scene.SCENE_SERVICE) String str2);

        @GET("/aweme/v1/long/video/feed")
        Observable<RecommendResp> preloadRecommend(@Query("loop") int i, @Query("source") int i2);
    }
}

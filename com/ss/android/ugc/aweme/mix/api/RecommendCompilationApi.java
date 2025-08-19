package com.ss.android.ugc.aweme.mix.api;

import X.C1490090olo;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public interface RecommendCompilationApi {
    public static final C1490090olo LIZ = C1490090olo.LIZ;

    @GET("/aweme/v1/mix/more/recommend/")
    Observable<RecommendMixList> getRecommendCompilation(@Query("user_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("pre_mix_id") String str2, @Query("recommend_type") Integer num, @Query("cur_mix_id") String str3, @Query("cur_item_id") String str4, @Query(Scene.SCENE_SERVICE) int i2);
}

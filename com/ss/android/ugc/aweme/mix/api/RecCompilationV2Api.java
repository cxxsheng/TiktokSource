package com.ss.android.ugc.aweme.mix.api;

import X.C1490080oln;
import X.C439401gb;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes26.dex */
public interface RecCompilationV2Api {
    public static final C1490080oln LIZ = C1490080oln.LIZ;

    @GET("/aweme/v1/mix/recommend/")
    Observable<C439401gb> getRecommendCompilation(@Query("author_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("aweme_count") int i2, @Query("cur_mix_id") String str2, @Query("cur_item_id") String str3, @Query(Scene.SCENE_SERVICE) int i3);
}

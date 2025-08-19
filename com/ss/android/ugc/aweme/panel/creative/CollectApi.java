package com.ss.android.ugc.aweme.panel.creative;

import X.C0G2W;
import X.C423120Gbj;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface CollectApi {
    public static final C0G2W LIZ = C0G2W.LIZ;

    @POST("/aweme/v1/ulike/collect/template/")
    Observable<C423120Gbj> collectTemplate(@Query("template_id") long j, @Query("template_type") int i, @Query("operate_type") int i2);

    @GET("/aweme/v1/music/collect/")
    Observable<BaseResponse> musicCollectV1(@Query("music_id") String str, @Query("action") int i, @Query("aweme_id") String str2, @Query(Scene.SCENE_SERVICE) int i2);
}

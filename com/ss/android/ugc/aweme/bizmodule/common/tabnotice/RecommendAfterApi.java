package com.ss.android.ugc.aweme.bizmodule.common.tabnotice;

import X.C411400Fxv;
import X.C411650FyK;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class RecommendAfterApi {
    public static final List<Interceptor> LIZ;

    public interface IRecommendInsertRetrofitApi {
        @POST("/aweme/v1/life/mall/feed/insert")
        Call<TabNoticeResponse> requestRecommendInsert(@Query(Scene.SCENE_SERVICE) String str, @Query("scene_type") int i, @Query("location_permission") int i2, @Body Map<String, Object> map);
    }

    static {
        new C411400Fxv();
        LIZ = new ArrayList(C411650FyK.LIZ());
    }
}

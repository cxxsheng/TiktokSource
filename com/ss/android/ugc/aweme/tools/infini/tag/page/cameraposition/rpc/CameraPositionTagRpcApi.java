package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionRecommend;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionSearch;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class CameraPositionTagRpcApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(719));

    public interface Api {
        @GET("/aweme/v1/shoot_position/recommend/")
        Single<ShootPositionRecommend.ShootPositionRecommendResponse> getRecommendCameraTagList(@Query("image_uri") String str, @Query("source_type") int i, @Query("enable_location_auth") boolean z);

        @GET("/aweme/v1/shoot_position/search/")
        Single<ShootPositionSearch.ShootPositionSearchResponse> getSearchCameraTagList(@Query("query") String str, @Query("cursor") long j, @Query("count") int i, @Query("enable_location_auth") boolean z);
    }
}

package com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class NearbyGuideApi {
    public static final Lazy<RetrofitApi> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(137));

    /* loaded from: classes17.dex */
    public interface RetrofitApi {
        @GET("/aweme/v1/nearby/guide/")
        Observable<NearbyGuideResponse> fetchNearbyGuide(@Query("location_permission") int i, @Query("city_code") String str, @Query("roam_city_name") String str2, @Query("nearby_tab_name") String str3, @Query("nearby_request_mode") int i2, @Query("groupon_roam_city_name") String str4, @Query("groupon_city_code") String str5, @Query("has_groupon_tab") boolean z, @Query("groupon_reach_migrate_cold_launch_use_frame") boolean z2, @Query("reach_migrate_version_flag") Integer num);
    }
}

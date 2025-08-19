package com.ss.android.ugc.aweme.features;

import X.C526200Kdb;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes.dex */
public interface VideoFeaturesRequestApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<VideoFeaturesRequestApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(226));
    }

    @GET("/aweme/v1/recommend/vid/features/")
    Observable<C526200Kdb> getVidFeatures(@Query("item_id") Long l, @Query("vid") String str);
}

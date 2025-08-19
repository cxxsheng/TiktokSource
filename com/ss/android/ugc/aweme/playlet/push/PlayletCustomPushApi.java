package com.ss.android.ugc.aweme.playlet.push;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes36.dex */
public interface PlayletCustomPushApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PlayletCustomPushApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(783));
    }

    @GET("/aweme/v1/series/push/")
    Observable<PletletPushResponse> getPlayletPushInfo(@Query("series_id") String str, @Query("item_id") String str2);
}

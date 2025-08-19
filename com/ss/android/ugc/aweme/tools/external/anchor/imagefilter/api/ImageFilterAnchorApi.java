package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface ImageFilterAnchorApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ImageFilterAnchorApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(640));
    }

    @GET("/aweme/v1/image/filter/detail/")
    Observable<ImageFilterAnchorDetailPageResponse> requestImageFilterAnchorDetailPageInfo(@Query("filter_id") String str);
}

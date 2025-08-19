package com.ss.android.ugc.aweme.teen.discovery.api;

import com.bytedance.retrofit2.http.GET;
import com.ss.android.ugc.aweme.teen.discovery.model.RecentWatchResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class RecentWatchApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(574));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(575));

    public interface IRecentWatchApi {
        @GET("/aweme/v1/minor/album/recent/")
        Observable<RecentWatchResponse> getRecentWatch();
    }
}

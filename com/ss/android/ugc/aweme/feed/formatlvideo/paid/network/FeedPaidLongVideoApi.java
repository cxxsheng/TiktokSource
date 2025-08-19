package com.ss.android.ugc.aweme.feed.formatlvideo.paid.network;

import X.C095D;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface FeedPaidLongVideoApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FeedPaidLongVideoApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(376));
    }

    @GET("/aweme/v1/long/video/feed/done")
    Single<C095D> getPayLVideoPlayDone(@Query("album_id") String str);
}

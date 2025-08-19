package com.ss.android.ugc.aweme.ml.video.network;

import X.C952780anB;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public interface EpisodeMetaApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<EpisodeMetaApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(564));
    }

    @GET("/aweme/v1/long/video/episode_meta")
    Single<C952780anB> getEpisodeMeta(@Query("album_id") String str, @Query("episode_id") String str2);
}

package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface NewMusicDiscoveryApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<NewMusicDiscoveryApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(71));
    }

    @GET("/aweme/v1/music/pick/v2/")
    Object getNewMusicDiscoveryList(@Query("collection_cursor") String str, @Query("collection_count") Integer num, @Query("luna_playlist_id") String str2, @Query("need_banner") Boolean bool, Continuation<? super MusicPickV2Response> continuation);
}

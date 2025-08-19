package com.ss.android.ugc.aweme.listen.v2.datasource;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public interface ListenListFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ListenListFeedApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(434));
    }

    @GET("/aweme/v1/listen/video/content/")
    @Priority(3)
    Call<FeedItemList> getListenFeedList(@Query(Scene.SCENE_SERVICE) String str, @Query("offset") int i, @Query("count") int i2);
}

package com.ss.android.ugc.aweme.listen.v2.datasource;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public interface CollectUnFinishFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CollectUnFinishFeedApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(425));
    }

    @GET("/aweme/v1/listen_video/collect_unfinished/")
    @Priority(3)
    Call<FeedItemList> getCollectUnFinishFeedList(@Query("cursor") long j, @Query("user_id") String str, @Query("sec_user_id") String str2, @Query("count") int i);
}

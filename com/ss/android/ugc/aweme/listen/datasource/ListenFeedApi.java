package com.ss.android.ugc.aweme.listen.datasource;

import X.C1231110i26;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public interface ListenFeedApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ListenFeedApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(422));
    }

    @POST("/aweme/v2/medium/listen_channel/feed/")
    @Priority(3)
    Call<FeedItemList> getMidRecommendFeedList(@Body C1231110i26 c1231110i26);

    @GET("/aweme/v1/listen/feed/")
    @Priority(3)
    Call<FeedItemList> getRecommendFeedList(@Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i, @Query("listen_entrance") String str, @Query("type") int i2, @Query("enter_from_listen_gid") String str2, @Query("is_background_mode") boolean z, @Query("listen_mode") int i3, @Query("from_scene") String str3, @Query("search_id") String str4, @Query("search_result_id") String str5, @Query("search_keyword") String str6);
}

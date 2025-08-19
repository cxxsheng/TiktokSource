package com.ss.android.ugc.aweme.profile.tab.api;

import X.C0G0N;
import X.C2262601DaR;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes6.dex */
public final class PostAwemeRepo {
    public final TabApi LIZ;
    public final Lazy LIZIZ;

    /* loaded from: classes44.dex */
    public interface TabApi {
        @FormUrlEncoded
        @POST("/aweme/v1/post/clear_notice/")
        Observable<BaseResponse> clearPostNotice(@Field("item_list") String str);

        @GET("/aweme/v1/aweme/listcollection/")
        Deferred<FeedItemList> fetchCollectionList(@MaxLength int i, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/aweme/favorite/")
        Deferred<FeedItemList> fetchFavoriteList(@MaxLength int i, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/filter/post/")
        Deferred<FeedItemList> fetchFilterPublicList(@MaxLength int i, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/aweme/post/")
        Deferred<FeedItemList> fetchPublicList(@MaxLength int i, @QueryMap Map<String, String> map);

        @GET("/aweme/v1/aweme/post/")
        Object fetchPublicListInCoroutine(@QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);

        @GET("/aweme/v1/aweme/weak/post/")
        Observable<WeakPostAwemeList> fetchWeakPostList(@QueryMap Map<String, String> map);

        @GET("/aweme/v1/locate/post/")
        Deferred<FeedItemList> locatePost(@MaxLength int i, @QueryMap Map<String, String> map);
    }

    public PostAwemeRepo() {
        Object objCreate = C0G0N.LIZIZ.create(TabApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (TabApi) objCreate;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(385));
    }

    public final Flow LIZ(C2262601DaR c2262601DaR) {
        return FlowKt.flowOn(FlowKt.flow(new PostAwemeRepo$fetchAwemePostList$2(c2262601DaR, this, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public final Flow LIZIZ(Map map) {
        return FlowKt.flowOn(FlowKt.flow(new PostAwemeRepo$fetchLocatePosts$2(this, map, null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }
}

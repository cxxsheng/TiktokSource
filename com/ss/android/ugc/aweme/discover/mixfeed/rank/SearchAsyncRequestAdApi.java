package com.ss.android.ugc.aweme.discover.mixfeed.rank;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAsyncRequestAdApi {
    public static final IAsyncRequestApi LIZ;

    public interface IAsyncRequestApi {
        @GET("/api/ad/v1/async/aweme_search/")
        ListenableFuture<SearchMixFeedList> getAsyncAd(@Query("recent_items") String str, @Query("sati_param_for_pitaya") String str2, @Query("search_id") String str3, @Query("keyword") String str4, @Query("rit") String str5);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        StringBuilderCache.release(sb);
        Object objCreate = SearchApi.LJI().create(IAsyncRequestApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IAsyncRequestApi) objCreate;
    }
}

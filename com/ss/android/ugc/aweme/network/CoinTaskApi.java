package com.ss.android.ugc.aweme.network;

import X.C1104540ejx;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.ss.android.ugc.aweme.discover.model.SearchTaskDataResult;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchManualExcitation;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CoinTaskApi {
    public static final CoinTaskApi INSTANCE = new CoinTaskApi();
    public static final ISearchTaskApi LIZ;

    public interface ISearchTaskApi {
        @GET
        Task<SearchTaskDataResult> getSearchTaskCommonPrefetch(@Url String str, @QueryMap(encode = true) Map<String, Object> map, @Query("manual_search_excitation") Integer num, @Query("search_gold_refactor") Integer num2, @Query("from_prefetch") int i);

        @GET("/aweme/v1/search/middle_page_task/")
        Observable<SearchTaskDataResult> getSearchTaskInfo(@Query("manual_search_excitation") Integer num, @Query("search_gold_refactor") Integer num2);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(ISearchTaskApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (ISearchTaskApi) objCreate;
    }

    public final Observable<SearchTaskDataResult> getSearchTask() {
        Integer num;
        ISearchTaskApi iSearchTaskApi = LIZ;
        if (SearchManualExcitation.enable()) {
            num = 1;
        } else {
            num = null;
        }
        return iSearchTaskApi.getSearchTaskInfo(num, C1104540ejx.LIZIZ()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    public final Task<SearchTaskDataResult> getSearchTaskCommonPrefetch(String url, Map<String, ? extends Object> map) {
        Integer num;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(map, "map");
        ISearchTaskApi iSearchTaskApi = LIZ;
        if (SearchManualExcitation.enable()) {
            num = 1;
        } else {
            num = null;
        }
        return iSearchTaskApi.getSearchTaskCommonPrefetch(url, map, num, C1104540ejx.LIZIZ(), 1);
    }
}

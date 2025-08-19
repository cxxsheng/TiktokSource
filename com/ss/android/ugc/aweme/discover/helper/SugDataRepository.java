package com.ss.android.ugc.aweme.discover.helper;

import X.C1166410gLk;
import X.C1167070gMo;
import X.C1167080gMp;
import X.C1168140gOX;
import X.C1170830gSs;
import android.util.LruCache;
import bolts.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.discover.api.SearchSugApi;
import com.ss.android.ugc.aweme.discover.helper.SugDataRepository;
import com.ss.android.ugc.aweme.discover.model.CacheConfig;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SugDataRepository {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(172));
    public static boolean LIZIZ;

    public static LruCache LIZLLL() {
        return (LruCache) LIZ.getValue();
    }

    public static boolean LJ(SearchSugResponse searchSugResponse) {
        long endTime;
        CacheConfig cacheConfig;
        if (searchSugResponse != null && (cacheConfig = searchSugResponse.cacheConfig) != null) {
            endTime = cacheConfig.getEndTime();
        } else {
            endTime = Long.MIN_VALUE;
        }
        if (endTime < System.currentTimeMillis() / 1000) {
            return true;
        }
        return false;
    }

    public static C1167070gMo LIZ(final SearchSugRequest searchSugRequest, final SearchEnterParam enterParam, final C1166410gLk requestTaskWrapper, final int i) {
        CacheConfig cacheConfig;
        C1167070gMo c1167070gMo;
        CacheConfig cacheConfig2;
        Intrinsics.checkNotNullParameter(searchSugRequest, "searchSugRequest");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(requestTaskWrapper, "requestTaskWrapper");
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        final String curUserId = iAccountUserServiceUserService.getCurUserId();
        final String str = searchSugRequest.source;
        if (LIZIZ && C1168140gOX.LJIIJJI(enterParam) && iAccountUserServiceUserService.isLogin() && !Intrinsics.areEqual(curUserId, "0")) {
            LruCache lruCache = (LruCache) LIZLLL().get(curUserId);
            if (lruCache == null) {
                return LIZIZ(i, searchSugRequest, requestTaskWrapper, enterParam, curUserId, str);
            }
            SearchSugResponse searchSugResponse = (SearchSugResponse) lruCache.get(searchSugRequest.keyword);
            String tabType = null;
            if (searchSugResponse != null && (((cacheConfig = searchSugResponse.cacheConfig) == null || !cacheConfig.getCurrentSession() || ((cacheConfig2 = searchSugResponse.cacheConfig) != null && i == cacheConfig2.getSessionIdSugCache())) && !LJ(searchSugResponse))) {
                CacheConfig cacheConfig3 = searchSugResponse.cacheConfig;
                if (cacheConfig3 != null) {
                    tabType = cacheConfig3.getTabType();
                }
                if (Intrinsics.areEqual(tabType, str) && (c1167070gMo = new C1167070gMo(searchSugResponse)) != null) {
                    Task.callInBackground(new Callable() { // from class: X.0gMm
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            SearchSugRequest searchSugRequest2 = searchSugRequest;
                            SearchEnterParam searchEnterParam = enterParam;
                            String str2 = curUserId;
                            return SugDataRepository.LIZJ(i, searchSugRequest2, requestTaskWrapper, searchEnterParam, str2, str);
                        }
                    });
                    CacheConfig cacheConfig4 = c1167070gMo.LIZ.cacheConfig;
                    if (cacheConfig4 != null) {
                        cacheConfig4.setCacheDisplayed(true);
                    }
                    List<SearchSugEntity> listLJJLIIIJLJLI = c1167070gMo.LIZ.LJJLIIIJLJLI();
                    if (listLJJLIIIJLJLI != null) {
                        for (SearchSugEntity searchSugEntity : listLJJLIIIJLJLI) {
                            if (searchSugEntity != null) {
                                searchSugEntity.LJIIL(false);
                            }
                        }
                    }
                    return c1167070gMo;
                }
            }
            return LIZIZ(i, searchSugRequest, requestTaskWrapper, enterParam, curUserId, str);
        }
        return LIZIZ(i, searchSugRequest, requestTaskWrapper, enterParam, curUserId, str);
    }

    public static final C1167070gMo LIZIZ(int i, SearchSugRequest searchSugRequest, C1166410gLk c1166410gLk, SearchEnterParam searchEnterParam, String str, String str2) throws ExecutionException, InterruptedException, IllegalArgumentException {
        boolean zLJIIJJI;
        if (!C1167080gMp.LIZJ) {
            zLJIIJJI = false;
        } else if (Intrinsics.areEqual(C1167080gMp.LIZ.LIZLLL(), "all")) {
            zLJIIJJI = true;
        } else {
            zLJIIJJI = C1168140gOX.LJIIJJI(searchEnterParam);
        }
        if (zLJIIJJI) {
            String str3 = C1170830gSs.LIZ;
            C1170830gSs.LIZ(C1167080gMp.LIZ.LIZIZ(), "sug");
        }
        C1167070gMo c1167070gMoLIZJ = LIZJ(i, searchSugRequest, c1166410gLk, searchEnterParam, str, str2);
        if (zLJIIJJI) {
            C1170830gSs.LJ("sug");
        }
        return c1167070gMoLIZJ;
    }

    public static final C1167070gMo LIZJ(int i, SearchSugRequest sugRequest, C1166410gLk requestTaskWrapper, SearchEnterParam enterParam, String uid, String str) throws ExecutionException, InterruptedException {
        LruCache lruCache;
        int maxCount;
        Intrinsics.checkNotNull(uid);
        Intrinsics.checkNotNullParameter(sugRequest, "sugRequest");
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(requestTaskWrapper, "requestTaskWrapper");
        ListenableFuture<SearchSugResponse> listenableFutureLIZ = SearchSugApi.LIZ(sugRequest, enterParam);
        requestTaskWrapper.LIZIZ = listenableFutureLIZ;
        SearchSugResponse searchSugResponse = listenableFutureLIZ.get();
        Intrinsics.checkNotNullExpressionValue(searchSugResponse, "get(...)");
        SearchSugResponse searchSugResponse2 = searchSugResponse;
        CacheConfig cacheConfig = searchSugResponse2.cacheConfig;
        if (cacheConfig != null) {
            if (cacheConfig.getEnable()) {
                LIZIZ = true;
                Map mapSnapshot = LIZLLL().snapshot();
                Intrinsics.checkNotNull(mapSnapshot);
                Iterator it = mapSnapshot.entrySet().iterator();
                while (it.hasNext()) {
                    LruCache lruCache2 = (LruCache) ((Map.Entry) it.next()).getValue();
                    Map mapSnapshot2 = lruCache2.snapshot();
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(mapSnapshot2);
                    for (Map.Entry entry : mapSnapshot2.entrySet()) {
                        if (LJ((SearchSugResponse) entry.getValue())) {
                            Object key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            arrayList.add(key);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        lruCache2.remove(it2.next());
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry2 : mapSnapshot.entrySet()) {
                    if (((LruCache) entry2.getValue()).size() == 0) {
                        Object key2 = entry2.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                        arrayList2.add(key2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    LIZLLL().remove(it3.next());
                }
                CacheConfig cacheConfig2 = searchSugResponse2.cacheConfig;
                if (cacheConfig2 != null) {
                    cacheConfig2.setSessionIdSugCache(i);
                }
                CacheConfig cacheConfig3 = searchSugResponse2.cacheConfig;
                if (cacheConfig3 != null) {
                    cacheConfig3.setTabType(str);
                }
                if (AccountProxyService.userService().isLogin() && !Intrinsics.areEqual(uid, "0")) {
                    if (LIZLLL().get(uid) == null) {
                        LruCache lruCacheLIZLLL = LIZLLL();
                        CacheConfig cacheConfig4 = searchSugResponse2.cacheConfig;
                        if (cacheConfig4 != null) {
                            maxCount = cacheConfig4.getMaxCount();
                        } else {
                            maxCount = 10;
                        }
                        lruCacheLIZLLL.put(uid, new LruCache(maxCount));
                    }
                    String str2 = sugRequest.keyword;
                    if (str2 != null && (lruCache = (LruCache) LIZLLL().get(uid)) != null) {
                        lruCache.put(str2, searchSugResponse2);
                    }
                }
                return new C1167070gMo(searchSugResponse2);
            }
            LIZIZ = false;
        }
        return new C1167070gMo(searchSugResponse2);
    }
}

package com.ss.android.ugc.aweme.recuser.service;

import X.C19322810bv;
import X.C19326710cY;
import com.ss.android.ugc.aweme.recuser.config.RecommendType;
import com.ss.android.ugc.aweme.recuser.core.api.RecommendApi;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendRequestApiImpl {
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl$recommendList$1] */
    public final Observable<RecommendList> LIZ(final C19326710cY params, int i) {
        Intrinsics.checkNotNullParameter(params, "params");
        return RecommendApi.LIZIZ(params, i, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl$recommendList$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                RecommendType.Companion.getClass();
                return !C19322810bv.LIZIZ.contains(Integer.valueOf(params.LIZIZ)) ? 1 : 0;
            }
        });
    }
}

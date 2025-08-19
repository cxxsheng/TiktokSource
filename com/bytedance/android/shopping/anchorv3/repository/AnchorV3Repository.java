package com.bytedance.android.shopping.anchorv3.repository;

import X.C328550Cna;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV3Repository extends Repository {
    public static final AnchorV3Repository a = new AnchorV3Repository();
    public static final Lazy b;
    public static final Lazy c;
    public static final Lazy d;
    public static final Lazy e;
    public static final Lazy f;

    static {
        new LruCache<AnchorV3PromotionRequestParam, PromotionPackResponse>() { // from class: X.0CoR
            @Override // com.bytedance.jedi.model.ext.cache.guava.LruCache, com.bytedance.jedi.model.cache.AbstractCache
            public final Object getActual(Object k) {
                Intrinsics.checkNotNullParameter(k, "k");
                return super.getActual(k);
            }
        };
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(269));
        c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(267));
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(268));
        e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(270));
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(271));
    }

    public static Observable LJJ(C328550Cna request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable observableSubscribeOn = ((AbstractFetcher) e.getValue()).request(request).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}

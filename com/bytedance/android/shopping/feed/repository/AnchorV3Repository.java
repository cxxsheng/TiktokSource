package com.bytedance.android.shopping.feed.repository;

import X.C338470D8o;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.jedi.model.combine.CombineExtensionsKt;
import com.bytedance.jedi.model.combine.Strategies;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV3Repository extends Repository {
    public static final AnchorV3Repository a = new AnchorV3Repository();
    public static final C338470D8o b = new C338470D8o();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(387));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(386));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(388));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(389));

    public static void LJJ(AnchorV3PromotionRequestParam anchorV3PromotionRequestParam, String str, PromotionPackResponse promotionPackResponse) {
        String promotionId;
        PromotionProductStruct promotionProductStruct;
        PromotionProductBaseStruct baseInfo;
        if (promotionPackResponse.isValid()) {
            List<PromotionProductStruct> promotions = promotionPackResponse.getPromotions();
            if (promotions != null && (promotionProductStruct = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull((List) promotions)) != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null) {
                promotionId = baseInfo.getPromotionId();
            } else {
                promotionId = null;
            }
            if (Intrinsics.areEqual(str, promotionId)) {
                b.put(anchorV3PromotionRequestParam, promotionPackResponse);
            }
        }
    }

    public static Observable LJJI(AnchorV3Repository anchorV3Repository, AnchorV3PromotionRequestParam requestParam, String str) {
        anchorV3Repository.getClass();
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        C338470D8o c338470D8o = b;
        if (c338470D8o.getActual(requestParam) != null) {
            Observable map = ((AbstractFetcher) c.getValue()).request(requestParam).subscribeOn(Schedulers.io()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS133S1100000_7(requestParam, str, 10), 17));
            Intrinsics.checkNotNull(map);
            return map;
        }
        Observable map2 = CombineExtensionsKt.withCache((AbstractFetcher) c.getValue(), c338470D8o, new CombineExtensionsKt.AnonymousClass1()).applyStrategy(Strategies.INSTANCE.fetcherOnly()).request(requestParam).subscribeOn(Schedulers.io()).map(new AFunctionS441S0100000_7((Function1) new ALambdaS133S1100000_7(requestParam, str, 11), 17));
        Intrinsics.checkNotNull(map2);
        return map2;
    }
}

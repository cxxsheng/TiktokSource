package com.bytedance.android.shopping.anchorv3.matchpurchase.repository;

import X.C342860DPl;
import Y.AFunctionS441S0100000_7;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchasePageComponentDTO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchaseParams;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.api.MatchPurchaseApi;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto.MatchPurchaseResponseDTO;
import io.reactivex.Observable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MatchPurchaseRepository {
    public static final MatchPurchaseRepository LIZ = new MatchPurchaseRepository();
    public static List<MatchPurchasePageComponentDTO> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final Observable<MatchPurchasePageComponentDTO> LIZ(MatchPurchaseParams params, int i) {
        Observable<MatchPurchaseResponseDTO> observableError;
        Intrinsics.checkNotNullParameter(params, "params");
        if (LIZIZ.isEmpty()) {
            MatchPurchaseApi.LIZ.getClass();
            MatchPurchaseApi matchPurchaseApi = C342860DPl.LIZIZ;
            if (matchPurchaseApi == null || (observableError = matchPurchaseApi.getMatchPurchaseInfo(params.getCombinationIds(), params.getKolId(), params.getEnterFrom(), params.getMetaParam(), params.getCpsTrack(), params.getMarketingChannel(), params.getCombinationPromotionList(), params.getProductId(), params.getPromotionId(), params.getRequestAdditions())) == null) {
                observableError = Observable.error(new Exception("MatchPurchaseApi INSTANCE NULL"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            Observable observableFlatMap = observableError.flatMap(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(78), 4));
            Intrinsics.checkNotNull(observableFlatMap);
            return observableFlatMap;
        }
        Observable<MatchPurchasePageComponentDTO> observableJust = Observable.just(CollectionsKt___CollectionsKt.getOrNull(LIZIZ, i));
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }
}

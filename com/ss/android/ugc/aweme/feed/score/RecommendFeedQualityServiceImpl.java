package com.ss.android.ugc.aweme.feed.score;

import Y.AComparatorS788S0100000_1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IRecommendFeedQualityService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeedQualityServiceImpl implements IRecommendFeedQualityService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(498));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(499));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.service.IRecommendFeedQualityService
    public final List<Aweme> sortList(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!((Boolean) this.LIZ.getValue()).booleanValue()) {
            return list;
        }
        return CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS788S0100000_1(this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.score.RecommendFeedQualityServiceImpl.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):float");
    }
}

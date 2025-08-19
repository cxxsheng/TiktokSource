package com.ss.android.ugc.aweme.search.smart.rerank.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_common_base_feature_client")
/* loaded from: classes20.dex */
public final class SearchBaseFeatureClientExp {

    @Group(isDefault = true, value = "不开启基础特征计算")
    public static final SearchCommonBaseFeatureModel LIZ = new SearchCommonBaseFeatureModel();
    public static final Lazy LIZIZ;

    static {
        new SearchCommonBaseFeatureModel().setEnableSearchCommonBaseFeature(1);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(802));
    }
}

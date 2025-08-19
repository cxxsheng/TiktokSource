package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_groupon_smart_predict_config")
/* loaded from: classes20.dex */
public final class SearchGrouponSmartPredictConfigExp {

    @Group(isDefault = true, value = "空配置")
    public static final SearchGrouponSmartPredictConfig LIZ = new SearchGrouponSmartPredictConfig();
    public static final Lazy LIZIZ;

    public static SearchGrouponSmartPredictConfig LIZ() {
        return (SearchGrouponSmartPredictConfig) LIZIZ.getValue();
    }

    static {
        SearchGrouponSmartPredictConfig searchGrouponSmartPredictConfig = new SearchGrouponSmartPredictConfig();
        Boolean bool = Boolean.TRUE;
        searchGrouponSmartPredictConfig.setEnable(bool);
        searchGrouponSmartPredictConfig.setEnableGuessPrefetch(bool);
        searchGrouponSmartPredictConfig.setEnableResultPrefetch(bool);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(505));
    }
}

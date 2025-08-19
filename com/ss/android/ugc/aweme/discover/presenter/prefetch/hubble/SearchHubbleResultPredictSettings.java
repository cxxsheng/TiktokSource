package com.ss.android.ugc.aweme.discover.presenter.prefetch.hubble;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_hubble_result_predict_configs")
/* loaded from: classes20.dex */
public final class SearchHubbleResultPredictSettings {

    @Group(isDefault = true, value = "空配置")
    public static final TabHubbleSearchPredictConfig LIZ = new TabHubbleSearchPredictConfig();
    public static final Lazy LIZIZ;

    public static boolean LIZ() {
        Boolean enable;
        TabHubbleSearchPredictConfig tabHubbleSearchPredictConfig = (TabHubbleSearchPredictConfig) LIZIZ.getValue();
        if (tabHubbleSearchPredictConfig != null && (enable = tabHubbleSearchPredictConfig.getEnable()) != null) {
            return enable.booleanValue();
        }
        return false;
    }

    static {
        TabHubbleSearchPredictConfig tabHubbleSearchPredictConfig = new TabHubbleSearchPredictConfig();
        tabHubbleSearchPredictConfig.setEnable(Boolean.TRUE);
        tabHubbleSearchPredictConfig.setPredictValidSearchSource("search_sug,normal_search");
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(214));
    }
}

package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_poi_predict_configs")
/* loaded from: classes20.dex */
public final class SearchPoiPredictSettings {
    public static final SearchPoiPredictSettings INSTANCE = new SearchPoiPredictSettings();

    @Group(isDefault = true, value = "空配置")
    public static final TabSearchCommonPredictConfig LIZ = new TabSearchCommonPredictConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(595));

    public final TabSearchCommonPredictConfig getVALUE() {
        return (TabSearchCommonPredictConfig) LIZIZ.getValue();
    }

    public final boolean isOpen() {
        Boolean enable;
        TabSearchCommonPredictConfig value = getVALUE();
        if (value != null && (enable = value.getEnable()) != null) {
            return enable.booleanValue();
        }
        return false;
    }
}

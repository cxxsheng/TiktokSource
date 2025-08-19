package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_miui_widget_guide_config")
/* loaded from: classes.dex */
public final class SearchMiuiWidgetGuideExperiment {
    public static final SearchMiuiWidgetGuideExperiment INSTANCE = new SearchMiuiWidgetGuideExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMiuiWidgetGuideExperiment$VALUE$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchMiuiWidgetGuideExperiment$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_miui_widget_guide_config", 31744, false));
        }
    });

    public final boolean enable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}

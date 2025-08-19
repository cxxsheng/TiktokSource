package com.ss.android.ugc.aweme.discover.settings;

import X.C898090Z4y;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("dynamic_config_search_transfer_main")
/* loaded from: classes20.dex */
public final class SearchIntermediateContainerSettingsMain {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(218));

    @JvmStatic
    public static final FeedModel LIZ() {
        FeedModel feedModel;
        if (SearchStartupPerfOptExperiment.LJ) {
            feedModel = (FeedModel) LIZ.getValue();
        } else {
            feedModel = (FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_main", FeedModel.class, null);
        }
        return C898090Z4y.LIZ(feedModel, "general");
    }
}

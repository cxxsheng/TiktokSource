package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("enable_tacker_general_search_deepest_card_precent")
/* loaded from: classes15.dex */
public final class SearchNewShowExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean zBooleanValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(325));
        LIZ = lazy;
        if (((Boolean) SearchMultiColumnEmpleShowSettings.LIZ.getValue()).booleanValue()) {
            zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        } else if (((Boolean) lazy.getValue()).booleanValue() && !MixMultiColumnExperiment.LIZIZ) {
            zBooleanValue = true;
        } else {
            zBooleanValue = false;
        }
        LIZIZ = zBooleanValue;
    }
}

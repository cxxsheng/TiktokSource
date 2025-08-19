package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("interaction_size_optimize")
/* loaded from: classes15.dex */
public final class InteractionSizeExperiment {
    public static final InteractionSizeExperiment INSTANCE = new InteractionSizeExperiment();
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "interaction_size_optimize", 31744, false);

    public final boolean isOpen() {
        return LIZ;
    }
}

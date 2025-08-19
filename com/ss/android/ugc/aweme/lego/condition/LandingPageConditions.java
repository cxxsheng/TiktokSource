package com.ss.android.ugc.aweme.lego.condition;

import android.util.SparseArray;

/* loaded from: classes21.dex */
public final class LandingPageConditions extends SparseArray<LandingBaseCondition> {
    public static final LandingPageConditions INSTANCE;

    static {
        LandingPageConditions landingPageConditions = new LandingPageConditions();
        INSTANCE = landingPageConditions;
        landingPageConditions.put(1, new LandingBaseCondition(1004, 1, true));
        landingPageConditions.put(2, new LandingBaseCondition(1005, 1, true));
        LandingPagePayCondition landingPagePayCondition = LandingPagePayCondition.INSTANCE;
        LandingPageEasyCondition landingPageEasyCondition = LandingPageEasyCondition.INSTANCE;
        landingPageConditions.put(3, new CombinedLandingPageCondition(landingPagePayCondition, landingPageEasyCondition));
        landingPageConditions.put(4, new LandingBaseCondition(1006, 1, true));
        landingPageConditions.put(5, new CombinedLandingPageCondition(LandingPageSearchCondition.INSTANCE, landingPageEasyCondition));
        landingPageConditions.put(100, new LandingBaseCondition(1007, 1, true));
        landingPageConditions.put(7, new LandingBaseCondition(1008, 1, true));
        landingPageConditions.put(8, new LandingBaseCondition(1009, 1, true));
        landingPageConditions.put(9, new LandingBaseCondition(1010, 1, true));
        landingPageConditions.put(6, new LandingBaseCondition(1011, 1, false));
        landingPageConditions.put(10, new LandingBaseCondition(1012, 1, true));
        landingPageConditions.put(11, new LandingBaseCondition(1013, 1, false));
        landingPageConditions.put(12, new LandingBaseCondition(1014, 1, false));
        landingPageConditions.put(13, new LandingBaseCondition(1015, 1, true));
        landingPageConditions.put(201, new LandingBaseCondition(1016, 1, true));
        landingPageConditions.put(202, new LandingBaseCondition(1017, 1, true));
        landingPageConditions.put(14, new LandingBaseCondition(1018, 1, true));
        landingPageConditions.put(15, new LandingBaseCondition(1019, 1, true));
        landingPageConditions.put(17, new LandingBaseCondition(1021, 1, true));
        landingPageConditions.put(102, new LandingBaseCondition(104, 1, true));
    }
}

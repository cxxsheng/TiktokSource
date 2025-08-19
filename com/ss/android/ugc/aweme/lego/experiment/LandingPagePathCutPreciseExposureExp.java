package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey(preciseExperiment = true, value = "landing_page_path_cut_precise_exposure_exp")
/* loaded from: classes.dex */
public final class LandingPagePathCutPreciseExposureExp {

    @Group(isDefault = true, value = "")
    public static final int DEFAULT = 0;
    public static final LandingPagePathCutPreciseExposureExp INSTANCE = new LandingPagePathCutPreciseExposureExp();

    public final int value() {
        return ABManager.getInstance().getIntValue(true, "landing_page_path_cut_precise_exposure_exp", 31744, 0);
    }
}

package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey(preciseExperiment = true, value = "landing_page_precise_exposure_exp")
/* loaded from: classes.dex */
public final class LandingPagePreciseExposureExp {

    @Group(isDefault = true, value = "")
    public static final int DEFAULT = 0;
    public static final LandingPagePreciseExposureExp INSTANCE = new LandingPagePreciseExposureExp();

    public final int value() {
        return ABManager.getInstance().getIntValue(true, "landing_page_precise_exposure_exp", 31744, 0);
    }
}

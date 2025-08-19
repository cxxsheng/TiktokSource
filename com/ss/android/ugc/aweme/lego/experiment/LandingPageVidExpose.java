package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LandingPageVidExpose {
    public static final LandingPageVidExpose INSTANCE = new LandingPageVidExpose();

    public interface Exposer {
        void exposeVid(String str, String str2);
    }

    public final void updateInGroupVid() {
        if (LandingPageOptExperiment.INSTANCE.getInOpt()) {
            Keva.getRepo("ab_repo_cold_boot").storeString("launch_landing_page_client_experiment_in_group_vid", LandingPageClientExperimentVid.INSTANCE.getValue());
        }
        LandingPageVidExpose$updateInGroupVid$runnable$1 landingPageVidExpose$updateInGroupVid$runnable$1 = LandingPageVidExpose$updateInGroupVid$runnable$1.INSTANCE;
        LandingPageExposeDelay landingPageExposeDelay = LandingPageExposeDelay.INSTANCE;
        if (landingPageExposeDelay.getValue() > 0) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(landingPageVidExpose$updateInGroupVid$runnable$1, landingPageExposeDelay.getValue());
        } else {
            landingPageVidExpose$updateInGroupVid$runnable$1.run();
        }
    }

    public final void exposeVid(Exposer exposer) {
        Intrinsics.checkNotNullParameter(exposer, "exposer");
        if (LandingPageOptExperiment.INSTANCE.getInOpt()) {
            String string = Keva.getRepo("ab_repo_cold_boot").getString("launch_landing_page_client_experiment_in_group_vid", "");
            if (Intrinsics.areEqual(LandingPageClientExperimentVid.INSTANCE.getValue(), string)) {
                exposer.exposeVid("launch_landing_page_client_experiment", string);
                return;
            } else {
                exposer.exposeVid("launch_landing_page_client_experiment", "");
                return;
            }
        }
        exposer.exposeVid("launch_landing_page_client_experiment", "");
    }
}

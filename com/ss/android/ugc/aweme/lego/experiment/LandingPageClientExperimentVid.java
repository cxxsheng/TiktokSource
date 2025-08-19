package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("launch_landing_page_client_experiment_vid")
/* loaded from: classes.dex */
public final class LandingPageClientExperimentVid {

    @Group(isDefault = true, value = "默认值")
    public static final String DEFAULT = "";
    public static final String REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VID = "repo_launch_landing_page_client_experiment_vid";
    public static final LandingPageClientExperimentVid INSTANCE = new LandingPageClientExperimentVid();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((LandingPageClientExperimentVid$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentVid$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            if (!LandingPageOptExperiment.INSTANCE.getInOpt()) {
                return "";
            }
            return Keva.getRepo("ab_repo_cold_boot").getString(LandingPageClientExperimentVid.REPO_LAUNCH_LANDING_PAGE_CLIENT_EXPERIMENT_VID, "");
        }
    });

    public final String getValue() {
        Object value = value$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }
}

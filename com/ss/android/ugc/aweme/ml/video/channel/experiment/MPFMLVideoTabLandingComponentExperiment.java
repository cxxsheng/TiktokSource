package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C961870b1q;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("mediumvideo_landing_component_experiment")
/* loaded from: classes17.dex */
public final class MPFMLVideoTabLandingComponentExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final C961870b1q LIZ = new C961870b1q(false, false, -1, false, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(753));

    public static C961870b1q LIZ() {
        return (C961870b1q) LIZIZ.getValue();
    }
}

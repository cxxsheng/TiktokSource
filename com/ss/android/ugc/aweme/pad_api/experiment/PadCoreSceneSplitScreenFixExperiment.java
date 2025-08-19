package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C779650UbQ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("pad_core_scene_split_screen_fix_experiment")
/* loaded from: classes33.dex */
public final class PadCoreSceneSplitScreenFixExperiment {

    @Group(isDefault = true, value = "线上")
    public static final C779650UbQ LIZ = new C779650UbQ(false, false);

    @Group(defaultIn = {1}, value = "开启适配")
    public static final C779650UbQ LIZIZ = new C779650UbQ(true, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(456));

    public static boolean LIZ() {
        return ((C779650UbQ) LIZJ.getValue()).LIZ();
    }
}

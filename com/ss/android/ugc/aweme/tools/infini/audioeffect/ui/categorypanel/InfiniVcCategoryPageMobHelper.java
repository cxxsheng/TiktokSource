package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui.categorypanel;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS3S4000000_16;
import kotlin.jvm.internal.ALambdaS4S2001000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniVcCategoryPageMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("voice_modify_panel_show", new ALambdaS4S2001000_17(enterMethod, tabName, i, 1));
    }

    public static void LIZ(String effectId, String effectName, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("effect_collect", new ALambdaS3S4000000_16(effectId, effectName, enterMethod, tabName, 2));
    }

    public static void LIZIZ(String effectId, String effectName, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("effect_collect_cancel", new ALambdaS3S4000000_16(effectId, effectName, enterMethod, tabName, 3));
    }
}

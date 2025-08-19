package com.ss.android.ugc.aweme.social.util;

import X.C542950LBa;
import X.C542960LBb;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS1S2101100_9;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ComposerMobUtilKt {
    public static final void LIZLLL(C542960LBb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("custom_shoot_scheme", new ALambdaS896S0100000_12(params, 883));
    }

    public static final void LJ(C542950LBa params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("custom_shoot", new ALambdaS896S0100000_12(params, 884));
    }

    public static final void LIZJ(String shootWay, String schema) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(schema, "schema");
        CreativeMonitorExperiment.LJII("acc_studio_schema_success", new ALambdaS22S2000000_12(shootWay, schema, 23));
    }

    public static final void LIZ(String page, Creation creation, int i, String msg, long j) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreativeMonitorExperiment.LJII("acc_creation_start", new ALambdaS1S2101100_9(creation, i, msg, page, j, 1));
    }
}

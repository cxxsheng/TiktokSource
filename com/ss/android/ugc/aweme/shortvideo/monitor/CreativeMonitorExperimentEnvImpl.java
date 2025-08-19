package com.ss.android.ugc.aweme.shortvideo.monitor;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.env.CreativeMonitorExperimentEnv;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.NLECanvasClipIllegalParamsException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreativeMonitorExperimentEnvImpl implements CreativeMonitorExperimentEnv {
    public static volatile CreativeMonitorExperimentEnvImpl LIZ;

    public static CreativeMonitorExperimentEnvImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CreativeMonitorExperimentEnvImpl.class) {
                if (LIZ == null) {
                    LIZ = new CreativeMonitorExperimentEnvImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.env.CreativeMonitorExperimentEnv
    public final void LIZ(String str, NLECanvasClipIllegalParamsException throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(throwable, str);
    }
}

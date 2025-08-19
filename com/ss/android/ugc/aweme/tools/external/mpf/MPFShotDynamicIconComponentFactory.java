package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C0O4J;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFShotDynamicIconComponentFactory implements IBaseComponentFactory {
    public static volatile MPFShotDynamicIconComponentFactory LIZ;

    public static MPFShotDynamicIconComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFShotDynamicIconComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFShotDynamicIconComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return ReportExperiment.REPORT_RANDOM_MAX;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MPFShotDynamicIconComponent();
    }
}

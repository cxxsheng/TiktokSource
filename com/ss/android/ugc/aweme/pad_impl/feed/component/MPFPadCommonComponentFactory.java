package com.ss.android.ugc.aweme.pad_impl.feed.component;

import X.C0O4J;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;

/* loaded from: classes12.dex */
public final class MPFPadCommonComponentFactory implements IBaseComponentFactory {
    public static volatile MPFPadCommonComponentFactory LIZ;

    public static MPFPadCommonComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MPFPadCommonComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MPFPadCommonComponentFactory();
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
        return new MPFPadCommonComponent();
    }
}
